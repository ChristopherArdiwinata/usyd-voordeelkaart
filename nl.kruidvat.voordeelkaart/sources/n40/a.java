package n40;

import j60.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.a1;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import m40.h;
import n40.g;
import p40.h0;
import p40.n0;
import x60.r;

/* JADX INFO: compiled from: BuiltInFictitiousFunctionClassFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements r40.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f51066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f51067b;

    public a(n storageManager, h0 module) {
        s.i(storageManager, "storageManager");
        s.i(module, "module");
        this.f51066a = storageManager;
        this.f51067b = module;
    }

    @Override // r40.b
    public boolean a(t50.c packageFqName, t50.f name) {
        s.i(packageFqName, "packageFqName");
        s.i(name, "name");
        String strB = name.b();
        s.h(strB, "asString(...)");
        return (r.V(strB, "Function", false, 2, null) || r.V(strB, "KFunction", false, 2, null) || r.V(strB, "SuspendFunction", false, 2, null) || r.V(strB, "KSuspendFunction", false, 2, null)) && g.f51089c.a().c(packageFqName, strB) != null;
    }

    @Override // r40.b
    public Collection<p40.e> b(t50.c packageFqName) {
        s.i(packageFqName, "packageFqName");
        return a1.d();
    }

    @Override // r40.b
    public p40.e c(t50.b classId) {
        t50.c cVarF;
        g.b bVarC;
        s.i(classId, "classId");
        if (classId.i() || classId.j()) {
            return null;
        }
        String strA = classId.g().a();
        if (!r.b0(strA, "Function", false, 2, null) || (bVarC = g.f51089c.a().c((cVarF = classId.f()), strA)) == null) {
            return null;
        }
        f fVarA = bVarC.a();
        int iB = bVarC.b();
        List<n0> listF0 = this.f51067b.p0(cVarF).f0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF0) {
            if (obj instanceof m40.c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof h) {
                arrayList2.add(obj2);
            }
        }
        n0 n0Var = (h) u.u0(arrayList2);
        if (n0Var == null) {
            n0Var = (m40.c) u.s0(arrayList);
        }
        return new b(this.f51066a, n0Var, fVarA, iB);
    }
}
