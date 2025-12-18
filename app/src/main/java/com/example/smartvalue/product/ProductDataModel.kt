package com.example.smartvalue.product

data class ProductDataModel(
    val id:Int,
    val name:String,
    val originalPrice:Int,
    val discountedPrice:Int?,
    val texPercent:Int,
    val image:Int
)