package com.example.smartvalue.product
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartvalue.R
import com.example.smartvalue.cart.CartViewModel
@Composable
fun ProductList(cartViewModel: CartViewModel, onCartClick: () -> Unit){
    val product=listOf(
        ProductDataModel(
           id=1,
            name="Battery",
            originalPrice = 299,
            discountedPrice = 214,
            texPercent = 5,
           R.drawable.battery
        ),
        ProductDataModel(
            id=2,
            name="Bread Board",
            originalPrice = 199,
            discountedPrice = 100,
            texPercent = 5,
            R.drawable.breadboard
        ),
        ProductDataModel(
            id=3,
            name="Buzzer",
            originalPrice = 199,
            discountedPrice =150 ,
            texPercent = 5,
            R.drawable.buzzer
        ),
        ProductDataModel(
            id=4,
            name="RFID Card",
            originalPrice = 399,
            discountedPrice = 260,
            texPercent = 5,
            R.drawable.card
        ),
        ProductDataModel(
            id=5,
            name="LED",
            originalPrice = 50,
            discountedPrice = 20,
            texPercent = 5,
            R.drawable.led
        ),
        ProductDataModel(
            id=6,
            name="Moter",
            originalPrice = 159,
            discountedPrice = 99,
            texPercent = 5,
            R.drawable.moter
        ),
        ProductDataModel(
            id=7,
            name="Resister",
            originalPrice = 50,
            discountedPrice = null,
            texPercent = 5,
            R.drawable.resister
        ),
        ProductDataModel(
            id=8,
            name="RFID Sensor",
            originalPrice = 599,
            discountedPrice = null,
            texPercent = 5,
            R.drawable.sensor
        ),
        ProductDataModel(
            id=9,
            name="Servo Moter",
            originalPrice = 299,
            discountedPrice = null,
            texPercent = 5,
            R.drawable.servo_motor
        ),
        ProductDataModel(
            id=10,
            name="USB Cable",
            originalPrice = 199,
            discountedPrice = null,
            texPercent = 5,
            R.drawable.usbcable
        ),
        ProductDataModel(
            id=11,
            name="Wire",
            originalPrice = 99,
            discountedPrice = null,
            texPercent = 5,
            R.drawable.wire
        ),
        ProductDataModel(
            id=12,
            name="RFID System",
            originalPrice = 2999,
            discountedPrice = null,
            texPercent = 5,
            R.drawable.rfid_system
        )


    )
    Scaffold(
        topBar = {AppTopBar(cartCount = cartViewModel.cartCount(),onCartClick = onCartClick)}
    ) { padding->
LazyVerticalGrid(
    columns= GridCells.Fixed(2),
    modifier = Modifier.padding(padding),
    contentPadding =PaddingValues(8.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp)
){
items(product){list->
    ProductDesign(list, { cartViewModel.addToCart(list) })
}
}
}
    }