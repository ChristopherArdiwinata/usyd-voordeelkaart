package d60;

import d60.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k60.t0;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o0;
import p40.f1;
import p40.y0;
import p40.z;

/* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f23268d = {o0.h(new f0(f.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p40.e f23269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j60.i f23270c;

    /* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
    public static final class a extends w50.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList<p40.m> f23271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f23272b;

        a(ArrayList<p40.m> arrayList, f fVar) {
            this.f23271a = arrayList;
            this.f23272b = fVar;
        }

        @Override // w50.n
        public void a(p40.b fakeOverride) {
            kotlin.jvm.internal.s.i(fakeOverride, "fakeOverride");
            w50.o.K(fakeOverride, null);
            this.f23271a.add(fakeOverride);
        }

        @Override // w50.m
        protected void e(p40.b fromSuper, p40.b fromCurrent) {
            kotlin.jvm.internal.s.i(fromSuper, "fromSuper");
            kotlin.jvm.internal.s.i(fromCurrent, "fromCurrent");
            throw new IllegalStateException(("Conflict in scope of " + this.f23272b.m() + ": " + fromSuper + " vs " + fromCurrent).toString());
        }
    }

    public f(j60.n storageManager, p40.e containingClass) {
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(containingClass, "containingClass");
        this.f23269b = containingClass;
        this.f23270c = storageManager.f(new e(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i(f fVar) {
        List<z> listJ = fVar.j();
        return kotlin.collections.u.P0(listJ, fVar.k(listJ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<p40.m> k(List<? extends z> list) {
        Collection<? extends p40.b> collectionN;
        ArrayList arrayList = new ArrayList(3);
        Collection<t0> collectionM = this.f23269b.j().m();
        kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = collectionM.iterator();
        while (it.hasNext()) {
            kotlin.collections.u.D(arrayList2, n.a.a(((t0) it.next()).m(), null, null, 3, null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (obj instanceof p40.b) {
                arrayList3.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList3) {
            t50.f name = ((p40.b) obj2).getName();
            Object arrayList4 = linkedHashMap.get(name);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(name, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            kotlin.jvm.internal.s.h(key, "component1(...)");
            t50.f fVar = (t50.f) key;
            List list2 = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj3 : list2) {
                Boolean boolValueOf = Boolean.valueOf(((p40.b) obj3) instanceof z);
                Object arrayList5 = linkedHashMap2.get(boolValueOf);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap2.put(boolValueOf, arrayList5);
                }
                ((List) arrayList5).add(obj3);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list3 = (List) entry2.getValue();
                w50.o oVar = w50.o.f83018f;
                if (zBooleanValue) {
                    collectionN = new ArrayList<>();
                    for (Object obj4 : list) {
                        if (kotlin.jvm.internal.s.e(((z) obj4).getName(), fVar)) {
                            collectionN.add(obj4);
                        }
                    }
                } else {
                    collectionN = kotlin.collections.u.n();
                }
                oVar.v(fVar, list3, collectionN, this.f23269b, new a(arrayList, this));
            }
        }
        return u60.a.c(arrayList);
    }

    private final List<p40.m> l() {
        return (List) j60.m.a(this.f23270c, this, f23268d[0]);
    }

    @Override // d60.l, d60.k
    public Collection<f1> b(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        List<p40.m> listL = l();
        if (listL.isEmpty()) {
            return kotlin.collections.u.n();
        }
        u60.j jVar = new u60.j();
        for (Object obj : listL) {
            if ((obj instanceof f1) && kotlin.jvm.internal.s.e(((f1) obj).getName(), name)) {
                jVar.add(obj);
            }
        }
        return jVar;
    }

    @Override // d60.l, d60.k
    public Collection<y0> c(t50.f name, x40.b location) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(location, "location");
        List<p40.m> listL = l();
        if (listL.isEmpty()) {
            return kotlin.collections.u.n();
        }
        u60.j jVar = new u60.j();
        for (Object obj : listL) {
            if ((obj instanceof y0) && kotlin.jvm.internal.s.e(((y0) obj).getName(), name)) {
                jVar.add(obj);
            }
        }
        return jVar;
    }

    @Override // d60.l, d60.n
    public Collection<p40.m> e(d kindFilter, z30.l<? super t50.f, Boolean> nameFilter) {
        kotlin.jvm.internal.s.i(kindFilter, "kindFilter");
        kotlin.jvm.internal.s.i(nameFilter, "nameFilter");
        return !kindFilter.a(d.f23252p.m()) ? kotlin.collections.u.n() : l();
    }

    protected abstract List<z> j();

    protected final p40.e m() {
        return this.f23269b;
    }
}
