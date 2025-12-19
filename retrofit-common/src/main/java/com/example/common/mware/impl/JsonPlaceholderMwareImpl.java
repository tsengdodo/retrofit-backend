package com.example.common.mware.impl;

import com.example.common.model.CreateResourceInput;
import com.example.common.model.ResourceDto;
import com.example.common.model.vo.ResourceVo;
import com.example.common.mware.JsonPlaceholderApiService;
import com.example.common.mware.JsonPlaceholderMware;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import retrofit2.Response;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class JsonPlaceholderMwareImpl implements JsonPlaceholderMware {
    @Autowired
    JsonPlaceholderApiService jsonPlaceholderApiService;

    @Override
    public ResourceDto getResource(String id) {
        ResourceDto result = new ResourceDto();
        /* 1. 設定 API URL */
        String rawUrl = "https://jsonplaceholder.typicode.com/posts/{id}";
        String url = rawUrl.replace("{id}",id);
        /* 2. Call API */
        Response<ResourceVo> res;
        try {
            res = jsonPlaceholderApiService.getResource(url).execute();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        /* 3. 整理回傳 */
        if (res.isSuccessful()) {
            ResourceVo body = res.body();
            result.setId(body.getId());
            result.setBody(body.getBody());
            result.setTitle(body.getTitle());
            result.setUserId(body.getUserId());
        } else {
            log.error("api回傳狀態有問題:{}", res.errorBody());
            return null;
        }
        return result;
    }

    @Override
    public List<ResourceDto> getResources() {
        List<ResourceDto> result = new ArrayList<>();
        /* 1. 設定 API URL */
        /* 2. Call API */
        /* 3. 整理回傳 */
        return result;
    }

    @Override
    public ResourceDto createResource(CreateResourceInput createResourceInput) {
        /* 1. 設定 API URL */
        /* 2. 組裝API Request */
        /* 3. Call API */
        /* 4. 整理回傳 */
        return null;
    }
}
