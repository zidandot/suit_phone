package com.example.suitassigment

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Toast

import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

import com.example.suitassigment.adapter.UserAdapter
import com.example.suitassigment.databinding.ActivityUserListBinding
import com.example.suitassigment.network.RetrofitClient

import kotlinx.coroutines.launch

class UserListActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_SELECTED_USER_NAME = "SELECTED_USER_NAME"
    }

    private lateinit var binding: ActivityUserListBinding
    private lateinit var adapter: UserAdapter

    private var currentPage = 1
    private var totalPages = 1

    private var isLoading = false
    private var isLastPage = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.WHITE, Color.WHITE),
            navigationBarStyle = SystemBarStyle.light(Color.WHITE, Color.WHITE)
        )

        binding = ActivityUserListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        binding.btnBack.setOnClickListener {
            finish()
        }

        setupRecyclerView()
        setupRefresh()
        setupPagination()

        loadUsers()
    }

    private fun setupRecyclerView() {

        adapter = UserAdapter { user ->

            val selectedName =
                "${user.firstName} ${user.lastName}"

            val resultIntent = Intent().apply {
                putExtra(
                    EXTRA_SELECTED_USER_NAME,
                    selectedName
                )
            }

            setResult(Activity.RESULT_OK, resultIntent)

            finish()
        }

        binding.rvUsers.layoutManager =
            LinearLayoutManager(this)

        binding.rvUsers.adapter = adapter
    }

    private fun setupRefresh() {

        binding.swipeRefresh.setOnRefreshListener {

            currentPage = 1
            isLastPage = false

            loadUsers(isRefresh = true)
        }
    }

    private fun setupPagination() {

        binding.rvUsers.addOnScrollListener(
            object : RecyclerView.OnScrollListener() {

                override fun onScrolled(
                    recyclerView: RecyclerView,
                    dx: Int,
                    dy: Int
                ) {
                    super.onScrolled(recyclerView, dx, dy)

                    if (dy <= 0 || isLoading || isLastPage) {
                        return
                    }

                    val layoutManager =
                        recyclerView.layoutManager as LinearLayoutManager

                    val totalItems = layoutManager.itemCount

                    val lastVisible =
                        layoutManager.findLastVisibleItemPosition()

                    if (
                        totalItems > 0 &&
                        lastVisible >= totalItems - 3
                    ) {
                        loadUsers()
                    }
                }
            }
        )
    }

    private fun loadUsers(isRefresh: Boolean = false) {

        if (isLoading || (isLastPage && !isRefresh)) {
            binding.swipeRefresh.isRefreshing = false
            return
        }

        if (isRefresh) {
            currentPage = 1
            isLastPage = false
        }

        isLoading = true

        binding.tvEmpty.visibility = View.GONE

        if (adapter.itemCount == 0) {
            binding.progressBar.visibility = View.VISIBLE
        }

        lifecycleScope.launch {

            try {

                val response = RetrofitClient.api.getUsers(
                    apiKey = BuildConfig.REQRES_API_KEY,
                    page = currentPage,
                    perPage = 10
                )

                if (isRefresh || currentPage == 1) {

                    adapter.replaceUsers(response.data)

                } else {

                    adapter.addUsers(response.data)

                }

                currentPage = response.page + 1

                totalPages = response.totalPages

                isLastPage =
                    response.page >= totalPages ||
                            response.data.isEmpty()

                if (adapter.itemCount == 0) {

                    binding.tvEmpty.text = "No users available"

                    binding.tvEmpty.visibility = View.VISIBLE
                }

            } catch (e: Exception) {

                Toast.makeText(
                    this@UserListActivity,
                    "Gagal mengambil data: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()

                if (adapter.itemCount == 0) {

                    binding.tvEmpty.text =
                        "Failed to load users"

                    binding.tvEmpty.visibility = View.VISIBLE
                }

            } finally {

                isLoading = false

                binding.progressBar.visibility = View.GONE

                binding.swipeRefresh.isRefreshing = false
            }
        }
    }
}