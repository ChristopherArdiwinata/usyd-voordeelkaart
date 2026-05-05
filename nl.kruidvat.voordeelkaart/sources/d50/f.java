package d50;

import java.util.Map;
import p40.f1;

/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends u0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f23108o = new f();

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(f1 f1Var, p40.b it) {
        kotlin.jvm.internal.s.i(it, "it");
        return u0.f23199a.j().containsKey(m50.c0.d(f1Var));
    }

    public final t50.f j(f1 functionDescriptor) {
        kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
        Map<String, t50.f> mapJ = u0.f23199a.j();
        String strD = m50.c0.d(functionDescriptor);
        if (strD == null) {
            return null;
        }
        return mapJ.get(strD);
    }

    public final boolean k(f1 functionDescriptor) {
        kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
        return m40.j.h0(functionDescriptor) && a60.e.i(functionDescriptor, false, new e(functionDescriptor), 1, null) != null;
    }

    public final boolean m(f1 f1Var) {
        kotlin.jvm.internal.s.i(f1Var, "<this>");
        return kotlin.jvm.internal.s.e(f1Var.getName().b(), "removeAt") && kotlin.jvm.internal.s.e(m50.c0.d(f1Var), u0.f23199a.h().d());
    }
}
