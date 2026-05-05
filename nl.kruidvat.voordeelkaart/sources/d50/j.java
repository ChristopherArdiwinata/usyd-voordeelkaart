package d50;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m40.p;

/* JADX INFO: compiled from: BuiltinSpecialProperties.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f23124a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<t50.c, t50.f> f23125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<t50.f, List<t50.f>> f23126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<t50.c> f23127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set<t50.c> f23128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set<t50.f> f23129f;

    static {
        t50.d dVar = p.a.f49295s;
        l30.s sVarA = l30.z.a(k.d(dVar, "name"), m40.p.f49245m);
        l30.s sVarA2 = l30.z.a(k.d(dVar, "ordinal"), t50.f.i("ordinal"));
        l30.s sVarA3 = l30.z.a(k.c(p.a.X, "size"), t50.f.i("size"));
        t50.c cVar = p.a.f49262b0;
        Map<t50.c, t50.f> mapL = kotlin.collections.r0.l(sVarA, sVarA2, sVarA3, l30.z.a(k.c(cVar, "size"), t50.f.i("size")), l30.z.a(k.d(p.a.f49271g, "length"), t50.f.i("length")), l30.z.a(k.c(cVar, "keys"), t50.f.i("keySet")), l30.z.a(k.c(cVar, "values"), t50.f.i("values")), l30.z.a(k.c(cVar, "entries"), t50.f.i("entrySet")), l30.z.a(k.c(p.a.P0, "size"), t50.f.i("length")), l30.z.a(k.c(p.a.Q0, "size"), t50.f.i("length")), l30.z.a(k.c(p.a.R0, "size"), t50.f.i("length")));
        f23125b = mapL;
        Set<Map.Entry<t50.c, t50.f>> setEntrySet = mapL.entrySet();
        ArrayList<l30.s> arrayList = new ArrayList(kotlin.collections.u.y(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(new l30.s(((t50.c) entry.getKey()).f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (l30.s sVar : arrayList) {
            t50.f fVar = (t50.f) sVar.d();
            Object arrayList2 = linkedHashMap.get(fVar);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(fVar, arrayList2);
            }
            ((List) arrayList2).add((t50.f) sVar.c());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.r0.e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), kotlin.collections.u.i0((Iterable) entry2.getValue()));
        }
        f23126c = linkedHashMap2;
        Map<t50.c, t50.f> map = f23125b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<t50.c, t50.f> entry3 : map.entrySet()) {
            t50.b bVarN = o40.c.f56150a.n(entry3.getKey().d().i());
            kotlin.jvm.internal.s.f(bVarN);
            linkedHashSet.add(bVarN.a().b(entry3.getValue()));
        }
        f23127d = linkedHashSet;
        Set<t50.c> setKeySet = f23125b.keySet();
        f23128e = setKeySet;
        Set<t50.c> set = setKeySet;
        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.y(set, 10));
        Iterator<T> it2 = set.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((t50.c) it2.next()).f());
        }
        f23129f = kotlin.collections.u.p1(arrayList3);
    }

    private j() {
    }

    public final Map<t50.c, t50.f> a() {
        return f23125b;
    }

    public final List<t50.f> b(t50.f name1) {
        kotlin.jvm.internal.s.i(name1, "name1");
        List<t50.f> list = f23126c.get(name1);
        return list == null ? kotlin.collections.u.n() : list;
    }

    public final Set<t50.c> c() {
        return f23128e;
    }

    public final Set<t50.f> d() {
        return f23129f;
    }
}
