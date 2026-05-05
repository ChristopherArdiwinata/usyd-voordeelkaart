package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: Base64Variants.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f14790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f14791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f14792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f14793d;

    static {
        a aVar = new a("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", true, '=', 76);
        f14790a = aVar;
        f14791b = new a(aVar, "MIME-NO-LINEFEEDS", Integer.MAX_VALUE);
        f14792c = new a(aVar, "PEM", true, '=', 64);
        StringBuilder sb2 = new StringBuilder("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        sb2.setCharAt(sb2.indexOf("+"), '-');
        sb2.setCharAt(sb2.indexOf("/"), '_');
        f14793d = new a("MODIFIED-FOR-URL", sb2.toString(), false, (char) 0, Integer.MAX_VALUE);
    }

    public static a a() {
        return f14791b;
    }
}
