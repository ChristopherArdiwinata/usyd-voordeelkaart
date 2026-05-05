package d60;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o0;
import p40.f1;
import p40.y0;

/* JADX INFO: compiled from: StaticScopeForKotlinEnum.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f23283f = {o0.h(new f0(q.class, "functions", "getFunctions()Ljava/util/List;", 0)), o0.h(new f0(q.class, "properties", "getProperties()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p40.e f23284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j60.i f23286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j60.i f23287e;

    public q(j60.n storageManager, p40.e containingClass, boolean z11) {
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(containingClass, "containingClass");
        this.f23284b = containingClass;
        this.f23285c = z11;
        containingClass.getKind();
        p40.f fVar = p40.f.CLASS;
        this.f23286d = storageManager.f(new o(this));
        this.f23287e = storageManager.f(new p(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j(q qVar) {
        return kotlin.collections.u.q(w50.h.g(qVar.f23284b), w50.h.h(qVar.f23284b));
    }

    private final List<f1> n() {
        return (List) j60.m.a(this.f23286d, this, f23283f[0]);
    }

    private final List<y0> o() {
        return (List) j60.m.a(this.f23287e, this, f23283f[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(q qVar) {
        return qVar.f23285c ? kotlin.collections.u.r(w50.h.f(qVar.f23284b)) : kotlin.collections.u.n();
    }

    @Override // d60.l, d60.k
    public Collection<y0> c(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        List<y0> listO = o();
        u60.j jVar = new u60.j();
        for (Object obj : listO) {
            if (kotlin.jvm.internal.s.e(((y0) obj).getName(), name)) {
                jVar.add(obj);
            }
        }
        return jVar;
    }

    @Override // d60.l, d60.n
    public /* bridge */ /* synthetic */ p40.h g(t50.f fVar, x40.b bVar) {
        return (p40.h) k(fVar, bVar);
    }

    public Void k(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        return null;
    }

    @Override // d60.l, d60.n
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public List<p40.b> e(d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        return kotlin.collections.u.P0(n(), o());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d60.l, d60.k
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public u60.j<f1> b(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        List<f1> listN = n();
        u60.j<f1> jVar = new u60.j<>();
        for (Object obj : listN) {
            if (kotlin.jvm.internal.s.e(((f1) obj).getName(), name)) {
                jVar.add(obj);
            }
        }
        return jVar;
    }
}
