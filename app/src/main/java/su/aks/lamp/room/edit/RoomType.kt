package su.aks.lamp.room.edit

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import su.aks.lamp.R

enum class RoomType(@StringRes val title: Int, @DrawableRes val icon: Int) {
    LIVING_ROOM(R.string.living_room, R.drawable.ic_living_room),
    BEDROOM(R.string.bedroom, R.drawable.ic_bedroom),
    KITCHEN(R.string.kitchen, R.drawable.ic_kitchen),
    BATHROOM(R.string.bathroom, R.drawable.ic_bathroom),
    HALLWAY(R.string.hallway, R.drawable.ic_hallway),
    OFFICE(R.string.office, R.drawable.ic_office),
    CHILDISH(R.string.childish, R.drawable.ic_childish),
    BALCONY(R.string.balcony, R.drawable.ic_balcony),
    WARDROBE(R.string.wardrobe, R.drawable.ic_wardrobe),
    GARAGE(R.string.garage, R.drawable.ic_garage),
    CANTEEN(R.string.canteen, R.drawable.ic_canteen),
    LAUNDRY(R.string.laundry, R.drawable.ic_laundry),
    LADDER(R.string.ladder, R.drawable.ic_ladder),
    CORRIDOR(R.string.corridor, R.drawable.ic_corridor),
    BASEMENT(R.string.basement, R.drawable.ic_basement),
    ATTIC(R.string.attic, R.drawable.ic_attic),
    TOILET(R.string.toilet, R.drawable.ic_toilet),
    SHOWER_ROOM(R.string.shower_room, R.drawable.ic_shower_room),
    GYM(R.string.gym, R.drawable.ic_gym),
    LIBRARY(R.string.library, R.drawable.ic_library),
}