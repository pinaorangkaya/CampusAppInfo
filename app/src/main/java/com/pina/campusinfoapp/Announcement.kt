package com.pina.campusinfoapp

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Announcement(
    val id: Int,
    val title: String,
    val description: String,
    val date: String,
    val category: String
) : Parcelable
