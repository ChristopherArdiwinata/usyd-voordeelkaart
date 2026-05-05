package i60;

import d60.k;
import d60.n;
import g60.o0;
import g60.x0;
import g60.z0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k60.e1;
import k60.x1;
import kotlin.collections.a1;
import o50.c;
import p40.b1;
import p40.f1;
import p40.g1;
import p40.j1;
import p40.l1;
import p40.m0;
import p40.p1;
import p40.q1;
import p40.s1;
import p40.y0;
import q50.j;

/* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends s40.a implements p40.m {
    private final j60.i<Collection<p40.d>> A;
    private final j60.j<p40.e> B;
    private final j60.i<Collection<p40.e>> C;
    private final j60.j<q1<e1>> D;
    private final o0.a E;
    private final q40.h F;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o50.c f36740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final q50.a f36741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g1 f36742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t50.b f36743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p40.e0 f36744j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p40.u f36745k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p40.f f36746l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g60.p f36747m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f36748n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final d60.l f36749o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final b f36750p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p40.e1<a> f36751q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c f36752r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p40.m f36753x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final j60.j<p40.d> f36754y;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    final class b extends k60.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final j60.i<List<l1>> f36760d;

        public b() {
            super(m.this.c1().h());
            this.f36760d = m.this.c1().h().f(new n(m.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List M(m mVar) {
            return p1.g(mVar);
        }

        @Override // k60.w, k60.x1
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public m h() {
            return m.this;
        }

        @Override // k60.x1
        public List<l1> getParameters() {
            return this.f36760d.invoke();
        }

        @Override // k60.x1
        public boolean i() {
            return true;
        }

        @Override // k60.q
        protected Collection<k60.t0> r() {
            String strB;
            t50.c cVarA;
            List<o50.r> listP = q50.g.p(m.this.d1(), m.this.c1().j());
            m mVar = m.this;
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listP, 10));
            Iterator<T> it = listP.iterator();
            while (it.hasNext()) {
                arrayList.add(mVar.c1().i().u((o50.r) it.next()));
            }
            List listP0 = kotlin.collections.u.P0(arrayList, m.this.c1().c().c().b(m.this));
            ArrayList<m0.b> arrayList2 = new ArrayList();
            Iterator it2 = listP0.iterator();
            while (it2.hasNext()) {
                p40.h hVarH = ((k60.t0) it2.next()).M0().h();
                m0.b bVar = hVarH instanceof m0.b ? (m0.b) hVarH : null;
                if (bVar != null) {
                    arrayList2.add(bVar);
                }
            }
            if (!arrayList2.isEmpty()) {
                g60.w wVarJ = m.this.c1().c().j();
                m mVar2 = m.this;
                ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(arrayList2, 10));
                for (m0.b bVar2 : arrayList2) {
                    t50.b bVarN = a60.e.n(bVar2);
                    if (bVarN == null || (cVarA = bVarN.a()) == null || (strB = cVarA.a()) == null) {
                        strB = bVar2.getName().b();
                        kotlin.jvm.internal.s.h(strB, "asString(...)");
                    }
                    arrayList3.add(strB);
                }
                wVarJ.a(mVar2, arrayList3);
            }
            return kotlin.collections.u.k1(listP0);
        }

        public String toString() {
            String string = m.this.getName().toString();
            kotlin.jvm.internal.s.h(string, "toString(...)");
            return string;
        }

        @Override // k60.q
        protected j1 w() {
            return j1.a.f60920a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<t50.f, o50.h> f36762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final j60.h<t50.f, p40.e> f36763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final j60.i<Set<t50.f>> f36764c;

        public c() {
            List<o50.h> listB0 = m.this.d1().B0();
            kotlin.jvm.internal.s.h(listB0, "getEnumEntryList(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(kotlin.collections.u.y(listB0, 10)), 16));
            for (Object obj : listB0) {
                linkedHashMap.put(g60.m0.b(m.this.c1().g(), ((o50.h) obj).G()), obj);
            }
            this.f36762a = linkedHashMap;
            this.f36763b = m.this.c1().h().i(new o(this, m.this));
            this.f36764c = m.this.c1().h().f(new p(this));
        }

        private final Set<t50.f> e() {
            HashSet hashSet = new HashSet();
            Iterator<k60.t0> it = m.this.j().m().iterator();
            while (it.hasNext()) {
                for (p40.m mVar : n.a.a(it.next().m(), null, null, 3, null)) {
                    if ((mVar instanceof f1) || (mVar instanceof y0)) {
                        hashSet.add(((p40.b) mVar).getName());
                    }
                }
            }
            List<o50.j> listG0 = m.this.d1().G0();
            kotlin.jvm.internal.s.h(listG0, "getFunctionList(...)");
            m mVar2 = m.this;
            Iterator<T> it2 = listG0.iterator();
            while (it2.hasNext()) {
                hashSet.add(g60.m0.b(mVar2.c1().g(), ((o50.j) it2.next()).s0()));
            }
            List<o50.o> listN0 = m.this.d1().N0();
            kotlin.jvm.internal.s.h(listN0, "getPropertyList(...)");
            m mVar3 = m.this;
            Iterator<T> it3 = listN0.iterator();
            while (it3.hasNext()) {
                hashSet.add(g60.m0.b(mVar3.c1().g(), ((o50.o) it3.next()).I0()));
            }
            return a1.l(hashSet, hashSet);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p40.e f(c cVar, m mVar, t50.f name) {
            kotlin.jvm.internal.s.i(name, "name");
            o50.h hVar = cVar.f36762a.get(name);
            if (hVar != null) {
                return s40.q.K0(mVar.c1().h(), mVar, name, cVar.f36764c, new i60.a(mVar.c1().h(), new q(mVar, hVar)), g1.f60915a);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List g(m mVar, o50.h hVar) {
            return kotlin.collections.u.k1(mVar.c1().c().d().l(mVar.h1(), hVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set h(c cVar) {
            return cVar.e();
        }

        public final Collection<p40.e> d() {
            Set<t50.f> setKeySet = this.f36762a.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                p40.e eVarI = i((t50.f) it.next());
                if (eVarI != null) {
                    arrayList.add(eVarI);
                }
            }
            return arrayList;
        }

        public final p40.e i(t50.f name) {
            kotlin.jvm.internal.s.i(name, "name");
            return this.f36763b.invoke(name);
        }
    }

    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    static final /* synthetic */ class d extends kotlin.jvm.internal.a implements z30.l<o50.r, e1> {
        d(Object obj) {
            super(1, obj, x0.class, "simpleType", "simpleType(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;Z)Lorg/jetbrains/kotlin/types/SimpleType;", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e1 invoke(o50.r p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return x0.q((x0) this.f45098a, p02, false, 2, null);
        }
    }

    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    static final /* synthetic */ class e extends kotlin.jvm.internal.p implements z30.l<t50.f, e1> {
        e(Object obj) {
            super(1, obj, m.class, "getValueClassPropertyType", "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final e1 invoke(t50.f p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return ((m) this.receiver).i1(p02);
        }
    }

    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    static final /* synthetic */ class f extends kotlin.jvm.internal.p implements z30.l<l60.g, a> {
        f(Object obj) {
            super(1, obj, a.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final a invoke(l60.g p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return new a((m) this.receiver, p02);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(g60.p outerContext, o50.c classProto, q50.d nameResolver, q50.a metadataVersion, g1 sourceElement) {
        d60.l qVar;
        super(outerContext.h(), g60.m0.a(nameResolver, classProto.D0()).h());
        kotlin.jvm.internal.s.i(outerContext, "outerContext");
        kotlin.jvm.internal.s.i(classProto, "classProto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.s.i(sourceElement, "sourceElement");
        this.f36740f = classProto;
        this.f36741g = metadataVersion;
        this.f36742h = sourceElement;
        this.f36743i = g60.m0.a(nameResolver, classProto.D0());
        g60.p0 p0Var = g60.p0.f31418a;
        this.f36744j = p0Var.b(q50.b.f62476e.d(classProto.C0()));
        this.f36745k = g60.q0.a(p0Var, q50.b.f62475d.d(classProto.C0()));
        p40.f fVarA = p0Var.a(q50.b.f62477f.d(classProto.C0()));
        this.f36746l = fVarA;
        List<o50.t> listY0 = classProto.Y0();
        kotlin.jvm.internal.s.h(listY0, "getTypeParameterList(...)");
        o50.u uVarZ0 = classProto.Z0();
        kotlin.jvm.internal.s.h(uVarZ0, "getTypeTable(...)");
        q50.h hVar = new q50.h(uVarZ0);
        j.a aVar = q50.j.f62522b;
        o50.x xVarB1 = classProto.b1();
        kotlin.jvm.internal.s.h(xVarB1, "getVersionRequirementTable(...)");
        g60.p pVarA = outerContext.a(this, listY0, nameResolver, hVar, aVar.a(xVarB1), metadataVersion);
        this.f36747m = pVarA;
        Boolean boolD = q50.b.f62484m.d(classProto.C0());
        kotlin.jvm.internal.s.h(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        this.f36748n = zBooleanValue;
        p40.f fVar = p40.f.ENUM_CLASS;
        if (fVarA == fVar) {
            qVar = new d60.q(pVarA.h(), this, zBooleanValue || kotlin.jvm.internal.s.e(pVarA.c().i().a(), Boolean.TRUE));
        } else {
            qVar = k.b.f23280b;
        }
        this.f36749o = qVar;
        this.f36750p = new b();
        this.f36751q = p40.e1.f60908e.a(this, pVarA.h(), pVarA.c().n().d(), new f(this));
        this.f36752r = fVarA == fVar ? new c() : null;
        p40.m mVarE = outerContext.e();
        this.f36753x = mVarE;
        this.f36754y = pVarA.h().h(new i60.d(this));
        this.A = pVarA.h().f(new i60.e(this));
        this.B = pVarA.h().h(new i60.f(this));
        this.C = pVarA.h().f(new g(this));
        this.D = pVarA.h().h(new h(this));
        q50.d dVarG = pVarA.g();
        q50.h hVarJ = pVarA.j();
        m mVar = mVarE instanceof m ? (m) mVarE : null;
        this.E = new o0.a(classProto, dVarG, hVarJ, sourceElement, mVar != null ? mVar.E : null);
        this.F = !q50.b.f62474c.d(classProto.C0()).booleanValue() ? q40.h.f62446x0.b() : new s0(pVarA.h(), new i(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List T0(m mVar) {
        return kotlin.collections.u.k1(mVar.f36747m.c().d().d(mVar.E));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.e U0(m mVar) {
        return mVar.V0();
    }

    private final p40.e V0() {
        if (!this.f36740f.c1()) {
            return null;
        }
        p40.h hVarG = e1().g(g60.m0.b(this.f36747m.g(), this.f36740f.n0()), x40.d.FROM_DESERIALIZATION);
        if (hVarG instanceof p40.e) {
            return (p40.e) hVarG;
        }
        return null;
    }

    private final Collection<p40.d> W0() {
        return kotlin.collections.u.P0(kotlin.collections.u.P0(Y0(), kotlin.collections.u.r(z())), this.f36747m.c().c().c(this));
    }

    private final p40.d X0() {
        Object next;
        if (this.f36746l.b()) {
            s40.i iVarL = w50.h.l(this, g1.f60915a);
            iVarL.f1(o());
            return iVarL;
        }
        List<o50.e> listS0 = this.f36740f.s0();
        kotlin.jvm.internal.s.h(listS0, "getConstructorList(...)");
        Iterator<T> it = listS0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!q50.b.f62485n.d(((o50.e) next).O()).booleanValue()) {
                break;
            }
        }
        o50.e eVar = (o50.e) next;
        if (eVar != null) {
            return this.f36747m.f().u(eVar, true);
        }
        return null;
    }

    private final List<p40.d> Y0() {
        List<o50.e> listS0 = this.f36740f.s0();
        kotlin.jvm.internal.s.h(listS0, "getConstructorList(...)");
        ArrayList<o50.e> arrayList = new ArrayList();
        for (Object obj : listS0) {
            Boolean boolD = q50.b.f62485n.d(((o50.e) obj).O());
            kotlin.jvm.internal.s.h(boolD, "get(...)");
            if (boolD.booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
        for (o50.e eVar : arrayList) {
            g60.l0 l0VarF = this.f36747m.f();
            kotlin.jvm.internal.s.f(eVar);
            arrayList2.add(l0VarF.u(eVar, false));
        }
        return arrayList2;
    }

    private final Collection<p40.e> Z0() {
        if (this.f36744j != p40.e0.SEALED) {
            return kotlin.collections.u.n();
        }
        List<Integer> listO0 = this.f36740f.O0();
        kotlin.jvm.internal.s.f(listO0);
        if (listO0.isEmpty()) {
            return w50.a.f83002a.a(this, false);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : listO0) {
            g60.n nVarC = this.f36747m.c();
            q50.d dVarG = this.f36747m.g();
            kotlin.jvm.internal.s.f(num);
            p40.e eVarB = nVarC.b(g60.m0.a(dVarG, num.intValue()));
            if (eVarB != null) {
                arrayList.add(eVarB);
            }
        }
        return arrayList;
    }

    private final q1<e1> a1() {
        if (!h() && !r()) {
            return null;
        }
        boolean zC = this.f36741g.c(1, 5, 1);
        q1<e1> q1VarA = z0.a(this.f36740f, zC, this.f36747m.g(), this.f36747m.j(), new d(this.f36747m.i()), new e(this));
        if (q1VarA != null) {
            return q1VarA;
        }
        if (zC) {
            return null;
        }
        p40.d dVarZ = z();
        if (dVarZ == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
        }
        List<s1> listI = dVarZ.i();
        kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
        t50.f name = ((s1) kotlin.collections.u.s0(listI)).getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        e1 e1VarI1 = i1(name);
        if (e1VarI1 != null) {
            return new p40.a0(name, e1VarI1);
        }
        throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection b1(m mVar) {
        return mVar.W0();
    }

    private final a e1() {
        return (a) this.f36751q.c(this.f36747m.c().n().d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e1 i1(t50.f fVar) {
        Iterator<T> it = e1().c(fVar, x40.d.FROM_DESERIALIZATION).iterator();
        boolean z11 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z11) {
                    break;
                }
            } else {
                Object next = it.next();
                if (((y0) next).M() == null) {
                    if (z11) {
                        break;
                    }
                    z11 = true;
                    obj = next;
                }
            }
        }
        obj = null;
        y0 y0Var = (y0) obj;
        return (e1) (y0Var != null ? y0Var.getType() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.d k1(m mVar) {
        return mVar.X0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection l1(m mVar) {
        return mVar.Z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1 m1(m mVar) {
        return mVar.a1();
    }

    @Override // p40.e
    public boolean H0() {
        Boolean boolD = q50.b.f62479h.d(this.f36740f.C0());
        kotlin.jvm.internal.s.h(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // p40.e
    public q1<e1> S() {
        return this.D.invoke();
    }

    @Override // p40.d0
    public boolean V() {
        return false;
    }

    @Override // s40.a, p40.e
    public List<b1> W() {
        List<o50.r> listB = q50.g.b(this.f36740f, this.f36747m.j());
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new s40.n0(I0(), new e60.b(this, this.f36747m.i().u((o50.r) it.next()), null, null), q40.h.f62446x0.b()));
        }
        return arrayList;
    }

    @Override // p40.d0
    public boolean X() {
        Boolean boolD = q50.b.f62480i.d(this.f36740f.C0());
        kotlin.jvm.internal.s.h(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // p40.e
    public boolean Y() {
        return q50.b.f62477f.d(this.f36740f.C0()) == c.EnumC0877c.COMPANION_OBJECT;
    }

    @Override // p40.e, p40.n, p40.m
    public p40.m b() {
        return this.f36753x;
    }

    @Override // p40.e
    public boolean b0() {
        Boolean boolD = q50.b.f62483l.d(this.f36740f.C0());
        kotlin.jvm.internal.s.h(boolD, "get(...)");
        return boolD.booleanValue();
    }

    public final g60.p c1() {
        return this.f36747m;
    }

    public final o50.c d1() {
        return this.f36740f;
    }

    public final q50.a f1() {
        return this.f36741g;
    }

    @Override // p40.p
    public g1 g() {
        return this.f36742h;
    }

    @Override // p40.d0
    public boolean g0() {
        Boolean boolD = q50.b.f62481j.d(this.f36740f.C0());
        kotlin.jvm.internal.s.h(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // p40.e
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public d60.l i0() {
        return this.f36749o;
    }

    @Override // q40.a
    public q40.h getAnnotations() {
        return this.F;
    }

    @Override // p40.e
    public p40.f getKind() {
        return this.f36746l;
    }

    @Override // p40.e, p40.d0, p40.q
    public p40.u getVisibility() {
        return this.f36745k;
    }

    @Override // p40.e
    public boolean h() {
        return q50.b.f62482k.d(this.f36740f.C0()).booleanValue() && this.f36741g.e(1, 4, 1);
    }

    public final o0.a h1() {
        return this.E;
    }

    @Override // p40.h
    public x1 j() {
        return this.f36750p;
    }

    @Override // p40.e
    public p40.e j0() {
        return this.B.invoke();
    }

    public final boolean j1(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        return e1().t().contains(name);
    }

    @Override // p40.e
    public Collection<p40.d> l() {
        return this.A.invoke();
    }

    @Override // p40.e, p40.i
    public List<l1> p() {
        return this.f36747m.i().m();
    }

    @Override // p40.e, p40.d0
    public p40.e0 q() {
        return this.f36744j;
    }

    @Override // p40.e
    public boolean r() {
        return q50.b.f62482k.d(this.f36740f.C0()).booleanValue() && this.f36741g.c(1, 4, 2);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("deserialized ");
        sb2.append(g0() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @Override // p40.i
    public boolean w() {
        Boolean boolD = q50.b.f62478g.d(this.f36740f.C0());
        kotlin.jvm.internal.s.h(boolD, "get(...)");
        return boolD.booleanValue();
    }

    @Override // p40.e
    public p40.d z() {
        return this.f36754y.invoke();
    }

    @Override // s40.z
    protected d60.k z0(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f36751q.c(kotlinTypeRefiner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
    final class a extends w {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final l60.g f36755g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final j60.i<Collection<p40.m>> f36756h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final j60.i<Collection<k60.t0>> f36757i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ m f36758j;

        /* JADX INFO: renamed from: i60.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DeserializedClassDescriptor.kt */
        public static final class C0510a extends w50.m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<D> f36759a;

            C0510a(List<D> list) {
                this.f36759a = list;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // w50.n
            public void a(p40.b fakeOverride) {
                kotlin.jvm.internal.s.i(fakeOverride, "fakeOverride");
                w50.o.K(fakeOverride, null);
                this.f36759a.add((D) fakeOverride);
            }

            @Override // w50.m
            protected void e(p40.b fromSuper, p40.b fromCurrent) {
                kotlin.jvm.internal.s.i(fromSuper, "fromSuper");
                kotlin.jvm.internal.s.i(fromCurrent, "fromCurrent");
                if (fromCurrent instanceof s40.s) {
                    ((s40.s) fromCurrent).T0(p40.v.f60956a, fromSuper);
                }
            }
        }

        public a(m mVar, l60.g kotlinTypeRefiner) {
            kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f36758j = mVar;
            g60.p pVarC1 = mVar.c1();
            List<o50.j> listG0 = mVar.d1().G0();
            kotlin.jvm.internal.s.h(listG0, "getFunctionList(...)");
            List<o50.o> listN0 = mVar.d1().N0();
            kotlin.jvm.internal.s.h(listN0, "getPropertyList(...)");
            List<o50.s> listV0 = mVar.d1().V0();
            kotlin.jvm.internal.s.h(listV0, "getTypeAliasList(...)");
            List<Integer> listK0 = mVar.d1().K0();
            kotlin.jvm.internal.s.h(listK0, "getNestedClassNameList(...)");
            q50.d dVarG = mVar.c1().g();
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listK0, 10));
            Iterator<T> it = listK0.iterator();
            while (it.hasNext()) {
                arrayList.add(g60.m0.b(dVarG, ((Number) it.next()).intValue()));
            }
            super(pVarC1, listG0, listN0, listV0, new j(arrayList));
            this.f36755g = kotlinTypeRefiner;
            this.f36756h = s().h().f(new k(this));
            this.f36757i = s().h().f(new l(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection F(a aVar) {
            return aVar.m(d60.d.f23251o, d60.k.f23277a.c(), x40.d.WHEN_GET_ALL_DESCRIPTORS);
        }

        private final <D extends p40.b> void G(t50.f fVar, Collection<? extends D> collection, List<D> list) {
            s().c().n().a().v(fVar, collection, new ArrayList(list), H(), new C0510a(list));
        }

        private final m H() {
            return this.f36758j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection J(a aVar) {
            return aVar.f36755g.g(aVar.H());
        }

        @Override // i60.w
        protected boolean A(f1 function) {
            kotlin.jvm.internal.s.i(function, "function");
            return s().c().t().e(this.f36758j, function);
        }

        public void I(t50.f name, x40.b location) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(location, "location");
            w40.a.a(s().c().p(), location, H(), name);
        }

        @Override // i60.w, d60.l, d60.k
        public Collection<f1> b(t50.f name, x40.b location) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(location, "location");
            I(name, location);
            return super.b(name, location);
        }

        @Override // i60.w, d60.l, d60.k
        public Collection<y0> c(t50.f name, x40.b location) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(location, "location");
            I(name, location);
            return super.c(name, location);
        }

        @Override // d60.l, d60.n
        public Collection<p40.m> e(d60.d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
            kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
            kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
            return this.f36756h.invoke();
        }

        @Override // i60.w, d60.l, d60.n
        public p40.h g(t50.f name, x40.b location) {
            p40.e eVarI;
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(location, "location");
            I(name, location);
            c cVar = H().f36752r;
            return (cVar == null || (eVarI = cVar.i(name)) == null) ? super.g(name, location) : eVarI;
        }

        @Override // i60.w
        protected void j(Collection<p40.m> result, z30.l<? super t50.f, Boolean> nameFilter) {
            kotlin.jvm.internal.s.i(result, "result");
            kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
            c cVar = H().f36752r;
            Collection<p40.e> collectionD = cVar != null ? cVar.d() : null;
            if (collectionD == null) {
                collectionD = kotlin.collections.u.n();
            }
            result.addAll(collectionD);
        }

        @Override // i60.w
        protected void n(t50.f name, List<f1> functions) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(functions, "functions");
            ArrayList arrayList = new ArrayList();
            Iterator<k60.t0> it = this.f36757i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().m().b(name, x40.d.FOR_ALREADY_TRACKED));
            }
            functions.addAll(s().c().c().a(name, this.f36758j));
            G(name, arrayList, functions);
        }

        @Override // i60.w
        protected void o(t50.f name, List<y0> descriptors) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(descriptors, "descriptors");
            ArrayList arrayList = new ArrayList();
            Iterator<k60.t0> it = this.f36757i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().m().c(name, x40.d.FOR_ALREADY_TRACKED));
            }
            G(name, arrayList, descriptors);
        }

        @Override // i60.w
        protected t50.b p(t50.f name) {
            kotlin.jvm.internal.s.i(name, "name");
            return this.f36758j.f36743i.d(name);
        }

        @Override // i60.w
        protected Set<t50.f> v() {
            List<k60.t0> listM = H().f36750p.m();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listM.iterator();
            while (it.hasNext()) {
                Set<t50.f> setF = ((k60.t0) it.next()).m().f();
                if (setF == null) {
                    return null;
                }
                kotlin.collections.u.D(linkedHashSet, setF);
            }
            return linkedHashSet;
        }

        @Override // i60.w
        protected Set<t50.f> w() {
            List<k60.t0> listM = H().f36750p.m();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listM.iterator();
            while (it.hasNext()) {
                kotlin.collections.u.D(linkedHashSet, ((k60.t0) it.next()).m().a());
            }
            linkedHashSet.addAll(s().c().c().d(this.f36758j));
            return linkedHashSet;
        }

        @Override // i60.w
        protected Set<t50.f> x() {
            List<k60.t0> listM = H().f36750p.m();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listM.iterator();
            while (it.hasNext()) {
                kotlin.collections.u.D(linkedHashSet, ((k60.t0) it.next()).m().d());
            }
            return linkedHashSet;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List B(List list) {
            return list;
        }
    }
}
