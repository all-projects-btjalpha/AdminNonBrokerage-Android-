package com.websinfotech.nonbrokerageadmin.Adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.websinfotech.nonbrokerageadmin.Fragment.ExplorePropertyFragment
import com.websinfotech.nonbrokerageadmin.newfragment.ApprovePropertyFragment

class MyPagerAdapter (fragmentActivity: FragmentActivity): FragmentStateAdapter(fragmentActivity) {
    override fun getItemCount(): Int {
        return 2
    }

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ApprovePropertyFragment()
            1 -> ApprovePropertyFragment()
            else -> ExplorePropertyFragment()
        }
    }
}