package com.afzalhassan.quotequest.core.ui.theme

import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font
import quotequest.shared.generated.resources.Res
import quotequest.shared.generated.resources.inter_bold
import quotequest.shared.generated.resources.inter_medium
import quotequest.shared.generated.resources.inter_regular
import quotequest.shared.generated.resources.inter_semibold

private val ColorScheme = lightColorScheme(
    background = AppColors.surfaceBase,
    error = AppColors.danger,
    onBackground = AppColors.textPrimary,
    onPrimary = AppColors.primaryOn,
    onSecondaryContainer = AppColors.primary,
    onSurface = AppColors.textPrimary,
    onSurfaceVariant = AppColors.textSecondary,
    outline = AppColors.divider,
    outlineVariant = AppColors.divider,
    primary = AppColors.primary,
    secondaryContainer = AppColors.surfaceField,
    surface = AppColors.surfaceBase,
    surfaceContainer = AppColors.surfaceCard,
    surfaceContainerHigh = AppColors.surfaceCard,
)

private val LocalAppTextStyles = staticCompositionLocalOf<AppTextStyles> { error("AppTextStyles are provided by QuoteQuestTheme") }

@Composable
fun QuoteQuestTheme(content: @Composable () -> Unit) {
    val inter = FontFamily(Font(Res.font.inter_regular, FontWeight.Normal), Font(Res.font.inter_medium, FontWeight.Medium), Font(Res.font.inter_semibold, FontWeight.SemiBold), Font(Res.font.inter_bold, FontWeight.Bold))
    val textStyles = remember(inter) { AppTextStyles(inter) }
    val typography = remember(textStyles) { textStyles.toTypography() }
    val selectionColors = TextSelectionColors(backgroundColor = AppColors.primary.copy(alpha = 0.24f), handleColor = AppColors.primary)

    CompositionLocalProvider(LocalAppTextStyles provides textStyles, LocalTextSelectionColors provides selectionColors) { MaterialTheme(colorScheme = ColorScheme, typography = typography, content = content) }
}

private fun AppTextStyles.toTypography() = Typography(
    bodyLarge = body.withoutColor(),
    bodyMedium = body.withoutColor(),
    headlineSmall = screenTitle.withoutColor(),
    labelLarge = button.withoutColor(),
    labelMedium = fieldLabel.withoutColor(),
    titleLarge = screenTitle.withoutColor(),
    titleMedium = sectionHeading.withoutColor(),
)

private fun TextStyle.withoutColor() = copy(color = Color.Unspecified)

object AppTheme {
    val textStyles: AppTextStyles
        @Composable
        @ReadOnlyComposable
        get() = LocalAppTextStyles.current
}