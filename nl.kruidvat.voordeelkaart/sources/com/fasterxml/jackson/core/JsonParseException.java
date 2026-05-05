package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.exc.StreamReadException;

/* JADX INFO: loaded from: classes.dex */
public class JsonParseException extends StreamReadException {
    public JsonParseException(g gVar, String str) {
        super(gVar, str);
    }

    @Override // com.fasterxml.jackson.core.exc.StreamReadException, com.fasterxml.jackson.core.JsonProcessingException, com.fasterxml.jackson.core.JacksonException
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public g c() {
        return super.c();
    }

    @Override // com.fasterxml.jackson.core.exc.StreamReadException, com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        return super.getMessage();
    }

    public JsonParseException(g gVar, String str, Throwable th2) {
        super(gVar, str, th2);
    }

    public JsonParseException f(qo.n nVar) {
        return this;
    }
}
