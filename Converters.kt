package com.medstore.erp.data.local

import androidx.room.TypeConverter
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneOffset

/**
 * Shared Room type converters. Feature-module entities added in later steps
 * (Inventory batches/expiry, Billing timestamps, Purchase orders, etc.) will
 * all rely on these date/time mappings, so they live in the foundation.
 */
class Converters {

    @TypeConverter
    fun fromEpochMillisToLocalDateTime(value: Long?): LocalDateTime? =
        value?.let { LocalDateTime.ofInstant(Instant.ofEpochMilli(it), ZoneOffset.UTC) }

    @TypeConverter
    fun localDateTimeToEpochMillis(dateTime: LocalDateTime?): Long? =
        dateTime?.toInstant(ZoneOffset.UTC)?.toEpochMilli()

    @TypeConverter
    fun fromEpochDayToLocalDate(value: Long?): LocalDate? =
        value?.let { LocalDate.ofEpochDay(it) }

    @TypeConverter
    fun localDateToEpochDay(date: LocalDate?): Long? =
        date?.toEpochDay()
}
