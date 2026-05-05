package com.google.firebase.perf.metrics;

import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import qw.k;
import qw.m;

/* JADX INFO: compiled from: TraceMetricBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Trace f19948a;

    b(@NonNull Trace trace) {
        this.f19948a = trace;
    }

    m a() {
        m.b bVarL = m.F0().M(this.f19948a.k()).K(this.f19948a.u().i()).L(this.f19948a.u().g(this.f19948a.i()));
        for (a aVar : this.f19948a.g().values()) {
            bVarL.H(aVar.e(), aVar.a());
        }
        List<Trace> listW = this.f19948a.w();
        if (!listW.isEmpty()) {
            Iterator<Trace> it = listW.iterator();
            while (it.hasNext()) {
                bVarL.E(new b(it.next()).a());
            }
        }
        bVarL.G(this.f19948a.getAttributes());
        k[] kVarArrE = ow.a.e(this.f19948a.s());
        if (kVarArrE != null) {
            bVarL.B(Arrays.asList(kVarArrE));
        }
        return bVarL.build();
    }
}
