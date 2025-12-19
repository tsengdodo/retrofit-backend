package com.example.common.mware;

import com.example.common.model.vo.CreateResourceReq;
import com.example.common.model.vo.ResourceVo;
import org.springframework.web.bind.annotation.PathVariable;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.List;

public interface JsonPlaceholderApiService {
    @GET
    Call<ResourceVo> getResource(@Url String url);

    @GET
    Call<List<ResourceVo>> getResources(@Url String url);

    @POST
    Call<ResourceVo> createResource(@Url String url, @Body CreateResourceReq createResourceReq);
}