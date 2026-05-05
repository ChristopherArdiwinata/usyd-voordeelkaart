package g60;

/* JADX INFO: compiled from: DeserializedClassDataFinder.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p40.o0 f31427a;

    public q(p40.o0 packageFragmentProvider) {
        kotlin.jvm.internal.s.i(packageFragmentProvider, "packageFragmentProvider");
        this.f31427a = packageFragmentProvider;
    }

    @Override // g60.j
    public i a(t50.b classId) {
        i iVarA;
        kotlin.jvm.internal.s.i(classId, "classId");
        for (p40.n0 n0Var : p40.s0.c(this.f31427a, classId.f())) {
            if ((n0Var instanceof r) && (iVarA = ((r) n0Var).F0().a(classId)) != null) {
                return iVarA;
            }
        }
        return null;
    }
}
