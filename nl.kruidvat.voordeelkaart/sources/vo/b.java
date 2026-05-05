package vo;

import java.io.IOException;
import java.util.Set;

/* JADX INFO: compiled from: BeanAsArrayDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public class b extends uo.d {
    protected final uo.d F;
    protected final uo.u[] H;

    public b(uo.d dVar, uo.u[] uVarArr) {
        super(dVar);
        this.F = dVar;
        this.H = uVarArr;
    }

    @Override // uo.d
    public uo.d A1(Set<String> set, Set<String> set2) {
        return new b(this.F.A1(set, set2), this.H);
    }

    @Override // uo.d
    public uo.d B1(boolean z11) {
        return new b(this.F.B1(z11), this.H);
    }

    @Override // uo.d
    public uo.d C1(s sVar) {
        return new b(this.F.C1(sVar), this.H);
    }

    protected Object F1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return gVar2.j0(N0(gVar2), gVar.z(), gVar, "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array", ip.h.G(this.f76391e), gVar.z());
    }

    protected Object G1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (this.f76397k) {
            return n1(gVar, gVar2);
        }
        Object objY = this.f76393g.y(gVar2);
        gVar.u2(objY);
        if (this.f76400n != null) {
            x1(gVar2, objY);
        }
        Class<?> clsO = this.f76405x ? gVar2.O() : null;
        uo.u[] uVarArr = this.H;
        int length = uVarArr.length;
        int i11 = 0;
        while (true) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.END_ARRAY;
            if (iVarP2 == iVar) {
                break;
            }
            if (i11 == length) {
                if (!this.f76404r) {
                    gVar2.P0(this, iVar, "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                do {
                    gVar.w2();
                } while (gVar.p2() != com.fasterxml.jackson.core.i.END_ARRAY);
            } else {
                uo.u uVar = uVarArr[i11];
                i11++;
                if (uVar == null || !(clsO == null || uVar.J(clsO))) {
                    gVar.w2();
                } else {
                    try {
                        uVar.l(gVar, gVar2, objY);
                    } catch (Exception e11) {
                        D1(e11, objY, uVar.getName(), gVar2);
                    }
                }
            }
        }
        return objY;
    }

    @Override // uo.d
    protected final Object V0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        v vVar = this.f76396j;
        y yVarE = vVar.e(gVar, gVar2, this.D);
        uo.u[] uVarArr = this.H;
        int length = uVarArr.length;
        Class<?> clsO = this.f76405x ? gVar2.O() : null;
        int i11 = 0;
        Object objA = null;
        while (gVar.p2() != com.fasterxml.jackson.core.i.END_ARRAY) {
            uo.u uVar = i11 < length ? uVarArr[i11] : null;
            if (uVar == null) {
                gVar.w2();
            } else if (clsO != null && !uVar.J(clsO)) {
                gVar.w2();
            } else if (objA != null) {
                try {
                    uVar.l(gVar, gVar2, objA);
                } catch (Exception e11) {
                    D1(e11, objA, uVar.getName(), gVar2);
                }
            } else {
                String name = uVar.getName();
                uo.u uVarD = vVar.d(name);
                if (!yVarE.i(name) || uVarD != null) {
                    if (uVarD == null) {
                        yVarE.e(uVar, uVar.k(gVar, gVar2));
                    } else if (yVarE.b(uVarD, uVarD.k(gVar, gVar2))) {
                        try {
                            objA = vVar.a(gVar2, yVarE);
                            gVar.u2(objA);
                            if (objA.getClass() != this.f76391e.q()) {
                                ro.k kVar = this.f76391e;
                                gVar2.q(kVar, String.format("Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type %s, actual type %s", ip.h.G(kVar), ip.h.y(objA)));
                            }
                        } catch (Exception e12) {
                            D1(e12, this.f76391e.q(), name, gVar2);
                        }
                    }
                }
            }
            i11++;
        }
        if (objA != null) {
            return objA;
        }
        try {
            return vVar.a(gVar2, yVarE);
        } catch (Exception e13) {
            return E1(e13, gVar2);
        }
    }

    @Override // ro.l
    public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        if (!gVar.k2()) {
            return F1(gVar, gVar2);
        }
        if (!this.f76398l) {
            return G1(gVar, gVar2);
        }
        Object objY = this.f76393g.y(gVar2);
        gVar.u2(objY);
        uo.u[] uVarArr = this.H;
        int length = uVarArr.length;
        int i11 = 0;
        while (true) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.END_ARRAY;
            if (iVarP2 == iVar) {
                break;
            }
            if (i11 == length) {
                if (!this.f76404r && gVar2.t0(ro.h.FAIL_ON_UNKNOWN_PROPERTIES)) {
                    gVar2.P0(this, iVar, "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                do {
                    gVar.w2();
                } while (gVar.p2() != com.fasterxml.jackson.core.i.END_ARRAY);
            } else {
                uo.u uVar = uVarArr[i11];
                if (uVar != null) {
                    try {
                        uVar.l(gVar, gVar2, objY);
                    } catch (Exception e11) {
                        D1(e11, objY, uVar.getName(), gVar2);
                    }
                } else {
                    gVar.w2();
                }
                i11++;
            }
        }
        return objY;
    }

    @Override // ro.l
    public Object f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object obj) throws IOException {
        gVar.u2(obj);
        if (!gVar.k2()) {
            return F1(gVar, gVar2);
        }
        if (this.f76400n != null) {
            x1(gVar2, obj);
        }
        uo.u[] uVarArr = this.H;
        int length = uVarArr.length;
        int i11 = 0;
        while (true) {
            com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
            com.fasterxml.jackson.core.i iVar = com.fasterxml.jackson.core.i.END_ARRAY;
            if (iVarP2 == iVar) {
                break;
            }
            if (i11 == length) {
                if (!this.f76404r && gVar2.t0(ro.h.FAIL_ON_UNKNOWN_PROPERTIES)) {
                    gVar2.P0(this, iVar, "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                do {
                    gVar.w2();
                } while (gVar.p2() != com.fasterxml.jackson.core.i.END_ARRAY);
            } else {
                uo.u uVar = uVarArr[i11];
                if (uVar != null) {
                    try {
                        uVar.l(gVar, gVar2, obj);
                    } catch (Exception e11) {
                        D1(e11, obj, uVar.getName(), gVar2);
                    }
                } else {
                    gVar.w2();
                }
                i11++;
            }
        }
        return obj;
    }

    @Override // uo.d
    public Object l1(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        return F1(gVar, gVar2);
    }

    @Override // uo.d, ro.l
    public ro.l<Object> s(ip.s sVar) {
        return this.F.s(sVar);
    }

    @Override // uo.d
    public uo.d z1(c cVar) {
        return new b(this.F.z1(cVar), this.H);
    }

    @Override // uo.d
    protected uo.d g1() {
        return this;
    }
}
