package com.azaddigital.pos.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val username: String,
    val passwordHash: String,
    val role: String, // ADMIN, CASHIER, STAFF
    val fullName: String,
    val phone: String,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "shop_settings")
data class ShopSettings(
    @PrimaryKey val id: Int = 1, // Singleton row
    val shopName: String,
    val tagline: String,
    val ownerName: String,
    val address: String,
    val phone: String,
    val email: String,
    val gstNumber: String,
    val upiId: String,
    val invoiceFooterNote: String,
    val currencySymbol: String = "₹",
    val enableGst: Boolean = true,
    val enableNegativeStock: Boolean = false
)

@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val iconRes: String,
    val colorHex: String,
    val displayOrder: Int
)

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val barcode: String,
    val name: String,
    val categoryId: Long,
    val purchaseRate: Double,
    val saleRate: Double,
    val mrp: Double,
    val stockQuantity: Int,
    val minStockAlert: Int,
    val unit: String, // PCS, KG, LTR, PKT
    val taxPercent: Double, // 0.0, 5.0, 12.0, 18.0, 28.0
    val hsnCode: String,
    val expiryDate: Long?,
    val imageUrl: String?,
    val isActive: Boolean = true
)

@Entity(tableName = "product_variants")
data class ProductVariant(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val productId: Long,
    val variantName: String, // Size, Color, Batch
    val barcode: String,
    val purchaseRate: Double,
    val saleRate: Double,
    val stockQuantity: Int
)

@Entity(tableName = "customers")
data class Customer(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val phone: String,
    val email: String?,
    val address: String?,
    val gstNumber: String?,
    val currentBalance: Double = 0.0, // Udhar Khata balance
    val creditLimit: Double,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "suppliers")
data class Supplier(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val companyName: String,
    val phone: String,
    val email: String?,
    val address: String?,
    val gstNumber: String?,
    val pendingBalance: Double = 0.0,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "sales")
data class Sale(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val invoiceNumber: String,
    val customerId: Long?,
    val userId: Long, // Cashier
    val subtotal: Double,
    val discountAmount: Double,
    val taxAmount: Double,
    val grandTotal: Double,
    val paidAmount: Double,
    val balanceDue: Double,
    val paymentMode: String, // CASH, UPI, CARD, SPLIT, CREDIT
    val paymentStatus: String, // PAID, PARTIAL, DUE
    val notes: String?,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "sale_items")
data class SaleItem(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val saleId: Long,
    val productId: Long,
    val productName: String,
    val quantity: Int,
    val unitRate: Double,
    val discount: Double,
    val taxRate: Double,
    val totalAmount: Double
)

@Entity(tableName = "sale_returns")
data class SaleReturn(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val saleId: Long,
    val productId: Long,
    val returnedQty: Int,
    val refundAmount: Double,
    val reason: String?,
    val createdAt: Long = System.currentTimeMillis()
)
