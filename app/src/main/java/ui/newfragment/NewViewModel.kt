package com.sfedu.btnnavapp.ui.newfragment

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class NewViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "This is NEW fragment (added for 60 points!)"
    }
    val text: LiveData<String> = _text
}