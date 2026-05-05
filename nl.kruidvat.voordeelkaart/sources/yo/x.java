package yo;

import io.k;
import io.r;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ConcreteBeanPropertyBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class x implements ro.d, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final ro.v f91073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient List<ro.w> f91074b;

    protected x(ro.v vVar) {
        this.f91073a = vVar == null ? ro.v.f66173j : vVar;
    }

    @Override // ro.d
    public r.b b(to.q<?> qVar, Class<?> cls) {
        ro.b bVarG = qVar.g();
        k kVarA = a();
        if (kVarA == null) {
            return qVar.p(cls);
        }
        r.b bVarL = qVar.l(cls, kVarA.e());
        if (bVarG == null) {
            return bVarL;
        }
        r.b bVarO = bVarG.O(kVarA);
        return bVarL == null ? bVarO : bVarL.m(bVarO);
    }

    @Override // ro.d
    public k.d c(to.q<?> qVar, Class<?> cls) {
        k kVarA;
        k.d dVarO = qVar.o(cls);
        ro.b bVarG = qVar.g();
        k.d dVarR = (bVarG == null || (kVarA = a()) == null) ? null : bVarG.r(kVarA);
        return dVarO == null ? dVarR == null ? ro.d.f66105y0 : dVarR : dVarR == null ? dVarO : dVarO.r(dVarR);
    }

    public List<ro.w> d(to.q<?> qVar) {
        k kVarA;
        List<ro.w> listI = this.f91074b;
        if (listI == null) {
            ro.b bVarG = qVar.g();
            if (bVarG != null && (kVarA = a()) != null) {
                listI = bVarG.I(kVarA);
            }
            if (listI == null) {
                listI = Collections.EMPTY_LIST;
            }
            this.f91074b = listI;
        }
        return listI;
    }

    public boolean e() {
        return this.f91073a.g();
    }

    @Override // ro.d
    public ro.v i() {
        return this.f91073a;
    }

    protected x(x xVar) {
        this.f91073a = xVar.f91073a;
    }
}
