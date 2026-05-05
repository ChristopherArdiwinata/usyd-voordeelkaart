package d60;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyScopeAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j60.i<k> f23275b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i(z30.a<? extends k> getScope) {
        this(null, getScope, 1, 0 == true ? 1 : 0);
        kotlin.jvm.internal.s.i(getScope, "getScope");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k k(z30.a aVar) {
        k kVar = (k) aVar.invoke();
        return kVar instanceof a ? ((a) kVar).h() : kVar;
    }

    @Override // d60.a
    protected k i() {
        return this.f23275b.invoke();
    }

    public i(j60.n storageManager, z30.a<? extends k> getScope) {
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(getScope, "getScope");
        this.f23275b = storageManager.f(new h(getScope));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ i(j60.n NO_LOCKS, z30.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 1) != 0) {
            NO_LOCKS = j60.f.f41432e;
            kotlin.jvm.internal.s.h(NO_LOCKS, "NO_LOCKS");
        }
        this(NO_LOCKS, aVar);
    }
}
