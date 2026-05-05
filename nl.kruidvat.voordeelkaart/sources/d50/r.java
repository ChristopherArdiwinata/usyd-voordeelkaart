package d50;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import t50.b;

/* JADX INFO: compiled from: FakePureImplementationsProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f23191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<t50.b, t50.b> f23192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<t50.c, t50.c> f23193c;

    static {
        r rVar = new r();
        f23191a = rVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f23192b = linkedHashMap;
        t50.i iVar = t50.i.f71128a;
        rVar.c(iVar.m(), rVar.a("java.util.ArrayList", "java.util.LinkedList"));
        rVar.c(iVar.o(), rVar.a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        rVar.c(iVar.n(), rVar.a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        b.a aVar = t50.b.f71088d;
        rVar.c(aVar.c(new t50.c("java.util.function.Function")), rVar.a("java.util.function.UnaryOperator"));
        rVar.c(aVar.c(new t50.c("java.util.function.BiFunction")), rVar.a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(l30.z.a(((t50.b) entry.getKey()).a(), ((t50.b) entry.getValue()).a()));
        }
        f23193c = kotlin.collections.r0.s(arrayList);
    }

    private r() {
    }

    private final List<t50.b> a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(t50.b.f71088d.c(new t50.c(str)));
        }
        return arrayList;
    }

    private final void c(t50.b bVar, List<t50.b> list) {
        Map<t50.b, t50.b> map = f23192b;
        for (Object obj : list) {
            map.put((t50.b) obj, bVar);
        }
    }

    public final t50.c b(t50.c classFqName) {
        kotlin.jvm.internal.s.i(classFqName, "classFqName");
        return f23193c.get(classFqName);
    }
}
