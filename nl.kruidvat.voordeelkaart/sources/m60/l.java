package m60;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import k60.d2;
import k60.t0;
import k60.x1;
import kotlin.collections.a1;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import p40.h0;
import p40.y0;

/* JADX INFO: compiled from: ErrorUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f49483a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h0 f49484b = e.f49464a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f49485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t0 f49486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final t0 f49487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final y0 f49488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<y0> f49489g;

    static {
        String str = String.format(b.ERROR_CLASS.b(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
        s.h(str, "format(...)");
        t50.f fVarL = t50.f.l(str);
        s.h(fVarL, "special(...)");
        f49485c = new a(fVarL);
        f49486d = d(k.CYCLIC_SUPERTYPES, new String[0]);
        f49487e = d(k.ERROR_PROPERTY_TYPE, new String[0]);
        f fVar = new f();
        f49488f = fVar;
        f49489g = a1.c(fVar);
    }

    private l() {
    }

    public static final g a(h kind, boolean z11, String... formatParams) {
        s.i(kind, "kind");
        s.i(formatParams, "formatParams");
        return z11 ? new m(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)) : new g(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final g b(h kind, String... formatParams) {
        s.i(kind, "kind");
        s.i(formatParams, "formatParams");
        return a(kind, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final i d(k kind, String... formatParams) {
        s.i(kind, "kind");
        s.i(formatParams, "formatParams");
        return f49483a.g(kind, u.n(), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final boolean m(p40.m mVar) {
        if (mVar == null) {
            return false;
        }
        l lVar = f49483a;
        return lVar.n(mVar) || lVar.n(mVar.b()) || mVar == f49484b;
    }

    private final boolean n(p40.m mVar) {
        return mVar instanceof a;
    }

    public static final boolean o(t0 t0Var) {
        if (t0Var == null) {
            return false;
        }
        x1 x1VarM0 = t0Var.M0();
        return (x1VarM0 instanceof j) && ((j) x1VarM0).b() == k.UNINFERRED_TYPE_VARIABLE;
    }

    public final i c(k kind, x1 typeConstructor, String... formatParams) {
        s.i(kind, "kind");
        s.i(typeConstructor, "typeConstructor");
        s.i(formatParams, "formatParams");
        return f(kind, u.n(), typeConstructor, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public final j e(k kind, String... formatParams) {
        s.i(kind, "kind");
        s.i(formatParams, "formatParams");
        return new j(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public final i f(k kind, List<? extends d2> arguments, x1 typeConstructor, String... formatParams) {
        s.i(kind, "kind");
        s.i(arguments, "arguments");
        s.i(typeConstructor, "typeConstructor");
        s.i(formatParams, "formatParams");
        return new i(typeConstructor, b(h.ERROR_TYPE_SCOPE, typeConstructor.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public final i g(k kind, List<? extends d2> arguments, String... formatParams) {
        s.i(kind, "kind");
        s.i(arguments, "arguments");
        s.i(formatParams, "formatParams");
        return f(kind, arguments, e(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public final a h() {
        return f49485c;
    }

    public final h0 i() {
        return f49484b;
    }

    public final Set<y0> j() {
        return f49489g;
    }

    public final t0 k() {
        return f49487e;
    }

    public final t0 l() {
        return f49486d;
    }

    public final String p(t0 type) {
        s.i(type, "type");
        p60.d.z(type);
        x1 x1VarM0 = type.M0();
        s.g(x1VarM0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((j) x1VarM0).c(0);
    }
}
