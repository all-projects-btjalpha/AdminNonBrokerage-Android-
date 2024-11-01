package com.websinfotech.nonbrokerageadmin.Adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.websinfotech.nonbrokerageadmin.Fragment.ExplorePropertyFragment
import com.websinfotech.nonbrokerageadmin.Fragment.TopUserFragment
import com.websinfotech.nonbrokerageadmin.newfragment.ActiveUserFragment
import com.websinfotech.nonbrokerageadmin.newfragment.ApprovePropertyFragment
import com.websinfotech.nonbrokerageadmin.newfragment.InActiveUserFragment

class MyPagerCustomerAdapter(fragmentActivity: FragmentActivity, val onClick: (String) -> Unit) :
    FragmentStateAdapter(fragmentActivity) {
    override fun getItemCount(): Int {
        return 2
    }

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ActiveUserFragment(activeUserClick = {
                onClick(it)
            })

            1 -> InActiveUserFragment(inActiveUser = {
                onClick(it)
            })

            else -> ActiveUserFragment(activeUserClick = {

            })
        }
    }
}