package com.afzalhassan.quotequest.core.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Immutable
class AppTextStyles(private val fontFamily: FontFamily) {
    val body = style(color = AppColors.textPrimary, height = 1.4f, size = 15, weight = FontWeight.Normal)
    val button = style(color = AppColors.primaryOn, height = 1.2f, size = 16, weight = FontWeight.SemiBold)
    val display = style(color = AppColors.primary, height = 1.2f, size = 32, weight = FontWeight.Bold)
    val errorHint = style(color = AppColors.validationError, height = 1.3f, size = 12, weight = FontWeight.Medium)
    val fieldLabel = style(color = AppColors.textSecondary, height = 1.3f, size = 12, weight = FontWeight.Medium)
    val fieldValue = style(color = AppColors.textPrimary, height = 1.3f, size = 16, weight = FontWeight.Normal)
    val label = style(color = AppColors.textSecondary, height = 1.3f, size = 14, weight = FontWeight.Normal)
    val quote = TextStyle(color = AppColors.textPrimary, fontFamily = FontFamily.Serif, fontSize = 22.sp, fontStyle = FontStyle.Italic, lineHeight = 31.sp)
    val screenTitle = style(color = AppColors.textPrimary, height = 1.2f, size = 20, weight = FontWeight.Bold)
    val sectionHeading = style(color = AppColors.textPrimary, height = 1.2f, size = 17, weight = FontWeight.SemiBold)

    private fun style(size: Int, weight: FontWeight, color: Color, height: Float) = TextStyle(color = color, fontFamily = fontFamily, fontSize = size.sp, fontWeight = weight, lineHeight = (size * height).sp)
}