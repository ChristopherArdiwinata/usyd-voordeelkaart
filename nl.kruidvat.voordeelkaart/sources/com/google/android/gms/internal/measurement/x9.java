package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class x9 extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f15758b;

    public x9(c cVar) {
        this.f15758b = cVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.measurement.m, com.google.android.gms.internal.measurement.p
    public final p m(String str, t4 t4Var, List list) {
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    u5.a("getEventName", 0, list);
                    return new t(this.f15758b.c().b());
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    u5.a("getTimestamp", 0, list);
                    return new i(Double.valueOf(this.f15758b.c().a()));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    u5.a("getParamValue", 1, list);
                    return v6.a(this.f15758b.c().e(t4Var.a((p) list.get(0)).e()));
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    u5.a("getParams", 0, list);
                    Map mapF = this.f15758b.c().f();
                    m mVar = new m();
                    for (String str2 : mapF.keySet()) {
                        mVar.c(str2, v6.a(mapF.get(str2)));
                    }
                    return mVar;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    u5.a("setParamValue", 2, list);
                    String strE = t4Var.a((p) list.get(0)).e();
                    p pVarA = t4Var.a((p) list.get(1));
                    this.f15758b.c().d(strE, u5.j(pVarA));
                    return pVarA;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    u5.a("setEventName", 1, list);
                    p pVarA2 = t4Var.a((p) list.get(0));
                    if (p.f15590w.equals(pVarA2) || p.f15591z.equals(pVarA2)) {
                        throw new IllegalArgumentException("Illegal event name");
                    }
                    this.f15758b.c().c(pVarA2.e());
                    return new t(pVarA2.e());
                }
                break;
        }
        return super.m(str, t4Var, list);
    }
}
