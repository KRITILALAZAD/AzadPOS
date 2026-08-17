package com.azaddigital.pos.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.azaddigital.pos.data.entities.*
import com.azaddigital.pos.data.dao.*

@Database(
    entities = [
        User::class, ShopSettings::class, Category::class, Product::class, ProductVariant::class,
        Customer::class, Supplier::class, Sale::class, SaleItem::class, SaleReturn::class,
        Purchase::class, PurchaseItem::class, PurchaseReturn::class, Expense::class, ServiceTicket::class,
        Attendance::class, SalaryRecord::class, CashCalculation::class, StockMovement::class,
        CartRecovery::class, AuditLog::class, SyncEntities::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun productDao(): ProductDao
    // abstract fun otherDaos()...
}
