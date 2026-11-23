package com.example.tp_fragment.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class DataViewModel : ViewModel() {
    private  var _dataForBinding = MutableLiveData<DataForBinding>()
    val dataForBinding : LiveData<DataForBinding> = _dataForBinding

    init {
        _dataForBinding.value = DataForBinding()
    }

    fun updateDataForBinding(binding: DataForBinding) {
        _dataForBinding.value = binding
    }

    fun actuelDataForBinding() : DataForBinding {
        return _dataForBinding.value?: DataForBinding()
    }
}