package s40;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.h0;
import s40.i0;

/* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends m implements p40.h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j60.n f67107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m40.j f67108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t50.f f67109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<p40.g0<?>, Object> f67110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i0 f67111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b0 f67112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p40.o0 f67113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f67114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j60.g<t50.c, p40.u0> f67115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final l30.m f67116l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(t50.f moduleName, j60.n storageManager, m40.j builtIns, u50.a aVar) {
        this(moduleName, storageManager, builtIns, aVar, null, null, 48, null);
        kotlin.jvm.internal.s.i(moduleName, "moduleName");
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(builtIns, "builtIns");
    }

    private final String K0() {
        String string = getName().toString();
        kotlin.jvm.internal.s.h(string, "toString(...)");
        return string;
    }

    private final l M0() {
        return (l) this.f67116l.getValue();
    }

    private final boolean O0() {
        return this.f67113i != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l Q0(f0 f0Var) {
        b0 b0Var = f0Var.f67112h;
        if (b0Var == null) {
            throw new AssertionError("Dependencies of module " + f0Var.K0() + " were not set before querying module content");
        }
        List<f0> listA = b0Var.a();
        f0Var.J0();
        listA.contains(f0Var);
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            ((f0) it.next()).O0();
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listA, 10));
        Iterator<T> it2 = listA.iterator();
        while (it2.hasNext()) {
            p40.o0 o0Var = ((f0) it2.next()).f67113i;
            kotlin.jvm.internal.s.f(o0Var);
            arrayList.add(o0Var);
        }
        return new l(arrayList, "CompositeProvider@ModuleDescriptor for " + f0Var.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p40.u0 R0(f0 f0Var, t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return f0Var.f67111g.a(f0Var, fqName, f0Var.f67107c);
    }

    @Override // p40.h0
    public <T> T E(p40.g0<T> capability) {
        kotlin.jvm.internal.s.i(capability, "capability");
        T t11 = (T) this.f67110f.get(capability);
        if (t11 == null) {
            return null;
        }
        return t11;
    }

    public void J0() {
        if (P0()) {
            return;
        }
        p40.b0.a(this);
    }

    public final p40.o0 L0() {
        J0();
        return M0();
    }

    public final void N0(p40.o0 providerForModuleContent) {
        kotlin.jvm.internal.s.i(providerForModuleContent, "providerForModuleContent");
        O0();
        this.f67113i = providerForModuleContent;
    }

    public boolean P0() {
        return this.f67114j;
    }

    public final void S0(List<f0> descriptors) {
        kotlin.jvm.internal.s.i(descriptors, "descriptors");
        T0(descriptors, a1.d());
    }

    public final void T0(List<f0> descriptors, Set<f0> friends) {
        kotlin.jvm.internal.s.i(descriptors, "descriptors");
        kotlin.jvm.internal.s.i(friends, "friends");
        U0(new c0(descriptors, friends, kotlin.collections.u.n(), a1.d()));
    }

    public final void U0(b0 dependencies) {
        kotlin.jvm.internal.s.i(dependencies, "dependencies");
        this.f67112h = dependencies;
    }

    public final void V0(f0... descriptors) {
        kotlin.jvm.internal.s.i(descriptors, "descriptors");
        S0(kotlin.collections.n.i1(descriptors));
    }

    @Override // p40.m
    public /* bridge */ p40.m b() {
        return h0.a.b(this);
    }

    @Override // p40.h0
    public m40.j f() {
        return this.f67108d;
    }

    @Override // p40.h0
    public Collection<t50.c> n(t50.c fqName, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        J0();
        return L0().n(fqName, nameFilter);
    }

    @Override // p40.h0
    public p40.u0 p0(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        J0();
        return this.f67115k.invoke(fqName);
    }

    @Override // p40.m
    public /* bridge */ <R, D> R r0(p40.o<R, D> oVar, D d11) {
        return (R) h0.a.a(this, oVar, d11);
    }

    @Override // s40.m
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        if (!P0()) {
            sb2.append(" !isValid");
        }
        sb2.append(" packageFragmentProvider: ");
        p40.o0 o0Var = this.f67113i;
        sb2.append(o0Var != null ? o0Var.getClass().getSimpleName() : null);
        return sb2.toString();
    }

    @Override // p40.h0
    public boolean v0(p40.h0 targetModule) {
        kotlin.jvm.internal.s.i(targetModule, "targetModule");
        if (kotlin.jvm.internal.s.e(this, targetModule)) {
            return true;
        }
        b0 b0Var = this.f67112h;
        kotlin.jvm.internal.s.f(b0Var);
        return kotlin.collections.u.h0(b0Var.c(), targetModule) || x0().contains(targetModule) || targetModule.x0().contains(this);
    }

    @Override // p40.h0
    public List<p40.h0> x0() {
        b0 b0Var = this.f67112h;
        if (b0Var != null) {
            return b0Var.b();
        }
        throw new AssertionError("Dependencies of module " + K0() + " were not set");
    }

    public /* synthetic */ f0(t50.f fVar, j60.n nVar, m40.j jVar, u50.a aVar, Map map, t50.f fVar2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, nVar, jVar, (i11 & 8) != 0 ? null : aVar, (i11 & 16) != 0 ? kotlin.collections.r0.i() : map, (i11 & 32) != 0 ? null : fVar2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(t50.f moduleName, j60.n storageManager, m40.j builtIns, u50.a aVar, Map<p40.g0<?>, ? extends Object> capabilities, t50.f fVar) {
        super(q40.h.f62446x0.b(), moduleName);
        kotlin.jvm.internal.s.i(moduleName, "moduleName");
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(builtIns, "builtIns");
        kotlin.jvm.internal.s.i(capabilities, "capabilities");
        this.f67107c = storageManager;
        this.f67108d = builtIns;
        this.f67109e = fVar;
        if (moduleName.j()) {
            this.f67110f = capabilities;
            i0 i0Var = (i0) E(i0.f67148a.a());
            this.f67111g = i0Var == null ? i0.b.f67151b : i0Var;
            this.f67114j = true;
            this.f67115k = storageManager.c(new d0(this));
            this.f67116l = l30.n.b(new e0(this));
            return;
        }
        throw new IllegalArgumentException("Module name must be special: " + moduleName);
    }
}
