package b1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: CameraSelector.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f9509c = new a().b(0).a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f9510d = new a().b(1).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet<n> f9511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9512b;

    /* JADX INFO: compiled from: CameraSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LinkedHashSet<n> f9513a = new LinkedHashSet<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9514b;

        public s a() {
            return new s(this.f9513a, this.f9514b);
        }

        public a b(int i11) {
            n7.g.j(i11 != -1, "The specified lens facing is invalid.");
            this.f9513a.add(new i1.j1(i11));
            return this;
        }
    }

    s(LinkedHashSet<n> linkedHashSet, String str) {
        this.f9511a = linkedHashSet;
        this.f9512b = str;
    }

    private String e(Set<i1.e0> set) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cams:");
        sb2.append(set.size());
        Iterator<i1.e0> it = set.iterator();
        while (it.hasNext()) {
            i1.d0 d0VarM = it.next().m();
            sb2.append(String.format(" Id:%s  Lens:%s", d0VarM.f(), Integer.valueOf(d0VarM.h())));
        }
        return sb2.toString();
    }

    private String f() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("PhyId:%s  Filters:%s", this.f9512b, Integer.valueOf(this.f9511a.size())));
        for (n nVar : this.f9511a) {
            sb2.append(" Id:");
            sb2.append(nVar.a());
            if (nVar instanceof i1.j1) {
                sb2.append(" LensFilter:");
                sb2.append(((i1.j1) nVar).c());
            }
        }
        return sb2.toString();
    }

    public LinkedHashSet<i1.e0> a(LinkedHashSet<i1.e0> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<i1.e0> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b());
        }
        List<p> listB = b(arrayList);
        LinkedHashSet<i1.e0> linkedHashSet2 = new LinkedHashSet<>();
        for (i1.e0 e0Var : linkedHashSet) {
            if (listB.contains(e0Var.b())) {
                linkedHashSet2.add(e0Var);
            }
        }
        return linkedHashSet2;
    }

    public List<p> b(List<p> list) {
        List<p> arrayList = new ArrayList<>(list);
        Iterator<n> it = this.f9511a.iterator();
        while (it.hasNext()) {
            arrayList = it.next().b(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    public LinkedHashSet<n> c() {
        return this.f9511a;
    }

    public Integer d() {
        Integer num = null;
        for (n nVar : this.f9511a) {
            if (nVar instanceof i1.j1) {
                Integer numValueOf = Integer.valueOf(((i1.j1) nVar).c());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public i1.e0 g(LinkedHashSet<i1.e0> linkedHashSet) {
        Iterator<i1.e0> it = a(linkedHashSet).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new IllegalArgumentException(String.format("No available camera can be found. %s %s", e(linkedHashSet), f()));
    }
}
