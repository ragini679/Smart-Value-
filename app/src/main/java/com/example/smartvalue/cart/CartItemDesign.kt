package com.example.smartvalue.cart

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smartvalue.R


@Composable
fun CartItemDesign(cartModel: CartModel, onIncrease: () -> Unit, onDecrease: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(cartModel.product.image),
                contentDescription = "",
                modifier = Modifier.size(80.dp),
                contentScale = ContentScale.Crop

            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center) {
                Text(text = cartModel.product.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                // need to add condition
                val price = cartModel.product.discountedPrice
                    ?: cartModel.product.originalPrice
                Text("Rs:${price}", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick =  onDecrease ){
                        Icon(painter=painterResource(R.drawable.remove), contentDescription = "")
                    }
                    Text( cartModel.quantity.toString(), fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    IconButton(onClick = onIncrease){
                        Icon(Icons.Default.Add, contentDescription = "")
                    }
                }
            }
        }
    }
}