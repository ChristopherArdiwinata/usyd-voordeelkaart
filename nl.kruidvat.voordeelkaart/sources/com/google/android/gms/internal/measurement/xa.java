package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class xa extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ xc f15759c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    xa(wb wbVar, String str, xc xcVar) {
        super("getValue");
        this.f15759c = xcVar;
        Objects.requireNonNull(wbVar);
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final p j(t4 t4Var, List list) {
        u5.a("getValue", 2, list);
        p pVarA = t4Var.a((p) list.get(0));
        p pVarA2 = t4Var.a((p) list.get(1));
        String strA = this.f15759c.a(pVarA.e());
        return strA != null ? new t(strA) : pVarA2;
    }
}
