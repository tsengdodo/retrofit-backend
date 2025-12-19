package com.example.common.mware;

import com.example.common.model.vo.CreateResourceReq;
import com.example.common.model.vo.ResourceVo;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.List;

public interface JsonPlaceholderApiService {
    @GET("posts/{id}")
    Call<ResourceVo> getResource(@Path("id") String id);

    @GET
    Call<List<ResourceVo>> getResources(@Url String url);

    @POST
    Call<ResourceVo> createResource(@Url String url, @Body CreateResourceReq createResourceReq);
}