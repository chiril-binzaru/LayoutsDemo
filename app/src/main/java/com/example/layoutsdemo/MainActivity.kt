package com.example.layoutsdemo

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayout

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)
        val tabViews = listOf(
            findViewById<View>(R.id.tab0),
            findViewById<View>(R.id.tab1),
            findViewById<View>(R.id.tab2),
            findViewById<View>(R.id.tab3)
        )

        tabLayout.addTab(tabLayout.newTab().setText("LinearLayout"))
        tabLayout.addTab(tabLayout.newTab().setText("RelativeLayout"))
        tabLayout.addTab(tabLayout.newTab().setText("ConstraintLayout"))
        tabLayout.addTab(tabLayout.newTab().setText("Комбинации"))

        fun showTab(position: Int) {
            tabViews.forEachIndexed { i, v ->
                v.visibility = if (i == position) View.VISIBLE else View.GONE
            }
        }

        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) = showTab(tab.position)
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
    }
}
