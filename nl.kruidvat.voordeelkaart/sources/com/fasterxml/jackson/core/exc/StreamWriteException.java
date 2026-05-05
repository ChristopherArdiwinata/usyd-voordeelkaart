package com.fasterxml.jackson.core.exc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class StreamWriteException extends JsonProcessingException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient e f14816b;

    protected StreamWriteException(String str, e eVar) {
        super(str, null);
        this.f14816b = eVar;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, com.fasterxml.jackson.core.JacksonException
    /* JADX INFO: renamed from: e */
    public e c() {
        return this.f14816b;
    }
}
