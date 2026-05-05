package nv;

import java.util.List;

/* JADX INFO: compiled from: UserData.java */
/* JADX INFO: loaded from: classes4.dex */
public class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pv.s f55335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final qv.d f55336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<qv.e> f55337c;

    n0(pv.s sVar, qv.d dVar, List<qv.e> list) {
        this.f55335a = sVar;
        this.f55336b = dVar;
        this.f55337c = list;
    }

    public qv.f a(pv.k kVar, qv.m mVar) {
        qv.d dVar = this.f55336b;
        return dVar != null ? new qv.l(kVar, this.f55335a, dVar, mVar, this.f55337c) : new qv.o(kVar, this.f55335a, mVar, this.f55337c);
    }
}
