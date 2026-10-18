package com.afzalhassan.quotequest.feature.profile

import com.afzalhassan.quotequest.core.data.ProfileResponse
import org.jetbrains.compose.resources.StringResource

data class ProfileUiState(val isLoggingOut: Boolean = false, val profile: ProfileResponse? = null, val error: StringResource? = null)