package com.example.smartvalue

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.smartvalue.cart.CartScreen
import com.example.smartvalue.cart.CartViewModel
import com.example.smartvalue.cart.CheckoutScreen
import com.example.smartvalue.product.ProductList
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val cartViewModel = CartViewModel()
        setContent {
            val navController = rememberNavController()
            NavHost(navController, startDestination = "products") {
                composable("products") {
                    ProductList(
                        cartViewModel = cartViewModel,
                        onCartClick = { navController.navigate("cart") })
                }
                composable("cart") {
                    CartScreen(
                        cartViewModel = cartViewModel,
                        onCheckout = {
                            navController.navigate("checkout")
                        }
                    )
                }
                composable ("checkout" ){
                    CheckoutScreen()
                }
            }
        }
    }
}

