package com.azaddigital.pos.domain.usecase

import com.azaddigital.pos.data.repository.ProductRepository
import com.azaddigital.pos.data.entities.Product
import kotlinx.coroutines.flow.Flow

class GetAllProductsUseCase(private val productRepository: ProductRepository) {
    operator fun invoke(): Flow<List<Product>> = productRepository.getAllProducts()
}
