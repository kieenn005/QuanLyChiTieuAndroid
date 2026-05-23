package com.example.QuanLyChiTieu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.QuanLyChiTieu.fe.ui.screens.AddTransactionScreen
import com.example.QuanLyChiTieu.fe.ui.screens.HomeScreen
import com.example.QuanLyChiTieu.fe.ui.screens.LoginScreen
import com.example.QuanLyChiTieu.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onCancelClick = {
                    // Xử lý khi bấm nút hủy (ví dụ: thoát app)
                },
                onGoogleLoginClick = {
                    // Sau khi đăng nhập thành công, chuyển sang màn hình chính
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true } // Xóa màn hình đăng nhập khỏi stack
                    }
                }
            )
        }
        
        composable("home") {
            HomeScreen(
                onAddClick = {
                    navController.navigate("add_transaction")
                }
            )
        }

        composable("add_transaction") {
            AddTransactionScreen(
                onBackClick = { navController.popBackStack() },
                onTransactionSaved = { navController.popBackStack() }
            )
        }
    }
}