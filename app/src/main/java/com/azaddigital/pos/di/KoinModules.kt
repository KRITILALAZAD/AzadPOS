package com.azaddigital.pos.di

import androidx.room.Room
import com.azaddigital.pos.data.AppDatabase
import com.azaddigital.pos.data.repository.ProductRepository
import com.azaddigital.pos.data.repository.UserRepository
import com.azaddigital.pos.domain.usecase.GetAllProductsUseCase
import net.sqlcipher.database.SQLiteDatabase
import net.sqlcipher.database.SupportFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val appModule = module {
    single {
        val passphrase = SQLiteDatabase.getBytes("secret".toCharArray())
        val factory = SupportFactory(passphrase)
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "azadpos_db"
        )
        .openHelperFactory(factory)
        .build()
    }

    single { get<AppDatabase>().userDao() }
    single { get<AppDatabase>().productDao() }

    single { UserRepository(get()) }
    single { ProductRepository(get()) }

    factory { GetAllProductsUseCase(get()) }
}
