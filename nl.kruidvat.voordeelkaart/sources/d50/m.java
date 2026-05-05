package d50;

import java.util.Collection;

/* JADX INFO: compiled from: ClassicBuiltinSpecialProperties.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f23182a = new m();

    private m() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(p40.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        return f23182a.d(it);
    }

    private final boolean e(p40.b bVar) {
        if (kotlin.collections.u.h0(j.f23124a.c(), a60.e.k(bVar)) && bVar.i().isEmpty()) {
            return true;
        }
        if (!m40.j.h0(bVar)) {
            return false;
        }
        Collection<? extends p40.b> collectionD = bVar.d();
        kotlin.jvm.internal.s.h(collectionD, "getOverriddenDescriptors(...)");
        Collection<? extends p40.b> collection = collectionD;
        if (collection.isEmpty()) {
            return false;
        }
        for (p40.b bVar2 : collection) {
            m mVar = f23182a;
            kotlin.jvm.internal.s.f(bVar2);
            if (mVar.d(bVar2)) {
                return true;
            }
        }
        return false;
    }

    public final String b(p40.b bVar) {
        t50.f fVar;
        kotlin.jvm.internal.s.i(bVar, "<this>");
        m40.j.h0(bVar);
        p40.b bVarI = a60.e.i(a60.e.w(bVar), false, l.f23178a, 1, null);
        if (bVarI == null || (fVar = j.f23124a.a().get(a60.e.o(bVarI))) == null) {
            return null;
        }
        return fVar.b();
    }

    public final boolean d(p40.b callableMemberDescriptor) {
        kotlin.jvm.internal.s.i(callableMemberDescriptor, "callableMemberDescriptor");
        if (j.f23124a.d().contains(callableMemberDescriptor.getName())) {
            return e(callableMemberDescriptor);
        }
        return false;
    }
}
