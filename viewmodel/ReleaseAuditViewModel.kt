package com.example.pw27.viewmodel

import android.app.Application
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import com.example.pw27.BuildConfig
import com.example.pw27.model.PlayStoreListingMeta
import com.example.pw27.model.ReleaseStepItem
import com.example.pw27.model.SubstationReleaseNode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.security.MessageDigest

data class BuildDiagnosticsInfo(
    val applicationId: String,
    val versionName: String,
    val versionCode: Int,
    val buildType: String,
    val flavor: String,
    val substationMode: String,
    val alertLimitMw: Int,
    val signatureSha256: String,
    val isR8SafeModelIntact: Boolean
)

class ReleaseAuditViewModel(application: Application) : AndroidViewModel(application) {

    val diagnostics: BuildDiagnosticsInfo
    val playMeta = PlayStoreListingMeta()

    private val _checklist = MutableStateFlow(
        listOf(
            ReleaseStepItem(1, "Створено keystore (.jks) для підпису релізу", false),
            ReleaseStepItem(2, "Увімкнено R8 (isMinifyEnabled) та ShrinkResources", BuildConfig.BUILD_TYPE == "release"),
            ReleaseStepItem(3, "Налаштовано Build Flavors (training / production)", true),
            ReleaseStepItem(4, "Перевірено APK/AAB на емуляторі або тестовому пристрої", false)
        )
    )
    val checklist: StateFlow<List<ReleaseStepItem>> = _checklist.asStateFlow()

    private val _nodes = MutableStateFlow(
        listOf(
            SubstationReleaseNode("Т1-110/10", 28.4, 110.2),
            SubstationReleaseNode("Фідер-1", 12.6, 10.3),
            SubstationReleaseNode("Фідер-2", 26.8, 10.1)
        )
    )
    val nodes: StateFlow<List<SubstationReleaseNode>> = _nodes.asStateFlow()

    init {
        // У release-збірці R8 вирізає Log.d згідно з правилом у proguard-rules.pro
        Log.d("PW27_RELEASE", "Ініціалізація релізної діагностики")

        val sha256 = readAppSignatureSha256(application)
        val r8Intact = SubstationReleaseNode::class.java.declaredFields.any { it.name == "powerMw" }

        diagnostics = BuildDiagnosticsInfo(
            applicationId = BuildConfig.APPLICATION_ID,
            versionName = BuildConfig.VERSION_NAME,
            versionCode = BuildConfig.VERSION_CODE,
            buildType = BuildConfig.BUILD_TYPE,
            flavor = BuildConfig.FLAVOR,
            substationMode = BuildConfig.SUBSTATION_MODE,
            alertLimitMw = BuildConfig.ALERT_LIMIT_MW,
            signatureSha256 = sha256,
            isR8SafeModelIntact = r8Intact
        )
    }

    fun toggleStep(id: Int) {
        _checklist.value = _checklist.value.map {
            if (it.id == id) it.copy(isDone = !it.isDone) else it
        }
    }

    fun increaseTestLoad(code: String) {
        _nodes.value = _nodes.value.map {
            if (it.code == code) it.copy(powerMw = it.powerMw + 4.0) else it
        }
    }

    private fun readAppSignatureSha256(app: Application): String {
        return runCatching {
            val info = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                app.packageManager.getPackageInfo(app.packageName, PackageManager.GET_SIGNING_CERTIFICATES)
            } else {
                @Suppress("DEPRECATION")
                app.packageManager.getPackageInfo(app.packageName, PackageManager.GET_SIGNATURES)
            }
            val certBytes = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                info.signingInfo?.apkContentsSigners?.firstOrNull()?.toByteArray()
            } else {
                @Suppress("DEPRECATION")
                info.signatures?.firstOrNull()?.toByteArray()
            } ?: return "Підпис не знайдено"

            val digest = MessageDigest.getInstance("SHA-256").digest(certBytes)
            digest.joinToString(":") { "%02X".format(it) }.take(35) + "..."
        }.getOrElse { "Недоступно" }
    }
}