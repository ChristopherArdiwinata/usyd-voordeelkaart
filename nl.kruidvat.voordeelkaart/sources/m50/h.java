package m50;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import k60.t0;
import m50.x;
import p40.g1;
import p40.m0;
import p40.s1;

/* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends d<q40.c, y50.g<?>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p40.h0 f49357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m0 f49358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g60.g f49359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private q50.c f49360g;

    /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
    private abstract class a implements x.a {

        /* JADX INFO: renamed from: m50.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
        public static final class C0729a implements x.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ x.a f49362a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.a f49363b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f49364c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ t50.f f49365d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ ArrayList<q40.c> f49366e;

            C0729a(x.a aVar, a aVar2, t50.f fVar, ArrayList<q40.c> arrayList) {
                this.f49363b = aVar;
                this.f49364c = aVar2;
                this.f49365d = fVar;
                this.f49366e = arrayList;
                this.f49362a = aVar;
            }

            @Override // m50.x.a
            public void a() {
                this.f49363b.a();
                this.f49364c.h(this.f49365d, new y50.a((q40.c) kotlin.collections.u.T0(this.f49366e)));
            }

            @Override // m50.x.a
            public void b(t50.f fVar, Object obj) {
                this.f49362a.b(fVar, obj);
            }

            @Override // m50.x.a
            public x.a c(t50.f fVar, t50.b classId) {
                kotlin.jvm.internal.s.i(classId, "classId");
                return this.f49362a.c(fVar, classId);
            }

            @Override // m50.x.a
            public void d(t50.f fVar, t50.b enumClassId, t50.f enumEntryName) {
                kotlin.jvm.internal.s.i(enumClassId, "enumClassId");
                kotlin.jvm.internal.s.i(enumEntryName, "enumEntryName");
                this.f49362a.d(fVar, enumClassId, enumEntryName);
            }

            @Override // m50.x.a
            public void e(t50.f fVar, y50.f value) {
                kotlin.jvm.internal.s.i(value, "value");
                this.f49362a.e(fVar, value);
            }

            @Override // m50.x.a
            public x.b f(t50.f fVar) {
                return this.f49362a.f(fVar);
            }
        }

        /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
        public static final class b implements x.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ArrayList<y50.g<?>> f49367a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f49368b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ t50.f f49369c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f49370d;

            /* JADX INFO: renamed from: m50.h$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
            public static final class C0730a implements x.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final /* synthetic */ x.a f49371a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ x.a f49372b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ b f49373c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ArrayList<q40.c> f49374d;

                C0730a(x.a aVar, b bVar, ArrayList<q40.c> arrayList) {
                    this.f49372b = aVar;
                    this.f49373c = bVar;
                    this.f49374d = arrayList;
                    this.f49371a = aVar;
                }

                @Override // m50.x.a
                public void a() {
                    this.f49372b.a();
                    this.f49373c.f49367a.add(new y50.a((q40.c) kotlin.collections.u.T0(this.f49374d)));
                }

                @Override // m50.x.a
                public void b(t50.f fVar, Object obj) {
                    this.f49371a.b(fVar, obj);
                }

                @Override // m50.x.a
                public x.a c(t50.f fVar, t50.b classId) {
                    kotlin.jvm.internal.s.i(classId, "classId");
                    return this.f49371a.c(fVar, classId);
                }

                @Override // m50.x.a
                public void d(t50.f fVar, t50.b enumClassId, t50.f enumEntryName) {
                    kotlin.jvm.internal.s.i(enumClassId, "enumClassId");
                    kotlin.jvm.internal.s.i(enumEntryName, "enumEntryName");
                    this.f49371a.d(fVar, enumClassId, enumEntryName);
                }

                @Override // m50.x.a
                public void e(t50.f fVar, y50.f value) {
                    kotlin.jvm.internal.s.i(value, "value");
                    this.f49371a.e(fVar, value);
                }

                @Override // m50.x.a
                public x.b f(t50.f fVar) {
                    return this.f49371a.f(fVar);
                }
            }

            b(h hVar, t50.f fVar, a aVar) {
                this.f49368b = hVar;
                this.f49369c = fVar;
                this.f49370d = aVar;
            }

            @Override // m50.x.b
            public void a() {
                this.f49370d.g(this.f49369c, this.f49367a);
            }

            @Override // m50.x.b
            public void b(y50.f value) {
                kotlin.jvm.internal.s.i(value, "value");
                this.f49367a.add(new y50.t(value));
            }

            @Override // m50.x.b
            public void c(t50.b enumClassId, t50.f enumEntryName) {
                kotlin.jvm.internal.s.i(enumClassId, "enumClassId");
                kotlin.jvm.internal.s.i(enumEntryName, "enumEntryName");
                this.f49367a.add(new y50.k(enumClassId, enumEntryName));
            }

            @Override // m50.x.b
            public void d(Object obj) {
                this.f49367a.add(this.f49368b.R(this.f49369c, obj));
            }

            @Override // m50.x.b
            public x.a e(t50.b classId) {
                kotlin.jvm.internal.s.i(classId, "classId");
                ArrayList arrayList = new ArrayList();
                h hVar = this.f49368b;
                g1 NO_SOURCE = g1.f60915a;
                kotlin.jvm.internal.s.h(NO_SOURCE, "NO_SOURCE");
                x.a aVarZ = hVar.z(classId, NO_SOURCE, arrayList);
                kotlin.jvm.internal.s.f(aVarZ);
                return new C0730a(aVarZ, this, arrayList);
            }
        }

        public a() {
        }

        @Override // m50.x.a
        public void b(t50.f fVar, Object obj) {
            h(fVar, h.this.R(fVar, obj));
        }

        @Override // m50.x.a
        public x.a c(t50.f fVar, t50.b classId) {
            kotlin.jvm.internal.s.i(classId, "classId");
            ArrayList arrayList = new ArrayList();
            h hVar = h.this;
            g1 NO_SOURCE = g1.f60915a;
            kotlin.jvm.internal.s.h(NO_SOURCE, "NO_SOURCE");
            x.a aVarZ = hVar.z(classId, NO_SOURCE, arrayList);
            kotlin.jvm.internal.s.f(aVarZ);
            return new C0729a(aVarZ, this, fVar, arrayList);
        }

        @Override // m50.x.a
        public void d(t50.f fVar, t50.b enumClassId, t50.f enumEntryName) {
            kotlin.jvm.internal.s.i(enumClassId, "enumClassId");
            kotlin.jvm.internal.s.i(enumEntryName, "enumEntryName");
            h(fVar, new y50.k(enumClassId, enumEntryName));
        }

        @Override // m50.x.a
        public void e(t50.f fVar, y50.f value) {
            kotlin.jvm.internal.s.i(value, "value");
            h(fVar, new y50.t(value));
        }

        @Override // m50.x.a
        public x.b f(t50.f fVar) {
            return new b(h.this, fVar, this);
        }

        public abstract void g(t50.f fVar, ArrayList<y50.g<?>> arrayList);

        public abstract void h(t50.f fVar, y50.g<?> gVar);
    }

    /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
    public static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HashMap<t50.f, y50.g<?>> f49375b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p40.e f49377d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ t50.b f49378e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ List<q40.c> f49379f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ g1 f49380g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p40.e eVar, t50.b bVar, List<q40.c> list, g1 g1Var) {
            super();
            this.f49377d = eVar;
            this.f49378e = bVar;
            this.f49379f = list;
            this.f49380g = g1Var;
            this.f49375b = new HashMap<>();
        }

        @Override // m50.x.a
        public void a() {
            if (h.this.I(this.f49378e, this.f49375b) || h.this.y(this.f49378e)) {
                return;
            }
            this.f49379f.add(new q40.d(this.f49377d.o(), this.f49375b, this.f49380g));
        }

        @Override // m50.h.a
        public void g(t50.f fVar, ArrayList<y50.g<?>> elements) {
            kotlin.jvm.internal.s.i(elements, "elements");
            if (fVar == null) {
                return;
            }
            s1 s1VarB = e50.a.b(fVar, this.f49377d);
            if (s1VarB != null) {
                HashMap<t50.f, y50.g<?>> map = this.f49375b;
                y50.i iVar = y50.i.f90023a;
                List<? extends y50.g<?>> listC = u60.a.c(elements);
                t0 type = s1VarB.getType();
                kotlin.jvm.internal.s.h(type, "getType(...)");
                map.put(fVar, iVar.b(listC, type));
                return;
            }
            if (h.this.y(this.f49378e) && kotlin.jvm.internal.s.e(fVar.b(), "value")) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : elements) {
                    if (obj instanceof y50.a) {
                        arrayList.add(obj);
                    }
                }
                List<q40.c> list = this.f49379f;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    list.add(((y50.a) it.next()).b());
                }
            }
        }

        @Override // m50.h.a
        public void h(t50.f fVar, y50.g<?> value) {
            kotlin.jvm.internal.s.i(value, "value");
            if (fVar != null) {
                this.f49375b.put(fVar, value);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(p40.h0 module, m0 notFoundClasses, j60.n storageManager, v kotlinClassFinder) {
        super(storageManager, kotlinClassFinder);
        kotlin.jvm.internal.s.i(module, "module");
        kotlin.jvm.internal.s.i(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(kotlinClassFinder, "kotlinClassFinder");
        this.f49357d = module;
        this.f49358e = notFoundClasses;
        this.f49359f = new g60.g(module, notFoundClasses);
        this.f49360g = q50.c.f62502i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final y50.g<?> R(t50.f fVar, Object obj) {
        y50.g<?> gVarE = y50.i.f90023a.e(obj, this.f49357d);
        if (gVarE != null) {
            return gVarE;
        }
        return y50.l.f90026b.a("Unsupported annotation argument: " + fVar);
    }

    private final p40.e U(t50.b bVar) {
        return p40.y.d(this.f49357d, bVar, this.f49358e);
    }

    @Override // m50.e, g60.h
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public q40.c h(o50.b proto, q50.d nameResolver) {
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
        return this.f49359f.a(proto, nameResolver);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // m50.d
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public y50.g<?> L(String desc, Object initializer) {
        kotlin.jvm.internal.s.i(desc, "desc");
        kotlin.jvm.internal.s.i(initializer, "initializer");
        if (x60.r.b0("ZBCS", desc, false, 2, null)) {
            int iIntValue = ((Integer) initializer).intValue();
            int iHashCode = desc.hashCode();
            if (iHashCode == 66) {
                if (desc.equals("B")) {
                    initializer = Byte.valueOf((byte) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 67) {
                if (desc.equals("C")) {
                    initializer = Character.valueOf((char) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 83) {
                if (desc.equals(m20.a.f49005b)) {
                    initializer = Short.valueOf((short) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 90 && desc.equals("Z")) {
                initializer = Boolean.valueOf(iIntValue != 0);
            }
            throw new AssertionError(desc);
        }
        return y50.i.f90023a.e(initializer, this.f49357d);
    }

    public void V(q50.c cVar) {
        kotlin.jvm.internal.s.i(cVar, "<set-?>");
        this.f49360g = cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // m50.d
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public y50.g<?> P(y50.g<?> constant) {
        kotlin.jvm.internal.s.i(constant, "constant");
        return constant instanceof y50.d ? new y50.b0(((y50.d) constant).b().byteValue()) : constant instanceof y50.x ? new y50.e0(((y50.x) constant).b().shortValue()) : constant instanceof y50.n ? new y50.c0(((y50.n) constant).b().intValue()) : constant instanceof y50.u ? new y50.d0(((y50.u) constant).b().longValue()) : constant;
    }

    @Override // m50.e
    public q50.c x() {
        return this.f49360g;
    }

    @Override // m50.e
    protected x.a z(t50.b annotationClassId, g1 source, List<q40.c> result) {
        kotlin.jvm.internal.s.i(annotationClassId, "annotationClassId");
        kotlin.jvm.internal.s.i(source, "source");
        kotlin.jvm.internal.s.i(result, "result");
        return new b(U(annotationClassId), annotationClassId, result, source);
    }
}
