package qv;

import java.util.List;
import pv.v;

/* JADX INFO: compiled from: MutationBatchResult.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f63801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f63802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<i> f63803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.protobuf.i f63804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final cv.c<pv.k, v> f63805e;

    private h(g gVar, v vVar, List<i> list, com.google.protobuf.i iVar, cv.c<pv.k, v> cVar) {
        this.f63801a = gVar;
        this.f63802b = vVar;
        this.f63803c = list;
        this.f63804d = iVar;
        this.f63805e = cVar;
    }

    public static h a(g gVar, v vVar, List<i> list, com.google.protobuf.i iVar) {
        vv.b.c(gVar.h().size() == list.size(), "Mutations sent %d must equal results received %d", Integer.valueOf(gVar.h().size()), Integer.valueOf(list.size()));
        cv.c<pv.k, v> cVarB = pv.i.b();
        List<f> listH = gVar.h();
        cv.c<pv.k, v> cVarF = cVarB;
        for (int i11 = 0; i11 < listH.size(); i11++) {
            cVarF = cVarF.f(listH.get(i11).g(), list.get(i11).b());
        }
        return new h(gVar, vVar, list, iVar, cVarF);
    }

    public g b() {
        return this.f63801a;
    }

    public v c() {
        return this.f63802b;
    }

    public cv.c<pv.k, v> d() {
        return this.f63805e;
    }

    public List<i> e() {
        return this.f63803c;
    }

    public com.google.protobuf.i f() {
        return this.f63804d;
    }
}
