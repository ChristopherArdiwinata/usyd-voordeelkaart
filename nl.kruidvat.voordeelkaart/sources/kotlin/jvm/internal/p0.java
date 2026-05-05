package kotlin.jvm.internal;

import java.util.List;

/* JADX INFO: compiled from: ReflectionFactory.java */
/* JADX INFO: loaded from: classes5.dex */
public class p0 {
    public g40.d a(Class cls) {
        return new i(cls);
    }

    public g40.d c(Class cls) {
        return new i(cls);
    }

    public g40.f d(Class cls, String str) {
        return new b0(cls, str);
    }

    public String j(n nVar) {
        String string = nVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String k(u uVar) {
        return j(uVar);
    }

    public g40.p l(g40.e eVar, List<g40.r> list, boolean z11) {
        return new x0(eVar, list, z11);
    }

    public g40.g b(o oVar) {
        return oVar;
    }

    public g40.i e(w wVar) {
        return wVar;
    }

    public g40.j f(y yVar) {
        return yVar;
    }

    public g40.m g(c0 c0Var) {
        return c0Var;
    }

    public g40.n h(e0 e0Var) {
        return e0Var;
    }

    public g40.o i(g0 g0Var) {
        return g0Var;
    }
}
