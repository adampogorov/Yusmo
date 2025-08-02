// OrderItem.kt
package com.example.gallery.ui

data class OrderItem(
    val name: String,
    val price: Int,
    val imageId: Int,
    var quantity: Int = 1
)