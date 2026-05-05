package com.modiface.mfecommon.utils;

/* JADX INFO: loaded from: classes4.dex */
class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f20791a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f20792b = new Object();

    l() {
    }

    boolean a() {
        boolean z11;
        synchronized (this.f20792b) {
            try {
                long j11 = this.f20791a;
                if (j11 <= 0) {
                    throw new IllegalStateException("Reference count decrement more than it should");
                }
                long jMax = Math.max(0L, j11 - 1);
                this.f20791a = jMax;
                z11 = jMax <= 0;
            } finally {
            }
        }
        return z11;
    }

    void b() {
        synchronized (this.f20792b) {
            this.f20791a++;
        }
    }
}
