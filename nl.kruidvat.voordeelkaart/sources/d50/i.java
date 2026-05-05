package d50;

import d50.u0;

/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends u0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final i f23118o = new i();

    private i() {
    }

    private final boolean k(p40.b bVar) {
        return kotlin.collections.u.h0(u0.f23199a.e(), m50.c0.d(bVar));
    }

    public static final p40.z l(p40.z functionDescriptor) {
        kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
        i iVar = f23118o;
        t50.f name = functionDescriptor.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        if (iVar.n(name)) {
            return (p40.z) a60.e.i(functionDescriptor, false, g.f23110a, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(p40.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        return f23118o.k(it);
    }

    public static final u0.b o(p40.b bVar) {
        p40.b bVarI;
        String strD;
        kotlin.jvm.internal.s.i(bVar, "<this>");
        u0.a aVar = u0.f23199a;
        if (!aVar.d().contains(bVar.getName()) || (bVarI = a60.e.i(bVar, false, h.f23112a, 1, null)) == null || (strD = m50.c0.d(bVarI)) == null) {
            return null;
        }
        return aVar.l(strD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(p40.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        return (it instanceof p40.z) && f23118o.k(it);
    }

    public final boolean n(t50.f fVar) {
        kotlin.jvm.internal.s.i(fVar, "<this>");
        return u0.f23199a.d().contains(fVar);
    }
}
