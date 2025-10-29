package com.example.bkt;


import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;

    public class SharedPrefHelper {
        private static final String PREF_NAME = "contact_pref";
        private static final String KEY_CONTACTS = "contacts";

        public static void saveContacts(Context context, ArrayList<Contact> contactList) {
            SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();

            Gson gson = new Gson();
            String json = gson.toJson(contactList);
            editor.putString(KEY_CONTACTS, json);
            editor.apply();
        }

        public static ArrayList<Contact> getContacts(Context context) {
            SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            String json = prefs.getString(KEY_CONTACTS, null);

            Gson gson = new Gson();
            Type type = new TypeToken<ArrayList<Contact>>(){}.getType();

            ArrayList<Contact> list = gson.fromJson(json, type);
            if (list == null) list = new ArrayList<>();
            return list;
        }
    }
