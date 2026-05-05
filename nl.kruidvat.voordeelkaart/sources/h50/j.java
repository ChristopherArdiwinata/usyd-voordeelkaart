package h50;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k60.e1;
import k60.k2;
import k60.p2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.s1;

/* JADX INFO: compiled from: LazyJavaAnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements f50.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f34543i = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(j.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(j.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(j.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g50.k f34544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k50.a f34545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j60.j f34546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j60.i f34547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j50.a f34548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j60.i f34549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f34550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f34551h;

    public j(g50.k c11, k50.a javaAnnotation, boolean z11) {
        kotlin.jvm.internal.s.i(c11, "c");
        kotlin.jvm.internal.s.i(javaAnnotation, "javaAnnotation");
        this.f34544a = c11;
        this.f34545b = javaAnnotation;
        this.f34546c = c11.e().h(new g(this));
        this.f34547d = c11.e().f(new h(this));
        this.f34548e = c11.a().t().a(javaAnnotation);
        this.f34549f = c11.e().f(new i(this));
        this.f34550g = javaAnnotation.f();
        this.f34551h = javaAnnotation.E() || z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map h(j jVar) {
        Collection<k50.b> collectionC = jVar.f34545b.c();
        ArrayList arrayList = new ArrayList();
        for (k50.b bVar : collectionC) {
            t50.f name = bVar.getName();
            if (name == null) {
                name = d50.j0.f23132c;
            }
            y50.g<?> gVarN = jVar.n(bVar);
            l30.s sVarA = gVarN != null ? l30.z.a(name, gVarN) : null;
            if (sVarA != null) {
                arrayList.add(sVarA);
            }
        }
        return kotlin.collections.r0.s(arrayList);
    }

    private final p40.e i(t50.c cVar) {
        return p40.y.d(this.f34544a.d(), t50.b.f71088d.c(cVar), this.f34544a.a().b().f().r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t50.c j(j jVar) {
        t50.b bVarA = jVar.f34545b.a();
        if (bVarA != null) {
            return bVarA.a();
        }
        return null;
    }

    private final y50.g<?> n(k50.b bVar) {
        if (bVar instanceof k50.o) {
            return y50.i.f(y50.i.f90023a, ((k50.o) bVar).getValue(), null, 2, null);
        }
        if (bVar instanceof k50.m) {
            k50.m mVar = (k50.m) bVar;
            return q(mVar.c(), mVar.d());
        }
        if (!(bVar instanceof k50.e)) {
            if (bVar instanceof k50.c) {
                return o(((k50.c) bVar).a());
            }
            if (bVar instanceof k50.h) {
                return r(((k50.h) bVar).b());
            }
            return null;
        }
        k50.e eVar = (k50.e) bVar;
        t50.f name = eVar.getName();
        if (name == null) {
            name = d50.j0.f23132c;
        }
        kotlin.jvm.internal.s.f(name);
        return p(name, eVar.getElements());
    }

    private final y50.g<?> o(k50.a aVar) {
        return new y50.a(new j(this.f34544a, aVar, false, 4, null));
    }

    private final y50.g<?> p(t50.f fVar, List<? extends k50.b> list) {
        k60.t0 t0VarM;
        if (k60.x0.a(getType())) {
            return null;
        }
        p40.e eVarL = a60.e.l(this);
        kotlin.jvm.internal.s.f(eVarL);
        s1 s1VarB = e50.a.b(fVar, eVarL);
        if (s1VarB == null || (t0VarM = s1VarB.getType()) == null) {
            t0VarM = this.f34544a.a().m().f().m(p2.INVARIANT, m60.l.d(m60.k.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
            kotlin.jvm.internal.s.h(t0VarM, "getArrayType(...)");
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            y50.g<?> gVarN = n((k50.b) it.next());
            if (gVarN == null) {
                gVarN = new y50.v();
            }
            arrayList.add(gVarN);
        }
        return y50.i.f90023a.b(arrayList, t0VarM);
    }

    private final y50.g<?> q(t50.b bVar, t50.f fVar) {
        if (bVar == null || fVar == null) {
            return null;
        }
        return new y50.k(bVar, fVar);
    }

    private final y50.g<?> r(k50.x xVar) {
        return y50.t.f90037b.a(this.f34544a.g().p(xVar, i50.b.b(k2.COMMON, false, false, null, 7, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e1 s(j jVar) {
        t50.c cVarE = jVar.e();
        if (cVarE == null) {
            return m60.l.d(m60.k.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, jVar.f34545b.toString());
        }
        p40.e eVarF = o40.d.f(o40.d.f56170a, cVarE, jVar.f34544a.d().f(), null, 4, null);
        if (eVarF == null) {
            k50.g gVarU = jVar.f34545b.u();
            eVarF = gVarU != null ? jVar.f34544a.a().n().a(gVarU) : null;
            if (eVarF == null) {
                eVarF = jVar.i(cVarE);
            }
        }
        return eVarF.o();
    }

    @Override // q40.c
    public Map<t50.f, y50.g<?>> a() {
        return (Map) j60.m.a(this.f34549f, this, f34543i[2]);
    }

    @Override // q40.c
    public t50.c e() {
        return (t50.c) j60.m.b(this.f34546c, this, f34543i[0]);
    }

    @Override // f50.g
    public boolean f() {
        return this.f34550g;
    }

    @Override // q40.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public j50.a g() {
        return this.f34548e;
    }

    @Override // q40.c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public e1 getType() {
        return (e1) j60.m.a(this.f34547d, this, f34543i[1]);
    }

    public final boolean m() {
        return this.f34551h;
    }

    public String toString() {
        return v50.n.O(v50.n.f80199h, this, null, 2, null);
    }

    public /* synthetic */ j(g50.k kVar, k50.a aVar, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, aVar, (i11 & 4) != 0 ? false : z11);
    }
}
