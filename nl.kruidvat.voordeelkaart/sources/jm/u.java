package jm;

import java.util.ArrayList;
import java.util.List;
import km.a;
import qm.t;

/* JADX INFO: compiled from: TrimPathContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class u implements c, a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f42407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<a.b> f42408c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t.a f42409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final km.a<?, Float> f42410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final km.a<?, Float> f42411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final km.a<?, Float> f42412g;

    public u(rm.b bVar, qm.t tVar) {
        this.f42406a = tVar.c();
        this.f42407b = tVar.g();
        this.f42409d = tVar.f();
        km.d dVarA = tVar.e().a();
        this.f42410e = dVarA;
        km.d dVarA2 = tVar.b().a();
        this.f42411f = dVarA2;
        km.d dVarA3 = tVar.d().a();
        this.f42412g = dVarA3;
        bVar.j(dVarA);
        bVar.j(dVarA2);
        bVar.j(dVarA3);
        dVarA.a(this);
        dVarA2.a(this);
        dVarA3.a(this);
    }

    @Override // km.a.b
    public void a() {
        for (int i11 = 0; i11 < this.f42408c.size(); i11++) {
            this.f42408c.get(i11).a();
        }
    }

    void e(a.b bVar) {
        this.f42408c.add(bVar);
    }

    public km.a<?, Float> f() {
        return this.f42411f;
    }

    public km.a<?, Float> h() {
        return this.f42412g;
    }

    public km.a<?, Float> j() {
        return this.f42410e;
    }

    t.a k() {
        return this.f42409d;
    }

    public boolean l() {
        return this.f42407b;
    }

    @Override // jm.c
    public void b(List<c> list, List<c> list2) {
    }
}
