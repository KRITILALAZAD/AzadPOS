package com.azaddigital.pos.data.repository

import com.azaddigital.pos.data.dao.UserDao
import com.azaddigital.pos.data.dao.ProductDao
import com.azaddigital.pos.data.entities.User
import com.azaddigital.pos.data.entities.Product
import kotlinx.coroutines.flow.Flow

class UserRepository(private val userDao: UserDao) {
    fun getAllUsers(): Flow<List<User>> = userDao.getAllUsers()
    suspend fun insertUser(user: User) = userDao.insert(user)
}

class ProductRepository(private val productDao: ProductDao) {
    fun getAllProducts(): Flow<List<Product>> = productDao.getAllProducts()
    suspend fun insertProduct(product: Product) = productDao.insert(product)
}
