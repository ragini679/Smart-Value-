package com.example.smartvalue.cart

import com.example.smartvalue.product.ProductDataModel

data class CartModel(
    val product: ProductDataModel,
    val quantity:Int=1
)
