package com.ovolab.aswgandalf.repository;

import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import gk0.y;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ve0.e0;
import ve0.x;

/* JADX INFO: renamed from: com.ovolab.aswgandalf.repository.a, reason: from toString */
/* JADX INFO: compiled from: CachePolicyRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\"\u0004\b\u0000\u0010\t2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010!¨\u0006\""}, d2 = {"Lcom/ovolab/aswgandalf/repository/a;", "", "", "key", "value", "", "createdAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "T", "Lcom/google/gson/Gson;", "gson", "Ljava/lang/Class;", "classOf", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "b", "(Lcom/google/gson/Gson;Ljava/lang/Class;)Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getKey", "getValue", "c", "J", "()J", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CacheEntry {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String value;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final long createdAt;

    public CacheEntry(String key, String value, long j11) {
        s.i(key, "key");
        s.i(value, "value");
        this.key = key;
        this.value = value;
        this.createdAt = j11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final <T> ResponseApi<T, y<T>> b(Gson gson, Class<T> classOf) {
        s.i(gson, "gson");
        s.i(classOf, "classOf");
        try {
            ResponseApi<T, y<T>> responseApi = new ResponseApi<>();
            responseApi.setResponse(y.j(200, gson.fromJson(this.value, (Class) classOf)));
            responseApi.setError(null);
            responseApi.setException(null);
            return responseApi;
        } catch (JsonParseException e11) {
            e11.printStackTrace();
            ResponseApi<T, y<T>> responseApi2 = new ResponseApi<>();
            responseApi2.setResponse(y.c(500, e0.INSTANCE.a(this.value, x.INSTANCE.b("text/plain; charset=utf-8"))));
            responseApi2.setError(null);
            responseApi2.setException(e11);
            return responseApi2;
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CacheEntry)) {
            return false;
        }
        CacheEntry cacheEntry = (CacheEntry) other;
        return s.e(this.key, cacheEntry.key) && s.e(this.value, cacheEntry.value) && this.createdAt == cacheEntry.createdAt;
    }

    public int hashCode() {
        return (((this.key.hashCode() * 31) + this.value.hashCode()) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "CacheEntry(key=" + this.key + ", value=" + this.value + ", createdAt=" + this.createdAt + ')';
    }

    public /* synthetic */ CacheEntry(String str, String str2, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? System.currentTimeMillis() : j11);
    }
}
