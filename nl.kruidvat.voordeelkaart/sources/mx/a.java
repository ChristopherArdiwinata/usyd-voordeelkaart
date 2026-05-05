package mx;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kx.b;
import mx.a.InterfaceC0751a;

/* JADX INFO: compiled from: PointQuadTree.java */
/* JADX INFO: loaded from: classes4.dex */
public class a<T extends InterfaceC0751a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kx.a f50111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f50112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<T> f50113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<a<T>> f50114d;

    /* JADX INFO: renamed from: mx.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PointQuadTree.java */
    public interface InterfaceC0751a {
        b c();
    }

    public a(double d11, double d12, double d13, double d14) {
        this(new kx.a(d11, d12, d13, d14));
    }

    private void c(double d11, double d12, T t11) {
        List<a<T>> list = this.f50114d;
        if (list == null) {
            if (this.f50113c == null) {
                this.f50113c = new LinkedHashSet();
            }
            this.f50113c.add(t11);
            if (this.f50113c.size() <= 50 || this.f50112b >= 40) {
                return;
            }
            f();
            return;
        }
        kx.a aVar = this.f50111a;
        if (d12 < aVar.f45637f) {
            if (d11 < aVar.f45636e) {
                list.get(0).c(d11, d12, t11);
                return;
            } else {
                list.get(1).c(d11, d12, t11);
                return;
            }
        }
        if (d11 < aVar.f45636e) {
            list.get(2).c(d11, d12, t11);
        } else {
            list.get(3).c(d11, d12, t11);
        }
    }

    private void e(kx.a aVar, Collection<T> collection) {
        if (this.f50111a.e(aVar)) {
            List<a<T>> list = this.f50114d;
            if (list != null) {
                Iterator<a<T>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().e(aVar, collection);
                }
            } else if (this.f50113c != null) {
                if (aVar.b(this.f50111a)) {
                    collection.addAll(this.f50113c);
                    return;
                }
                for (T t11 : this.f50113c) {
                    if (aVar.c(t11.c())) {
                        collection.add(t11);
                    }
                }
            }
        }
    }

    private void f() {
        ArrayList arrayList = new ArrayList(4);
        this.f50114d = arrayList;
        kx.a aVar = this.f50111a;
        arrayList.add(new a(aVar.f45632a, aVar.f45636e, aVar.f45633b, aVar.f45637f, this.f50112b + 1));
        List<a<T>> list = this.f50114d;
        kx.a aVar2 = this.f50111a;
        list.add(new a<>(aVar2.f45636e, aVar2.f45634c, aVar2.f45633b, aVar2.f45637f, this.f50112b + 1));
        List<a<T>> list2 = this.f50114d;
        kx.a aVar3 = this.f50111a;
        list2.add(new a<>(aVar3.f45632a, aVar3.f45636e, aVar3.f45637f, aVar3.f45635d, this.f50112b + 1));
        List<a<T>> list3 = this.f50114d;
        kx.a aVar4 = this.f50111a;
        list3.add(new a<>(aVar4.f45636e, aVar4.f45634c, aVar4.f45637f, aVar4.f45635d, this.f50112b + 1));
        Set<T> set = this.f50113c;
        this.f50113c = null;
        for (T t11 : set) {
            c(t11.c().f45638a, t11.c().f45639b, t11);
        }
    }

    public void a(T t11) {
        b bVarC = t11.c();
        if (this.f50111a.a(bVarC.f45638a, bVarC.f45639b)) {
            c(bVarC.f45638a, bVarC.f45639b, t11);
        }
    }

    public void b() {
        this.f50114d = null;
        Set<T> set = this.f50113c;
        if (set != null) {
            set.clear();
        }
    }

    public Collection<T> d(kx.a aVar) {
        ArrayList arrayList = new ArrayList();
        e(aVar, arrayList);
        return arrayList;
    }

    public a(kx.a aVar) {
        this(aVar, 0);
    }

    private a(double d11, double d12, double d13, double d14, int i11) {
        this(new kx.a(d11, d12, d13, d14), i11);
    }

    private a(kx.a aVar, int i11) {
        this.f50114d = null;
        this.f50111a = aVar;
        this.f50112b = i11;
    }
}
