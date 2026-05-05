package s40;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import k60.g2;
import k60.i2;
import k60.p2;
import p40.a;
import p40.a1;
import p40.b;
import p40.b1;
import p40.g1;
import p40.l1;
import p40.s1;
import p40.y0;
import p40.z0;

/* JADX INFO: compiled from: PropertyDescriptorImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class k0 extends x0 implements y0 {
    private b1 A;
    private b1 B;
    private List<l1> C;
    private l0 D;
    private a1 E;
    private boolean F;
    private p40.w H;
    private p40.w L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p40.e0 f67169i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p40.u f67170j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Collection<? extends y0> f67171k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final y0 f67172l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final b.a f67173m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f67174n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f67175o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f67176p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f67177q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f67178r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f67179x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<b1> f67180y;

    /* JADX INFO: compiled from: PropertyDescriptorImpl.java */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p40.m f67181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p40.e0 f67182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p40.u f67183c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private b.a f67186f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private b1 f67189i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private t50.f f67191k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private k60.t0 f67192l;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private y0 f67184d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f67185e = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private g2 f67187g = g2.f43190b;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f67188h = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List<l1> f67190j = null;

        public a() {
            this.f67181a = k0.this.b();
            this.f67182b = k0.this.q();
            this.f67183c = k0.this.getVisibility();
            this.f67186f = k0.this.getKind();
            this.f67189i = k0.this.A;
            this.f67191k = k0.this.getName();
            this.f67192l = k0.this.getType();
        }

        private static /* synthetic */ void a(int i11) {
            String str = (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 5 || i11 == 7 || i11 == 9 || i11 == 11 || i11 == 19 || i11 == 13 || i11 == 14 || i11 == 16 || i11 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i11 == 1 || i11 == 2 || i11 == 3 || i11 == 5 || i11 == 7 || i11 == 9 || i11 == 11 || i11 == 19 || i11 == 13 || i11 == 14 || i11 == 16 || i11 == 17) ? 2 : 3];
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "type";
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = "name";
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i11 == 1) {
                objArr[1] = "setOwner";
            } else if (i11 == 2) {
                objArr[1] = "setOriginal";
            } else if (i11 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i11 == 5) {
                objArr[1] = "setReturnType";
            } else if (i11 == 7) {
                objArr[1] = "setModality";
            } else if (i11 == 9) {
                objArr[1] = "setVisibility";
            } else if (i11 == 11) {
                objArr[1] = "setKind";
            } else if (i11 == 19) {
                objArr[1] = "setName";
            } else if (i11 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i11 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i11 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i11 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 5 && i11 != 7 && i11 != 9 && i11 != 11 && i11 != 19 && i11 != 13 && i11 != 14 && i11 != 16 && i11 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public y0 n() {
            return k0.this.P0(this);
        }

        z0 o() {
            y0 y0Var = this.f67184d;
            if (y0Var == null) {
                return null;
            }
            return y0Var.getGetter();
        }

        a1 p() {
            y0 y0Var = this.f67184d;
            if (y0Var == null) {
                return null;
            }
            return y0Var.getSetter();
        }

        public a q(boolean z11) {
            this.f67188h = z11;
            return this;
        }

        public a r(b.a aVar) {
            if (aVar == null) {
                a(10);
            }
            this.f67186f = aVar;
            return this;
        }

        public a s(p40.e0 e0Var) {
            if (e0Var == null) {
                a(6);
            }
            this.f67182b = e0Var;
            return this;
        }

        public a t(p40.b bVar) {
            this.f67184d = (y0) bVar;
            return this;
        }

        public a u(p40.m mVar) {
            if (mVar == null) {
                a(0);
            }
            this.f67181a = mVar;
            return this;
        }

        public a v(g2 g2Var) {
            if (g2Var == null) {
                a(15);
            }
            this.f67187g = g2Var;
            return this;
        }

        public a w(p40.u uVar) {
            if (uVar == null) {
                a(8);
            }
            this.f67183c = uVar;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected k0(p40.m mVar, y0 y0Var, q40.h hVar, p40.e0 e0Var, p40.u uVar, boolean z11, t50.f fVar, b.a aVar, g1 g1Var, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        super(mVar, hVar, fVar, null, z11, g1Var);
        if (mVar == null) {
            e0(0);
        }
        if (hVar == null) {
            e0(1);
        }
        if (e0Var == null) {
            e0(2);
        }
        if (uVar == null) {
            e0(3);
        }
        if (fVar == null) {
            e0(4);
        }
        if (aVar == null) {
            e0(5);
        }
        if (g1Var == null) {
            e0(6);
        }
        this.f67171k = null;
        this.f67180y = Collections.EMPTY_LIST;
        this.f67169i = e0Var;
        this.f67170j = uVar;
        this.f67172l = y0Var == null ? this : y0Var;
        this.f67173m = aVar;
        this.f67174n = z12;
        this.f67175o = z13;
        this.f67176p = z14;
        this.f67177q = z15;
        this.f67178r = z16;
        this.f67179x = z17;
    }

    public static k0 N0(p40.m mVar, q40.h hVar, p40.e0 e0Var, p40.u uVar, boolean z11, t50.f fVar, b.a aVar, g1 g1Var, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        if (mVar == null) {
            e0(7);
        }
        if (hVar == null) {
            e0(8);
        }
        if (e0Var == null) {
            e0(9);
        }
        if (uVar == null) {
            e0(10);
        }
        if (fVar == null) {
            e0(11);
        }
        if (aVar == null) {
            e0(12);
        }
        if (g1Var == null) {
            e0(13);
        }
        return new k0(mVar, null, hVar, e0Var, uVar, z11, fVar, aVar, g1Var, z12, z13, z14, z15, z16, z17);
    }

    private g1 R0(boolean z11, y0 y0Var) {
        g1 g1VarG;
        if (z11) {
            if (y0Var == null) {
                y0Var = J0();
            }
            g1VarG = y0Var.g();
        } else {
            g1VarG = g1.f60915a;
        }
        if (g1VarG == null) {
            e0(28);
        }
        return g1VarG;
    }

    private static p40.z S0(i2 i2Var, p40.x0 x0Var) {
        if (i2Var == null) {
            e0(30);
        }
        if (x0Var == null) {
            e0(31);
        }
        if (x0Var.n0() != null) {
            return x0Var.n0().c(i2Var);
        }
        return null;
    }

    private static p40.u X0(p40.u uVar, b.a aVar) {
        return (aVar == b.a.FAKE_OVERRIDE && p40.t.g(uVar.f())) ? p40.t.f60946h : uVar;
    }

    private static b1 c1(i2 i2Var, y0 y0Var, b1 b1Var) {
        k60.t0 t0VarQ = i2Var.q(b1Var.getType(), p2.IN_VARIANCE);
        if (t0VarQ == null) {
            return null;
        }
        return new n0(y0Var, new e60.c(y0Var, t0VarQ, ((e60.f) b1Var.getValue()).a(), b1Var.getValue()), b1Var.getAnnotations());
    }

    private static b1 d1(i2 i2Var, y0 y0Var, b1 b1Var) {
        k60.t0 t0VarQ = i2Var.q(b1Var.getType(), p2.IN_VARIANCE);
        if (t0VarQ == null) {
            return null;
        }
        return new n0(y0Var, new e60.d(y0Var, t0VarQ, b1Var.getValue()), b1Var.getAnnotations());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void e0(int r11) {
        /*
            Method dump skipped, instruction units count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s40.k0.e0(int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p40.b
    public void C0(Collection<? extends p40.b> collection) {
        if (collection == 0) {
            e0(40);
        }
        this.f67171k = collection;
    }

    public <V> V H(a.InterfaceC0933a<V> interfaceC0933a) {
        return null;
    }

    @Override // s40.w0, p40.a
    public b1 I() {
        return this.A;
    }

    @Override // s40.w0, p40.a
    public b1 M() {
        return this.B;
    }

    @Override // p40.b
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public y0 Q(p40.m mVar, p40.e0 e0Var, p40.u uVar, b.a aVar, boolean z11) {
        y0 y0VarN = W0().u(mVar).t(null).s(e0Var).w(uVar).r(aVar).q(z11).n();
        if (y0VarN == null) {
            e0(42);
        }
        return y0VarN;
    }

    @Override // p40.y0
    public p40.w N() {
        return this.L;
    }

    protected k0 O0(p40.m mVar, p40.e0 e0Var, p40.u uVar, y0 y0Var, b.a aVar, t50.f fVar, g1 g1Var) {
        if (mVar == null) {
            e0(32);
        }
        if (e0Var == null) {
            e0(33);
        }
        if (uVar == null) {
            e0(34);
        }
        if (aVar == null) {
            e0(35);
        }
        if (fVar == null) {
            e0(36);
        }
        if (g1Var == null) {
            e0(37);
        }
        return new k0(mVar, y0Var, getAnnotations(), e0Var, uVar, K(), fVar, aVar, g1Var, w0(), isConst(), g0(), V(), X(), x());
    }

    protected y0 P0(a aVar) {
        b1 b1Var;
        z30.a<j60.j<y50.g<?>>> aVar2;
        if (aVar == null) {
            e0(29);
        }
        k0 k0VarO0 = O0(aVar.f67181a, aVar.f67182b, aVar.f67183c, aVar.f67184d, aVar.f67186f, aVar.f67191k, R0(aVar.f67185e, aVar.f67184d));
        List<l1> typeParameters = aVar.f67190j == null ? getTypeParameters() : aVar.f67190j;
        ArrayList arrayList = new ArrayList(typeParameters.size());
        i2 i2VarB = k60.d0.b(typeParameters, aVar.f67187g, k0VarO0, arrayList);
        k60.t0 t0Var = aVar.f67192l;
        k60.t0 t0VarQ = i2VarB.q(t0Var, p2.OUT_VARIANCE);
        if (t0VarQ == null) {
            return null;
        }
        k60.t0 t0VarQ2 = i2VarB.q(t0Var, p2.IN_VARIANCE);
        if (t0VarQ2 != null) {
            k0VarO0.Y0(t0VarQ2);
        }
        b1 b1Var2 = aVar.f67189i;
        if (b1Var2 != null) {
            b1 b1VarC = b1Var2.c(i2VarB);
            if (b1VarC == null) {
                return null;
            }
            b1Var = b1VarC;
        } else {
            b1Var = null;
        }
        b1 b1Var3 = this.B;
        b1 b1VarD1 = b1Var3 != null ? d1(i2VarB, k0VarO0, b1Var3) : null;
        ArrayList arrayList2 = new ArrayList();
        Iterator<b1> it = this.f67180y.iterator();
        while (it.hasNext()) {
            b1 b1VarC1 = c1(i2VarB, k0VarO0, it.next());
            if (b1VarC1 != null) {
                arrayList2.add(b1VarC1);
            }
        }
        k0VarO0.a1(t0VarQ, arrayList, b1Var, b1VarD1, arrayList2);
        l0 l0Var = this.D == null ? null : new l0(k0VarO0, this.D.getAnnotations(), aVar.f67182b, X0(this.D.getVisibility(), aVar.f67186f), this.D.B(), this.D.X(), this.D.h(), aVar.f67186f, aVar.o(), g1.f60915a);
        if (l0Var != null) {
            k60.t0 returnType = this.D.getReturnType();
            l0Var.M0(S0(i2VarB, this.D));
            l0Var.P0(returnType != null ? i2VarB.q(returnType, p2.OUT_VARIANCE) : null);
        }
        m0 m0Var = this.E == null ? null : new m0(k0VarO0, this.E.getAnnotations(), aVar.f67182b, X0(this.E.getVisibility(), aVar.f67186f), this.E.B(), this.E.X(), this.E.h(), aVar.f67186f, aVar.p(), g1.f60915a);
        if (m0Var != null) {
            List<s1> listO0 = s.O0(m0Var, this.E.i(), i2VarB, false, false, null);
            if (listO0 == null) {
                k0VarO0.Z0(true);
                listO0 = Collections.singletonList(m0.O0(m0Var, a60.e.m(aVar.f67181a).I(), this.E.i().get(0).getAnnotations()));
            }
            if (listO0.size() != 1) {
                throw new IllegalStateException();
            }
            m0Var.M0(S0(i2VarB, this.E));
            m0Var.Q0(listO0.get(0));
        }
        p40.w wVar = this.H;
        r rVar = wVar == null ? null : new r(wVar.getAnnotations(), k0VarO0);
        p40.w wVar2 = this.L;
        k0VarO0.U0(l0Var, m0Var, rVar, wVar2 == null ? null : new r(wVar2.getAnnotations(), k0VarO0));
        if (aVar.f67188h) {
            u60.k kVarC = u60.k.c();
            Iterator<? extends y0> it2 = d().iterator();
            while (it2.hasNext()) {
                kVarC.add(it2.next().c(i2VarB));
            }
            k0VarO0.C0(kVarC);
        }
        if (isConst() && (aVar2 = this.f67297h) != null) {
            k0VarO0.J0(this.f67296g, aVar2);
        }
        return k0VarO0;
    }

    @Override // p40.y0
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public l0 getGetter() {
        return this.D;
    }

    public void T0(l0 l0Var, a1 a1Var) {
        U0(l0Var, a1Var, null, null);
    }

    public void U0(l0 l0Var, a1 a1Var, p40.w wVar, p40.w wVar2) {
        this.D = l0Var;
        this.E = a1Var;
        this.H = wVar;
        this.L = wVar2;
    }

    @Override // p40.d0
    public boolean V() {
        return this.f67177q;
    }

    public boolean V0() {
        return this.F;
    }

    public a W0() {
        return new a();
    }

    public boolean X() {
        return this.f67178r;
    }

    public void Y0(k60.t0 t0Var) {
        if (t0Var == null) {
            e0(14);
        }
    }

    public void Z0(boolean z11) {
        this.F = z11;
    }

    public void a1(k60.t0 t0Var, List<? extends l1> list, b1 b1Var, b1 b1Var2, List<b1> list2) {
        if (t0Var == null) {
            e0(17);
        }
        if (list == null) {
            e0(18);
        }
        if (list2 == null) {
            e0(19);
        }
        F0(t0Var);
        this.C = new ArrayList(list);
        this.B = b1Var2;
        this.A = b1Var;
        this.f67180y = list2;
    }

    public void b1(p40.u uVar) {
        if (uVar == null) {
            e0(20);
        }
        this.f67170j = uVar;
    }

    @Override // p40.a
    public Collection<? extends y0> d() {
        Collection<? extends y0> collection = this.f67171k;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection == null) {
            e0(41);
        }
        return collection;
    }

    @Override // p40.d0
    public boolean g0() {
        return this.f67176p;
    }

    @Override // p40.b
    public b.a getKind() {
        b.a aVar = this.f67173m;
        if (aVar == null) {
            e0(39);
        }
        return aVar;
    }

    @Override // s40.w0, p40.a
    public k60.t0 getReturnType() {
        k60.t0 type = getType();
        if (type == null) {
            e0(23);
        }
        return type;
    }

    @Override // p40.y0
    public a1 getSetter() {
        return this.E;
    }

    @Override // s40.w0, p40.a
    public List<l1> getTypeParameters() {
        List<l1> list = this.C;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p40.q
    public p40.u getVisibility() {
        p40.u uVar = this.f67170j;
        if (uVar == null) {
            e0(25);
        }
        return uVar;
    }

    public boolean isConst() {
        return this.f67175o;
    }

    @Override // p40.d0
    public p40.e0 q() {
        p40.e0 e0Var = this.f67169i;
        if (e0Var == null) {
            e0(24);
        }
        return e0Var;
    }

    @Override // p40.m
    public <R, D> R r0(p40.o<R, D> oVar, D d11) {
        return oVar.i(this, d11);
    }

    @Override // p40.y0
    public p40.w t0() {
        return this.H;
    }

    @Override // p40.y0
    public List<p40.x0> u() {
        ArrayList arrayList = new ArrayList(2);
        l0 l0Var = this.D;
        if (l0Var != null) {
            arrayList.add(l0Var);
        }
        a1 a1Var = this.E;
        if (a1Var != null) {
            arrayList.add(a1Var);
        }
        return arrayList;
    }

    @Override // p40.a
    public List<b1> u0() {
        List<b1> list = this.f67180y;
        if (list == null) {
            e0(22);
        }
        return list;
    }

    @Override // p40.t1
    public boolean w0() {
        return this.f67174n;
    }

    @Override // p40.u1
    public boolean x() {
        return this.f67179x;
    }

    @Override // p40.i1
    public y0 c(i2 i2Var) {
        if (i2Var == null) {
            e0(27);
        }
        return i2Var.l() ? this : W0().v(i2Var.k()).t(J0()).n();
    }

    @Override // s40.n, s40.m, p40.m
    /* JADX INFO: renamed from: a */
    public y0 J0() {
        y0 y0Var = this.f67172l;
        y0 y0VarJ0 = y0Var == this ? this : y0Var.J0();
        if (y0VarJ0 == null) {
            e0(38);
        }
        return y0VarJ0;
    }
}
