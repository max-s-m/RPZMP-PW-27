package com.example.pw27.model

import androidx.annotation.Keep

/**
 * Модель вузла підстанції з анотацією @Keep для збереження імен полів після оптимізації R8.
 */
@Keep
data class SubstationReleaseNode(
    val code: String,
    val powerMw: Double,
    val voltageKv: Double
)

data class ReleaseStepItem(
    val id: Int,
    val title: String,
    val isDone: Boolean
)

data class PlayStoreListingMeta(
    val appTitle: String = "Підстанція АУ-17: Моніторинг",
    val shortDescription: String = "Автоматизований контроль навантаження, сенсорів та аварійних подій підстанції 110/10 кВ.",
    val fullDescription: String = "Мобільний термінал інженера підстанції АУ-17. Забезпечує моніторинг фідерів 10 кВ, контроль трансформаторів, візуалізацію графіків навантаження, генерацію PDF-звітів та сповіщення про перевантаження.",
    val category: String = "Інструменти (Tools)",
    val contentRating: String = "PEGI 3 / Everyone"
)