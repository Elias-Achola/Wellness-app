package com.example.paaelias

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    var mInterstitial: InterstitialAd?=null
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
//        initialize the ad
        MobileAds.initialize(application)

        val adview=findViewById<AdView>(R.id.adview)

        val adrequest= AdRequest.Builder().build()
        adview.loadAd(adrequest)
        loadInterstitialAd()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recipes=findViewById<Button>(R.id.healthy_recipes)
        val meditation=findViewById<Button>(R.id.meditation)
        val hydration_alert=findViewById<Button>(R.id.hydration_alert)


        meditation.setOnClickListener {
            val intent= Intent(this, Meditation::class.java)
            startActivity(intent)
            showInterstitialAd()
        }

        hydration_alert.setOnClickListener {
            val intent=Intent(this, HydrationAlert::class.java)
            startActivity(intent)
        }


    }
    fun loadInterstitialAd(){
        val adrequest= AdRequest.Builder().build()

        InterstitialAd.load(this,
            "ca-app-pub-3940256099942544/1033173712",
            adrequest,
            object: InterstitialAdLoadCallback(){
                override fun onAdLoaded(ad: InterstitialAd) {
                    mInterstitial=ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    mInterstitial=null

                }
            }
        )
    }
    fun showInterstitialAd(){
        if (mInterstitial!=null){
            mInterstitial?.show(this)
        }
    }
}