package com.medstore.erp.ui.screens.customer

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * Foundation placeholder for the Customer Management module. Real content (list, forms,
 * ViewModel-backed state) is added when this module's step is built; the
 * route, Scaffold, and top bar established here stay the entry point so
 * navigation and the rest of the app are unaffected by that follow-up work.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerScreen() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Customer Management") })
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Customer Management module coming in a later step",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
