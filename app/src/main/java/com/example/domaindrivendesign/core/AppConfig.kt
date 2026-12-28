package com.example.domaindrivendesign.core

data class AppConfig(
    val env: AppEnv,
    val label: String,
    val showEnvBadge: Boolean,
    val enableDebugLogs: Boolean,
    val seedSampleHabits: Boolean,
) {
    companion object {
        fun from(env: AppEnv = AppEnv.current()): AppConfig = when (env) {
            AppEnv.DEV -> AppConfig(
                env = env,
                label = "DEV",
                showEnvBadge = true,
                enableDebugLogs = true,
                seedSampleHabits = true,
            )
            AppEnv.STAG -> AppConfig(
                env = env,
                label = "STAG",
                showEnvBadge = true,
                enableDebugLogs = true,
                seedSampleHabits = false,
            )
            AppEnv.PROD -> AppConfig(
                env = env,
                label = "PROD",
                showEnvBadge = false,
                enableDebugLogs = false,
                seedSampleHabits = false,
            )
        }
    }
}
