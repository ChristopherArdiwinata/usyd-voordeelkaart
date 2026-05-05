package com.fasterxml.jackson.core.exc;

import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.i;

/* JADX INFO: loaded from: classes.dex */
public class InputCoercionException extends StreamReadException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final i f14813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Class<?> f14814d;

    public InputCoercionException(g gVar, String str, i iVar, Class<?> cls) {
        super(gVar, str);
        this.f14813c = iVar;
        this.f14814d = cls;
    }
}
