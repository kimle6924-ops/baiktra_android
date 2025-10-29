package com.example.bkt

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.bkt.ContactAdapter
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private var recyclerView: RecyclerView? = null
    private var adapter: ContactAdapter? = null
    private var contactList: ArrayList<Contact>? = null
    private var edtSearch: EditText? = null
    private var btnAdd: FloatingActionButton? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewContacts)
        edtSearch = findViewById(R.id.edtSearch)
        btnAdd = findViewById(R.id.btnAddContact)

        contactList = SharedPrefHelper.getContacts(this)
        adapter = ContactAdapter(contactList ?: arrayListOf())

        recyclerView!!.layoutManager = LinearLayoutManager(this)
        recyclerView!!.adapter = adapter

        edtSearch!!.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
                adapter!!.filter(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        btnAdd!!.setOnClickListener {
            val intent = Intent(this@MainActivity, AddContactActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        contactList = SharedPrefHelper.getContacts(this)
        adapter = ContactAdapter(contactList ?: arrayListOf())
        recyclerView!!.adapter = adapter
    }
}
