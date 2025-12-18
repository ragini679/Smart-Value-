package com.example.smartvalue.cart

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CartScreen(
    cartViewModel: CartViewModel,
    onCheckout: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "My Cart",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            items(cartViewModel.cartItems) { cartItem ->
                CartItemDesign(
                    cartItem,
                    onIncrease = {
                        cartViewModel.increaseQuantity(cartItem.product.id)
                    },
                    onDecrease = {
                        cartViewModel.decreaseQuantity(cartItem.product.id)
                    })
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            if (!cartViewModel.cartItems.isEmpty()) {
                Text("SubTotal:Rs ${cartViewModel.subTotal()}")
                Text("Tax:Rs${cartViewModel.taxTotal()}")
                Text("Coupon:-Rs ${cartViewModel.couponDiscount()} (only for non discounted items)")
                Text(
                    "Total:Rs ${cartViewModel.finalAmount()}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = onCheckout, modifier = Modifier.fillMaxWidth()) {
                    Text("Place Order")
                }
            } else {
                 
            }

        }
    }
}