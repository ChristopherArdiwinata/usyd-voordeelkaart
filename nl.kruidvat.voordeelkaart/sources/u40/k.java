package u40;

import g60.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import m50.k;
import p40.h0;

/* JADX INFO: compiled from: RuntimeModuleData.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f75094c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f75095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u40.a f75096b;

    /* JADX INFO: compiled from: RuntimeModuleData.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(ClassLoader classLoader) {
            s.i(classLoader, "classLoader");
            g gVar = new g(classLoader);
            k.a aVar = m50.k.f49408b;
            ClassLoader classLoader2 = j0.class.getClassLoader();
            s.h(classLoader2, "getClassLoader(...)");
            k.a.C0731a c0731aA = aVar.a(gVar, new g(classLoader2), new d(classLoader), "runtime module for " + classLoader, j.f75093b, l.f75097a);
            return new k(c0731aA.a().a(), new u40.a(c0731aA.b(), gVar), null);
        }

        private a() {
        }
    }

    public /* synthetic */ k(n nVar, u40.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, aVar);
    }

    public final n a() {
        return this.f75095a;
    }

    public final h0 b() {
        return this.f75095a.q();
    }

    public final u40.a c() {
        return this.f75096b;
    }

    private k(n nVar, u40.a aVar) {
        this.f75095a = nVar;
        this.f75096b = aVar;
    }
}
