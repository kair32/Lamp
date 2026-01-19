package su.aks.lamp.utils

import androidx.compose.ui.graphics.Color
import su.aks.lamp.ui.theme.Amber
import su.aks.lamp.ui.theme.Blue
import su.aks.lamp.ui.theme.Coral
import su.aks.lamp.ui.theme.Cyan
import su.aks.lamp.ui.theme.DarkGreen
import su.aks.lamp.ui.theme.Fuchsia
import su.aks.lamp.ui.theme.Gold
import su.aks.lamp.ui.theme.Green
import su.aks.lamp.ui.theme.Indigo
import su.aks.lamp.ui.theme.Lavender
import su.aks.lamp.ui.theme.LightBlue
import su.aks.lamp.ui.theme.Lime
import su.aks.lamp.ui.theme.Magenta
import su.aks.lamp.ui.theme.Mint
import su.aks.lamp.ui.theme.Orange
import su.aks.lamp.ui.theme.Peach
import su.aks.lamp.ui.theme.Pink
import su.aks.lamp.ui.theme.Plum
import su.aks.lamp.ui.theme.Purple
import su.aks.lamp.ui.theme.Red
import su.aks.lamp.ui.theme.SteelBlue
import su.aks.lamp.ui.theme.Teal
import su.aks.lamp.ui.theme.Yellow
import kotlin.math.abs

fun getPalletColors() = listOf(
    Blue, Indigo, SteelBlue, Cyan, LightBlue, Teal, Mint,
    Red, Pink, Fuchsia, Magenta, Peach,
    Orange, Amber, Yellow, Gold, Coral,
    Green, Lime, DarkGreen,
    Purple, Lavender, Plum,
)

fun selectPallet(initials: String, pallet: List<Color> = getPalletColors()): Color {
    val letterCode = abs(initials.hashCode())
    val colorIndex = letterCode % pallet.size
    return pallet[colorIndex]
}