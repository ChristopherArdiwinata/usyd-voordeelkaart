package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TopicsStore.java */
/* JADX INFO: loaded from: classes4.dex */
final class z0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference<z0> f19836d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f19837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v0 f19838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f19839c;

    private z0(SharedPreferences sharedPreferences, Executor executor) {
        this.f19839c = executor;
        this.f19837a = sharedPreferences;
    }

    public static synchronized z0 a(Context context, Executor executor) {
        z0 z0Var;
        try {
            WeakReference<z0> weakReference = f19836d;
            z0Var = weakReference != null ? weakReference.get() : null;
            if (z0Var == null) {
                z0Var = new z0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                z0Var.c();
                f19836d = new WeakReference<>(z0Var);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return z0Var;
    }

    private synchronized void c() {
        this.f19838b = v0.c(this.f19837a, "topic_operation_queue", ",", this.f19839c);
    }

    synchronized y0 b() {
        return y0.a(this.f19838b.e());
    }

    synchronized boolean d(y0 y0Var) {
        return this.f19838b.f(y0Var.e());
    }
}
