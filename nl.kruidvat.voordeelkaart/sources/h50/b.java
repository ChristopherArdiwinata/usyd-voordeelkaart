package h50;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: DeclaredMemberIndex.kt */
/* JADX INFO: loaded from: classes5.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k50.g f34496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z30.l<k50.q, Boolean> f34497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z30.l<k50.r, Boolean> f34498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<t50.f, List<k50.r>> f34499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<t50.f, k50.n> f34500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<t50.f, k50.w> f34501f;

    /* JADX WARN: Multi-variable type inference failed */
    public b(k50.g jClass, z30.l<? super k50.q, Boolean> memberFilter) {
        kotlin.jvm.internal.s.i(jClass, "jClass");
        kotlin.jvm.internal.s.i(memberFilter, "memberFilter");
        this.f34496a = jClass;
        this.f34497b = memberFilter;
        a aVar = new a(this);
        this.f34498c = aVar;
        w60.h hVarG = w60.k.G(kotlin.collections.u.e0(jClass.B()), aVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : hVarG) {
            t50.f name = ((k50.r) obj).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f34499d = linkedHashMap;
        w60.h hVarG2 = w60.k.G(kotlin.collections.u.e0(this.f34496a.getFields()), this.f34497b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : hVarG2) {
            linkedHashMap2.put(((k50.n) obj2).getName(), obj2);
        }
        this.f34500e = linkedHashMap2;
        Collection<k50.w> collectionO = this.f34496a.o();
        z30.l<k50.q, Boolean> lVar = this.f34497b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionO) {
            if (lVar.invoke((k50.q) obj3).booleanValue()) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(kotlin.collections.u.y(arrayList2, 10)), 16));
        for (Object obj4 : arrayList2) {
            linkedHashMap3.put(((k50.w) obj4).getName(), obj4);
        }
        this.f34501f = linkedHashMap3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(b bVar, k50.r m11) {
        kotlin.jvm.internal.s.i(m11, "m");
        return bVar.f34497b.invoke(m11).booleanValue() && !k50.p.c(m11);
    }

    @Override // h50.c
    public Set<t50.f> a() {
        w60.h hVarG = w60.k.G(kotlin.collections.u.e0(this.f34496a.B()), this.f34498c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = hVarG.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((k50.r) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // h50.c
    public Collection<k50.r> b(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        List<k50.r> list = this.f34499d.get(name);
        return list != null ? list : kotlin.collections.u.n();
    }

    @Override // h50.c
    public k50.w c(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        return this.f34501f.get(name);
    }

    @Override // h50.c
    public Set<t50.f> d() {
        return this.f34501f.keySet();
    }

    @Override // h50.c
    public Set<t50.f> e() {
        w60.h hVarG = w60.k.G(kotlin.collections.u.e0(this.f34496a.getFields()), this.f34497b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = hVarG.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((k50.n) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // h50.c
    public k50.n f(t50.f name) {
        kotlin.jvm.internal.s.i(name, "name");
        return this.f34500e.get(name);
    }
}
