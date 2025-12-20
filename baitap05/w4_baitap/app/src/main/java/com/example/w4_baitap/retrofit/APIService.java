package com.example.w4_baitap.retrofit;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import com.example.w4_baitap.model.Category;

public interface APIService {

    @GET("categories.php")
    Call<List<Category>> getCategoryAll();
}
