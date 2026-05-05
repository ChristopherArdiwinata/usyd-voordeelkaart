package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.g;

/* JADX INFO: loaded from: classes4.dex */
public class InvalidFormatException extends MismatchedInputException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final Object f14847e;

    public InvalidFormatException(g gVar, String str, Object obj, Class<?> cls) {
        super(gVar, str, cls);
        this.f14847e = obj;
    }

    public static InvalidFormatException y(g gVar, String str, Object obj, Class<?> cls) {
        return new InvalidFormatException(gVar, str, obj, cls);
    }
}
