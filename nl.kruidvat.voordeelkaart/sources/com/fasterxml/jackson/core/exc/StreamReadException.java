package com.fasterxml.jackson.core.exc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class StreamReadException extends JsonProcessingException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient g f14815b;

    protected StreamReadException(g gVar, String str) {
        super(str, gVar == null ? null : gVar.h0());
        this.f14815b = gVar;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, com.fasterxml.jackson.core.JacksonException
    /* JADX INFO: renamed from: e */
    public g c() {
        return this.f14815b;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        return super.getMessage();
    }

    protected StreamReadException(g gVar, String str, Throwable th2) {
        super(str, gVar == null ? null : gVar.h0(), th2);
        this.f14815b = gVar;
    }
}
