package com.google.android.gms.measurement.internal;

import android.os.Handler;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile Handler f16859d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b8 f16860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f16861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile long f16862c;

    x(b8 b8Var) {
        kq.q.l(b8Var);
        this.f16860a = b8Var;
        this.f16861b = new w(this, b8Var);
    }

    private final Handler f() {
        Handler handler;
        if (f16859d != null) {
            return f16859d;
        }
        synchronized (x.class) {
            try {
                if (f16859d == null) {
                    f16859d = new com.google.android.gms.internal.measurement.p1(this.f16860a.d().getMainLooper());
                }
                handler = f16859d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public abstract void a();

    public final void b(long j11) {
        d();
        if (j11 >= 0) {
            b8 b8Var = this.f16860a;
            this.f16862c = b8Var.e().a();
            if (f().postDelayed(this.f16861b, j11)) {
                return;
            }
            b8Var.a().o().b("Failed to schedule delayed post. time", Long.valueOf(j11));
        }
    }

    public final boolean c() {
        return this.f16862c != 0;
    }

    final void d() {
        this.f16862c = 0L;
        f().removeCallbacks(this.f16861b);
    }

    final /* synthetic */ void e(long j11) {
        this.f16862c = 0L;
    }
}
