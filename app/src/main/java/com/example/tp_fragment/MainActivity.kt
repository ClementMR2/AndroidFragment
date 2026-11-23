package com.example.tp_fragment

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentContainerView
import androidx.lifecycle.ViewModelProvider
import com.example.tp_fragment.databinding.ActivityMainBinding
import com.example.tp_fragment.fragments.Fragment1
import com.example.tp_fragment.fragments.Fragment2
import com.example.tp_fragment.viewmodels.DataViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: DataViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        viewModel = ViewModelProvider(this).get(DataViewModel::class.java)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        binding.lifecycleOwner = this@MainActivity

        binding.root.setBackgroundColor(Color.argb(255, 255, 255, 225))

        binding.btnFragment1.setOnClickListener {
            remplacerFragment(binding.fragmentContainerView, Fragment1())
        }

        binding.btnFragment2.setOnClickListener {
            remplacerFragment(binding.fragmentContainerView, Fragment2())
        }
    }

    fun remplacerFragment(fragmentContainerView: FragmentContainerView, fragment: Fragment) {
        supportFragmentManager.beginTransaction().replace(fragmentContainerView.id, fragment).commit()
    }


}