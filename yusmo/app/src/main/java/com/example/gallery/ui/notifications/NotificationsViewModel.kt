// NotificationsViewModel.kt
package com.example.gallery.ui.notifications

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.gallery.ui.OrderItem

class NotificationsViewModel : ViewModel() {
    private val _orderItems = MutableLiveData<MutableList<OrderItem>>(mutableListOf())
    val orderItems: LiveData<MutableList<OrderItem>> = _orderItems

    fun addItem(item: OrderItem) {
        val currentItems = _orderItems.value ?: mutableListOf()
        val existingItem = currentItems.find { it.name == item.name }

        if (existingItem != null) {
            existingItem.quantity += 1
        } else {
            currentItems.add(item)
        }
        _orderItems.value = currentItems
    }

    fun removeItem(item: OrderItem) {
        val currentItems = _orderItems.value ?: return
        currentItems.remove(item)
        _orderItems.value = currentItems
    }

    fun clearCart() {
        _orderItems.value = mutableListOf()
    }

    fun getTotalPrice(): Int {
        return _orderItems.value?.sumOf { it.price * it.quantity } ?: 0
    }
}