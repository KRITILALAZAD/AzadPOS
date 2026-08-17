package com.azaddigital.pos.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.azaddigital.pos.data.entities.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<User>>

    @Insert
    suspend fun insert(user: User)
}

@Dao
interface ProductDao {
    @Query("SELECT * FROM products")
    fun getAllProducts(): Flow<List<Product>>

    @Insert
    suspend fun insert(product: Product)
}

// Add more DAOs as needed for other entities
