package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class u8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f16715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f16716b;

    u8(w9 w9Var, long j11) {
        this.f16715a = j11;
        Objects.requireNonNull(w9Var);
        this.f16716b = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w9 w9Var = this.f16716b;
        w9Var.h();
        w9Var.j();
        w6 w6Var = w9Var.f16952a;
        w6Var.a().v().a("Resetting analytics data (FE)");
        w6 w6Var2 = w9Var.f16952a;
        mc mcVarZ = w6Var2.z();
        mcVarZ.h();
        mcVarZ.f16416f.c();
        w6Var2.L().p();
        boolean z11 = !w9Var.f16952a.g();
        d6 d6VarX = w6Var.x();
        d6VarX.f16064f.b(this.f16715a);
        w6 w6Var3 = d6VarX.f16952a;
        if (!TextUtils.isEmpty(w6Var3.x().f16081w.a())) {
            d6VarX.f16081w.b(null);
        }
        d6VarX.f16075q.b(0L);
        d6VarX.f16076r.b(0L);
        if (!w6Var3.w().L()) {
            d6VarX.y(z11);
        }
        d6VarX.f16082x.b(null);
        d6VarX.f16083y.b(0L);
        d6VarX.f16084z.b(null);
        w6Var2.J().p();
        w6Var2.z().f16415e.a();
        w9Var.f16837s = z11;
        w6Var2.J().q(new AtomicReference());
    }
}
