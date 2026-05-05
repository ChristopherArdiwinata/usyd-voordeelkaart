package com.google.android.gms.measurement.internal;

import android.content.Context;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static l5 f16353d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w6 f16354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kq.w f16355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicLong f16356c = new AtomicLong(-1);

    private l5(Context context, w6 w6Var) {
        this.f16355b = kq.v.b(context, kq.x.c().b("measurement:api").a());
        this.f16354a = w6Var;
    }

    static l5 a(w6 w6Var) {
        if (f16353d == null) {
            f16353d = new l5(w6Var.d(), w6Var);
        }
        return f16353d;
    }

    public final synchronized void b(int i11, int i12, long j11, long j12, int i13) {
        final long jC = this.f16354a.e().c();
        AtomicLong atomicLong = this.f16356c;
        if (atomicLong.get() != -1 && jC - atomicLong.get() <= 1800000) {
            return;
        }
        this.f16355b.h(new kq.u(0, Arrays.asList(new kq.o(36301, i12, 0, j11, j12, null, null, 0, i13)))).f(new sr.f() { // from class: com.google.android.gms.measurement.internal.k5
            @Override // sr.f
            public final /* synthetic */ void d(Exception exc) {
                this.f16332a.c(jC, exc);
            }
        });
    }

    final /* synthetic */ void c(long j11, Exception exc) {
        this.f16356c.set(j11);
    }
}
