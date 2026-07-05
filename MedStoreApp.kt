package com.medstore.erp.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.medstore.erp.navigation.MedStoreNavGraph
import com.medstore.erp.navigation.Screen

/**
 * App root: hosts the bottom navigation bar for the five primary modules and
 * the [MedStoreNavGraph] for every module (primary and secondary). Kept as a
 * single composable so MainActivity only needs to call `MedStoreApp()` inside
 * the theme, regardless of how the module graph grows later.
 */
@Composable
fun MedStoreApp() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination

            NavigationBar {
                Screen.bottomBarScreens.forEach { screen ->
                    val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            screen.icon?.let {
                                Icon(imageVector = it, contentDescription = screen.bottomBarLabel)
                            }
                        },
                        label = { screen.bottomBarLabel?.let { Text(it) } }
                    )
                }
            }
        }
    ) { innerPadding ->
        // Only the bottom-bar inset is applied here; each module screen owns
        // its own Scaffold/TopAppBar and handles its own top inset.
        MedStoreNavGraph(
            navController = navController,
            modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
        )
    }
}
