package r60;

import java.util.List;
import p40.s1;
import r60.f;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes5.dex */
final class m implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f64757a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f64758b = "should not have varargs or parameters with default values";

    private m() {
    }

    @Override // r60.f
    public String a() {
        return f64758b;
    }

    @Override // r60.f
    public boolean b(p40.z functionDescriptor) {
        kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
        List<s1> listI = functionDescriptor.i();
        kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
        if (listI != null && listI.isEmpty()) {
            return true;
        }
        for (s1 s1Var : listI) {
            kotlin.jvm.internal.s.f(s1Var);
            if (a60.e.f(s1Var) || s1Var.q0() != null) {
                return false;
            }
        }
        return true;
    }

    @Override // r60.f
    public /* bridge */ String c(p40.z zVar) {
        return f.a.a(this, zVar);
    }
}
