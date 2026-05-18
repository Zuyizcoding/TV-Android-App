package com.example.tvandroidapp.ui.main

import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import com.example.tvandroidapp.R

/**
 * Main entry Activity for the TV app.
 * Hosts [MainFragment] which extends BrowseSupportFragment.
 */
class MainActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}
