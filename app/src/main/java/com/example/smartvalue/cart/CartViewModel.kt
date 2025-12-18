package com.example.smartvalue.cart

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.smartvalue.product.ProductDataModel

class CartViewModel: ViewModel() {
    private val _cartItems = mutableStateListOf<CartModel>()
    val cartItems: List<CartModel> = _cartItems
    private var couponApplied = false
    fun addToCart(product: ProductDataModel) {
        val existingItem = _cartItems.find { it.product.id == product.id }
        if (existingItem != null) {
            val index = _cartItems.indexOf(existingItem)
            _cartItems[index] = existingItem.copy(
                quantity = existingItem.quantity + 1
            )
        } else {
            _cartItems.add(CartModel(product))
        }
    }

    fun increaseQuantity(productId: Int) {
        val item = _cartItems.find { it.product.id == productId } ?: return
        val index = _cartItems.indexOf(item)
        _cartItems[index] = item.copy(quantity = item.quantity + 1)
    }

    fun decreaseQuantity(productId: Int) {
        val item = _cartItems.find { it.product.id == productId } ?: return
        val index = _cartItems.indexOf(item)

        if (item.quantity > 1) {
            _cartItems[index] = item.copy(quantity = item.quantity - 1)
        } else {
            _cartItems.removeAt(index)
        }
    }
    //  CART COUNT
    fun cartCount(): Int {
        return _cartItems.sumOf { it.quantity }
    }
    //  SUBTOTAL (PRICE BEFORE TAX)
    fun subTotal(): Int {
        return _cartItems.sumOf {
            val price = it.product.discountedPrice ?: it.product.originalPrice
            price * it.quantity
        }
    }
    //  TAX CALCULATION
    fun taxTotal(): Int {
        return _cartItems.sumOf {
            val price = it.product.discountedPrice ?: it.product.originalPrice
            (price * it.quantity * it.product.texPercent) / 100
        }
    }
    // COUPON DISCOUNT
    fun couponDiscount(): Int {
        val eligibleAmount = _cartItems
            .filter { it.product.discountedPrice == null }
            .sumOf { it.product.originalPrice * it.quantity }

        if (eligibleAmount < 1000) return 0

        val discount = (eligibleAmount * 20) / 100
        return minOf(discount, 300)
    }
    //  APPLY COUPON
    fun applyCoupon() {
        couponApplied = true
    }
    //  FINAL AMOUNT
    fun finalAmount(): Int {
        return subTotal() + taxTotal() - couponDiscount()
    }
}