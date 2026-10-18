package com.afzalhassan.quotequest.feature.login

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.afzalhassan.quotequest.core.ui.components.AppTextField
import com.afzalhassan.quotequest.core.ui.components.InlineError
import com.afzalhassan.quotequest.core.ui.components.PrimaryButton
import com.afzalhassan.quotequest.core.ui.theme.AppColors
import com.afzalhassan.quotequest.core.ui.theme.AppSpacing
import com.afzalhassan.quotequest.core.ui.theme.AppTheme
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import quotequest.shared.generated.resources.Res
import quotequest.shared.generated.resources.login_button
import quotequest.shared.generated.resources.login_email_hint
import quotequest.shared.generated.resources.login_email_label
import quotequest.shared.generated.resources.login_password_hide
import quotequest.shared.generated.resources.login_password_hint
import quotequest.shared.generated.resources.login_password_label
import quotequest.shared.generated.resources.login_password_show
import quotequest.shared.generated.resources.login_subtitle
import quotequest.shared.generated.resources.login_title

@Composable
fun LoginScreen(viewModel: LoginViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LoginContent(onEmailChange = viewModel::onEmailChange, onLogin = viewModel::login, onPasswordChange = viewModel::onPasswordChange, state = state)
}

@Composable
private fun LoginContent(onLogin: () -> Unit, onEmailChange: (String) -> Unit, onPasswordChange: (String) -> Unit, state: LoginUiState) {
    val focusManager = LocalFocusManager.current
    var isPasswordVisible by rememberSaveable { mutableStateOf(false) }
    val submit = {
        focusManager.clearFocus()
        onLogin()
    }

    Column(
        modifier = Modifier.fillMaxSize().pointerInput(Unit) { detectTapGestures(onTap = { focusManager.clearFocus() }) }.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(AppSpacing.screenPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Column(modifier = Modifier.widthIn(max = AppSpacing.contentMaxWidth).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(AppSpacing.md)) {
            Text(stringResource(Res.string.login_title), style = AppTheme.textStyles.display)
            Text(modifier = Modifier.padding(bottom = AppSpacing.lg), style = AppTheme.textStyles.label, text = stringResource(Res.string.login_subtitle))
            AppTextField(
                contentType = ContentType.Username,
                enabled = !state.isLoading,
                error = state.emailError?.let { stringResource(it) },
                hint = stringResource(Res.string.login_email_hint),
                keyboardOptions = KeyboardOptions(autoCorrectEnabled = false, capitalization = KeyboardCapitalization.None, imeAction = ImeAction.Next, keyboardType = KeyboardType.Email),
                label = stringResource(Res.string.login_email_label),
                onValueChange = onEmailChange,
                value = state.email,
            )
            AppTextField(
                contentType = ContentType.Password,
                enabled = !state.isLoading,
                error = state.passwordError?.let { stringResource(it) },
                hint = stringResource(Res.string.login_password_hint),
                keyboardActions = KeyboardActions(onDone = { submit() }),
                keyboardOptions = KeyboardOptions(autoCorrectEnabled = false, imeAction = ImeAction.Done, keyboardType = KeyboardType.Password),
                label = stringResource(Res.string.login_password_label),
                onValueChange = onPasswordChange,
                trailing = { TextButton(onClick = { isPasswordVisible = !isPasswordVisible }) { Text(stringResource(if (isPasswordVisible) Res.string.login_password_hide else Res.string.login_password_show)) } },
                value = state.password,
                visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            )
            state.formError?.let { InlineError(stringResource(it)) }
            PrimaryButton(modifier = Modifier.fillMaxWidth().padding(top = AppSpacing.sm), isLoading = state.isLoading, onClick = submit, text = stringResource(Res.string.login_button))
        }
    }
}