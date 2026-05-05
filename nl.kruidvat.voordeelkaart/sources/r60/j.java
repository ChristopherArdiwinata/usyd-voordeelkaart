package r60;

import k60.t0;
import m40.o;
import p40.s1;
import r60.f;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes5.dex */
final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f64751a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f64752b = "second parameter must be of type KProperty<*> or its supertype";

    private j() {
    }

    @Override // r60.f
    public String a() {
        return f64752b;
    }

    @Override // r60.f
    public boolean b(p40.z functionDescriptor) {
        kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
        s1 s1Var = functionDescriptor.i().get(1);
        o.b bVar = m40.o.f49220k;
        kotlin.jvm.internal.s.f(s1Var);
        t0 t0VarA = bVar.a(a60.e.s(s1Var));
        if (t0VarA == null) {
            return false;
        }
        t0 type = s1Var.getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        return p60.d.w(t0VarA, p60.d.A(type));
    }

    @Override // r60.f
    public /* bridge */ String c(p40.z zVar) {
        return f.a.a(this, zVar);
    }
}
