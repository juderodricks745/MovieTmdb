package com.davidbronn.movietmdb.ui

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.lifecycleScope
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.davidbronn.movietmdb.R
import com.davidbronn.movietmdb.domain.repository.PreferenceHelper
import com.davidbronn.movietmdb.ui.components.MovieTopAppBar
import com.davidbronn.movietmdb.ui.components.NeobrutalistLanguageDialog
import com.davidbronn.movietmdb.ui.navigation.MovieNavGraph
import com.davidbronn.movietmdb.ui.navigation.MovieRoutes
import com.davidbronn.movietmdb.ui.theme.MovieTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class LauncherActivity : AppCompatActivity() {

    @Inject
    lateinit var preference: PreferenceHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val isDark by preference.getTheme().collectAsState(initial = false)
            var showLanguageDialog by remember { mutableStateOf(false) }
            val navController = rememberNavController()
            val currentEntry by navController.currentBackStackEntryAsState()
            val currentRoute = currentEntry?.destination?.route

            val title = when {
                currentRoute?.startsWith(MovieRoutes.MOVIE_DETAILS) == true ->
                    currentEntry?.arguments?.getString(MovieRoutes.MOVIE_TITLE_ARG).orEmpty()
                currentRoute?.startsWith(MovieRoutes.PEOPLE) == true ->
                    currentEntry?.arguments?.getString(MovieRoutes.PEOPLE_NAME_ARG).orEmpty()
                currentRoute?.startsWith(MovieRoutes.SEARCH) == true ->
                    stringResource(id = R.string.lbl_search_movies)
                else -> stringResource(id = R.string.app_name)
            }
            val canNavigateBack = remember(currentEntry) {
                navController.previousBackStackEntry != null
            }

            MovieTheme(darkTheme = isDark) {
                CompositionLocalProvider(LocalOnThemeChange provides ::onThemeChange) {
                    Scaffold(
                        topBar = {
                            MovieTopAppBar(
                                title = title,
                                canNavigateBack = canNavigateBack,
                                onNavigateUp = { navController.navigateUp() },
                                onLanguageClick = { showLanguageDialog = true },
                                onThemeClick = LocalOnThemeChange.current,
                                onSearchClick = if (currentRoute == MovieRoutes.MOVIE_LIST) {
                                    { navController.navigate(MovieRoutes.search()) }
                                } else null
                            )
                        }
                    ) { paddingValues ->
                        MovieNavGraph(
                            navController = navController,
                            paddingValues = paddingValues
                        )

                        if (showLanguageDialog) {
                            NeobrutalistLanguageDialog(
                                onDismiss = { showLanguageDialog = false },
                                onLanguageSelected = { selectedTag ->
                                    showLanguageDialog = false
                                    AppCompatDelegate.setApplicationLocales(
                                        androidx.core.os.LocaleListCompat.forLanguageTags(selectedTag)
                                    )
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    private fun onThemeChange() {
        lifecycleScope.launch {
            val isDark = preference.getTheme().first()
            preference.setTheme(isDark = !isDark)
        }
    }
}
