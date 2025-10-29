package com.example.bkt;



import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.bkt.Contact;
import com.example.bkt.SharedPrefHelper;

import java.util.ArrayList;

public class AddContactActivity extends AppCompatActivity {

    private EditText edtName, edtPhone, edtEmail;
    private Button btnSave;

    @SuppressLint("CutPasteId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        edtEmail = findViewById(R.id.edtEmail);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> saveContact());
    }

    private void saveContact() {
        String name = edtName.getText().toString().trim();
        String phone = edtPhone.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập tên và số điện thoại", Toast.LENGTH_SHORT).show();
            return;
        }

        ArrayList<Contact> contactList = SharedPrefHelper.getContacts(this);
        contactList.add(new Contact(name, phone, email));
        SharedPrefHelper.saveContacts(this, contactList);

        Toast.makeText(this, "Đã lưu danh bạ!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
