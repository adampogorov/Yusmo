package com.example.gallery.ui

sealed class Food {
    data class MainCourses(var name: String, var price: Int, val imageId: Int) : Food()
    data class Desserts(var name: String, var price: Int, val imageId: Int) : Food()
    data class Drinks(var name: String, var price: Int, val imageId: Int): Food()
}
