package g60;

/* JADX INFO: compiled from: DeserializedPackageFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r extends s40.h0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j60.n f31431g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t50.c fqName, j60.n storageManager, p40.h0 module) {
        super(module, fqName);
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(module, "module");
        this.f31431g = storageManager;
    }

    public abstract j F0();

    public boolean J0(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        d60.k kVarM = m();
        return (kVarM instanceof i60.w) && ((i60.w) kVarM).t().contains(name);
    }

    public abstract void K0(n nVar);
}
