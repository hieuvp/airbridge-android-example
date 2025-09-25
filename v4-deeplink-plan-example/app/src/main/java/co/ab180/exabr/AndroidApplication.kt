package co.ab180.exabr

import android.app.Application
import co.ab180.airbridge.Airbridge
import co.ab180.airbridge.AirbridgeLogLevel
import co.ab180.airbridge.AirbridgeOptionBuilder

class AndroidApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // For proper operation, please make sure that the init method is
        // called at the time of onCreate of the Application class.
        initAirbridge()
    }

    private fun initAirbridge() {
        val option = AirbridgeOptionBuilder("hieu", "15770a6d70474f64b0d9cb5908427c1d")
            // Check in LogCat (Default log level is AirbridgeLogLevel.WARNING)
            .setLogLevel(AirbridgeLogLevel.DEBUG)
            .build()
        Airbridge.initializeSDK(this, option)
    }
}
