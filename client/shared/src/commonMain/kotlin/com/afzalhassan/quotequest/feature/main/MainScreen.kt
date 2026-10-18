package com.afzalhassan.quotequest.feature.main

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.afzalhassan.quotequest.feature.profile.ProfileScreen
import com.afzalhassan.quotequest.feature.quiz.QuizScreen
import com.afzalhassan.quotequest.feature.settings.SettingsScreen
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import quotequest.shared.generated.resources.Res
import quotequest.shared.generated.resources.ic_profile
import quotequest.shared.generated.resources.ic_quiz
import quotequest.shared.generated.resources.ic_settings
import quotequest.shared.generated.resources.tab_profile
import quotequest.shared.generated.resources.tab_quiz
import quotequest.shared.generated.resources.tab_settings

private enum class MainTab(val icon: DrawableResource, val label: StringResource) {
    Quiz(Res.drawable.ic_quiz, Res.string.tab_quiz),
    Settings(Res.drawable.ic_settings, Res.string.tab_settings),
    Profile(Res.drawable.ic_profile, Res.string.tab_profile),
}

@Composable
fun MainScreen() {
    var selectedTab by rememberSaveable { mutableStateOf(MainTab.Quiz) }
    val tabStates = rememberSaveableStateHolder()

    Scaffold(
        bottomBar = {
            Column {
                HorizontalDivider()
                NavigationBar {
                    MainTab.entries.forEach { tab ->
                        NavigationBarItem(icon = { Icon(painterResource(tab.icon), contentDescription = null) }, label = { Text(stringResource(tab.label)) }, onClick = { selectedTab = tab }, selected = tab == selectedTab)
                    }
                }
            }
        },
    ) { innerPadding ->
        Crossfade(modifier = Modifier.padding(innerPadding), label = "tab", targetState = selectedTab) { tab ->
            tabStates.SaveableStateProvider(tab.name) {
                when (tab) {
                    MainTab.Quiz -> QuizScreen()
                    MainTab.Settings -> SettingsScreen()
                    MainTab.Profile -> ProfileScreen()
                }
            }
        }
    }
}