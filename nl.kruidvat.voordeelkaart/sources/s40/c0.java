package s40;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f0> f67098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<f0> f67099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<f0> f67100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<f0> f67101d;

    public c0(List<f0> allDependencies, Set<f0> modulesWhoseInternalsAreVisible, List<f0> directExpectedByDependencies, Set<f0> allExpectedByDependencies) {
        kotlin.jvm.internal.s.i(allDependencies, "allDependencies");
        kotlin.jvm.internal.s.i(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        kotlin.jvm.internal.s.i(directExpectedByDependencies, "directExpectedByDependencies");
        kotlin.jvm.internal.s.i(allExpectedByDependencies, "allExpectedByDependencies");
        this.f67098a = allDependencies;
        this.f67099b = modulesWhoseInternalsAreVisible;
        this.f67100c = directExpectedByDependencies;
        this.f67101d = allExpectedByDependencies;
    }

    @Override // s40.b0
    public List<f0> a() {
        return this.f67098a;
    }

    @Override // s40.b0
    public List<f0> b() {
        return this.f67100c;
    }

    @Override // s40.b0
    public Set<f0> c() {
        return this.f67099b;
    }
}
