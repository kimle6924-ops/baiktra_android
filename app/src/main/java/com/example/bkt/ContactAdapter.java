package com.example.bkt;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {
    private List<Contact> contactList;
    private List<Contact> fullList; // để lọc tìm kiếm

    public ContactAdapter(List<Contact> contactList) {
        this.contactList = contactList;
        this.fullList = new ArrayList<>(contactList);
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contactList.get(position);
        holder.txtName.setText(contact.getName());
        holder.txtPhone.setText(contact.getPhone());
        holder.txtEmail.setText(contact.getEmail());
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    public void filter(String query) {
        contactList.clear();
        if (query.isEmpty()) {
            contactList.addAll(fullList);
        } else {
            for (Contact contact : fullList) {
                if (contact.getName().toLowerCase().contains(query.toLowerCase())) {
                    contactList.add(contact);
                }
            }
        }
        notifyDataSetChanged();
    }

    static class ContactViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtPhone, txtEmail;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.tvName);
            txtPhone = itemView.findViewById(R.id.tvPhone);
            txtEmail = itemView.findViewById(R.id.tvName);
        }
    }
}
