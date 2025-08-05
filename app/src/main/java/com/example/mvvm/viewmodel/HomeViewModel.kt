package com.example.mvvm.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvm.model.Repository
import com.example.mvvm.model.UserData
import kotlinx.coroutines.launch


class HomeViewModel : ViewModel(){
    val userRepository : Repository = Repository()

    private val _userData = MutableLiveData<UserData>()
    val userData : LiveData<UserData> = _userData

    fun fetchUserData(){
        viewModelScope.launch {
            val data = userRepository.fetchUserData()
             _userData.postValue(data)
        }
    }
}

