package com.fasterxml.jackson.databind.exc;

import com.fasterxml.jackson.core.g;
import ro.k;

/* JADX INFO: loaded from: classes4.dex */
public class InvalidTypeIdException extends MismatchedInputException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final k f14849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final String f14850f;

    public InvalidTypeIdException(g gVar, String str, k kVar, String str2) {
        super(gVar, str);
        this.f14849e = kVar;
        this.f14850f = str2;
    }

    public static InvalidTypeIdException y(g gVar, String str, k kVar, String str2) {
        return new InvalidTypeIdException(gVar, str, kVar, str2);
    }
}
