package com.medstore.erp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.medstore.erp.ui.screens.accounting.AccountingScreen
import com.medstore.erp.ui.screens.billing.BillingScreen
import com.medstore.erp.ui.screens.customer.CustomerScreen
import com.medstore.erp.ui.screens.dashboard.DashboardScreen
import com.medstore.erp.ui.screens.inventory.InventoryScreen
import com.medstore.erp.ui.screens.purchase.PurchaseScreen
import com.medstore.erp.ui.screens.reports.ReportsScreen
import com.medstore.erp.ui.screens.settings.SettingsScreen
import com.medstore.erp.ui.screens.supplier.SupplierScreen

/**
 * Single NavHost for the whole app. Each module owns exactly one top-level
 * composable here; as modules grow (e.g. Inventory gaining an "Add Item"
 * detail screen) their internal routes will be nested under these entries
 * with their own sub-graphs rather than flattened into this file.
 */
@Composable
fun MedStoreNavGraph(
    navController: NavHostController,
    modifier: androidx.compose.ui.Modifier = androidx.compose.ui.Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Dashboard.route,
        modifier = modifier
    ) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToModule = { screen -> navController.navigate(screen.route) }
            )
        }
        composable(Screen.Inventory.route) { InventoryScreen() }
        composable(Screen.Billing.route) { BillingScreen() }
        composable(Screen.Purchase.route) { PurchaseScreen() }
        composable(Screen.Customers.route) { CustomerScreen() }
        composable(Screen.Suppliers.route) { SupplierScreen() }
        composable(Screen.Reports.route) { ReportsScreen() }
        composable(Screen.Accounting.route) { AccountingScreen() }
        composable(Screen.Settings.route) { SettingsScreen() }
    }
}
