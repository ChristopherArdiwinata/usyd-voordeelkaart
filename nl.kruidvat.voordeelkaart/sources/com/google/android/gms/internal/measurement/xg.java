package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class xg extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bh f15766c;

    public xg(bh bhVar) {
        super("internal.registerCallback");
        this.f15766c = bhVar;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final p j(t4 t4Var, List list) {
        u5.a(this.f15438a, 3, list);
        String strE = t4Var.a((p) list.get(0)).e();
        p pVarA = t4Var.a((p) list.get(1));
        if (!(pVarA instanceof o)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        p pVarA2 = t4Var.a((p) list.get(2));
        if (!(pVarA2 instanceof m)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        m mVar = (m) pVarA2;
        if (!mVar.i("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.f15766c.a(strE, mVar.i("priority") ? u5.g(mVar.b("priority").g().doubleValue()) : 1000, (o) pVarA, mVar.b("type").e());
        return p.f15590w;
    }
}
