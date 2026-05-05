package vo;

import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.BitSet;
import vo.x;

/* JADX INFO: compiled from: PropertyValueBuffer.java */
/* JADX INFO: loaded from: classes4.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.fasterxml.jackson.core.g f81484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ro.g f81485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final s f81486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final Object[] f81487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f81488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f81489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final BitSet f81490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected x f81491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Object f81492i;

    public y(com.fasterxml.jackson.core.g gVar, ro.g gVar2, int i11, s sVar) {
        this.f81484a = gVar;
        this.f81485b = gVar2;
        this.f81488e = i11;
        this.f81486c = sVar;
        this.f81487d = new Object[i11];
        if (i11 < 32) {
            this.f81490g = null;
        } else {
            this.f81490g = new BitSet();
        }
    }

    protected Object a(uo.u uVar) throws DatabindException {
        if (uVar.r() != null) {
            return this.f81485b.J(uVar.r(), uVar, null);
        }
        if (uVar.e()) {
            this.f81485b.G0(uVar, "Missing required creator property '%s' (index %d)", uVar.getName(), Integer.valueOf(uVar.p()));
        }
        if (this.f81485b.t0(ro.h.FAIL_ON_MISSING_CREATOR_PROPERTIES)) {
            this.f81485b.G0(uVar, "Missing creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES` enabled", uVar.getName(), Integer.valueOf(uVar.p()));
        }
        try {
            Object objB = uVar.t().b(this.f81485b);
            return objB != null ? objB : uVar.v().b(this.f81485b);
        } catch (DatabindException e11) {
            yo.k kVarA = uVar.a();
            if (kVarA != null) {
                e11.e(kVarA.k(), uVar.getName());
            }
            throw e11;
        }
    }

    public boolean b(uo.u uVar, Object obj) {
        int iP = uVar.p();
        this.f81487d[iP] = obj;
        BitSet bitSet = this.f81490g;
        if (bitSet == null) {
            int i11 = this.f81489f;
            int i12 = (1 << iP) | i11;
            if (i11 != i12) {
                this.f81489f = i12;
                int i13 = this.f81488e - 1;
                this.f81488e = i13;
                if (i13 <= 0) {
                    return this.f81486c == null || this.f81492i != null;
                }
            }
        } else if (!bitSet.get(iP)) {
            this.f81490g.set(iP);
            this.f81488e--;
        }
        return false;
    }

    public void c(uo.t tVar, String str, Object obj) {
        this.f81491h = new x.a(this.f81491h, obj, tVar, str);
    }

    public void d(Object obj, Object obj2) {
        this.f81491h = new x.b(this.f81491h, obj2, obj);
    }

    public void e(uo.u uVar, Object obj) {
        this.f81491h = new x.c(this.f81491h, obj, uVar);
    }

    protected x f() {
        return this.f81491h;
    }

    public Object[] g(uo.u[] uVarArr) throws JsonMappingException {
        if (this.f81488e > 0) {
            if (this.f81490g != null) {
                int length = this.f81487d.length;
                int i11 = 0;
                while (true) {
                    int iNextClearBit = this.f81490g.nextClearBit(i11);
                    if (iNextClearBit >= length) {
                        break;
                    }
                    this.f81487d[iNextClearBit] = a(uVarArr[iNextClearBit]);
                    i11 = iNextClearBit + 1;
                }
            } else {
                int i12 = this.f81489f;
                int length2 = this.f81487d.length;
                int i13 = 0;
                while (i13 < length2) {
                    if ((i12 & 1) == 0) {
                        this.f81487d[i13] = a(uVarArr[i13]);
                    }
                    i13++;
                    i12 >>= 1;
                }
            }
        }
        if (this.f81485b.t0(ro.h.FAIL_ON_NULL_CREATOR_PROPERTIES)) {
            for (int i14 = 0; i14 < uVarArr.length; i14++) {
                if (this.f81487d[i14] == null) {
                    uo.u uVar = uVarArr[i14];
                    this.f81485b.G0(uVar, "Null value for creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES` enabled", uVar.getName(), Integer.valueOf(uVarArr[i14].p()));
                }
            }
        }
        return this.f81487d;
    }

    public Object h(ro.g gVar, Object obj) throws IOException {
        s sVar = this.f81486c;
        if (sVar != null) {
            Object obj2 = this.f81492i;
            if (obj2 != null) {
                gVar.M(obj2, sVar.f81465c, sVar.f81466d).b(obj);
                uo.u uVar = this.f81486c.f81468f;
                if (uVar != null) {
                    return uVar.F(obj, this.f81492i);
                }
            } else {
                gVar.M0(sVar, obj);
            }
        }
        return obj;
    }

    public boolean i(String str) throws IOException {
        s sVar = this.f81486c;
        if (sVar == null || !str.equals(sVar.f81464b.c())) {
            return false;
        }
        this.f81492i = this.f81486c.f(this.f81484a, this.f81485b);
        return true;
    }
}
