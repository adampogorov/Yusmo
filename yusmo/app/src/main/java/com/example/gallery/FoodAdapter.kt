package com.example.gallery

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.gallery.databinding.ItemFoodBinding
import com.example.gallery.ui.Food
import androidx.core.net.toUri
import com.example.gallery.ui.OrderItem

class FoodAdapter(private val foodList: List<Food>, private val context: Context) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_MAINCOURSES = 0
        private const val TYPE_DESSERTS = 1
        private const val TYPE_DRINKS = 2
    }

    override fun getItemViewType(position: Int): Int {
        return when (foodList[position]) {
            is Food.MainCourses -> TYPE_MAINCOURSES
            is Food.Desserts -> TYPE_DESSERTS
            is Food.Drinks -> TYPE_DRINKS
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = ItemFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return when (viewType) {
            TYPE_MAINCOURSES -> MainCoursesViewHolder(binding)
            TYPE_DESSERTS -> DessertsViewHolder(binding)
            TYPE_DRINKS -> DrinksViewHolder(binding)

            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = foodList[position]) {
            is Food.MainCourses -> (holder as MainCoursesViewHolder).bind(item)
            is Food.Desserts -> (holder as DessertsViewHolder).bind(item)
            is Food.Drinks -> (holder as DrinksViewHolder).bind(item)
        }
    }

    override fun getItemCount(): Int = foodList.size

    inner class MainCoursesViewHolder(private val binding: ItemFoodBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(food: Food.MainCourses) {
            binding.nameFood.text = food.name
            binding.priceFood.text = "${food.price}₽"
            binding.imageFood.setImageResource(food.imageId)

            binding.button.setBackgroundColor(ContextCompat.getColor(context, R.color.black))
            binding.button.setOnClickListener {
                val orderItem = OrderItem(food.name, food.price, food.imageId)
                addToCart(orderItem)
            }
        }
    }

    inner class DessertsViewHolder(private val binding: ItemFoodBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(food: Food.Desserts) {
            binding.nameFood.text = food.name
            binding.priceFood.text = "${food.price}₽"
            binding.imageFood.setImageResource(food.imageId)

            binding.button.setBackgroundColor(ContextCompat.getColor(context, R.color.black))
            binding.button.setOnClickListener {
                val orderItem = OrderItem(food.name, food.price, food.imageId)
                addToCart(orderItem)
            }
        }
    }
    inner class DrinksViewHolder(private val binding: ItemFoodBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(food: Food.Drinks) {
            binding.nameFood.text = food.name
            binding.priceFood.text = "${food.price}₽"
            binding.imageFood.setImageResource(food.imageId)

            binding.button.setBackgroundColor(ContextCompat.getColor(context, R.color.black))
            binding.button.setOnClickListener {
                val orderItem = OrderItem(food.name, food.price, food.imageId)
                addToCart(orderItem)
            }
        }
    }

     private fun addToCart(item: OrderItem) {
        val activity = context as? MainActivity2
        activity?.addItemToCart(item)
    }
}