package com.example.myminim3.order.domain
import android.location.Location

data class Order(
    val orderId: String,
    val currentLocation: Location,
    val destination: Location,
    val price: Double = 0.0,
    val physicalProps: PhysicalProps,
    val deliveryEvent: DeliveryEvent
)
