package wo;

import java.io.IOException;
import java.util.Set;

/* JADX INFO: compiled from: ThrowableDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class l0 extends uo.c {
    @Deprecated
    public l0(uo.c cVar) {
        super(cVar);
        this.f76398l = false;
    }

    public static l0 V1(ro.g gVar, uo.c cVar) {
        return new l0(cVar);
    }

    @Override // uo.c, uo.d
    public Object l1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (this.f76396j != null) {
            return V0(gVar, gVar2);
        }
        ro.l<Object> lVar = this.f76394h;
        if (lVar != null) {
            return this.f76393g.A(gVar2, lVar.e(gVar, gVar2));
        }
        if (this.f76391e.A()) {
            return gVar2.c0(o(), L0(), gVar, "abstract type (need to add/enable type information?)", new Object[0]);
        }
        boolean zH = this.f76393g.h();
        boolean zJ = this.f76393g.j();
        if (!zH && !zJ) {
            return gVar2.c0(o(), L0(), gVar, "Throwable needs a default constructor, a single-String-arg constructor; or explicit @JsonCreator", new Object[0]);
        }
        int i11 = 0;
        Throwable th2 = null;
        Object[] objArr = null;
        Throwable[] thArr = null;
        while (!gVar.f2(com.fasterxml.jackson.core.i.END_OBJECT)) {
            String strU = gVar.u();
            uo.u uVarM = this.f76399m.m(strU);
            gVar.p2();
            if (uVarM != null) {
                if (th2 != null) {
                    uVarM.l(gVar, gVar2, th2);
                } else {
                    if (objArr == null) {
                        int size = this.f76399m.size();
                        objArr = new Object[size + size];
                    }
                    int i12 = i11 + 1;
                    objArr[i11] = uVarM;
                    i11 += 2;
                    objArr[i12] = uVarM.k(gVar, gVar2);
                }
            } else if ("message".equalsIgnoreCase(strU) && zH) {
                th2 = (Throwable) this.f76393g.v(gVar2, gVar.b2());
            } else {
                Set<String> set = this.f76402p;
                if (set != null && set.contains(strU)) {
                    gVar.w2();
                } else if ("suppressed".equalsIgnoreCase(strU)) {
                    thArr = (Throwable[]) gVar2.A0(gVar, Throwable[].class);
                } else if ("localizedMessage".equalsIgnoreCase(strU)) {
                    gVar.w2();
                } else {
                    uo.t tVar = this.f76401o;
                    if (tVar != null) {
                        tVar.g(gVar, gVar2, th2, strU);
                    } else {
                        Q0(gVar, gVar2, th2, strU);
                    }
                }
            }
            gVar.p2();
        }
        if (th2 == null) {
            th2 = zH ? (Throwable) this.f76393g.v(gVar2, null) : (Throwable) this.f76393g.y(gVar2);
        }
        if (objArr != null) {
            for (int i13 = 0; i13 < i11; i13 += 2) {
                ((uo.u) objArr[i13]).E(th2, objArr[i13 + 1]);
            }
        }
        if (thArr != null) {
            for (Throwable th3 : thArr) {
                th2.addSuppressed(th3);
            }
        }
        return th2;
    }

    @Override // uo.c, uo.d, ro.l
    public ro.l<Object> s(ip.s sVar) {
        return getClass() != l0.class ? this : new l0(this, sVar);
    }

    protected l0(uo.c cVar, ip.s sVar) {
        super(cVar, sVar);
    }
}
