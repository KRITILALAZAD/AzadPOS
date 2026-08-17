package com.azaddigital.pos.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "purchases")
data class Purchase(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val invoiceNumber: String,
    val supplierId: Long,
    val totalAmount: Double,
    val paidAmount: Double,
    val dueAmount: Double,
    val paymentMode: String,
    val purchaseDate: Long,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "purchase_items")
data class PurchaseItem(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val purchaseId: Long,
    val productId: Long,
    val quantity: Int,
    val purchaseRate: Double,
    val taxRate: Double,
    val totalAmount: Double
)

@Entity(tableName = "purchase_returns")
data class PurchaseReturn(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val purchaseId: Long,
    val productId: Long,
    val returnedQty: Int,
    val refundAmount: Double,
    val reason: String?,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val category: String, // RENT, ELECTRICITY, TEA_SNACKS, SALARY, MAINTENANCE, OTHER
    val amount: Double,
    val paymentMode: String,
    val description: String?,
    val paidTo: String?,
    val date: Long,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "service_tickets")
data class ServiceTicket(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val ticketNumber: String,
    val customerName: String,
    val customerPhone: String,
    val serviceType: String, // ONLINE_FORM, PHOTOCOPY, LAMINAION, MONEY_TRANSFER, PASSPORT_PHOTO, REPAIR
    val details: String,
    val totalAmount: Double,
    val advancePaid: Double,
    val status: String, // RECEIVED, PROCESSING, READY, DELIVERED
    val createdAt: Long = System.currentTimeMillis(),
    val deliveredAt: Long?
)

@Entity(tableName = "attendance")
data class Attendance(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long,
    val date: Long,
    val checkInTime: Long?,
    val checkOutTime: Long?,
    val status: String, // PRESENT, HALF_DAY, ABSENT, LEAVE
    val notes: String?
)

@Entity(tableName = "salary_records")
data class SalaryRecord(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long,
    val month: Int,
    val year: Int,
    val baseSalary: Double,
    val bonus: Double,
    val deductions: Double,
    val netPaid: Double,
    val paymentDate: Long,
    val paymentMode: String
)

@Entity(tableName = "cash_calculations")
data class CashCalculation(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: Long,
    val openingCash: Double,
    val totalCashSales: Double,
    val totalUpiSales: Double,
    val totalExpensesPaid: Double,
    val calculatedClosingCash: Double,
    val actualClosingCash: Double,
    val cashShortageExcess: Double,
    val closedByUserId: Long,
    val closureNotes: String?
)

@Entity(tableName = "stock_movements")
data class StockMovement(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val productId: Long,
    val movementType: String, // SALE, PURCHASE, RETURN, ADJUSTMENT, DAMAGE
    val quantityChanged: Int,
    val previousStock: Int,
    val newStock: Int,
    val remarks: String?,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "cart_recoveries")
data class CartRecovery(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customerName: String?,
    val cartItemsJson: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "audit_logs")
data class AuditLog(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long,
    val action: String, // SALE_VOID, PRICE_OVERRIDE, INVENTORY_DELETE, DB_RESTORE
    val details: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "sync_entities")
data class SyncEntities(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val entityType: String,
    val entityId: Long,
    val syncAction: String, // INSERT, UPDATE, DELETE
    val timestamp: Long = System.currentTimeMillis(),
    val deviceId: String,
    val syncedStatus: Boolean = false
)
