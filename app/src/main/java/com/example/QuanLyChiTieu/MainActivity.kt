package com.example.QuanLyChiTieu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.QuanLyChiTieu.be.database.AppDatabase
import com.example.QuanLyChiTieu.be.viewmodel.MainViewModel
import com.example.QuanLyChiTieu.fe.ui.screens.AddTransactionScreen
import com.example.QuanLyChiTieu.fe.ui.screens.HomeScreen
import com.example.QuanLyChiTieu.fe.ui.screens.LoginScreen
import com.example.QuanLyChiTieu.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    private val mainViewModel: MainViewModel by viewModels {
        MainViewModel.Factory(AppDatabase.getDatabase(applicationContext).transactionDao())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                AppNavigation(mainViewModel)
            }
        }
    }
}

@Composable
fun AppNavigation(viewModel: MainViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onCancelClick = {},
                onGoogleLoginClick = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable("home") {
            HomeScreen(
                viewModel = viewModel,
                onAddClick = { navController.navigate("add_transaction") }
            )
        }

        composable("add_transaction") {
            AddTransactionScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onTransactionSaved = { navController.popBackStack() }
            )
        }
    }
}
