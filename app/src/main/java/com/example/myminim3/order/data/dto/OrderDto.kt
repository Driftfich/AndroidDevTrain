package com.example.myminim3.order.data.dto

import android.location.Location
import com.example.myminim3.order.domain.DeliveryEvent
import com.example.myminim3.order.domain.PhysicalProps

data class OrderDto(
    val orderId: String,
    val currentLocation: Location,
    val destination: Location,
    val price: Double = 0.0,
    val physicalProps: PhysicalProps,
    val deliveryEvent: DeliveryEvent
)