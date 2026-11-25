package com.example.tp_fragment.fragments

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.tp_fragment.R
import com.example.tp_fragment.databinding.Fragment1Binding
import com.example.tp_fragment.databinding.Fragment2Binding
import com.example.tp_fragment.viewmodels.DataForBinding
import com.example.tp_fragment.viewmodels.DataViewModel

class Fragment2 : Fragment(R.layout.fragment_2)  {
    private lateinit var binding: Fragment2Binding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding = Fragment2Binding.bind(view)
        binding.lifecycleOwner = viewLifecycleOwner

    }
}