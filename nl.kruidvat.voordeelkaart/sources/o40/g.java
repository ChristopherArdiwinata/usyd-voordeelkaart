package o40;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o0;
import m40.p;
import p40.e0;
import p40.g1;
import p40.h0;
import p40.n0;

/* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements r40.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final t50.f f56177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final t50.b f56178h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f56179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z30.l<h0, p40.m> f56180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j60.i f56181c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f56175e = {o0.h(new f0(g.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f56174d = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final t50.c f56176f = m40.p.B;

    /* JADX INFO: compiled from: JvmBuiltInClassDescriptorFactory.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final t50.b a() {
            return g.f56178h;
        }

        private a() {
        }
    }

    static {
        t50.d dVar = p.a.f49265d;
        f56177g = dVar.j();
        f56178h = t50.b.f71088d.c(dVar.m());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(j60.n storageManager, h0 moduleDescriptor, z30.l<? super h0, ? extends p40.m> computeContainingDeclaration) {
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.s.i(computeContainingDeclaration, "computeContainingDeclaration");
        this.f56179a = moduleDescriptor;
        this.f56180b = computeContainingDeclaration;
        this.f56181c = storageManager.f(new e(this, storageManager));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m40.c d(h0 module) {
        kotlin.jvm.internal.s.i(module, "module");
        List<n0> listF0 = module.p0(f56176f).f0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF0) {
            if (obj instanceof m40.c) {
                arrayList.add(obj);
            }
        }
        return (m40.c) kotlin.collections.u.s0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s40.k h(g gVar, j60.n nVar) {
        s40.k kVar = new s40.k(gVar.f56180b.invoke(gVar.f56179a), f56177g, e0.ABSTRACT, p40.f.INTERFACE, kotlin.collections.u.e(gVar.f56179a.f().i()), g1.f60915a, false, nVar);
        kVar.J0(new o40.a(nVar, kVar), a1.d(), null);
        return kVar;
    }

    private final s40.k i() {
        return (s40.k) j60.m.a(this.f56181c, this, f56175e[0]);
    }

    @Override // r40.b
    public boolean a(t50.c packageFqName, t50.f name) {
        kotlin.jvm.internal.s.i(packageFqName, "packageFqName");
        kotlin.jvm.internal.s.i(name, "name");
        return kotlin.jvm.internal.s.e(name, f56177g) && kotlin.jvm.internal.s.e(packageFqName, f56176f);
    }

    @Override // r40.b
    public Collection<p40.e> b(t50.c packageFqName) {
        kotlin.jvm.internal.s.i(packageFqName, "packageFqName");
        return kotlin.jvm.internal.s.e(packageFqName, f56176f) ? a1.c(i()) : a1.d();
    }

    @Override // r40.b
    public p40.e c(t50.b classId) {
        kotlin.jvm.internal.s.i(classId, "classId");
        if (kotlin.jvm.internal.s.e(classId, f56178h)) {
            return i();
        }
        return null;
    }

    public /* synthetic */ g(j60.n nVar, h0 h0Var, z30.l lVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, h0Var, (i11 & 4) != 0 ? f.f56173a : lVar);
    }
}
