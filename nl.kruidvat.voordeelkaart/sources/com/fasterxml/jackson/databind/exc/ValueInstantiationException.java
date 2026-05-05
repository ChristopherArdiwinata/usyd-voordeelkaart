package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.databind.JsonMappingException;
import ro.k;

/* JADX INFO: loaded from: classes4.dex */
public class ValueInstantiationException extends JsonMappingException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final k f14856d;

    protected ValueInstantiationException(g gVar, String str, k kVar, Throwable th2) {
        super(gVar, str, th2);
        this.f14856d = kVar;
    }

    public static ValueInstantiationException u(g gVar, String str, k kVar, Throwable th2) {
        return new ValueInstantiationException(gVar, str, kVar, th2);
    }
}
