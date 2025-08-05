package com.example.mvvm.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.runtime.livedata.*
import androidx.compose.runtime.livedata.observeAsState
import com.example.mvvm.viewmodel.HomeViewModel
import androidx.compose.runtime.getValue
import com.example.mvvm.model.UserData


@Composable
fun HomeScreen(modifier: Modifier = Modifier, viewModel: HomeViewModel) {
    val userData : UserData? by viewModel.userData.observeAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { viewModel.fetchUserData() }) {
            Text(text = "Click Me")
        }
    }
        if (userData != null) {
            Text("Name: ${userData?.name}")
            Text("Age: ${userData?.age}")
        } else {
            Text("Loading...")
       }
    }


