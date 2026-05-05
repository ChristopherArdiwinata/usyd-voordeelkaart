package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f15418a = new h1();

    public static SharedPreferences a(Context context, String str, int i11, d1 d1Var) {
        x0.a();
        g1 g1Var = str.equals("") ? new g1() : null;
        if (g1Var != null) {
            return g1Var;
        }
        ThreadLocal threadLocal = f15418a;
        ct.o.d(((Boolean) threadLocal.get()).booleanValue());
        threadLocal.set(Boolean.FALSE);
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            threadLocal.set(Boolean.TRUE);
            return sharedPreferences;
        } catch (Throwable th2) {
            f15418a.set(Boolean.TRUE);
            throw th2;
        }
    }
}
