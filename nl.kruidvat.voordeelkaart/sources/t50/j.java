package t50;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.z;

/* JADX INFO: compiled from: StandardClassIds.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j {
    /* JADX INFO: Access modifiers changed from: private */
    public static final b l(String str) {
        c cVarB = i.f71128a.b();
        f fVarI = f.i(str);
        s.h(fVarI, "identifier(...)");
        return new b(cVarB, fVarI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b m(String str) {
        c cVarD = i.f71128a.d();
        f fVarI = f.i(str);
        s.h(fVarI, "identifier(...)");
        return new b(cVarD, fVarI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b n(String str) {
        c cVarG = i.f71128a.g();
        f fVarI = f.i(str);
        s.h(fVarI, "identifier(...)");
        return new b(cVarG, fVarI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b o(String str) {
        c cVarC = i.f71128a.c();
        f fVarI = f.i(str);
        s.h(fVarI, "identifier(...)");
        return new b(cVarC, fVarI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b p(String str) {
        c cVarE = i.f71128a.e();
        f fVarI = f.i(str);
        s.h(fVarI, "identifier(...)");
        return new b(cVarE, fVarI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b q(String str) {
        c cVarF = i.f71128a.f();
        f fVarI = f.i(str);
        s.h(fVarI, "identifier(...)");
        return new b(cVarF, fVarI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<V, K> r(Map<K, ? extends V> map) {
        Set<Map.Entry<K, ? extends V>> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(r0.e(u.y(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            l30.s sVarA = z.a(entry.getValue(), entry.getKey());
            linkedHashMap.put(sVarA.c(), sVarA.d());
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b s(f fVar) {
        i iVar = i.f71128a;
        c cVarF = iVar.a().f();
        f fVarI = f.i(fVar.d() + iVar.a().h().d());
        s.h(fVarI, "identifier(...)");
        return new b(cVarF, fVarI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b t(String str) {
        c cVarH = i.f71128a.h();
        f fVarI = f.i(str);
        s.h(fVarI, "identifier(...)");
        return new b(cVarH, fVarI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b u(String str) {
        c cVarI = i.f71128a.i();
        f fVarI = f.i(str);
        s.h(fVarI, "identifier(...)");
        return new b(cVarI, fVarI);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b v(b bVar) {
        c cVarG = i.f71128a.g();
        f fVarI = f.i('U' + bVar.h().d());
        s.h(fVarI, "identifier(...)");
        return new b(cVarG, fVarI);
    }
}
