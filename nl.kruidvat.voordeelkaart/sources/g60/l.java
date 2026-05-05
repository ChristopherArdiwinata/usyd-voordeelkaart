package g60;

import java.util.Iterator;
import java.util.Set;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m40.p;
import p40.g1;
import q50.j;

/* JADX INFO: compiled from: ClassDeserializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f31362c = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<t50.b> f31363d = a1.c(t50.b.f71088d.c(p.a.f49265d.m()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f31364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z30.l<a, p40.e> f31365b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ClassDeserializer.kt */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t50.b f31366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i f31367b;

        public a(t50.b classId, i iVar) {
            kotlin.jvm.internal.s.i(classId, "classId");
            this.f31366a = classId;
            this.f31367b = iVar;
        }

        public final i a() {
            return this.f31367b;
        }

        public final t50.b b() {
            return this.f31366a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && kotlin.jvm.internal.s.e(this.f31366a, ((a) obj).f31366a);
        }

        public int hashCode() {
            return this.f31366a.hashCode();
        }
    }

    /* JADX INFO: compiled from: ClassDeserializer.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set<t50.b> a() {
            return l.f31363d;
        }

        private b() {
        }
    }

    public l(n components) {
        kotlin.jvm.internal.s.i(components, "components");
        this.f31364a = components;
        this.f31365b = components.u().i(new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.e c(l lVar, a key) {
        kotlin.jvm.internal.s.i(key, "key");
        return lVar.d(key);
    }

    private final p40.e d(a aVar) {
        Object next;
        p pVarA;
        t50.b bVarB = aVar.b();
        Iterator<r40.b> it = this.f31364a.l().iterator();
        while (it.hasNext()) {
            p40.e eVarC = it.next().c(bVarB);
            if (eVarC != null) {
                return eVarC;
            }
        }
        if (f31363d.contains(bVarB)) {
            return null;
        }
        i iVarA = aVar.a();
        if (iVarA == null && (iVarA = this.f31364a.e().a(bVarB)) == null) {
            return null;
        }
        q50.d dVarA = iVarA.a();
        o50.c cVarB = iVarA.b();
        q50.a aVarC = iVarA.c();
        g1 g1VarD = iVarA.d();
        t50.b bVarE = bVarB.e();
        if (bVarE != null) {
            p40.e eVarF = f(this, bVarE, null, 2, null);
            i60.m mVar = eVarF instanceof i60.m ? (i60.m) eVarF : null;
            if (mVar == null || !mVar.j1(bVarB.h())) {
                return null;
            }
            pVarA = mVar.c1();
        } else {
            Iterator<T> it2 = p40.s0.c(this.f31364a.s(), bVarB.f()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                p40.n0 n0Var = (p40.n0) next;
                if (!(n0Var instanceof r) || ((r) n0Var).J0(bVarB.h())) {
                    break;
                }
            }
            p40.n0 n0Var2 = (p40.n0) next;
            if (n0Var2 == null) {
                return null;
            }
            n nVar = this.f31364a;
            o50.u uVarZ0 = cVarB.Z0();
            kotlin.jvm.internal.s.h(uVarZ0, "getTypeTable(...)");
            q50.h hVar = new q50.h(uVarZ0);
            j.a aVar2 = q50.j.f62522b;
            o50.x xVarB1 = cVarB.b1();
            kotlin.jvm.internal.s.h(xVarB1, "getVersionRequirementTable(...)");
            pVarA = nVar.a(n0Var2, dVarA, hVar, aVar2.a(xVarB1), aVarC, null);
            aVarC = aVarC;
        }
        return new i60.m(pVarA, cVarB, dVarA, aVarC, g1VarD);
    }

    public static /* synthetic */ p40.e f(l lVar, t50.b bVar, i iVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            iVar = null;
        }
        return lVar.e(bVar, iVar);
    }

    public final p40.e e(t50.b classId, i iVar) {
        kotlin.jvm.internal.s.i(classId, "classId");
        return this.f31365b.invoke(new a(classId, iVar));
    }
}
