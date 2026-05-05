package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: ObjectArrayDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
@so.b
public class x extends j<Object[]> implements uo.i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final boolean f84541i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final Class<?> f84542j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected ro.l<Object> f84543k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final bp.e f84544l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final Object[] f84545m;

    public x(ro.k kVar, ro.l<Object> lVar, bp.e eVar) {
        super(kVar, (uo.r) null, (Boolean) null);
        hp.a aVar = (hp.a) kVar;
        Class<?> clsQ = aVar.k().q();
        this.f84542j = clsQ;
        this.f84541i = clsQ == Object.class;
        this.f84543k = lVar;
        this.f84544l = eVar;
        this.f84545m = aVar.e0();
    }

    @Override // wo.j
    public ro.l<Object> T0() {
        return this.f84543k;
    }

    @Override // ro.l
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public Object[] e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        Object objE;
        int i11;
        if (!gVar.k2()) {
            return Z0(gVar, gVar2);
        }
        ip.v vVarX0 = gVar2.x0();
        Object[] objArrI = vVarX0.i();
        bp.e eVar = this.f84544l;
        int i12 = 0;
        while (true) {
            try {
                com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                    break;
                }
                try {
                    if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL) {
                        objE = eVar == null ? this.f84543k.e(gVar, gVar2) : this.f84543k.g(gVar, gVar2, eVar);
                    } else if (!this.f84429g) {
                        objE = this.f84428f.d(gVar2);
                    }
                    objArrI[i12] = objE;
                    i12 = i11;
                } catch (Exception e11) {
                    e = e11;
                    i12 = i11;
                    throw JsonMappingException.s(e, objArrI, vVarX0.d() + i12);
                }
                if (i12 >= objArrI.length) {
                    objArrI = vVarX0.c(objArrI);
                    i12 = 0;
                }
                i11 = i12 + 1;
            } catch (Exception e12) {
                e = e12;
            }
        }
        Object[] objArrF = this.f84541i ? vVarX0.f(objArrI, i12) : vVarX0.g(objArrI, i12, this.f84542j);
        gVar2.Q0(vVarX0);
        return objArrF;
    }

    @Override // ro.l
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public Object[] f(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Object[] objArr) throws IOException {
        Object objE;
        int i11;
        if (!gVar.k2()) {
            Object[] objArrZ0 = Z0(gVar, gVar2);
            if (objArrZ0 == null) {
                return objArr;
            }
            int length = objArr.length;
            Object[] objArr2 = new Object[objArrZ0.length + length];
            System.arraycopy(objArr, 0, objArr2, 0, length);
            System.arraycopy(objArrZ0, 0, objArr2, length, objArrZ0.length);
            return objArr2;
        }
        ip.v vVarX0 = gVar2.x0();
        int length2 = objArr.length;
        Object[] objArrJ = vVarX0.j(objArr, length2);
        bp.e eVar = this.f84544l;
        while (true) {
            try {
                com.fasterxml.jackson.core.i iVarP2 = gVar.p2();
                if (iVarP2 == com.fasterxml.jackson.core.i.END_ARRAY) {
                    break;
                }
                try {
                    if (iVarP2 != com.fasterxml.jackson.core.i.VALUE_NULL) {
                        objE = eVar == null ? this.f84543k.e(gVar, gVar2) : this.f84543k.g(gVar, gVar2, eVar);
                    } else if (!this.f84429g) {
                        objE = this.f84428f.d(gVar2);
                    }
                    objArrJ[length2] = objE;
                    length2 = i11;
                } catch (Exception e11) {
                    e = e11;
                    length2 = i11;
                    throw JsonMappingException.s(e, objArrJ, vVarX0.d() + length2);
                }
                if (length2 >= objArrJ.length) {
                    objArrJ = vVarX0.c(objArrJ);
                    length2 = 0;
                }
                i11 = length2 + 1;
            } catch (Exception e12) {
                e = e12;
            }
        }
        Object[] objArrF = this.f84541i ? vVarX0.f(objArrJ, length2) : vVarX0.g(objArrJ, length2, this.f84542j);
        gVar2.Q0(vVarX0);
        return objArrF;
    }

    protected Byte[] X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        byte[] bArrS = gVar.S(gVar2.R());
        Byte[] bArr = new Byte[bArrS.length];
        int length = bArrS.length;
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = Byte.valueOf(bArrS[i11]);
        }
        return bArr;
    }

    @Override // wo.c0, ro.l
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public Object[] g(com.fasterxml.jackson.core.g gVar, ro.g gVar2, bp.e eVar) throws IOException {
        return (Object[]) eVar.d(gVar, gVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.lang.Object[] Z0(com.fasterxml.jackson.core.g r10, ro.g r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wo.x.Z0(com.fasterxml.jackson.core.g, ro.g):java.lang.Object[]");
    }

    @Override // uo.i
    public ro.l<?> a(ro.g gVar, ro.d dVar) throws JsonMappingException {
        ro.l<?> lVar = this.f84543k;
        Boolean boolI0 = I0(gVar, dVar, this.f84427e.q(), k.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        ro.l<?> lVarG0 = G0(gVar, dVar, lVar);
        ro.k kVarK = this.f84427e.k();
        ro.l<?> lVarI = lVarG0 == null ? gVar.I(kVarK, dVar) : gVar.f0(lVarG0, dVar, kVarK);
        bp.e eVarG = this.f84544l;
        if (eVarG != null) {
            eVarG = eVarG.g(dVar);
        }
        return a1(eVarG, lVarI, E0(gVar, dVar, lVarI), boolI0);
    }

    public x a1(bp.e eVar, ro.l<?> lVar, uo.r rVar, Boolean bool) {
        return (Objects.equals(bool, this.f84430h) && rVar == this.f84428f && lVar == this.f84543k && eVar == this.f84544l) ? this : new x(this, lVar, eVar, rVar, bool);
    }

    @Override // wo.j, ro.l
    public ip.a j() {
        return ip.a.CONSTANT;
    }

    @Override // wo.j, ro.l
    public Object k(ro.g gVar) throws JsonMappingException {
        return this.f84545m;
    }

    @Override // ro.l
    public boolean p() {
        return this.f84543k == null && this.f84544l == null;
    }

    @Override // ro.l
    public hp.g q() {
        return hp.g.Array;
    }

    protected x(x xVar, ro.l<Object> lVar, bp.e eVar, uo.r rVar, Boolean bool) {
        super(xVar, rVar, bool);
        this.f84542j = xVar.f84542j;
        this.f84541i = xVar.f84541i;
        this.f84545m = xVar.f84545m;
        this.f84543k = lVar;
        this.f84544l = eVar;
    }
}
