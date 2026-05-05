package com.modiface.mfecommon.utils;

import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f20809b = "q";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f20810a;

    public q() {
        c();
    }

    public void a(double d11) {
        this.f20810a = SystemClock.elapsedRealtime() + Math.round(d11 * 1000.0d);
    }

    public double b() {
        return d() / 1000.0d;
    }

    public void c() {
        this.f20810a = SystemClock.elapsedRealtime();
    }

    public long d() {
        return SystemClock.elapsedRealtime() - this.f20810a;
    }

    public void b(String str, String str2) {
        Log.d(str, str2 + ": " + b() + " s");
    }

    public void c(String str, String str2) {
        Log.d(str, str2 + ": " + d() + " ms");
    }

    public double a() {
        return 1.0d / b();
    }

    public void b(String str) {
        b(f20809b, str);
    }

    public void c(String str) {
        c("Timer", str);
    }

    public void a(String str, String str2) {
        Log.d(str, str2 + ": " + a() + " fps");
    }

    public void a(String str) {
        a(f20809b, str);
    }
}
