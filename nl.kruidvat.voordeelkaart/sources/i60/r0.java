package i60;

import g60.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o50.t;
import p40.g1;
import p40.j1;

/* JADX INFO: compiled from: DeserializedTypeParameterDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends s40.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g60.p f36786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final o50.t f36787l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final a f36788m;

    /* JADX WARN: Illegal instructions before constructor call */
    public r0(g60.p c11, o50.t proto, int i11) {
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(proto, "proto");
        j60.n nVarH = c11.h();
        p40.m mVarE = c11.e();
        q40.h hVarB = q40.h.f62446x0.b();
        t50.f fVarB = g60.m0.b(c11.g(), proto.J());
        g60.p0 p0Var = g60.p0.f31418a;
        t.c cVarP = proto.P();
        kotlin.jvm.internal.s.h(cVarP, "getVariance(...)");
        super(nVarH, mVarE, hVarB, fVarB, p0Var.d(cVarP), proto.K(), i11, g1.f60915a, j1.a.f60920a);
        this.f36786k = c11;
        this.f36787l = proto;
        this.f36788m = new a(c11.h(), new q0(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List M0(r0 r0Var) {
        return kotlin.collections.u.k1(r0Var.f36786k.c().d().i(r0Var.f36787l, r0Var.f36786k.g()));
    }

    @Override // s40.h
    protected List<k60.t0> K0() {
        List<o50.r> listT = q50.g.t(this.f36787l, this.f36786k.j());
        if (listT.isEmpty()) {
            return kotlin.collections.u.e(a60.e.m(this).z());
        }
        x0 x0VarI = this.f36786k.i();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listT, 10));
        Iterator<T> it = listT.iterator();
        while (it.hasNext()) {
            arrayList.add(x0VarI.u((o50.r) it.next()));
        }
        return arrayList;
    }

    @Override // q40.b, q40.a
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public a getAnnotations() {
        return this.f36788m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // s40.h
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public Void J0(k60.t0 type) {
        kotlin.jvm.internal.s.i(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
}
