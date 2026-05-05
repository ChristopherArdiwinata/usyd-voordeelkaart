package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: StringArrayDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public final class i0 extends c0<String[]> implements uo.i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[] f84421i = new String[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i0 f84422j = new i0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ro.l<String> f84423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final uo.r f84424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final Boolean f84425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final boolean f84426h;

    public i0() {
        this(null, null, null);
    }

    private final String[] W0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        i0 i0Var;
        com.fasterxml.jackson.core.g gVar3;
        ro.g gVar4;
        String strY0;
        Boolean bool = this.f84425g;
        if (bool != Boolean.TRUE && (bool != null || !gVar2.t0(ro.h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            return gVar.f2(com.fasterxml.jackson.core.i.VALUE_STRING) ? N(gVar, gVar2) : (String[]) gVar2.g0(this.f84370a, gVar);
        }
        if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_NULL)) {
            strY0 = (String) this.f84424f.d(gVar2);
        } else if (gVar.f2(com.fasterxml.jackson.core.i.VALUE_STRING)) {
            String strR1 = gVar.R1();
            if (strR1.isEmpty()) {
                to.b bVarG = gVar2.G(q(), o(), to.e.EmptyString);
                if (bVarG != to.b.Fail) {
                    return (String[]) M(gVar, gVar2, bVarG, o(), "empty String (\"\")");
                }
                i0Var = this;
                gVar3 = gVar;
                gVar4 = gVar2;
                strY0 = y0(gVar3, gVar4, i0Var.f84424f);
            } else {
                gVar3 = gVar;
                gVar4 = gVar2;
                if (c0.V(strR1)) {
                    hp.g gVarQ = q();
                    Class<?> clsO = o();
                    to.b bVar = to.b.Fail;
                    to.b bVarH = gVar4.H(gVarQ, clsO, bVar);
                    if (bVarH != bVar) {
                        return (String[]) M(gVar3, gVar4, bVarH, o(), "blank String (all whitespace)");
                    }
                }
                i0Var = this;
                strY0 = y0(gVar3, gVar4, i0Var.f84424f);
            }
        } else {
            i0Var = this;
            gVar3 = gVar;
            gVar4 = gVar2;
            strY0 = y0(gVar3, gVar4, i0Var.f84424f);
        }
        return new String[]{strY0};
    }

    protected final String[] T0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, String[] strArr) throws IOException {
        int length;
        Object[] objArrJ;
        String strE;
        int i11;
        ip.v vVarX0 = gVar2.x0();
        if (strArr == null) {
            objArrJ = vVarX0.i();
            length = 0;
        } else {
            length = strArr.length;
            objArrJ = vVarX0.j(strArr, length);
        }
        ro.l<String> lVar = this.f84423e;
        while (true) {
            try {
            } catch (Exception e11) {
                e = e11;
            }
            try {
                if (gVar.o2() == null) {
                    com.fasterxml.jackson.core.i iVarZ = gVar.z();
                    if (iVarZ == com.fasterxml.jackson.core.i.END_ARRAY) {
                        String[] strArr2 = (String[]) vVarX0.g(objArrJ, length, String.class);
                        gVar2.Q0(vVarX0);
                        return strArr2;
                    }
                    if (iVarZ != com.fasterxml.jackson.core.i.VALUE_NULL) {
                        strE = lVar.e(gVar, gVar2);
                    } else if (!this.f84426h) {
                        strE = (String) this.f84424f.d(gVar2);
                    }
                } else {
                    strE = lVar.e(gVar, gVar2);
                }
                objArrJ[length] = strE;
                length = i11;
            } catch (Exception e12) {
                e = e12;
                length = i11;
                throw JsonMappingException.s(e, String.class, length);
            }
            if (length >= objArrJ.length) {
                objArrJ = vVarX0.c(objArrJ);
                length = 0;
            }
            i11 = length + 1;
        }
    }

    @Override // ro.l
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public String[] e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String strO2;
        int i11;
        if (!gVar.k2()) {
            return W0(gVar, gVar2);
        }
        if (this.f84423e != null) {
            return T0(gVar, gVar2, null);
        }
        ip.v vVarX0 = gVar2.x0();
        Object[] objArrI = vVarX0.i();
        int i12 = 0;
        while (true) {
            try {
                strO2 = gVar.o2();
            } catch (Exception e11) {
                e = e11;
            }
            try {
                if (strO2 == null) {
                    com.fasterxml.jackson.core.i iVarZ = gVar.z();
                    if (iVarZ == com.fasterxml.jackson.core.i.END_ARRAY) {
                        String[] strArr = (String[]) vVarX0.g(objArrI, i12, String.class);
                        gVar2.Q0(vVarX0);
                        return strArr;
                    }
                    if (iVarZ != com.fasterxml.jackson.core.i.VALUE_NULL) {
                        strO2 = y0(gVar, gVar2, this.f84424f);
                    } else if (!this.f84426h) {
                        strO2 = (String) this.f84424f.d(gVar2);
                    }
                }
                objArrI[i12] = strO2;
                i12 = i11;
            } catch (Exception e12) {
                e = e12;
                i12 = i11;
                throw JsonMappingException.s(e, objArrI, vVarX0.d() + i12);
            }
            if (i12 >= objArrI.length) {
                objArrI = vVarX0.c(objArrI);
                i12 = 0;
            }
            i11 = i12 + 1;
        }
    }

    @Override // ro.l
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public String[] f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, String[] strArr) throws IOException {
        String strO2;
        if (!gVar.k2()) {
            String[] strArrW0 = W0(gVar, gVar2);
            if (strArrW0 == null) {
                return strArr;
            }
            int length = strArr.length;
            String[] strArr2 = new String[strArrW0.length + length];
            System.arraycopy(strArr, 0, strArr2, 0, length);
            System.arraycopy(strArrW0, 0, strArr2, length, strArrW0.length);
            return strArr2;
        }
        if (this.f84423e != null) {
            return T0(gVar, gVar2, strArr);
        }
        ip.v vVarX0 = gVar2.x0();
        int length2 = strArr.length;
        Object[] objArrJ = vVarX0.j(strArr, length2);
        while (true) {
            try {
                strO2 = gVar.o2();
            } catch (Exception e11) {
                e = e11;
            }
            if (strO2 == null) {
                com.fasterxml.jackson.core.i iVarZ = gVar.z();
                if (iVarZ == com.fasterxml.jackson.core.i.END_ARRAY) {
                    String[] strArr3 = (String[]) vVarX0.g(objArrJ, length2, String.class);
                    gVar2.Q0(vVarX0);
                    return strArr3;
                }
                if (iVarZ != com.fasterxml.jackson.core.i.VALUE_NULL) {
                    strO2 = y0(gVar, gVar2, this.f84424f);
                } else {
                    if (this.f84426h) {
                        return f84421i;
                    }
                    strO2 = (String) this.f84424f.d(gVar2);
                }
                throw JsonMappingException.s(e, objArrJ, vVarX0.d() + length2);
            }
            if (length2 >= objArrJ.length) {
                objArrJ = vVarX0.c(objArrJ);
                length2 = 0;
            }
            int i11 = length2 + 1;
            try {
                objArrJ[length2] = strO2;
                length2 = i11;
            } catch (Exception e12) {
                e = e12;
                length2 = i11;
            }
        }
    }

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        ro.l<?> lVarG0 = G0(gVar, dVar, this.f84423e);
        ro.k kVarC = gVar.C(String.class);
        ro.l<?> lVarI = lVarG0 == null ? gVar.I(kVarC, dVar) : gVar.f0(lVarG0, dVar, kVarC);
        Boolean boolI0 = I0(gVar, dVar, String[].class, k.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        uo.r rVarE0 = E0(gVar, dVar, lVarI);
        if (lVarI != null && R0(lVarI)) {
            lVarI = null;
        }
        return (this.f84423e == lVarI && Objects.equals(this.f84425g, boolI0) && this.f84424f == rVarE0) ? this : new i0(lVarI, rVarE0, boolI0);
    }

    @Override // wo.c0, ro.l
    public Object g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return eVar.d(gVar, gVar2);
    }

    @Override // ro.l
    public ip.a j() {
        return ip.a.CONSTANT;
    }

    @Override // ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        return f84421i;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Array;
    }

    @Override // ro.l
    public Boolean r(ro.f fVar) {
        return Boolean.TRUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected i0(ro.l<?> lVar, uo.r rVar, Boolean bool) {
        super((Class<?>) String[].class);
        this.f84423e = lVar;
        this.f84424f = rVar;
        this.f84425g = bool;
        this.f84426h = vo.q.c(rVar);
    }
}
