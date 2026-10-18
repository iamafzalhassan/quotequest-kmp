package com.afzalhassan.quotequest.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.contentType
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.VisualTransformation
import com.afzalhassan.quotequest.core.ui.theme.AppColors
import com.afzalhassan.quotequest.core.ui.theme.AppSpacing
import com.afzalhassan.quotequest.core.ui.theme.AppTheme

@Composable
fun AppTextField(
    hint: String,
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    error: String? = null,
    trailing: (@Composable () -> Unit)? = null,
    contentType: ContentType? = null,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val shape = RoundedCornerShape(AppSpacing.radiusField)
    val borderColor = when {
        error != null -> AppColors.validationError
        isFocused -> AppColors.primary
        else -> Color.Transparent
    }

    Column(modifier) {
        BasicTextField(
            modifier = Modifier
                .fillMaxWidth()
                .semantics {
                    if (error != null) error(error)
                    if (contentType != null) this.contentType = contentType
                },
            cursorBrush = SolidColor(AppColors.primary),
            enabled = enabled,
            interactionSource = interactionSource,
            keyboardActions = keyboardActions,
            keyboardOptions = keyboardOptions,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = AppTheme.textStyles.fieldValue,
            value = value,
            visualTransformation = visualTransformation,
        ) { innerTextField ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = AppSpacing.controlHeight)
                    .background(AppColors.surfaceField, shape)
                    .border(AppSpacing.hairline, borderColor, shape)
                    .padding(end = if (trailing == null) AppSpacing.md else AppSpacing.xs, start = AppSpacing.md),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f).padding(vertical = AppSpacing.sm)) {
                    Text(style = AppTheme.textStyles.fieldLabel.copy(color = if (isFocused) AppColors.primary else AppColors.textSecondary), text = label)
                    Box {
                        if (value.isEmpty()) {
                            Text(hint, style = AppTheme.textStyles.fieldValue.copy(color = AppColors.textDisabled))
                        }
                        innerTextField()
                    }
                }
                trailing?.invoke()
            }
        }
        if (error != null) {
            Text(modifier = Modifier.padding(start = AppSpacing.md, top = AppSpacing.xs), style = AppTheme.textStyles.errorHint, text = error)
        }
    }
}