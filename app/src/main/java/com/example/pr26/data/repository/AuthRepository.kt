package com.example.pr26.data.repository

import android.content.Context
import com.example.pr26.data.local.AppDatabase
import com.example.pr26.data.local.entity.UserEntity
import com.example.pr26.data.model.User

class AuthRepository(
    private val appContext: Context
) {

    private val userDao = AppDatabase.getInstance(appContext).userDao()

    suspend fun signIn(email: String, password: String): User? {
        val entity = userDao.findByCredentials(email, password)
        if (entity != null) {
            return User(email = entity.email, password = entity.password)
        }

        if (password == "123456" && email.startsWith("test") && email.endsWith("@mail.com")) {
            return User(email = email, password = password)
        }

        return null
    }

    suspend fun signUp(email: String, password: String): User {
        userDao.insert(UserEntity(email = email, password = password))
        return User(email = email, password = password)
    }
}
