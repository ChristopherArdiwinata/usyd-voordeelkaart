package com.ovolab.aswgandalf.repository.model;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import gk0.y;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ResponseWithCache.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B)\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\"\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ<\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R)\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/ovolab/aswgandalf/repository/model/ResponseWithCache;", "T", "", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "response", "Lcom/ovolab/aswgandalf/repository/model/ResponseStatus;", "responseStatus", "<init>", "(Lcom/ovolab/asw/consumer2/network/network/ResponseApi;Lcom/ovolab/aswgandalf/repository/model/ResponseStatus;)V", "component1", "()Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "component2", "()Lcom/ovolab/aswgandalf/repository/model/ResponseStatus;", "copy", "(Lcom/ovolab/asw/consumer2/network/network/ResponseApi;Lcom/ovolab/aswgandalf/repository/model/ResponseStatus;)Lcom/ovolab/aswgandalf/repository/model/ResponseWithCache;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "getResponse", "Lcom/ovolab/aswgandalf/repository/model/ResponseStatus;", "getResponseStatus", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ResponseWithCache<T> {
    private final ResponseApi<T, y<T>> response;
    private final ResponseStatus responseStatus;

    public ResponseWithCache(ResponseApi<T, y<T>> response, ResponseStatus responseStatus) {
        s.i(response, "response");
        s.i(responseStatus, "responseStatus");
        this.response = response;
        this.responseStatus = responseStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResponseWithCache copy$default(ResponseWithCache responseWithCache, ResponseApi responseApi, ResponseStatus responseStatus, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            responseApi = responseWithCache.response;
        }
        if ((i11 & 2) != 0) {
            responseStatus = responseWithCache.responseStatus;
        }
        return responseWithCache.copy(responseApi, responseStatus);
    }

    public final ResponseApi<T, y<T>> component1() {
        return this.response;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResponseStatus getResponseStatus() {
        return this.responseStatus;
    }

    public final ResponseWithCache<T> copy(ResponseApi<T, y<T>> response, ResponseStatus responseStatus) {
        s.i(response, "response");
        s.i(responseStatus, "responseStatus");
        return new ResponseWithCache<>(response, responseStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseWithCache)) {
            return false;
        }
        ResponseWithCache responseWithCache = (ResponseWithCache) other;
        return s.e(this.response, responseWithCache.response) && this.responseStatus == responseWithCache.responseStatus;
    }

    public final ResponseApi<T, y<T>> getResponse() {
        return this.response;
    }

    public final ResponseStatus getResponseStatus() {
        return this.responseStatus;
    }

    public int hashCode() {
        return (this.response.hashCode() * 31) + this.responseStatus.hashCode();
    }

    public String toString() {
        return "ResponseWithCache(response=" + this.response + ", responseStatus=" + this.responseStatus + ')';
    }
}
