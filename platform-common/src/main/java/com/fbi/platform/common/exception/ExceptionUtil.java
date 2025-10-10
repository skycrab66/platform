package com.fbi.platform.common.exception;


import com.fbi.platform.common.response.Status;
import java.util.function.Supplier;

/**
 * Created by yihaibo on 2025/9/08.
 */
public final class ExceptionUtil {
    private ExceptionUtil() {
    }

    public static NestedRuntimeException doThrow(Status status) {
        throw new NestedRuntimeException(status);
    }

    public static NestedRuntimeException doThrow(Status status, Object... messages) {
        throw new NestedRuntimeException(status.getStatus(), status.getCode(), status.getMsg(messages));
    }

    public static Supplier<? extends NestedRuntimeException> elseThrow(Status status) {
        return () -> new NestedRuntimeException(status);
    }

    public static Supplier<? extends NestedRuntimeException> elseThrow(Status status, Object... messages) {
        return () -> new NestedRuntimeException(status.getStatus(), status.getCode(), status.getMsg(messages));
    }

    public static NestedRuntimeException toNestedRuntimeException(Exception e, Status status) {
        NestedRuntimeException nestedRuntimeException;
        if(e instanceof NestedRuntimeException) {
            nestedRuntimeException = (NestedRuntimeException)e;
        }else {
            nestedRuntimeException = new NestedRuntimeException(status, e);
        }
        return nestedRuntimeException;
    }
}
