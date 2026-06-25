package com.example.myminim3.order.domain
import java.util.UUID

val finalStates = arrayOf(DeliveryState::Delivered, DeliveryState::Destroyed)

sealed interface Proof {
    data class Reason(val reason: String?)
    data class ProofFile(val proofFile: String): Proof
}

sealed interface DeliveryState {
    object NotPickable: DeliveryState
    object Pickabkle: DeliveryState
    data class InDelivery(val proof: Proof): DeliveryState
    data class Delivered(val proof: Proof): DeliveryState
    data class Destroyed(val proof: Proof): DeliveryState
}

data class DeliveryEvent(
    val stateId: String = UUID.randomUUID().toString(),
    val state: DeliveryState
)