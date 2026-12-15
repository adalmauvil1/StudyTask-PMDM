package es.mjsplayground.pmdm.studytask.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object NewTask

@Serializable
data class Detail(val id: Long)
