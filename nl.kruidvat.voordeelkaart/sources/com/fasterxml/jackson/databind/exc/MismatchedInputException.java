package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.databind.JsonMappingException;
import ip.h;
import ro.k;

/* JADX INFO: loaded from: classes4.dex */
public class MismatchedInputException extends JsonMappingException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Class<?> f14851d;

    protected MismatchedInputException(g gVar, String str) {
        this(gVar, str, (k) null);
    }

    public static MismatchedInputException u(g gVar, Class<?> cls, String str) {
        return new MismatchedInputException(gVar, str, cls);
    }

    public static MismatchedInputException v(g gVar, k kVar, String str) {
        return new MismatchedInputException(gVar, str, kVar);
    }

    public MismatchedInputException x(k kVar) {
        this.f14851d = kVar.q();
        return this;
    }

    protected MismatchedInputException(g gVar, String str, f fVar) {
        super(gVar, str, fVar);
    }

    protected MismatchedInputException(g gVar, String str, Class<?> cls) {
        super(gVar, str);
        this.f14851d = cls;
    }

    protected MismatchedInputException(g gVar, String str, k kVar) {
        super(gVar, str);
        this.f14851d = h.e0(kVar);
    }
}
