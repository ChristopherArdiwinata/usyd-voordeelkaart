package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class w8 extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f15744c;

    public w8(c cVar) {
        super("internal.eventLogger");
        this.f15744c = cVar;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final p j(t4 t4Var, List list) {
        u5.a(this.f15438a, 3, list);
        String strE = t4Var.a((p) list.get(0)).e();
        long jI = (long) u5.i(t4Var.a((p) list.get(1)).g().doubleValue());
        p pVarA = t4Var.a((p) list.get(2));
        this.f15744c.e(strE, jI, pVarA instanceof m ? u5.k((m) pVarA) : new HashMap());
        return p.f15590w;
    }
}
