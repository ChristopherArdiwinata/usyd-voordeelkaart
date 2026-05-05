package gp;

import com.fasterxml.jackson.databind.JsonMappingException;
import io.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: BeanSerializerBase.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends j0<Object> implements ep.i, ep.o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static final ro.w f32828k = new ro.w("#object-ref");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final ep.c[] f32829l = new ep.c[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ro.k f32830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ep.c[] f32831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ep.c[] f32832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final ep.a f32833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final Object f32834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final yo.k f32835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final fp.i f32836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final k.c f32837j;

    /* JADX INFO: compiled from: BeanSerializerBase.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32838a;

        static {
            int[] iArr = new int[k.c.values().length];
            f32838a = iArr;
            try {
                iArr[k.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32838a[k.c.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32838a[k.c.NUMBER_INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected d(ro.k kVar, ep.e eVar, ep.c[] cVarArr, ep.c[] cVarArr2) {
        super(kVar);
        this.f32830c = kVar;
        this.f32831d = cVarArr;
        this.f32832e = cVarArr2;
        if (eVar == null) {
            this.f32835h = null;
            this.f32833f = null;
            this.f32834g = null;
            this.f32836i = null;
            this.f32837j = null;
            return;
        }
        this.f32835h = eVar.h();
        this.f32833f = eVar.c();
        this.f32834g = eVar.e();
        this.f32836i = eVar.f();
        this.f32837j = eVar.d().g(null).i();
    }

    private static final ep.c[] C(ep.c[] cVarArr, ip.s sVar) {
        if (cVarArr == null || cVarArr.length == 0 || sVar == null || sVar == ip.s.f39951a) {
            return cVarArr;
        }
        int length = cVarArr.length;
        ep.c[] cVarArr2 = new ep.c[length];
        for (int i11 = 0; i11 < length; i11++) {
            ep.c cVar = cVarArr[i11];
            if (cVar != null) {
                cVarArr2[i11] = cVar.t(sVar);
            }
        }
        return cVarArr2;
    }

    protected abstract d A();

    protected ro.o<Object> B(ro.a0 a0Var, ep.c cVar) throws JsonMappingException {
        yo.k kVarA;
        Object objW;
        ro.b bVarX = a0Var.X();
        if (bVarX == null || (kVarA = cVar.a()) == null || (objW = bVarX.W(kVarA)) == null) {
            return null;
        }
        ip.j<Object, Object> jVarJ = a0Var.j(cVar.a(), objW);
        ro.k kVarA2 = jVarJ.a(a0Var.l());
        return new e0(jVarJ, kVarA2, kVarA2.J() ? null : a0Var.V(kVarA2, cVar));
    }

    protected void D(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        ep.c[] cVarArr = (this.f32832e == null || a0Var.W() == null) ? this.f32831d : this.f32832e;
        int i11 = 0;
        try {
            int length = cVarArr.length;
            while (i11 < length) {
                ep.c cVar = cVarArr[i11];
                if (cVar != null) {
                    cVar.v(obj, eVar, a0Var);
                }
                i11++;
            }
            ep.a aVar = this.f32833f;
            if (aVar != null) {
                aVar.c(obj, eVar, a0Var);
            }
        } catch (Exception e11) {
            u(a0Var, e11, obj, i11 != cVarArr.length ? cVarArr[i11].getName() : "[anySetter]");
        } catch (StackOverflowError e12) {
            JsonMappingException jsonMappingException = new JsonMappingException(eVar, "Infinite recursion (StackOverflowError)", e12);
            jsonMappingException.e(obj, i11 != cVarArr.length ? cVarArr[i11].getName() : "[anySetter]");
            throw jsonMappingException;
        }
    }

    protected void E(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
        ep.c[] cVarArr = (this.f32832e == null || a0Var.W() == null) ? this.f32831d : this.f32832e;
        ep.m mVarR = r(a0Var, this.f32834g, obj);
        if (mVarR == null) {
            D(obj, eVar, a0Var);
            return;
        }
        int i11 = 0;
        try {
            int length = cVarArr.length;
            while (i11 < length) {
                ep.c cVar = cVarArr[i11];
                if (cVar != null) {
                    mVarR.a(obj, eVar, a0Var, cVar);
                }
                i11++;
            }
            ep.a aVar = this.f32833f;
            if (aVar != null) {
                aVar.b(obj, eVar, a0Var, mVarR);
            }
        } catch (Exception e11) {
            u(a0Var, e11, obj, i11 != cVarArr.length ? cVarArr[i11].getName() : "[anySetter]");
        } catch (StackOverflowError e12) {
            JsonMappingException jsonMappingException = new JsonMappingException(eVar, "Infinite recursion (StackOverflowError)", e12);
            jsonMappingException.e(obj, i11 != cVarArr.length ? cVarArr[i11].getName() : "[anySetter]");
            throw jsonMappingException;
        }
    }

    protected abstract d F(Set<String> set, Set<String> set2);

    public abstract d G(Object obj);

    public abstract d H(fp.i iVar);

    protected abstract d I(ep.c[] cVarArr, ep.c[] cVarArr2);

    @Override // ep.i
    public ro.o<?> a(ro.a0 a0Var, ro.d dVar) throws JsonMappingException {
        k.c cVarI;
        Object objQ;
        Set<String> setE;
        Set<String> setH;
        int i11;
        d dVarG;
        fp.i iVarC;
        ep.c cVar;
        Object obj;
        yo.e0 e0VarE;
        ro.b bVarX = a0Var.X();
        ep.c[] cVarArr = null;
        yo.k kVarA = (dVar == null || bVarX == null) ? null : dVar.a();
        ro.y yVarK = a0Var.k();
        k.d dVarP = p(a0Var, dVar, this.f32859a);
        if (dVarP == null || !dVarP.n()) {
            cVarI = null;
        } else {
            cVarI = dVarP.i();
            if (cVarI != k.c.ANY && cVarI != this.f32837j) {
                if (this.f32830c.G()) {
                    int i12 = a.f32838a[cVarI.ordinal()];
                    if (i12 == 1 || i12 == 2 || i12 == 3) {
                        return a0Var.i0(m.y(this.f32830c.q(), a0Var.k(), yVarK.C(this.f32830c), dVarP), dVar);
                    }
                } else if (cVarI == k.c.NATURAL && ((!this.f32830c.K() || !Map.class.isAssignableFrom(this.f32859a)) && Map.Entry.class.isAssignableFrom(this.f32859a))) {
                    ro.k kVarI = this.f32830c.i(Map.Entry.class);
                    return a0Var.i0(new fp.h(this.f32830c, kVarI.h(0), kVarI.h(1), false, null, dVar), dVar);
                }
            }
        }
        fp.i iVarA = this.f32836i;
        if (kVarA != null) {
            setH = bVarX.M(yVarK, kVarA).h();
            setE = bVarX.P(yVarK, kVarA).e();
            yo.e0 e0VarD = bVarX.D(kVarA);
            if (e0VarD == null) {
                if (iVarA != null && (e0VarE = bVarX.E(kVarA, null)) != null) {
                    iVarA = this.f32836i.b(e0VarE.b());
                }
                i11 = 0;
            } else {
                yo.e0 e0VarE2 = bVarX.E(kVarA, e0VarD);
                Class<? extends io.k0<?>> clsC = e0VarE2.c();
                ro.k kVar = a0Var.l().L(a0Var.i(clsC), io.k0.class)[0];
                if (clsC == io.n0.class) {
                    String strC = e0VarE2.d().c();
                    int length = this.f32831d.length;
                    i11 = 0;
                    while (true) {
                        if (i11 == length) {
                            a0Var.q(this.f32830c, String.format("Invalid Object Id definition for %s: cannot find property with name %s", ip.h.Y(c()), ip.h.V(strC)));
                        }
                        cVar = this.f32831d[i11];
                        if (strC.equals(cVar.getName())) {
                            break;
                        }
                        i11++;
                    }
                    iVarA = fp.i.a(cVar.getType(), null, new fp.j(e0VarE2, cVar), e0VarE2.b());
                } else {
                    iVarA = fp.i.a(kVar, e0VarE2.d(), a0Var.n(kVarA, e0VarE2), e0VarE2.b());
                    i11 = 0;
                }
            }
            objQ = bVarX.q(kVarA);
            if (objQ == null || ((obj = this.f32834g) != null && objQ.equals(obj))) {
                objQ = null;
            }
        } else {
            objQ = null;
            setE = null;
            setH = null;
            i11 = 0;
        }
        if (i11 > 0) {
            ep.c[] cVarArr2 = this.f32831d;
            ep.c[] cVarArr3 = (ep.c[]) Arrays.copyOf(cVarArr2, cVarArr2.length);
            ep.c cVar2 = cVarArr3[i11];
            System.arraycopy(cVarArr3, 0, cVarArr3, 1, i11);
            cVarArr3[0] = cVar2;
            ep.c[] cVarArr4 = this.f32832e;
            if (cVarArr4 != null) {
                cVarArr = (ep.c[]) Arrays.copyOf(cVarArr4, cVarArr4.length);
                ep.c cVar3 = cVarArr[i11];
                System.arraycopy(cVarArr, 0, cVarArr, 1, i11);
                cVarArr[0] = cVar3;
            }
            dVarG = I(cVarArr3, cVarArr);
        } else {
            dVarG = this;
        }
        if (iVarA != null && (iVarC = iVarA.c(a0Var.V(iVarA.f30581a, dVar))) != this.f32836i) {
            dVarG = dVarG.H(iVarC);
        }
        if ((setH != null && !setH.isEmpty()) || setE != null) {
            dVarG = dVarG.F(setH, setE);
        }
        if (objQ != null) {
            dVarG = dVarG.G(objQ);
        }
        if (cVarI == null) {
            cVarI = this.f32837j;
        }
        return cVarI == k.c.ARRAY ? dVarG.A() : dVarG;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    @Override // ep.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(ro.a0 r8) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r7 = this;
            ep.c[] r0 = r7.f32832e
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto L8
        L7:
            int r0 = r0.length
        L8:
            ep.c[] r2 = r7.f32831d
            int r2 = r2.length
        Lb:
            if (r1 >= r2) goto L93
            ep.c[] r3 = r7.f32831d
            r3 = r3[r1]
            boolean r4 = r3.B()
            if (r4 != 0) goto L31
            boolean r4 = r3.r()
            if (r4 != 0) goto L31
            ro.o r4 = r8.M(r3)
            if (r4 == 0) goto L31
            r3.j(r4)
            if (r1 >= r0) goto L31
            ep.c[] r5 = r7.f32832e
            r5 = r5[r1]
            if (r5 == 0) goto L31
            r5.j(r4)
        L31:
            boolean r4 = r3.s()
            if (r4 == 0) goto L38
            goto L8f
        L38:
            ro.o r4 = r7.B(r8, r3)
            if (r4 != 0) goto L80
            ro.k r4 = r3.o()
            if (r4 != 0) goto L5e
            ro.k r4 = r3.getType()
            boolean r5 = r4.H()
            if (r5 != 0) goto L5e
            boolean r5 = r4.E()
            if (r5 != 0) goto L5a
            int r5 = r4.g()
            if (r5 <= 0) goto L8f
        L5a:
            r3.z(r4)
            goto L8f
        L5e:
            ro.o r5 = r8.V(r4, r3)
            boolean r6 = r4.E()
            if (r6 == 0) goto L7f
            ro.k r4 = r4.k()
            java.lang.Object r4 = r4.t()
            bp.h r4 = (bp.h) r4
            if (r4 == 0) goto L7f
            boolean r6 = r5 instanceof ep.h
            if (r6 == 0) goto L7f
            ep.h r5 = (ep.h) r5
            ep.h r4 = r5.x(r4)
            goto L80
        L7f:
            r4 = r5
        L80:
            if (r1 >= r0) goto L8c
            ep.c[] r5 = r7.f32832e
            r5 = r5[r1]
            if (r5 == 0) goto L8c
            r5.k(r4)
            goto L8f
        L8c:
            r3.k(r4)
        L8f:
            int r1 = r1 + 1
            goto Lb
        L93:
            ep.a r0 = r7.f32833f
            if (r0 == 0) goto L9a
            r0.d(r8)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gp.d.b(ro.a0):void");
    }

    @Override // ro.o
    public void g(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        if (this.f32836i != null) {
            x(obj, eVar, a0Var, hVar);
            return;
        }
        po.b bVarZ = z(hVar, obj, com.fasterxml.jackson.core.i.START_OBJECT);
        hVar.g(eVar, bVarZ);
        eVar.i0(obj);
        if (this.f32834g != null) {
            E(obj, eVar, a0Var);
        } else {
            D(obj, eVar, a0Var);
        }
        hVar.h(eVar, bVarZ);
    }

    @Override // ro.o
    public boolean i() {
        return this.f32836i != null;
    }

    protected void v(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar, fp.u uVar) throws IOException {
        fp.i iVar = this.f32836i;
        po.b bVarZ = z(hVar, obj, com.fasterxml.jackson.core.i.START_OBJECT);
        hVar.g(eVar, bVarZ);
        eVar.i0(obj);
        uVar.b(eVar, a0Var, iVar);
        if (this.f32834g != null) {
            E(obj, eVar, a0Var);
        } else {
            D(obj, eVar, a0Var);
        }
        hVar.h(eVar, bVarZ);
    }

    protected final void x(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, bp.h hVar) throws IOException {
        fp.i iVar = this.f32836i;
        fp.u uVarN = a0Var.N(obj, iVar.f30583c);
        if (uVarN.c(eVar, a0Var, iVar)) {
            return;
        }
        Object objA = uVarN.a(obj);
        if (iVar.f30585e) {
            iVar.f30584d.f(objA, eVar, a0Var);
        } else {
            v(obj, eVar, a0Var, hVar, uVarN);
        }
    }

    protected final void y(Object obj, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var, boolean z11) throws IOException {
        fp.i iVar = this.f32836i;
        fp.u uVarN = a0Var.N(obj, iVar.f30583c);
        if (uVarN.c(eVar, a0Var, iVar)) {
            return;
        }
        Object objA = uVarN.a(obj);
        if (iVar.f30585e) {
            iVar.f30584d.f(objA, eVar, a0Var);
            return;
        }
        if (z11) {
            eVar.s2(obj);
        }
        uVarN.b(eVar, a0Var, iVar);
        if (this.f32834g != null) {
            E(obj, eVar, a0Var);
        } else {
            D(obj, eVar, a0Var);
        }
        if (z11) {
            eVar.R1();
        }
    }

    protected final po.b z(bp.h hVar, Object obj, com.fasterxml.jackson.core.i iVar) {
        yo.k kVar = this.f32835h;
        if (kVar == null) {
            return hVar.d(obj, iVar);
        }
        Object objN = kVar.n(obj);
        if (objN == null) {
            objN = "";
        }
        return hVar.e(obj, iVar, objN);
    }

    protected d(d dVar, ep.c[] cVarArr, ep.c[] cVarArr2) {
        super(dVar.f32859a);
        this.f32830c = dVar.f32830c;
        this.f32831d = cVarArr;
        this.f32832e = cVarArr2;
        this.f32835h = dVar.f32835h;
        this.f32833f = dVar.f32833f;
        this.f32836i = dVar.f32836i;
        this.f32834g = dVar.f32834g;
        this.f32837j = dVar.f32837j;
    }

    protected d(d dVar, fp.i iVar) {
        this(dVar, iVar, dVar.f32834g);
    }

    protected d(d dVar, fp.i iVar, Object obj) {
        super(dVar.f32859a);
        this.f32830c = dVar.f32830c;
        this.f32831d = dVar.f32831d;
        this.f32832e = dVar.f32832e;
        this.f32835h = dVar.f32835h;
        this.f32833f = dVar.f32833f;
        this.f32836i = iVar;
        this.f32834g = obj;
        this.f32837j = dVar.f32837j;
    }

    protected d(d dVar, Set<String> set, Set<String> set2) {
        super(dVar.f32859a);
        this.f32830c = dVar.f32830c;
        ep.c[] cVarArr = dVar.f32831d;
        ep.c[] cVarArr2 = dVar.f32832e;
        int length = cVarArr.length;
        ArrayList arrayList = new ArrayList(length);
        ArrayList arrayList2 = cVarArr2 == null ? null : new ArrayList(length);
        for (int i11 = 0; i11 < length; i11++) {
            ep.c cVar = cVarArr[i11];
            if (!ip.o.c(cVar.getName(), set, set2)) {
                arrayList.add(cVar);
                if (cVarArr2 != null) {
                    arrayList2.add(cVarArr2[i11]);
                }
            }
        }
        this.f32831d = (ep.c[]) arrayList.toArray(new ep.c[arrayList.size()]);
        this.f32832e = arrayList2 != null ? (ep.c[]) arrayList2.toArray(new ep.c[arrayList2.size()]) : null;
        this.f32835h = dVar.f32835h;
        this.f32833f = dVar.f32833f;
        this.f32836i = dVar.f32836i;
        this.f32834g = dVar.f32834g;
        this.f32837j = dVar.f32837j;
    }

    protected d(d dVar, ip.s sVar) {
        this(dVar, C(dVar.f32831d, sVar), C(dVar.f32832e, sVar));
    }
}
