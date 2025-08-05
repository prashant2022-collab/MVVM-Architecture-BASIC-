package com.example.mvvm.model

import kotlinx.coroutines.delay

class Repository  {
   suspend fun fetchUserData() : UserData {
        // mocking as a api call
        delay(2500)
        return UserData("John Doe", 30)
   }
}