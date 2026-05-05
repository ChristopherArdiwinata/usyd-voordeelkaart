package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class f8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e8 f15366a;

    public static synchronized void a(e8 e8Var) {
        if (f15366a != null) {
            throw new IllegalStateException("init() already called");
        }
        f15366a = e8Var;
    }

    public static synchronized e8 b() {
        try {
            if (f15366a == null) {
                a(new h8());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15366a;
    }
}
