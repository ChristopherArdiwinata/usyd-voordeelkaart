package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class j8 implements com.google.common.util.concurrent.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ rc f16307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w9 f16308b;

    j8(w9 w9Var, rc rcVar) {
        this.f16307a = rcVar;
        Objects.requireNonNull(w9Var);
        this.f16308b = w9Var;
    }

    private final void c() {
        w6 w6Var = this.f16308b.f16952a;
        SparseArray sparseArrayR = w6Var.x().r();
        rc rcVar = this.f16307a;
        sparseArrayR.put(rcVar.f16606c, Long.valueOf(rcVar.f16605b));
        d6 d6VarX = w6Var.x();
        int[] iArr = new int[sparseArrayR.size()];
        long[] jArr = new long[sparseArrayR.size()];
        for (int i11 = 0; i11 < sparseArrayR.size(); i11++) {
            iArr[i11] = sparseArrayR.keyAt(i11);
            jArr[i11] = ((Long) sparseArrayR.valueAt(i11)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        d6VarX.f16073o.b(bundle);
    }

    @Override // com.google.common.util.concurrent.b
    public final void a(Object obj) {
        w9 w9Var = this.f16308b;
        w9Var.h();
        c();
        w9Var.Z(false);
        w9Var.b0(1);
        w9Var.f16952a.a().v().b("Successfully registered trigger URI", this.f16307a.f16604a);
        w9Var.x0();
    }

    @Override // com.google.common.util.concurrent.b
    public final void b(Throwable th2) {
        w9 w9Var = this.f16308b;
        w9Var.h();
        w9Var.Z(false);
        w6 w6Var = w9Var.f16952a;
        int iD0 = (w6Var.w().H(null, c5.U0) ? w9Var.d0(th2) : 2) - 1;
        if (iD0 == 0) {
            w6Var.a().r().c("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", p5.x(w9Var.f16952a.L().q()), p5.x(th2.toString()));
            w9Var.b0(1);
            w9Var.w0().add(this.f16307a);
            return;
        }
        if (iD0 != 1) {
            w6Var.a().o().c("registerTriggerAsync failed. Dropping URI. App ID, Throwable", p5.x(w9Var.f16952a.L().q()), th2);
            c();
            w9Var.b0(1);
            w9Var.x0();
            return;
        }
        w9Var.w0().add(this.f16307a);
        if (w9Var.a0() > ((Integer) c5.f16034x0.b(null)).intValue()) {
            w9Var.b0(1);
            w6Var.a().r().c("registerTriggerAsync failed. May try later. App ID, throwable", p5.x(w9Var.f16952a.L().q()), p5.x(th2.toString()));
        } else {
            w6Var.a().r().d("registerTriggerAsync failed. App ID, delay in seconds, throwable", p5.x(w9Var.f16952a.L().q()), p5.x(String.valueOf(w9Var.a0())), p5.x(th2.toString()));
            w9Var.V(w9Var.a0());
            int iA0 = w9Var.a0();
            w9Var.b0(iA0 + iA0);
        }
    }
}
