package i60;

import d60.d;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.a1;
import p40.f1;
import p40.k1;
import p40.y0;

/* JADX INFO: compiled from: DeserializedMemberScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w extends d60.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f36795f = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(w.class, "classNames", "getClassNames$deserialization()Ljava/util/Set;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(w.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g60.p f36796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f36797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j60.i f36798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j60.j f36799e;

    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    private interface a {
        Set<t50.f> a();

        Collection<f1> b(t50.f fVar, x40.b bVar);

        Collection<y0> c(t50.f fVar, x40.b bVar);

        Set<t50.f> d();

        void e(Collection<p40.m> collection, d60.d dVar, z30.l<? super t50.f, Boolean> lVar, x40.b bVar);

        Set<t50.f> f();

        k1 g(t50.f fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    final class b implements a {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final /* synthetic */ g40.l<Object>[] f36800o = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "declaredProperties", "getDeclaredProperties()Ljava/util/List;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "allTypeAliases", "getAllTypeAliases()Ljava/util/List;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "allFunctions", "getAllFunctions()Ljava/util/List;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "allProperties", "getAllProperties()Ljava/util/List;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "functionsByName", "getFunctionsByName()Ljava/util/Map;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "propertiesByName", "getPropertiesByName()Ljava/util/Map;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(b.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<o50.j> f36801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<o50.o> f36802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<o50.s> f36803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final j60.i f36804d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final j60.i f36805e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final j60.i f36806f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final j60.i f36807g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final j60.i f36808h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final j60.i f36809i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final j60.i f36810j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final j60.i f36811k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final j60.i f36812l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final j60.i f36813m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ w f36814n;

        public b(w wVar, List<o50.j> functionList, List<o50.o> propertyList, List<o50.s> typeAliasList) {
            kotlin.jvm.internal.s.i(functionList, "functionList");
            kotlin.jvm.internal.s.i(propertyList, "propertyList");
            kotlin.jvm.internal.s.i(typeAliasList, "typeAliasList");
            this.f36814n = wVar;
            this.f36801a = functionList;
            this.f36802b = propertyList;
            this.f36803c = wVar.s().c().g().c() ? typeAliasList : kotlin.collections.u.n();
            this.f36804d = wVar.s().h().f(new x(this));
            this.f36805e = wVar.s().h().f(new y(this));
            this.f36806f = wVar.s().h().f(new z(this));
            this.f36807g = wVar.s().h().f(new a0(this));
            this.f36808h = wVar.s().h().f(new b0(this));
            this.f36809i = wVar.s().h().f(new c0(this));
            this.f36810j = wVar.s().h().f(new d0(this));
            this.f36811k = wVar.s().h().f(new e0(this));
            this.f36812l = wVar.s().h().f(new f0(this, wVar));
            this.f36813m = wVar.s().h().f(new g0(this, wVar));
        }

        private final List<k1> A() {
            List<o50.s> list = this.f36803c;
            w wVar = this.f36814n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                k1 k1VarD = wVar.s().f().D((o50.s) ((kotlin.reflect.jvm.internal.impl.protobuf.o) it.next()));
                if (k1VarD != null) {
                    arrayList.add(k1VarD);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List B(b bVar) {
            return bVar.w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List C(b bVar) {
            return bVar.z();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set D(b bVar, w wVar) {
            List<o50.j> list = bVar.f36801a;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w wVar2 = bVar.f36814n;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(g60.m0.b(wVar2.s().g(), ((o50.j) ((kotlin.reflect.jvm.internal.impl.protobuf.o) it.next())).s0()));
            }
            return a1.l(linkedHashSet, wVar.w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map E(b bVar) {
            List<f1> listF = bVar.F();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listF) {
                t50.f name = ((f1) obj).getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        private final List<f1> F() {
            return (List) j60.m.a(this.f36807g, this, f36800o[3]);
        }

        private final List<y0> G() {
            return (List) j60.m.a(this.f36808h, this, f36800o[4]);
        }

        private final List<k1> H() {
            return (List) j60.m.a(this.f36806f, this, f36800o[2]);
        }

        private final List<f1> I() {
            return (List) j60.m.a(this.f36804d, this, f36800o[0]);
        }

        private final List<y0> J() {
            return (List) j60.m.a(this.f36805e, this, f36800o[1]);
        }

        private final Map<t50.f, Collection<f1>> K() {
            return (Map) j60.m.a(this.f36810j, this, f36800o[6]);
        }

        private final Map<t50.f, Collection<y0>> L() {
            return (Map) j60.m.a(this.f36811k, this, f36800o[7]);
        }

        private final Map<t50.f, k1> M() {
            return (Map) j60.m.a(this.f36809i, this, f36800o[5]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map N(b bVar) {
            List<y0> listG = bVar.G();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listG) {
                t50.f name = ((y0) obj).getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map O(b bVar) {
            List<k1> listH = bVar.H();
            LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(kotlin.collections.u.y(listH, 10)), 16));
            for (Object obj : listH) {
                t50.f name = ((k1) obj).getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                linkedHashMap.put(name, obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set P(b bVar, w wVar) {
            List<o50.o> list = bVar.f36802b;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w wVar2 = bVar.f36814n;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(g60.m0.b(wVar2.s().g(), ((o50.o) ((kotlin.reflect.jvm.internal.impl.protobuf.o) it.next())).I0()));
            }
            return a1.l(linkedHashSet, wVar.x());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List r(b bVar) {
            return kotlin.collections.u.P0(bVar.I(), bVar.u());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List s(b bVar) {
            return kotlin.collections.u.P0(bVar.J(), bVar.v());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List t(b bVar) {
            return bVar.A();
        }

        private final List<f1> u() {
            Set<t50.f> setW = this.f36814n.w();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setW.iterator();
            while (it.hasNext()) {
                kotlin.collections.u.D(arrayList, x((t50.f) it.next()));
            }
            return arrayList;
        }

        private final List<y0> v() {
            Set<t50.f> setX = this.f36814n.x();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setX.iterator();
            while (it.hasNext()) {
                kotlin.collections.u.D(arrayList, y((t50.f) it.next()));
            }
            return arrayList;
        }

        private final List<f1> w() {
            List<o50.j> list = this.f36801a;
            w wVar = this.f36814n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                f1 f1VarV = wVar.s().f().v((o50.j) ((kotlin.reflect.jvm.internal.impl.protobuf.o) it.next()));
                if (!wVar.A(f1VarV)) {
                    f1VarV = null;
                }
                if (f1VarV != null) {
                    arrayList.add(f1VarV);
                }
            }
            return arrayList;
        }

        private final List<f1> x(t50.f fVar) {
            List<f1> listI = I();
            w wVar = this.f36814n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (kotlin.jvm.internal.s.e(((p40.m) obj).getName(), fVar)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            wVar.n(fVar, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        private final List<y0> y(t50.f fVar) {
            List<y0> listJ = J();
            w wVar = this.f36814n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listJ) {
                if (kotlin.jvm.internal.s.e(((p40.m) obj).getName(), fVar)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            wVar.o(fVar, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        private final List<y0> z() {
            List<o50.o> list = this.f36802b;
            w wVar = this.f36814n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                y0 y0VarY = g60.l0.y(wVar.s().f(), (o50.o) ((kotlin.reflect.jvm.internal.impl.protobuf.o) it.next()), false, 2, null);
                if (y0VarY != null) {
                    arrayList.add(y0VarY);
                }
            }
            return arrayList;
        }

        @Override // i60.w.a
        public Set<t50.f> a() {
            return (Set) j60.m.a(this.f36812l, this, f36800o[8]);
        }

        @Override // i60.w.a
        public Collection<f1> b(t50.f name, x40.b location) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(location, "location");
            if (!a().contains(name)) {
                return kotlin.collections.u.n();
            }
            Collection<f1> collection = K().get(name);
            return collection == null ? kotlin.collections.u.n() : collection;
        }

        @Override // i60.w.a
        public Collection<y0> c(t50.f name, x40.b location) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(location, "location");
            if (!d().contains(name)) {
                return kotlin.collections.u.n();
            }
            Collection<y0> collection = L().get(name);
            return collection == null ? kotlin.collections.u.n() : collection;
        }

        @Override // i60.w.a
        public Set<t50.f> d() {
            return (Set) j60.m.a(this.f36813m, this, f36800o[9]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // i60.w.a
        public void e(Collection<p40.m> result, d60.d kindFilter, z30.l<? super t50.f, Boolean> nameFilter, x40.b location) {
            kotlin.jvm.internal.s.i(result, "result");
            kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
            kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
            kotlin.jvm.internal.s.i(location, "location");
            if (kindFilter.a(d60.d.f23239c.i())) {
                for (Object obj : G()) {
                    t50.f name = ((y0) obj).getName();
                    kotlin.jvm.internal.s.h(name, "getName(...)");
                    if (nameFilter.invoke(name).booleanValue()) {
                        result.add(obj);
                    }
                }
            }
            if (kindFilter.a(d60.d.f23239c.d())) {
                for (Object obj2 : F()) {
                    t50.f name2 = ((f1) obj2).getName();
                    kotlin.jvm.internal.s.h(name2, "getName(...)");
                    if (nameFilter.invoke(name2).booleanValue()) {
                        result.add(obj2);
                    }
                }
            }
        }

        @Override // i60.w.a
        public Set<t50.f> f() {
            List<o50.s> list = this.f36803c;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w wVar = this.f36814n;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(g60.m0.b(wVar.s().g(), ((o50.s) ((kotlin.reflect.jvm.internal.impl.protobuf.o) it.next())).W()));
            }
            return linkedHashSet;
        }

        @Override // i60.w.a
        public k1 g(t50.f name) {
            kotlin.jvm.internal.s.i(name, "name");
            return M().get(name);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DeserializedMemberScope.kt */
    final class c implements a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final /* synthetic */ g40.l<Object>[] f36815j = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(c.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(c.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<t50.f, byte[]> f36816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<t50.f, byte[]> f36817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<t50.f, byte[]> f36818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final j60.g<t50.f, Collection<f1>> f36819d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final j60.g<t50.f, Collection<y0>> f36820e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final j60.h<t50.f, k1> f36821f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final j60.i f36822g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final j60.i f36823h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ w f36824i;

        /* JADX INFO: compiled from: DeserializedMemberScope.kt */
        public static final class a implements z30.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlin.reflect.jvm.internal.impl.protobuf.q f36825a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ByteArrayInputStream f36826b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ w f36827c;

            public a(kotlin.reflect.jvm.internal.impl.protobuf.q qVar, ByteArrayInputStream byteArrayInputStream, w wVar) {
                this.f36825a = qVar;
                this.f36826b = byteArrayInputStream;
                this.f36827c = wVar;
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final kotlin.reflect.jvm.internal.impl.protobuf.o invoke() {
                return (kotlin.reflect.jvm.internal.impl.protobuf.o) this.f36825a.d(this.f36826b, this.f36827c.s().c().k());
            }
        }

        public c(w wVar, List<o50.j> functionList, List<o50.o> propertyList, List<o50.s> typeAliasList) throws IOException {
            Map<t50.f, byte[]> mapI;
            kotlin.jvm.internal.s.i(functionList, "functionList");
            kotlin.jvm.internal.s.i(propertyList, "propertyList");
            kotlin.jvm.internal.s.i(typeAliasList, "typeAliasList");
            this.f36824i = wVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                t50.f fVarB = g60.m0.b(wVar.s().g(), ((o50.j) ((kotlin.reflect.jvm.internal.impl.protobuf.o) obj)).s0());
                Object arrayList = linkedHashMap.get(fVarB);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(fVarB, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f36816a = r(linkedHashMap);
            w wVar2 = this.f36824i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                t50.f fVarB2 = g60.m0.b(wVar2.s().g(), ((o50.o) ((kotlin.reflect.jvm.internal.impl.protobuf.o) obj2)).I0());
                Object arrayList2 = linkedHashMap2.get(fVarB2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(fVarB2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f36817b = r(linkedHashMap2);
            if (this.f36824i.s().c().g().c()) {
                w wVar3 = this.f36824i;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj3 : typeAliasList) {
                    t50.f fVarB3 = g60.m0.b(wVar3.s().g(), ((o50.s) ((kotlin.reflect.jvm.internal.impl.protobuf.o) obj3)).W());
                    Object arrayList3 = linkedHashMap3.get(fVarB3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap3.put(fVarB3, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                mapI = r(linkedHashMap3);
            } else {
                mapI = kotlin.collections.r0.i();
            }
            this.f36818c = mapI;
            this.f36819d = this.f36824i.s().h().c(new h0(this));
            this.f36820e = this.f36824i.s().h().c(new i0(this));
            this.f36821f = this.f36824i.s().h().i(new j0(this));
            this.f36822g = this.f36824i.s().h().f(new k0(this, this.f36824i));
            this.f36823h = this.f36824i.s().h().f(new l0(this, this.f36824i));
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.util.Collection<p40.f1> m(t50.f r6) {
            /*
                r5 = this;
                java.util.Map<t50.f, byte[]> r0 = r5.f36816a
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.j> r1 = o50.j.H
                java.lang.String r2 = "PARSER"
                kotlin.jvm.internal.s.h(r1, r2)
                i60.w r2 = r5.f36824i
                java.lang.Object r0 = r0.get(r6)
                byte[] r0 = (byte[]) r0
                if (r0 == 0) goto L2a
                i60.w r3 = r5.f36824i
                java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream
                r4.<init>(r0)
                i60.w$c$a r0 = new i60.w$c$a
                r0.<init>(r1, r4, r3)
                w60.h r0 = w60.k.o(r0)
                java.util.List r0 = w60.k.Z(r0)
                if (r0 == 0) goto L2a
                goto L2e
            L2a:
                java.util.List r0 = kotlin.collections.u.n()
            L2e:
                java.util.ArrayList r1 = new java.util.ArrayList
                int r3 = r0.size()
                r1.<init>(r3)
                java.util.Iterator r0 = r0.iterator()
            L3b:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L64
                java.lang.Object r3 = r0.next()
                o50.j r3 = (o50.j) r3
                g60.p r4 = r2.s()
                g60.l0 r4 = r4.f()
                kotlin.jvm.internal.s.f(r3)
                p40.f1 r3 = r4.v(r3)
                boolean r4 = r2.A(r3)
                if (r4 == 0) goto L5d
                goto L5e
            L5d:
                r3 = 0
            L5e:
                if (r3 == 0) goto L3b
                r1.add(r3)
                goto L3b
            L64:
                r2.n(r6, r1)
                java.util.List r6 = u60.a.c(r1)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: i60.w.c.m(t50.f):java.util.Collection");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.util.Collection<p40.y0> n(t50.f r9) {
            /*
                r8 = this;
                java.util.Map<t50.f, byte[]> r0 = r8.f36817b
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.o> r1 = o50.o.Q
                java.lang.String r2 = "PARSER"
                kotlin.jvm.internal.s.h(r1, r2)
                i60.w r2 = r8.f36824i
                java.lang.Object r0 = r0.get(r9)
                byte[] r0 = (byte[]) r0
                if (r0 == 0) goto L2a
                i60.w r3 = r8.f36824i
                java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream
                r4.<init>(r0)
                i60.w$c$a r0 = new i60.w$c$a
                r0.<init>(r1, r4, r3)
                w60.h r0 = w60.k.o(r0)
                java.util.List r0 = w60.k.Z(r0)
                if (r0 == 0) goto L2a
                goto L2e
            L2a:
                java.util.List r0 = kotlin.collections.u.n()
            L2e:
                java.util.ArrayList r1 = new java.util.ArrayList
                int r3 = r0.size()
                r1.<init>(r3)
                java.util.Iterator r0 = r0.iterator()
            L3b:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L5f
                java.lang.Object r3 = r0.next()
                o50.o r3 = (o50.o) r3
                g60.p r4 = r2.s()
                g60.l0 r4 = r4.f()
                kotlin.jvm.internal.s.f(r3)
                r5 = 2
                r6 = 0
                r7 = 0
                p40.y0 r3 = g60.l0.y(r4, r3, r7, r5, r6)
                if (r3 == 0) goto L3b
                r1.add(r3)
                goto L3b
            L5f:
                r2.o(r9, r1)
                java.util.List r9 = u60.a.c(r1)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: i60.w.c.n(t50.f):java.util.Collection");
        }

        private final k1 o(t50.f fVar) {
            o50.s sVarN0;
            byte[] bArr = this.f36818c.get(fVar);
            if (bArr == null || (sVarN0 = o50.s.n0(new ByteArrayInputStream(bArr), this.f36824i.s().c().k())) == null) {
                return null;
            }
            return this.f36824i.s().f().D(sVarN0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set p(c cVar, w wVar) {
            return a1.l(cVar.f36816a.keySet(), wVar.w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection q(c cVar, t50.f it) {
            kotlin.jvm.internal.s.i(it, "it");
            return cVar.m(it);
        }

        private final Map<t50.f, byte[]> r(Map<t50.f, ? extends Collection<? extends kotlin.reflect.jvm.internal.impl.protobuf.a>> map) throws IOException {
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.r0.e(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(kotlin.collections.u.y(iterable, 10));
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((kotlin.reflect.jvm.internal.impl.protobuf.a) it2.next()).c(byteArrayOutputStream);
                    arrayList.add(l30.j0.f45804a);
                }
                linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection s(c cVar, t50.f it) {
            kotlin.jvm.internal.s.i(it, "it");
            return cVar.n(it);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final k1 t(c cVar, t50.f it) {
            kotlin.jvm.internal.s.i(it, "it");
            return cVar.o(it);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Set u(c cVar, w wVar) {
            return a1.l(cVar.f36817b.keySet(), wVar.x());
        }

        @Override // i60.w.a
        public Set<t50.f> a() {
            return (Set) j60.m.a(this.f36822g, this, f36815j[0]);
        }

        @Override // i60.w.a
        public Collection<f1> b(t50.f name, x40.b location) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(location, "location");
            return !a().contains(name) ? kotlin.collections.u.n() : this.f36819d.invoke(name);
        }

        @Override // i60.w.a
        public Collection<y0> c(t50.f name, x40.b location) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(location, "location");
            return !d().contains(name) ? kotlin.collections.u.n() : this.f36820e.invoke(name);
        }

        @Override // i60.w.a
        public Set<t50.f> d() {
            return (Set) j60.m.a(this.f36823h, this, f36815j[1]);
        }

        @Override // i60.w.a
        public void e(Collection<p40.m> result, d60.d kindFilter, z30.l<? super t50.f, Boolean> nameFilter, x40.b location) {
            kotlin.jvm.internal.s.i(result, "result");
            kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
            kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
            kotlin.jvm.internal.s.i(location, "location");
            if (kindFilter.a(d60.d.f23239c.i())) {
                Set<t50.f> setD = d();
                ArrayList arrayList = new ArrayList();
                for (t50.f fVar : setD) {
                    if (nameFilter.invoke(fVar).booleanValue()) {
                        arrayList.addAll(c(fVar, location));
                    }
                }
                w50.l INSTANCE = w50.l.f83016a;
                kotlin.jvm.internal.s.h(INSTANCE, "INSTANCE");
                kotlin.collections.u.C(arrayList, INSTANCE);
                result.addAll(arrayList);
            }
            if (kindFilter.a(d60.d.f23239c.d())) {
                Set<t50.f> setA = a();
                ArrayList arrayList2 = new ArrayList();
                for (t50.f fVar2 : setA) {
                    if (nameFilter.invoke(fVar2).booleanValue()) {
                        arrayList2.addAll(b(fVar2, location));
                    }
                }
                w50.l INSTANCE2 = w50.l.f83016a;
                kotlin.jvm.internal.s.h(INSTANCE2, "INSTANCE");
                kotlin.collections.u.C(arrayList2, INSTANCE2);
                result.addAll(arrayList2);
            }
        }

        @Override // i60.w.a
        public Set<t50.f> f() {
            return this.f36818c.keySet();
        }

        @Override // i60.w.a
        public k1 g(t50.f name) {
            kotlin.jvm.internal.s.i(name, "name");
            return this.f36821f.invoke(name);
        }
    }

    protected w(g60.p c11, List<o50.j> functionList, List<o50.o> propertyList, List<o50.s> typeAliasList, z30.a<? extends Collection<t50.f>> classNames) {
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(functionList, "functionList");
        kotlin.jvm.internal.s.i(propertyList, "propertyList");
        kotlin.jvm.internal.s.i(typeAliasList, "typeAliasList");
        kotlin.jvm.internal.s.i(classNames, "classNames");
        this.f36796b = c11;
        this.f36797c = q(functionList, propertyList, typeAliasList);
        this.f36798d = c11.h().f(new u(classNames));
        this.f36799e = c11.h().h(new v(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set k(z30.a aVar) {
        return kotlin.collections.u.p1((Iterable) aVar.invoke());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set l(w wVar) {
        Set<t50.f> setV = wVar.v();
        if (setV == null) {
            return null;
        }
        return a1.l(a1.l(wVar.t(), wVar.f36797c.f()), setV);
    }

    private final a q(List<o50.j> list, List<o50.o> list2, List<o50.s> list3) {
        return this.f36796b.c().g().a() ? new b(this, list, list2, list3) : new c(this, list, list2, list3);
    }

    private final p40.e r(t50.f fVar) {
        return this.f36796b.c().b(p(fVar));
    }

    private final Set<t50.f> u() {
        return (Set) j60.m.b(this.f36799e, this, f36795f[1]);
    }

    private final k1 y(t50.f fVar) {
        return this.f36797c.g(fVar);
    }

    protected boolean A(f1 function) {
        kotlin.jvm.internal.s.i(function, "function");
        return true;
    }

    @Override // d60.l, d60.k
    public Set<t50.f> a() {
        return this.f36797c.a();
    }

    @Override // d60.l, d60.k
    public Collection<f1> b(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return this.f36797c.b(name, location);
    }

    @Override // d60.l, d60.k
    public Collection<y0> c(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return this.f36797c.c(name, location);
    }

    @Override // d60.l, d60.k
    public Set<t50.f> d() {
        return this.f36797c.d();
    }

    @Override // d60.l, d60.k
    public Set<t50.f> f() {
        return u();
    }

    @Override // d60.l, d60.n
    public p40.h g(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        if (z(name)) {
            return r(name);
        }
        if (this.f36797c.f().contains(name)) {
            return y(name);
        }
        return null;
    }

    protected abstract void j(Collection<p40.m> collection, z30.l<? super t50.f, Boolean> lVar);

    protected final Collection<p40.m> m(d60.d kindFilter, z30.l<? super t50.f, Boolean> nameFilter, x40.b location) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        kotlin.jvm.internal.s.i(location, "location");
        ArrayList arrayList = new ArrayList(0);
        d.a aVar = d60.d.f23239c;
        if (kindFilter.a(aVar.g())) {
            j(arrayList, nameFilter);
        }
        this.f36797c.e(arrayList, kindFilter, nameFilter, location);
        if (kindFilter.a(aVar.c())) {
            for (t50.f fVar : t()) {
                if (nameFilter.invoke(fVar).booleanValue()) {
                    u60.a.a(arrayList, r(fVar));
                }
            }
        }
        if (kindFilter.a(d60.d.f23239c.h())) {
            for (t50.f fVar2 : this.f36797c.f()) {
                if (nameFilter.invoke(fVar2).booleanValue()) {
                    u60.a.a(arrayList, this.f36797c.g(fVar2));
                }
            }
        }
        return u60.a.c(arrayList);
    }

    protected void n(t50.f name, List<f1> functions) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(functions, "functions");
    }

    protected void o(t50.f name, List<y0> descriptors) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(descriptors, "descriptors");
    }

    protected abstract t50.b p(t50.f fVar);

    protected final g60.p s() {
        return this.f36796b;
    }

    public final Set<t50.f> t() {
        return (Set) j60.m.a(this.f36798d, this, f36795f[0]);
    }

    protected abstract Set<t50.f> v();

    protected abstract Set<t50.f> w();

    protected abstract Set<t50.f> x();

    protected boolean z(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        return t().contains(name);
    }
}
