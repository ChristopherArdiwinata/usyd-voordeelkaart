package androidx.coordinatorlayout.widget;

import androidx.annotation.NonNull;
import f2.l1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import n7.d;
import n7.e;

/* JADX INFO: compiled from: DirectedAcyclicGraph.java */
/* JADX INFO: loaded from: classes.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d<ArrayList<T>> f6282a = new e(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l1<T, ArrayList<T>> f6283b = new l1<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<T> f6284c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<T> f6285d = new HashSet<>();

    private void e(T t11, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t11)) {
            return;
        }
        if (hashSet.contains(t11)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t11);
        ArrayList<T> arrayList2 = this.f6283b.get(t11);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i11 = 0; i11 < size; i11++) {
                e(arrayList2.get(i11), arrayList, hashSet);
            }
        }
        hashSet.remove(t11);
        arrayList.add(t11);
    }

    @NonNull
    private ArrayList<T> f() {
        ArrayList<T> arrayListB = this.f6282a.b();
        return arrayListB == null ? new ArrayList<>() : arrayListB;
    }

    private void k(@NonNull ArrayList<T> arrayList) {
        arrayList.clear();
        this.f6282a.a(arrayList);
    }

    public void a(@NonNull T t11, @NonNull T t12) {
        if (!this.f6283b.containsKey(t11) || !this.f6283b.containsKey(t12)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListF = this.f6283b.get(t11);
        if (arrayListF == null) {
            arrayListF = f();
            this.f6283b.put(t11, arrayListF);
        }
        arrayListF.add(t12);
    }

    public void b(@NonNull T t11) {
        if (this.f6283b.containsKey(t11)) {
            return;
        }
        this.f6283b.put(t11, null);
    }

    public void c() {
        int size = this.f6283b.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            ArrayList<T> arrayListL = this.f6283b.l(i11);
            if (arrayListL != null) {
                k(arrayListL);
            }
        }
        this.f6283b.clear();
    }

    public boolean d(@NonNull T t11) {
        return this.f6283b.containsKey(t11);
    }

    public List g(@NonNull T t11) {
        return this.f6283b.get(t11);
    }

    public List<T> h(@NonNull T t11) {
        int size = this.f6283b.getSize();
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < size; i11++) {
            ArrayList<T> arrayListL = this.f6283b.l(i11);
            if (arrayListL != null && arrayListL.contains(t11)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f6283b.g(i11));
            }
        }
        return arrayList;
    }

    @NonNull
    public ArrayList<T> i() {
        this.f6284c.clear();
        this.f6285d.clear();
        int size = this.f6283b.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            e(this.f6283b.g(i11), this.f6284c, this.f6285d);
        }
        return this.f6284c;
    }

    public boolean j(@NonNull T t11) {
        int size = this.f6283b.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            ArrayList<T> arrayListL = this.f6283b.l(i11);
            if (arrayListL != null && arrayListL.contains(t11)) {
                return true;
            }
        }
        return false;
    }
}
