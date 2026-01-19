package su.aks.lamp.lamp.create

data class AddedLampState(
    val name: LampFieldState<String> = LampFieldState(LampFieldConfig.Name),
    val manufacturer: LampFieldState<String> = LampFieldState(LampFieldConfig.Manufacturer),
    val model: LampFieldState<String> = LampFieldState(LampFieldConfig.Model),
    val base: LampFieldState<String> = LampFieldState(LampFieldConfig.Base),
    val power: LampFieldState<Int?> = LampFieldState(LampFieldConfig.Power),
    val luminousFlux: LampFieldState<Int?> = LampFieldState(LampFieldConfig.LuminousFlux),
    val date: LampFieldState<Long?> = LampFieldState(LampFieldConfig.Date),
    val colorTemperature: LampFieldState<Int?> = LampFieldState(LampFieldConfig.ColorTemperature),
    val warranty: LampFieldState<Int?> = LampFieldState(LampFieldConfig.Warranty),
    val notes: LampFieldState<String?> = LampFieldState(LampFieldConfig.Notes),
) {
    fun isValid(): Boolean {
        return listOf(
            name, manufacturer, model, base, power,
            luminousFlux, date, colorTemperature,
            warranty, notes
        ).all { !it.isError }
    }
}