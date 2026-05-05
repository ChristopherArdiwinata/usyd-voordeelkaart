package m60;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.a1;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.n;
import p40.g0;
import p40.h0;
import p40.o;
import p40.u0;

/* JADX INFO: compiled from: ErrorModuleDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f49464a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t50.f f49465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<h0> f49466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<h0> f49467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set<h0> f49468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final l30.m f49469f;

    static {
        t50.f fVarL = t50.f.l(b.ERROR_MODULE.b());
        s.h(fVarL, "special(...)");
        f49465b = fVarL;
        f49466c = u.n();
        f49467d = u.n();
        f49468e = a1.d();
        f49469f = n.b(d.f49463a);
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m40.g z0() {
        return m40.g.f49200h.a();
    }

    public t50.f D0() {
        return f49465b;
    }

    @Override // p40.h0
    public <T> T E(g0<T> capability) {
        s.i(capability, "capability");
        return null;
    }

    @Override // p40.m
    public p40.m b() {
        return null;
    }

    @Override // p40.h0
    public m40.j f() {
        return (m40.j) f49469f.getValue();
    }

    @Override // q40.a
    public q40.h getAnnotations() {
        return q40.h.f62446x0.b();
    }

    @Override // p40.j0
    public t50.f getName() {
        return D0();
    }

    @Override // p40.h0
    public Collection<t50.c> n(t50.c fqName, z30.l<? super t50.f, Boolean> nameFilter) {
        s.i(fqName, "fqName");
        s.i(nameFilter, "nameFilter");
        return u.n();
    }

    @Override // p40.h0
    public u0 p0(t50.c fqName) {
        s.i(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // p40.m
    public <R, D> R r0(o<R, D> visitor, D d11) {
        s.i(visitor, "visitor");
        return null;
    }

    @Override // p40.h0
    public boolean v0(h0 targetModule) {
        s.i(targetModule, "targetModule");
        return false;
    }

    @Override // p40.h0
    public List<h0> x0() {
        return f49467d;
    }

    @Override // p40.m
    public p40.m a() {
        return this;
    }
}
