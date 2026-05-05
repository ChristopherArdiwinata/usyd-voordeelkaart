package com.ovolab.asw.consumer2.network.network;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.error.ApiError;
import com.ovolab.asw.consumer2.network.model.error.Errors;
import com.ovolab.asw.consumer2.network.network.ext.ResponseExtKt;
import gk0.y;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import ve0.e0;

/* JADX INFO: compiled from: ResponseApi.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u0004\u0018\u00018\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0017\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0011\u0010%\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "C", "Lgk0/y;", "T", "", "<init>", "()V", "getBody", "()Ljava/lang/Object;", "Lve0/e0;", "getRawErrorBody", "()Lve0/e0;", "", "getFormattedErrorBody", "()Ljava/lang/String;", "response", "Lgk0/y;", "getResponse", "()Lgk0/y;", "setResponse", "(Lgk0/y;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Ljava/lang/Exception;", "getException", "()Ljava/lang/Exception;", "setException", "(Ljava/lang/Exception;)V", "Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "error", "Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "getError", "()Lcom/ovolab/asw/consumer2/network/model/error/ApiError;", "setError", "(Lcom/ovolab/asw/consumer2/network/model/error/ApiError;)V", "", "isSuccessful", "()Z", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class ResponseApi<C, T extends y<C>> {
    private ApiError error;
    private Exception exception;
    private T response;

    public final C getBody() {
        T t11 = this.response;
        if (t11 != null) {
            return (C) t11.a();
        }
        return null;
    }

    public final ApiError getError() {
        if (this.error == null) {
            T t11 = this.response;
            this.error = t11 != null ? ResponseExtKt.getErrorBody(t11) : null;
        }
        return this.error;
    }

    public final Exception getException() {
        return this.exception;
    }

    public final String getFormattedErrorBody() {
        List<Errors> errors;
        ApiError error = getError();
        if (error != null && (errors = error.getErrors()) != null) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : errors) {
                if (hashSet.add(((Errors) obj).getMessage())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String message = ((Errors) it.next()).getMessage();
                if (message != null) {
                    arrayList2.add(message);
                }
            }
            String strC0 = u.C0(arrayList2, "\n", null, null, 0, null, null, 62, null);
            if (strC0 != null) {
                return strC0;
            }
        }
        ApiError error2 = getError();
        String errorDescription = error2 != null ? error2.getErrorDescription() : null;
        if (errorDescription != null) {
            return errorDescription;
        }
        Exception exc = this.exception;
        if (exc != null) {
            return exc.getMessage();
        }
        return null;
    }

    public final e0 getRawErrorBody() {
        T t11 = this.response;
        if (t11 != null) {
            return t11.e();
        }
        return null;
    }

    public final T getResponse() {
        return this.response;
    }

    public final boolean isSuccessful() {
        T t11;
        return this.exception == null && (t11 = this.response) != null && t11.g();
    }

    public final void setError(ApiError apiError) {
        this.error = apiError;
    }

    public final void setException(Exception exc) {
        this.exception = exc;
    }

    public final void setResponse(T t11) {
        this.response = t11;
    }
}
