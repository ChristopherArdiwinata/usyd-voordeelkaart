package p40;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: PackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 {
    public static final void a(o0 o0Var, t50.c fqName, Collection<n0> packageFragments) {
        kotlin.jvm.internal.s.i(o0Var, "<this>");
        kotlin.jvm.internal.s.i(fqName, "fqName");
        kotlin.jvm.internal.s.i(packageFragments, "packageFragments");
        if (o0Var instanceof t0) {
            ((t0) o0Var).b(fqName, packageFragments);
        } else {
            packageFragments.addAll(o0Var.c(fqName));
        }
    }

    public static final boolean b(o0 o0Var, t50.c fqName) {
        kotlin.jvm.internal.s.i(o0Var, "<this>");
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return o0Var instanceof t0 ? ((t0) o0Var).a(fqName) : c(o0Var, fqName).isEmpty();
    }

    public static final List<n0> c(o0 o0Var, t50.c fqName) {
        kotlin.jvm.internal.s.i(o0Var, "<this>");
        kotlin.jvm.internal.s.i(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        a(o0Var, fqName, arrayList);
        return arrayList;
    }
}
