package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: Android.java */
/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f18732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f18733b = a("libcore.io.Memory");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f18734c;

    static {
        f18734c = (f18732a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f18733b;
    }

    static boolean c() {
        if (f18732a) {
            return true;
        }
        return (f18733b == null || f18734c) ? false : true;
    }
}
