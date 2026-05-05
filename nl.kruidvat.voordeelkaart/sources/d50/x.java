package d50;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: JavaDefaultQualifiers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<c> f23223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<c> f23224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<t50.c, w> f23225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<t50.c, w> f23226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<t50.c, w> f23227e;

    static {
        c cVar = c.FIELD;
        c cVar2 = c.METHOD_RETURN_TYPE;
        c cVar3 = c.VALUE_PARAMETER;
        List<c> listQ = kotlin.collections.u.q(cVar, cVar2, cVar3, c.TYPE_PARAMETER_BOUNDS, c.TYPE_USE);
        f23223a = listQ;
        List<c> listE = kotlin.collections.u.e(cVar3);
        f23224b = listE;
        t50.c cVarK = k0.k();
        l50.l lVar = l50.l.NOT_NULL;
        Map<t50.c, w> mapL = kotlin.collections.r0.l(l30.z.a(cVarK, new w(new l50.m(lVar, false, 2, null), listQ, false, true)), l30.z.a(k0.i(), new w(new l50.m(lVar, false, 2, null), listQ, false, true)), l30.z.a(k0.j(), new w(new l50.m(l50.l.FORCE_FLEXIBILITY, false, 2, null), listQ, false, true, 4, null)));
        f23225c = mapL;
        Map<t50.c, w> mapL2 = kotlin.collections.r0.l(l30.z.a(k0.d(), new w(new l50.m(lVar, false, 2, null), listE, false, false, 12, null)), l30.z.a(k0.e(), new w(new l50.m(l50.l.NULLABLE, false, 2, null), listE, false, false, 12, null)));
        f23226d = mapL2;
        f23227e = kotlin.collections.r0.o(mapL, mapL2);
    }

    public static final Map<t50.c, w> a() {
        return f23227e;
    }

    public static final Map<t50.c, w> b() {
        return f23225c;
    }
}
