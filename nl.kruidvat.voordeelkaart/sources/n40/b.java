package n40;

import d60.k;
import j60.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k60.e1;
import k60.f2;
import k60.p2;
import k60.t0;
import k60.t1;
import k60.w0;
import k60.x1;
import kotlin.KotlinNothingValueException;
import kotlin.collections.o0;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import m40.p;
import n40.f;
import p40.e0;
import p40.g1;
import p40.h0;
import p40.j1;
import p40.l1;
import p40.n0;
import p40.q1;
import p40.t;
import p40.y;
import q40.h;

/* JADX INFO: compiled from: FunctionClassDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends s40.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f51068n = new a(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final t50.b f51069o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final t50.b f51070p;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n f51071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n0 f51072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f51073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f51074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C0771b f51075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f51076k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<l1> f51077l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final c f51078m;

    /* JADX INFO: compiled from: FunctionClassDescriptor.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: n40.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FunctionClassDescriptor.kt */
    private final class C0771b extends k60.b {
        public C0771b() {
            super(b.this.f51071f);
        }

        @Override // k60.w, k60.x1
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public b h() {
            return b.this;
        }

        @Override // k60.x1
        public List<l1> getParameters() {
            return b.this.f51077l;
        }

        @Override // k60.x1
        public boolean i() {
            return true;
        }

        @Override // k60.q
        protected Collection<t0> r() {
            List<t50.b> listQ;
            f fVarT0 = b.this.T0();
            f.a aVar = f.a.f51085f;
            if (s.e(fVarT0, aVar)) {
                listQ = u.e(b.f51069o);
            } else if (s.e(fVarT0, f.b.f51086f)) {
                listQ = u.q(b.f51070p, new t50.b(p.B, aVar.c(b.this.P0())));
            } else {
                f.d dVar = f.d.f51088f;
                if (s.e(fVarT0, dVar)) {
                    listQ = u.e(b.f51069o);
                } else {
                    if (!s.e(fVarT0, f.c.f51087f)) {
                        v60.a.b(null, 1, null);
                        throw new KotlinNothingValueException();
                    }
                    listQ = u.q(b.f51070p, new t50.b(p.f49251s, dVar.c(b.this.P0())));
                }
            }
            h0 h0VarB = b.this.f51072g.b();
            ArrayList arrayList = new ArrayList(u.y(listQ, 10));
            for (t50.b bVar : listQ) {
                p40.e eVarB = y.b(h0VarB, bVar);
                if (eVarB == null) {
                    throw new IllegalStateException(("Built-in class " + bVar + " not found").toString());
                }
                List listC1 = u.c1(getParameters(), eVarB.j().getParameters().size());
                ArrayList arrayList2 = new ArrayList(u.y(listC1, 10));
                Iterator it = listC1.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new f2(((l1) it.next()).o()));
                }
                arrayList.add(w0.h(t1.f43260b.k(), eVarB, arrayList2));
            }
            return u.k1(arrayList);
        }

        public String toString() {
            return h().toString();
        }

        @Override // k60.q
        protected j1 w() {
            return j1.a.f60920a;
        }
    }

    static {
        t50.c cVar = p.B;
        t50.f fVarI = t50.f.i("Function");
        s.h(fVarI, "identifier(...)");
        f51069o = new t50.b(cVar, fVarI);
        t50.c cVar2 = p.f49257y;
        t50.f fVarI2 = t50.f.i("KFunction");
        s.h(fVarI2, "identifier(...)");
        f51070p = new t50.b(cVar2, fVarI2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(n storageManager, n0 containingDeclaration, f functionTypeKind, int i11) {
        super(storageManager, functionTypeKind.c(i11));
        s.i(storageManager, "storageManager");
        s.i(containingDeclaration, "containingDeclaration");
        s.i(functionTypeKind, "functionTypeKind");
        this.f51071f = storageManager;
        this.f51072g = containingDeclaration;
        this.f51073h = functionTypeKind;
        this.f51074i = i11;
        this.f51075j = new C0771b();
        this.f51076k = new d(storageManager, this);
        ArrayList arrayList = new ArrayList();
        f40.g gVar = new f40.g(1, i11);
        ArrayList arrayList2 = new ArrayList(u.y(gVar, 10));
        Iterator<Integer> it = gVar.iterator();
        while (it.hasNext()) {
            int iNextInt = ((o0) it).nextInt();
            p2 p2Var = p2.IN_VARIANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append('P');
            sb2.append(iNextInt);
            J0(arrayList, this, p2Var, sb2.toString());
            arrayList2.add(j0.f45804a);
        }
        J0(arrayList, this, p2.OUT_VARIANCE, "R");
        this.f51077l = u.k1(arrayList);
        this.f51078m = c.Companion.a(this.f51073h);
    }

    private static final void J0(ArrayList<l1> arrayList, b bVar, p2 p2Var, String str) {
        arrayList.add(s40.t0.Q0(bVar, h.f62446x0.b(), false, p2Var, t50.f.i(str), arrayList.size(), bVar.f51071f));
    }

    @Override // p40.e
    public boolean H0() {
        return false;
    }

    public final int P0() {
        return this.f51074i;
    }

    public Void Q0() {
        return null;
    }

    @Override // p40.e
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public List<p40.d> l() {
        return u.n();
    }

    @Override // p40.e
    public q1<e1> S() {
        return null;
    }

    @Override // p40.e, p40.n, p40.m
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public n0 b() {
        return this.f51072g;
    }

    public final f T0() {
        return this.f51073h;
    }

    @Override // p40.e
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public k.b i0() {
        return k.b.f23280b;
    }

    @Override // p40.d0
    public boolean V() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // s40.z
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public d z0(l60.g kotlinTypeRefiner) {
        s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f51076k;
    }

    public Void W0() {
        return null;
    }

    @Override // p40.d0
    public boolean X() {
        return false;
    }

    @Override // p40.e
    public boolean Y() {
        return false;
    }

    @Override // p40.e
    public boolean b0() {
        return false;
    }

    @Override // p40.p
    public g1 g() {
        g1 NO_SOURCE = g1.f60915a;
        s.h(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // p40.d0
    public boolean g0() {
        return false;
    }

    @Override // q40.a
    public h getAnnotations() {
        return h.f62446x0.b();
    }

    @Override // p40.e
    public p40.f getKind() {
        return p40.f.INTERFACE;
    }

    @Override // p40.e, p40.d0, p40.q
    public p40.u getVisibility() {
        p40.u PUBLIC = t.f60943e;
        s.h(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // p40.e
    public boolean h() {
        return false;
    }

    @Override // p40.h
    public x1 j() {
        return this.f51075j;
    }

    @Override // p40.e
    public /* bridge */ /* synthetic */ p40.e j0() {
        return (p40.e) Q0();
    }

    @Override // p40.e, p40.i
    public List<l1> p() {
        return this.f51077l;
    }

    @Override // p40.e, p40.d0
    public e0 q() {
        return e0.ABSTRACT;
    }

    @Override // p40.e
    public boolean r() {
        return false;
    }

    public String toString() {
        String strB = getName().b();
        s.h(strB, "asString(...)");
        return strB;
    }

    @Override // p40.i
    public boolean w() {
        return false;
    }

    @Override // p40.e
    public /* bridge */ /* synthetic */ p40.d z() {
        return (p40.d) W0();
    }
}
