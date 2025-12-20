package com.example.bai3_w2.api;

import com.example.bai3_w2.model.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface APIService {

    @POST("LTDD/user")
    Call<User> register(@Body User user);

    @GET("LTDD/user")
    Call<List<User>> login(@Query("username") String username);

    @GET("user")
    Call<List<User>> getUsers();

}
