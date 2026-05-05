package d50;

import java.util.List;

/* JADX INFO: compiled from: propertiesConventionUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 {
    public static final List<t50.f> a(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        String strB = name.b();
        kotlin.jvm.internal.s.h(strB, "asString(...)");
        return i0.c(strB) ? kotlin.collections.u.r(b(name)) : i0.d(strB) ? f(name) : j.f23124a.b(name);
    }

    public static final t50.f b(t50.f methodName) {
        kotlin.jvm.internal.s.i(methodName, "methodName");
        t50.f fVarE = e(methodName, "get", false, null, 12, null);
        return fVarE == null ? e(methodName, "is", false, null, 8, null) : fVarE;
    }

    public static final t50.f c(t50.f methodName, boolean z11) {
        kotlin.jvm.internal.s.i(methodName, "methodName");
        return e(methodName, "set", false, z11 ? "is" : null, 4, null);
    }

    private static final t50.f d(t50.f fVar, String str, boolean z11, String str2) {
        if (fVar.j()) {
            return null;
        }
        String strD = fVar.d();
        kotlin.jvm.internal.s.h(strD, "getIdentifier(...)");
        if (!x60.r.V(strD, str, false, 2, null) || strD.length() == str.length()) {
            return null;
        }
        char cCharAt = strD.charAt(str.length());
        if ('a' <= cCharAt && cCharAt < '{') {
            return null;
        }
        if (str2 != null) {
            return t50.f.i(str2 + x60.r.H0(strD, str));
        }
        if (!z11) {
            return fVar;
        }
        String strC = s60.a.c(x60.r.H0(strD, str), true);
        if (t50.f.k(strC)) {
            return t50.f.i(strC);
        }
        return null;
    }

    static /* synthetic */ t50.f e(t50.f fVar, String str, boolean z11, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            str2 = null;
        }
        return d(fVar, str, z11, str2);
    }

    public static final List<t50.f> f(t50.f methodName) {
        kotlin.jvm.internal.s.i(methodName, "methodName");
        return kotlin.collections.u.s(c(methodName, false), c(methodName, true));
    }
}
