package com.example.suitassigment.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.suitassigment.model.User
import com.example.suitassigment.databinding.ItemUserBinding

class UserAdapter(
    private val onUserClick: (User) -> Unit
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    private val users = mutableListOf<User>()

    inner class UserViewHolder(
        private val binding: ItemUserBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(user: User) {

            binding.tvUserName.text =
                "${user.firstName} ${user.lastName}"

            binding.tvEmail.text = user.email

            Glide.with(binding.root)
                .load(user.avatar)
                .circleCrop()
                .placeholder(android.R.drawable.sym_def_app_icon)
                .into(binding.ivAvatar)

            binding.root.setOnClickListener {
                onUserClick(user)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {

        val binding = ItemUserBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: UserViewHolder,
        position: Int
    ) {
        holder.bind(users[position])
    }

    override fun getItemCount(): Int {
        return users.size
    }

    fun replaceUsers(newUsers: List<User>) {
        users.clear()
        users.addAll(newUsers)
        notifyDataSetChanged()
    }

    fun addUsers(newUsers: List<User>) {
        val startPosition = users.size

        users.addAll(newUsers)

        if (newUsers.isNotEmpty()) {
            notifyItemRangeInserted(
                startPosition,
                newUsers.size
            )
        }
    }
}