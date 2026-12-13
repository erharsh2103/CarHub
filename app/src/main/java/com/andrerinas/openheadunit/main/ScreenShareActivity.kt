package com.andrerinas.openheadunit.main

import android.app.Activity
import android.os.Bundle
import com.andrerinas.openheadunit.utils.PhoneHub

/**
 * The "CarHub Screen" launcher: mirrors the Android phone's whole screen (any app) through
 * EasyControlFork, over the USB cable or Wi-Fi. Opens its download page if it is not installed.
 */
class ScreenShareActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            PhoneHub.openScreenShare(this)
        } finally {
            finish()
        }
    }
}
