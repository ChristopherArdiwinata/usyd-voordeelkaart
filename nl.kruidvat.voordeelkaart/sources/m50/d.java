package m50;

import g60.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k60.t0;
import m50.a0;
import m50.x;
import p40.g1;
import y50.t;

/* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d<A, C> extends e<A, g<? extends A, ? extends C>> implements g60.e<A, C> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j60.g<x, g<A, C>> f49336c;

    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
    public static final class a implements x.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d<A, C> f49337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HashMap<a0, List<A>> f49338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x f49339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ HashMap<a0, C> f49340d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ HashMap<a0, C> f49341e;

        /* JADX INFO: renamed from: m50.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
        public final class C0727a extends b implements x.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a f49342d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0727a(a aVar, a0 signature) {
                super(aVar, signature);
                kotlin.jvm.internal.s.i(signature, "signature");
                this.f49342d = aVar;
            }

            @Override // m50.x.e
            public x.a b(int i11, t50.b classId, g1 source) {
                kotlin.jvm.internal.s.i(classId, "classId");
                kotlin.jvm.internal.s.i(source, "source");
                a0 a0VarE = a0.f49332b.e(d(), i11);
                List<A> arrayList = this.f49342d.f49338b.get(a0VarE);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f49342d.f49338b.put(a0VarE, arrayList);
                }
                return this.f49342d.f49337a.A(classId, source, arrayList);
            }
        }

        /* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
        public class b implements x.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final a0 f49343a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ArrayList<A> f49344b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f49345c;

            public b(a aVar, a0 signature) {
                kotlin.jvm.internal.s.i(signature, "signature");
                this.f49345c = aVar;
                this.f49343a = signature;
                this.f49344b = new ArrayList<>();
            }

            @Override // m50.x.c
            public void a() {
                if (this.f49344b.isEmpty()) {
                    return;
                }
                this.f49345c.f49338b.put(this.f49343a, this.f49344b);
            }

            @Override // m50.x.c
            public x.a c(t50.b classId, g1 source) {
                kotlin.jvm.internal.s.i(classId, "classId");
                kotlin.jvm.internal.s.i(source, "source");
                return this.f49345c.f49337a.A(classId, source, this.f49344b);
            }

            protected final a0 d() {
                return this.f49343a;
            }
        }

        a(d<A, C> dVar, HashMap<a0, List<A>> map, x xVar, HashMap<a0, C> map2, HashMap<a0, C> map3) {
            this.f49337a = dVar;
            this.f49338b = map;
            this.f49339c = xVar;
            this.f49340d = map2;
            this.f49341e = map3;
        }

        @Override // m50.x.d
        public x.c a(t50.f name, String desc, Object obj) {
            C cL;
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(desc, "desc");
            a0.a aVar = a0.f49332b;
            String strB = name.b();
            kotlin.jvm.internal.s.h(strB, "asString(...)");
            a0 a0VarA = aVar.a(strB, desc);
            if (obj != null && (cL = this.f49337a.L(desc, obj)) != null) {
                this.f49341e.put(a0VarA, cL);
            }
            return new b(this, a0VarA);
        }

        @Override // m50.x.d
        public x.e b(t50.f name, String desc) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(desc, "desc");
            a0.a aVar = a0.f49332b;
            String strB = name.b();
            kotlin.jvm.internal.s.h(strB, "asString(...)");
            return new C0727a(this, aVar.d(strB, desc));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j60.n storageManager, v kotlinClassFinder) {
        super(kotlinClassFinder);
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(kotlinClassFinder, "kotlinClassFinder");
        this.f49336c = storageManager.c(new m50.a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object J(g loadConstantFromProperty, a0 it) {
        kotlin.jvm.internal.s.i(loadConstantFromProperty, "$this$loadConstantFromProperty");
        kotlin.jvm.internal.s.i(it, "it");
        return loadConstantFromProperty.b().get(it);
    }

    private final g<A, C> K(x xVar) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        xVar.d(new a(this, map, xVar, map3, map2), s(xVar));
        return new g<>(map, map2, map3);
    }

    private final C M(o0 o0Var, o50.o oVar, g60.d dVar, t0 t0Var, z30.p<? super g<? extends A, ? extends C>, ? super a0, ? extends C> pVar) {
        C cInvoke;
        x xVarQ = q(o0Var, e.f49347b.a(o0Var, true, true, q50.b.D.d(oVar.D0()), s50.h.f(oVar), w(), x()));
        if (xVarQ == null) {
            return null;
        }
        a0 a0VarT = t(oVar, o0Var.b(), o0Var.d(), dVar, xVarQ.e().d().d(n.f49413b.a()));
        if (a0VarT == null || (cInvoke = pVar.invoke(this.f49336c.invoke(xVarQ), a0VarT)) == null) {
            return null;
        }
        return m40.t.d(t0Var) ? P(cInvoke) : cInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object N(g loadConstantFromProperty, a0 it) {
        kotlin.jvm.internal.s.i(loadConstantFromProperty, "$this$loadConstantFromProperty");
        kotlin.jvm.internal.s.i(it, "it");
        return loadConstantFromProperty.c().get(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g O(d dVar, x kotlinClass) {
        kotlin.jvm.internal.s.i(kotlinClass, "kotlinClass");
        return dVar.K(kotlinClass);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // m50.e
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public g<A, C> r(x binaryClass) {
        kotlin.jvm.internal.s.i(binaryClass, "binaryClass");
        return this.f49336c.invoke(binaryClass);
    }

    protected final boolean I(t50.b annotationClassId, Map<t50.f, ? extends y50.g<?>> arguments) {
        kotlin.jvm.internal.s.i(annotationClassId, "annotationClassId");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        if (!kotlin.jvm.internal.s.e(annotationClassId, l40.a.f45890a.a())) {
            return false;
        }
        y50.g<?> gVar = arguments.get(t50.f.i("value"));
        y50.t tVar = gVar instanceof y50.t ? (y50.t) gVar : null;
        if (tVar == null) {
            return false;
        }
        t.b bVarB = tVar.b();
        t.b.C1315b c1315b = bVarB instanceof t.b.C1315b ? (t.b.C1315b) bVarB : null;
        if (c1315b == null) {
            return false;
        }
        return y(c1315b.b());
    }

    protected abstract C L(String str, Object obj);

    protected abstract C P(C c11);

    @Override // g60.e
    public C c(o0 container, o50.o proto, t0 expectedType) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(expectedType, "expectedType");
        return M(container, proto, g60.d.PROPERTY, expectedType, c.f49335a);
    }

    @Override // g60.e
    public C m(o0 container, o50.o proto, t0 expectedType) {
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(proto, "proto");
        kotlin.jvm.internal.s.i(expectedType, "expectedType");
        return M(container, proto, g60.d.PROPERTY_GETTER, expectedType, b.f49334a);
    }
}
