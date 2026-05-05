package m40;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import k60.l2;
import k60.t0;
import kotlin.collections.r0;
import kotlin.collections.u;
import l30.z;
import p40.n0;

/* JADX INFO: compiled from: UnsignedType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f49312a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<t50.f> f49313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<t50.f> f49314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HashMap<t50.b, t50.b> f49315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap<t50.b, t50.b> f49316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap<r, t50.f> f49317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<t50.f> f49318g;

    static {
        s[] sVarArrValues = s.values();
        ArrayList arrayList = new ArrayList(sVarArrValues.length);
        for (s sVar : sVarArrValues) {
            arrayList.add(sVar.d());
        }
        f49313b = u.p1(arrayList);
        r[] rVarArrValues = r.values();
        ArrayList arrayList2 = new ArrayList(rVarArrValues.length);
        for (r rVar : rVarArrValues) {
            arrayList2.add(rVar.b());
        }
        f49314c = u.p1(arrayList2);
        f49315d = new HashMap<>();
        f49316e = new HashMap<>();
        f49317f = r0.k(z.a(r.UBYTEARRAY, t50.f.i("ubyteArrayOf")), z.a(r.USHORTARRAY, t50.f.i("ushortArrayOf")), z.a(r.UINTARRAY, t50.f.i("uintArrayOf")), z.a(r.ULONGARRAY, t50.f.i("ulongArrayOf")));
        s[] sVarArrValues2 = s.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (s sVar2 : sVarArrValues2) {
            linkedHashSet.add(sVar2.b().h());
        }
        f49318g = linkedHashSet;
        for (s sVar3 : s.values()) {
            f49315d.put(sVar3.b(), sVar3.c());
            f49316e.put(sVar3.c(), sVar3.b());
        }
    }

    private t() {
    }

    public static final boolean d(t0 type) {
        p40.h hVarH;
        kotlin.jvm.internal.s.i(type, "type");
        if (l2.w(type) || (hVarH = type.M0().h()) == null) {
            return false;
        }
        return f49312a.c(hVarH);
    }

    public final t50.b a(t50.b arrayClassId) {
        kotlin.jvm.internal.s.i(arrayClassId, "arrayClassId");
        return f49315d.get(arrayClassId);
    }

    public final boolean b(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        return f49318g.contains(name);
    }

    public final boolean c(p40.m descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        p40.m mVarB = descriptor.b();
        return (mVarB instanceof n0) && kotlin.jvm.internal.s.e(((n0) mVarB).e(), p.B) && f49313b.contains(descriptor.getName());
    }
}
