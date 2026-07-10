package com.example.starterapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.starterapp.presentation.details.UserDetailsScreen
import com.example.starterapp.presentation.users.UserScreen
import com.example.starterapp.presentation.users.UserViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    
                    NavHost(
                        navController = navController,
                        startDestination = "user_list"
                    ) {
                        composable("user_list") {
                            val viewModel: UserViewModel = hiltViewModel()
                            UserScreen(
                                viewModel = viewModel,
                                onUserClick = { user ->
                                    navController.navigate("user_details/${user.name}/${user.email}")
                                }
                            )
                        }
                        composable(
                            route = "user_details/{userName}/{userEmail}",
                            arguments = listOf(
                                navArgument("userName") { type = NavType.StringType },
                                navArgument("userEmail") { type = NavType.StringType }
                            )
                        ) { backStackEntry ->
                            val userName = backStackEntry.arguments?.getString("userName") ?: ""
                            val userEmail = backStackEntry.arguments?.getString("userEmail") ?: ""
                            UserDetailsScreen(
                                userName = userName,
                                userEmail = userEmail,
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
