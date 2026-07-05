package com.medstore.erp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.PointOfSale
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Every top-level destination for the ERP, one per module in the spec.
 * `route` is the Navigation Compose route string; `bottomBarLabel`/`icon`
 * are only populated for the destinations surfaced in the bottom navigation
 * bar — the remaining modules are reachable from the Dashboard's quick-links
 * grid and from a navigation drawer added in a later step.
 */
sealed class Screen(
    val route: String,
    val bottomBarLabel: String? = null,
    val icon: ImageVector? = null
) {
    data object Dashboard : Screen(
        route = "dashboard",
        bottomBarLabel = "Dashboard",
        icon = Icons.Filled.Dashboard
    )

    data object Inventory : Screen(
        route = "inventory",
        bottomBarLabel = "Inventory",
        icon = Icons.Filled.Inventory2
    )

    data object Billing : Screen(
        route = "billing",
        bottomBarLabel = "Billing",
        icon = Icons.Filled.PointOfSale
    )

    data object Purchase : Screen(
        route = "purchase",
        bottomBarLabel = "Purchase",
        icon = Icons.Filled.ShoppingCart
    )

    data object Customers : Screen(route = "customers")

    data object Suppliers : Screen(route = "suppliers")

    data object Reports : Screen(
        route = "reports",
        bottomBarLabel = "Reports",
        icon = Icons.Filled.Assessment
    )

    data object Accounting : Screen(route = "accounting")

    data object Settings : Screen(
        route = "settings",
        bottomBarLabel = "Settings",
        icon = Icons.Filled.Settings
    )

    companion object {
        /** Destinations shown in the bottom navigation bar, in display order. */
        val bottomBarScreens = listOf(Dashboard, Inventory, Billing, Reports, Settings)

        /** All destinations reachable from the Dashboard's module grid. */
        val allModules = listOf(
            Dashboard, Inventory, Billing, Purchase, Customers,
            Suppliers, Reports, Accounting, Settings
        )
    }
}

/** Icons for modules not on the bottom bar, used by the Dashboard quick-links grid. */
val Screen.moduleIcon: ImageVector
    get() = icon ?: when (this) {
        Screen.Purchase -> Icons.Filled.ShoppingCart
        Screen.Customers -> Icons.Filled.People
        Screen.Suppliers -> Icons.Filled.LocalShipping
        Screen.Accounting -> Icons.Filled.AccountBalance
        else -> Icons.Filled.Dashboard
    }

/** Display label for every module, including those without a bottom bar entry. */
val Screen.label: String
    get() = bottomBarLabel ?: when (this) {
        Screen.Customers -> "Customers"
        Screen.Suppliers -> "Suppliers"
        Screen.Accounting -> "Accounting"
        else -> route.replaceFirstChar { it.uppercase() }
    }
