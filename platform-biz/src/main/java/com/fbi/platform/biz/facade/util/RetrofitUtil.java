package com.fbi.platform.biz.facade.util;

import com.fbi.platform.biz.response.BaseResponse;
import com.fbi.platform.common.enums.StatusCode;
import com.fbi.platform.common.exception.NestedRuntimeException;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.util.concurrent.CompletableFuture;

/**
 * Created by yihaibo on 2025/9/08.
 */
@Slf4j
public final class RetrofitUtil {
    private RetrofitUtil() {

    }

    public static <T extends BaseResponse> T futureGetAndParse(CompletableFuture<Response<T>> future) {
        try{
            return parseResponse(future.get());
        }catch (Exception e) {
            log.error("future error", e);
            throw new NestedRuntimeException(StatusCode.HTTP_ACESS_ERROR);
        }
    }

    public static <T extends BaseResponse> T callExecuteAndParse(Call<T> call) {
        try{
            return parseResponse(call.execute());
        }catch (IOException e) {
            log.error("request={}||e", call.request().toString(), e);
            throw new NestedRuntimeException(StatusCode.HTTP_ACESS_ERROR);
        }
    }

    /**
     * 解析retrofit2返回response
     * @param response
     * @param <T>
     */
    public static <T extends BaseResponse> T parseResponse(Response<T> response) {
        //http请求成功-200，不然body为空
        log.info("Retrofit response:{}", response);
        if(response.isSuccessful()) {
            val body = response.body();
            if(body.isSuccess()) {
                return body;
            }
            log.error("httpResponseError={}||body={}", response, body);
        }else {
            log.error("responseNot200={}", getErrorBody(response));
        }

        throw new NestedRuntimeException(StatusCode.HTTP_ACESS_ERROR);
    }

    public static <T> T getResponseBody(Response<T> response) {
        //http请求成功-200，不然body为空
        log.info("Retrofit response:{}", response);
        if(response.isSuccessful()) {
            return response.body();
        }else {
            log.error("responseNot200={}", getErrorBody(response));
        }

        throw new NestedRuntimeException(StatusCode.HTTP_ACESS_ERROR);
    }


    /**
     * 获取非200原始响应
     */
    private static String getErrorBody(Response response) {
        try{
            return new String(response.errorBody().bytes());
        }catch (IOException e) {
            return "";
        }
    }

}
