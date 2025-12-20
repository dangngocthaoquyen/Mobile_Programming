package com.example.bai3_w2;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class UserStorage {
    private static final String PREF_NAME = "USER_DB";
    private static final String KEY_USERS = "users";

    public static ArrayList<User> getUsers(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_USERS, "[]");

        Type type = new TypeToken<ArrayList<User>>(){}.getType();
        return new Gson().fromJson(json, type);
    }

    public static void saveUsers(Context context, ArrayList<User> users) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY_USERS, new Gson().toJson(users)).apply();
    }
}
