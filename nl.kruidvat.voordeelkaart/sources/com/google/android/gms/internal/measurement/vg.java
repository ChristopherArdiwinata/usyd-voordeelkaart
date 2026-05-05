package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class vg extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ag f15735c;

    public vg(ag agVar) {
        super("internal.logger");
        this.f15735c = agVar;
        this.f15439b.put("log", new ug(this, false, true));
        this.f15439b.put("silent", new xd(this, "silent"));
        ((j) this.f15439b.get("silent")).c("log", new ug(this, true, true));
        this.f15439b.put("unmonitored", new ye(this, "unmonitored"));
        ((j) this.f15439b.get("unmonitored")).c("log", new ug(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final p j(t4 t4Var, List list) {
        return p.f15590w;
    }

    final /* synthetic */ ag n() {
        return this.f15735c;
    }
}
