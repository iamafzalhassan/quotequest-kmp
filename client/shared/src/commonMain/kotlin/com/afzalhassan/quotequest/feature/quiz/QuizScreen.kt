package com.afzalhassan.quotequest.feature.quiz

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.afzalhassan.quotequest.core.data.AnswerResponse
import com.afzalhassan.quotequest.core.data.QuizMode
import com.afzalhassan.quotequest.core.ui.components.AppCard
import com.afzalhassan.quotequest.core.ui.components.ErrorState
import com.afzalhassan.quotequest.core.ui.components.InlineError
import com.afzalhassan.quotequest.core.ui.components.PrimaryButton
import com.afzalhassan.quotequest.core.ui.components.SecondaryButton
import com.afzalhassan.quotequest.core.ui.components.TabPage
import com.afzalhassan.quotequest.core.ui.theme.AppColors
import com.afzalhassan.quotequest.core.ui.theme.AppSpacing
import com.afzalhassan.quotequest.core.ui.theme.AppTheme
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import quotequest.shared.generated.resources.Res
import quotequest.shared.generated.resources.action_ok
import quotequest.shared.generated.resources.quiz_binary_prompt
import quotequest.shared.generated.resources.quiz_correct
import quotequest.shared.generated.resources.quiz_multiple_prompt
import quotequest.shared.generated.resources.quiz_no
import quotequest.shared.generated.resources.quiz_progress
import quotequest.shared.generated.resources.quiz_right_answer
import quotequest.shared.generated.resources.quiz_score
import quotequest.shared.generated.resources.quiz_wrong
import quotequest.shared.generated.resources.quiz_yes
import quotequest.shared.generated.resources.results_correct
import quotequest.shared.generated.resources.results_score
import quotequest.shared.generated.resources.results_start_again
import quotequest.shared.generated.resources.results_title
import quotequest.shared.generated.resources.results_wrong
import quotequest.shared.generated.resources.tab_quiz

@Composable
fun QuizScreen(viewModel: QuizViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    QuizContent(onAnswer = viewModel::answer, onNext = viewModel::next, onRestart = viewModel::restart, state = state)
}

@Composable
private fun QuizContent(onNext: () -> Unit, onRestart: () -> Unit, onAnswer: (Answer) -> Unit, state: QuizUiState) = TabPage(
    error = (state as? QuizUiState.Error)?.message,
    isLoading = state is QuizUiState.Loading,
    onRetry = onRestart,
    title = stringResource(Res.string.tab_quiz),
) {
    when (state) {
        QuizUiState.Loading, is QuizUiState.Error -> Unit
        is QuizUiState.Playing -> {
            Progress(index = state.index, score = state.score, total = state.questions.size)
            Question(state)
            state.error?.let { InlineError(stringResource(it)) }
            AnswerButtons(onAnswer, state)
            state.feedback?.let { FeedbackDialog(feedback = it, onOk = onNext) }
        }
        is QuizUiState.Finished -> Results(onRestart, state)
    }
}

@Composable
private fun Progress(index: Int, score: Int, total: Int) {
    val progress by animateFloatAsState((index + 1f) / total, label = "quizProgress")
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.sm)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(stringResource(Res.string.quiz_progress, index + 1, total), style = AppTheme.textStyles.label)
            Text(stringResource(Res.string.quiz_score, score), style = AppTheme.textStyles.label)
        }
        Box(Modifier.fillMaxWidth().height(AppSpacing.xs).clip(CircleShape).background(AppColors.surfaceField)) { Box(Modifier.fillMaxWidth(progress).fillMaxHeight().background(AppColors.primary)) }
    }
}

@Composable
private fun Question(playing: QuizUiState.Playing) = AppCard {
    Text("“${playing.question.text}”", style = AppTheme.textStyles.quote)
    Text(
        style = AppTheme.textStyles.sectionHeading,
        text = when (playing.mode) {
            QuizMode.BINARY -> stringResource(Res.string.quiz_binary_prompt, playing.question.authors.first())
            QuizMode.MULTIPLE -> stringResource(Res.string.quiz_multiple_prompt)
        },
    )
}

@Composable
private fun AnswerButtons(onAnswer: (Answer) -> Unit, playing: QuizUiState.Playing) = when (playing.mode) {
    QuizMode.BINARY -> {
        val author = playing.question.authors.first()
        Row(horizontalArrangement = Arrangement.spacedBy(AppSpacing.md)) {
            AnswerButton(modifier = Modifier.weight(1f), answer = Answer(answeredYes = true, author = author), onAnswer = onAnswer, pending = playing.pendingAnswer, text = stringResource(Res.string.quiz_yes))
            AnswerButton(modifier = Modifier.weight(1f), answer = Answer(answeredYes = false, author = author), onAnswer = onAnswer, pending = playing.pendingAnswer, text = stringResource(Res.string.quiz_no))
        }
    }
    QuizMode.MULTIPLE -> Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.md)) {
        playing.question.authors.forEach { author -> AnswerButton(modifier = Modifier.fillMaxWidth(), answer = Answer(answeredYes = true, author = author), onAnswer = onAnswer, pending = playing.pendingAnswer, text = author) }
    }
}

@Composable
private fun AnswerButton(text: String, onAnswer: (Answer) -> Unit, answer: Answer, pending: Answer?, modifier: Modifier) = SecondaryButton(
    modifier = modifier,
    enabled = pending == null,
    isLoading = pending == answer,
    onClick = { onAnswer(answer) },
    text = text,
)

@Composable
private fun FeedbackDialog(onOk: () -> Unit, feedback: AnswerResponse) = AlertDialog(
    confirmButton = { TextButton(onClick = onOk) { Text(stringResource(Res.string.action_ok)) } },
    onDismissRequest = onOk,
    properties = DialogProperties(dismissOnClickOutside = false),
    text = { Text(stringResource(Res.string.quiz_right_answer, feedback.rightAnswer)) },
    title = { Text(color = if (feedback.correct) AppColors.success else AppColors.danger, text = stringResource(if (feedback.correct) Res.string.quiz_correct else Res.string.quiz_wrong)) },
)

@Composable
private fun Results(onRestart: () -> Unit, finished: QuizUiState.Finished) {
    AppCard(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(stringResource(Res.string.results_title), style = AppTheme.textStyles.sectionHeading)
        Text(stringResource(Res.string.results_score, finished.score, finished.total), style = AppTheme.textStyles.display)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Stat(color = AppColors.success, label = stringResource(Res.string.results_correct), value = finished.score)
            Stat(color = AppColors.danger, label = stringResource(Res.string.results_wrong), value = finished.total - finished.score)
        }
    }
    PrimaryButton(modifier = Modifier.fillMaxWidth(), onClick = onRestart, text = stringResource(Res.string.results_start_again))
}

@Composable
private fun Stat(value: Int, label: String, color: Color) = Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Text(value.toString(), style = AppTheme.textStyles.screenTitle.copy(color = color))
    Text(label, style = AppTheme.textStyles.label)
}