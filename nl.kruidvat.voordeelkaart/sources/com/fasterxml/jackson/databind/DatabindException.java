package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DatabindException extends JsonProcessingException {
    protected DatabindException(String str, f fVar, Throwable th2) {
        super(str, fVar, th2);
    }

    public abstract void e(Object obj, String str);

    protected DatabindException(String str) {
        super(str);
    }

    protected DatabindException(String str, f fVar) {
        this(str, fVar, null);
    }

    protected DatabindException(String str, Throwable th2) {
        this(str, null, th2);
    }
}
