package w50;

import a.b0;
import java.util.Collection;
import java.util.LinkedList;
import l30.j0;

/* JADX INFO: compiled from: overridingUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class r {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <H> Collection<H> b(Collection<? extends H> collection, z30.l<? super H, ? extends p40.a> descriptorByHandle) {
        kotlin.jvm.internal.s.i(collection, "<this>");
        kotlin.jvm.internal.s.i(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        u60.k kVarA = u60.k.f75322c.a();
        while (!linkedList.isEmpty()) {
            Object objS0 = kotlin.collections.u.s0(linkedList);
            u60.k kVarA2 = u60.k.f75322c.a();
            Collection<b0> collectionP = o.p(objS0, linkedList, descriptorByHandle, new q(kVarA2));
            kotlin.jvm.internal.s.h(collectionP, "extractMembersOverridableInBothWays(...)");
            if (collectionP.size() == 1 && kVarA2.isEmpty()) {
                Object objS02 = kotlin.collections.u.S0(collectionP);
                kotlin.jvm.internal.s.h(objS02, "single(...)");
                kVarA.add(objS02);
            } else {
                b0.a aVar = (Object) o.L(collectionP, descriptorByHandle);
                p40.a aVarInvoke = descriptorByHandle.invoke(aVar);
                for (b0 b0Var : collectionP) {
                    kotlin.jvm.internal.s.f(b0Var);
                    if (!o.B(aVarInvoke, descriptorByHandle.invoke(b0Var))) {
                        kVarA2.add(b0Var);
                    }
                }
                if (!kVarA2.isEmpty()) {
                    kVarA.addAll(kVarA2);
                }
                kVarA.add(aVar);
            }
        }
        return kVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(u60.k kVar, Object obj) {
        kotlin.jvm.internal.s.f(obj);
        kVar.add(obj);
        return j0.f45804a;
    }
}
