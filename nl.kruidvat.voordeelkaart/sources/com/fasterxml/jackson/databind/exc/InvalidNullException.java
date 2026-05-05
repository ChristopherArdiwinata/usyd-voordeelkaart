package com.fasterxml.jackson.databind.exc;

import ip.h;
import ro.g;
import ro.k;
import ro.w;

/* JADX INFO: loaded from: classes4.dex */
public class InvalidNullException extends MismatchedInputException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final w f14848e;

    protected InvalidNullException(g gVar, String str, w wVar) {
        super(gVar.Y(), str);
        this.f14848e = wVar;
    }

    public static InvalidNullException y(g gVar, w wVar, k kVar) {
        InvalidNullException invalidNullException = new InvalidNullException(gVar, String.format("Invalid `null` value encountered for property %s", h.d0(wVar, "<UNKNOWN>")), wVar);
        if (kVar != null) {
            invalidNullException.x(kVar);
        }
        return invalidNullException;
    }
}
