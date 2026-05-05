package com.modiface.mfemakeupkit.utils;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f21119a = 0;

    public float a() {
        if (this.f21119a != 0) {
            return (System.currentTimeMillis() - this.f21119a) / 1000.0f;
        }
        return 0.0f;
    }

    public void b() {
        this.f21119a = System.currentTimeMillis();
    }

    public void c() {
        this.f21119a = 0L;
    }
}
