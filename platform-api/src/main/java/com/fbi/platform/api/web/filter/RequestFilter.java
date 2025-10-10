package com.fbi.platform.api.web.filter;

import com.fbi.platform.common.consts.CommonConst;
import com.fbi.platform.common.enums.DltagEnum;
import com.fbi.platform.common.utils.MdcUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Created by yihaibo on 2025/9/08.
 */
@WebFilter(urlPatterns = "/*", filterName = "requestFilter" )
public class RequestFilter implements Filter {
    private static final Logger logger = LoggerFactory.getLogger("RequestFilter");

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        HttpServletResponse httpServletResponse = (HttpServletResponse) response;
        String traceId = httpServletRequest.getHeader(CommonConst.DI_HEADER_TRACEID);
        String spanId = httpServletRequest.getHeader(CommonConst.DI_HEADER_SPANID);

        setRequiredLogKey(traceId, spanId);
        chain.doFilter(httpServletRequest, httpServletResponse);
    }

    @Override
    public void destroy() {

    }

    private void setRequiredLogKey(String traceId, String spanId){
        MdcUtil.setTraceId(traceId);
        MdcUtil.setSpanId(spanId);
        MdcUtil.setDltag(DltagEnum.DEFAULT.getValue());
    }
}
