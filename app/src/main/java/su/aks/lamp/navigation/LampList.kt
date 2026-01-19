package su.aks.lamp.navigation

import androidx.navigation3.runtime.NavKey

object Home: NavKey

object EditRoom: NavKey
class AddedLamp(val idRoom: Int): NavKey
class DetailLamp(val lampId: Int): NavKey
class ViewRoom(val idRoom: Int): NavKey