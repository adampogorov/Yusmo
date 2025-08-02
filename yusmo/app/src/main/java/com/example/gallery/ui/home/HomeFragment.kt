package com.example.gallery.ui.home

import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gallery.FoodAdapter
import com.example.gallery.ItemDrawer
import com.example.gallery.R
import com.example.gallery.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val foodViewModel: HomeViewModel by viewModels()


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root


        binding.foodRecyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.foodRecyclerView.addItemDecoration(ItemDrawer(requireContext()))

        foodViewModel.combinedFoodList.observe(viewLifecycleOwner) { foodList ->
            val adapter = FoodAdapter(foodList, requireContext())
            binding.foodRecyclerView.adapter = adapter


        }
        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}