package com.modiface.mfecommon.utils;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f20748a;

    public static synchronized int a() {
        try {
            if (f20748a >= 2147483646) {
                f20748a = 0;
            }
            f20748a++;
        } catch (Throwable th2) {
            throw th2;
        }
        return f20748a;
    }
}
