package com.example.gallery.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.gallery.R
import com.example.gallery.ui.Food

class HomeViewModel : ViewModel() {

    private val _mainCourses = MutableLiveData<List<Food.MainCourses>>().apply {
        value = listOf( Food.MainCourses("Шаурма", 180,  R.drawable.shaurma),
            Food.MainCourses("Сэндвич", 160,  R.drawable.sandwich),
            Food.MainCourses("Стейк",500,R.drawable.stake),
            Food.MainCourses("Донар",180,R.drawable.donar),
            Food.MainCourses("Картошка фри",150,R.drawable.free),
            Food.MainCourses("Картошка по-деревенски",150,R.drawable.poderevenski))

    }

    private val _desserts = MutableLiveData<List<Food.Desserts>>().apply {
        value = listOf(Food.Desserts("Тирамису",250,R.drawable.tiramisu),
            Food.Desserts("Трайфл",300,R.drawable.traifl),
            Food.Desserts("Синнабон",150,R.drawable.cinnabon),
            Food.Desserts("Дубайский шоколад",300,R.drawable.dubaishokolad),
            Food.Desserts("Три шоколада",300,R.drawable.trishokolada),
            Food.Desserts("Фисташковое мороженое",200,R.drawable.icecream))

    }

    private val drinks = MutableLiveData<List<Food.Drinks>>().apply {
        value = listOf( Food.Drinks("Капучино", 120,  R.drawable.capucino),
            Food.Drinks("Латте", 130,  R.drawable.latte),
            Food.Drinks("Американо", 100,  R.drawable.americano),
            Food.Drinks("Мохито",150,R.drawable.mojito),
            Food.Drinks("Яблочный сок",150,R.drawable.applefresh),
            Food.Drinks("Апельсиновый сок",150,R.drawable.orangefresh)
            )
    }

    val combinedFoodList: LiveData<List<Food>> = MediatorLiveData<List<Food>>().apply {
        fun update() {
            val mainList = _mainCourses.value ?: emptyList()
            val dessertList = _desserts.value ?: emptyList()
            val drinksList = drinks.value ?: emptyList()
            value = mainList + dessertList + drinksList
        }

        addSource(_mainCourses) { update() }
        addSource(_desserts) { update() }
        addSource(drinks) { update() }
    }

}