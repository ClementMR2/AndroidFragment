package com.example.tp_fragment.fragments

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.tp_fragment.R
import com.example.tp_fragment.databinding.Fragment1Binding
import com.example.tp_fragment.viewmodels.DataForBinding
import com.example.tp_fragment.viewmodels.DataViewModel

class Fragment1 : Fragment(R.layout.fragment_1) {
    private lateinit var binding: Fragment1Binding
    private lateinit var viewModelPartage: DataViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        Log.d("deb", "Fragment1")
        viewModelPartage = ViewModelProvider(requireActivity()).get(DataViewModel::class.java)

        binding = Fragment1Binding.bind(view)
        binding.lifecycleOwner = viewLifecycleOwner
        binding.viewModelPartage = viewModelPartage

        //binding.root.setBackgroundColor(Color.LTGRAY)

        binding.btnPlus.setOnClickListener {
            viewModelPartage.updateDataForBinding(DataForBinding(viewModelPartage.actuelDataForBinding().compteur+1))
        }

        binding.btnMinus.setOnClickListener {
            if (viewModelPartage.actuelDataForBinding().compteur <= 0) {
                Toast.makeText(requireContext(), "Les valeurs négatives ne sont pas acceptées", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            viewModelPartage.updateDataForBinding(DataForBinding(viewModelPartage.actuelDataForBinding().compteur-1))
        }
    }
}