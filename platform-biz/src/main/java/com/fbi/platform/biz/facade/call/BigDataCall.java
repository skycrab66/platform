package com.fbi.platform.biz.facade.call;

import com.fbi.platform.biz.response.BigDataResponse;
import com.fbi.platform.biz.response.TableInfoDto;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/**
 * Created by yihaibo on 2025/9/08.
 */
public interface BigDataCall {
    /**
     * 查询表明细信息
     */
    @GET("/dp_metadata_api/api/dw/{db}/{table}")
    Call<BigDataResponse<TableInfoDto>> getTableInfo(@Path("db") String db, @Path("table") String table, @Query("token") String token);
}
