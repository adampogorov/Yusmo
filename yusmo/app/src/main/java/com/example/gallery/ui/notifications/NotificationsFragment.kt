    // NotificationsFragment.kt
    package com.example.gallery.ui.notifications

    import android.content.Context
    import android.content.Intent
    import android.net.Uri
    import android.os.Bundle
    import android.view.LayoutInflater
    import android.view.View
    import android.view.ViewGroup
    import androidx.core.content.ContextCompat
    import androidx.fragment.app.Fragment
    import androidx.fragment.app.activityViewModels
    import androidx.fragment.app.viewModels
    import androidx.recyclerview.widget.LinearLayoutManager
    import com.example.gallery.R
    import com.example.gallery.databinding.FragmentNotificationsBinding
    import com.example.gallery.ui.OrderItem
    import com.example.gallery.ui.OrderItemAdapter
    import kotlinx.coroutines.flow.callbackFlow

    class NotificationsFragment : Fragment() {
        private var _binding: FragmentNotificationsBinding? = null
        private val binding get() = _binding!!
        private val sharedViewModel: NotificationsViewModel by activityViewModels()
        private lateinit var adapter: OrderItemAdapter

        override fun onCreateView(
            inflater: LayoutInflater,
            container: ViewGroup?,
            savedInstanceState: Bundle?
        ): View {
            _binding = FragmentNotificationsBinding.inflate(inflater, container, false)
            return binding.root
        }

        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)

            setupRecyclerView()
            setupObservers()
            binding.buttonCheckout.backgroundTintMode = null
            binding.buttonCheckout.background = ContextCompat.getDrawable(requireContext(),R.drawable.button_design)
            binding.buttonCheckout.setOnClickListener {
                val totalPrice = sharedViewModel.getTotalPrice()
                if (totalPrice > 0) {
                    val orderItems = sharedViewModel.orderItems.value ?: emptyList()
                    val orderSummary = buildOrderSummary(orderItems)

                    val phoneNumber = "79280918133"
                    val message = "Ассаламу Алейкум! Хочу оформить заказ:\n\n$orderSummary"
                    val uri = "https://api.whatsapp.com/send?phone=$phoneNumber&text=${Uri.encode(message)}"
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
                    startActivity(intent)

                    sharedViewModel.clearCart()
                }
            }
        }

        private fun buildOrderSummary(items: List<OrderItem>): String {
            val builder = StringBuilder()
            items.forEach { item ->
                builder.append("${item.name} - ${item.quantity}\n")
            }
            return builder.toString()
        }

        private fun setupRecyclerView() {
            adapter = OrderItemAdapter(
                 { item -> sharedViewModel.removeItem(item)}
            )
            binding.recyclerViewOrders.layoutManager = LinearLayoutManager(requireContext())
            binding.recyclerViewOrders.adapter = adapter
        }

        private fun setupObservers() {
            sharedViewModel.orderItems.observe(viewLifecycleOwner) { items ->
                adapter.submitList(items.toList())
                binding.textTotalPrice.text = "Итого: ${sharedViewModel.getTotalPrice()}₽"
            }
        }

        override fun onDestroyView() {
            super.onDestroyView()
            _binding = null
        }
    }