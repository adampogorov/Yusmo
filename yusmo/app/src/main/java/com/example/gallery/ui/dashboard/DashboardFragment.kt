package com.example.gallery.ui.dashboard


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.gallery.databinding.FragmentDashboardBinding
import com.yandex.mapkit.Animation
import com.yandex.mapkit.MapKitFactory
import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.map.CameraPosition
import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.example.gallery.R
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.yandex.runtime.image.ImageProvider

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var imageProvider: ImageProvider

    private val locPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                toLocation()
            } else {
                Toast.makeText(
                    requireContext(),
                    "Для работы необходимо разрешение",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val dashboardViewModel =
            ViewModelProvider(this).get(DashboardViewModel::class.java)

        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        val root: View = binding.root


        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())
        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            toLocation()
        } else {
            locPermission.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }

    }


    private fun toLocation() {
        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            )
            != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }
        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                val point = Point(43.174500, 44.806500)
                imageProvider = ImageProvider.fromResource(requireContext(),R.drawable.pointer).apply {

                }
                binding.map.post {
                    binding.map.map.move(
                        CameraPosition(point, 18.7f, 0.0f, 0.0f),
                        Animation(Animation.Type.SMOOTH, 0.1f),
                        null
                    )
                }
                binding.map.map.mapObjects.addPlacemark(point, imageProvider)
            } else {
                Toast.makeText(
                    requireContext(),
                    "Не удалось получить местоположение",
                    Toast.LENGTH_SHORT
                ).show()
            }

        }.addOnFailureListener {
            Toast.makeText(requireContext(), "Ошибка доступа к геолокации", Toast.LENGTH_SHORT)
                .show()
        }


    }




    override fun onStart() {
        binding.map.onStart()
        MapKitFactory.getInstance().onStart()
        super.onStart()
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null

    }
}