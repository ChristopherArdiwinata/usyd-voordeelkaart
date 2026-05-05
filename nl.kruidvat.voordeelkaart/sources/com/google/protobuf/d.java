package com.google.protobuf;

/* JADX INFO: compiled from: Android.java */
/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f20297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f20298b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f20299c;

    static {
        f20299c = (f20297a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f20298b;
    }

    static boolean c() {
        if (f20297a) {
            return true;
        }
        return (f20298b == null || f20299c) ? false : true;
    }
}
