package com.example.domaindrivendesign.core
import com.example.domaindrivendesign.BuildConfig

enum class AppEnv {
    DEV,
    STAG,
    PROD;

    companion object {
        fun current(flavor : String = BuildConfig.FLAVOR) : AppEnv =
            when(flavor){
                "dev"->DEV
                "stag"-> STAG
                "prod"->PROD
                else -> error("Undefined")
            }
    }
}