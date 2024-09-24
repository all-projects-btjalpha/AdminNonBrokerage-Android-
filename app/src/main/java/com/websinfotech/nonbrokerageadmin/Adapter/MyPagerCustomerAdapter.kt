package com.websinfotech.nonbrokerageadmin.Adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.websinfotech.nonbrokerageadmin.Fragment.ExplorePropertyFragment
import com.websinfotech.nonbrokerageadmin.Fragment.TopUserFragment
import com.websinfotech.nonbrokerageadmin.newfragment.ActiveUserFragment
import com.websinfotech.nonbrokerageadmin.newfragment.ApprovePropertyFragment
import com.websinfotech.nonbrokerageadmin.newfragment.InActiveUserFragment

class MyPagerCustomerAdapter  (fragmentActivity: FragmentActivity): FragmentStateAdapter(fragmentActivity) {
    override fun getItemCount(): Int {
        return 2
    }

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ActiveUserFragment()
            1 -> InActiveUserFragment()
            else -> ActiveUserFragment()
        }
    }
}