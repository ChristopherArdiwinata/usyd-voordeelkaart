package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class hd implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f16248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ pd f16249b;

    hd(pd pdVar, ae aeVar) {
        this.f16248a = aeVar;
        Objects.requireNonNull(pdVar);
        this.f16249b = pdVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        ae aeVar = this.f16248a;
        String str = (String) kq.q.l(aeVar.f15893a);
        pd pdVar = this.f16249b;
        d8 d8VarG = pdVar.g(str);
        mr.r rVar = mr.r.ANALYTICS_STORAGE;
        if (d8VarG.o(rVar) && d8.f(aeVar.f15911x, 100).o(rVar)) {
            return pdVar.o0(aeVar).p0();
        }
        pdVar.a().w().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
