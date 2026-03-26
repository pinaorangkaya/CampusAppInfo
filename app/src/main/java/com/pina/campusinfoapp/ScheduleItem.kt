package com.pina.campusinfoapp

sealed class ScheduleItem {
    data class Header(val day: String) : ScheduleItem()
    data class Content(val id: Int, val subject: String, val time: String) : ScheduleItem()
}
