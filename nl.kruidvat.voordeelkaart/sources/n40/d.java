package n40;

import j60.n;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import n40.f;
import p40.z;

/* JADX INFO: compiled from: FunctionClassScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends d60.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n storageManager, b containingClass) {
        super(storageManager, containingClass);
        s.i(storageManager, "storageManager");
        s.i(containingClass, "containingClass");
    }

    @Override // d60.f
    protected List<z> j() {
        p40.e eVarM = m();
        s.g(eVarM, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        f fVarT0 = ((b) eVarM).T0();
        return s.e(fVarT0, f.a.f51085f) ? u.e(e.Q.a((b) m(), false)) : s.e(fVarT0, f.d.f51088f) ? u.e(e.Q.a((b) m(), true)) : u.n();
    }
}
