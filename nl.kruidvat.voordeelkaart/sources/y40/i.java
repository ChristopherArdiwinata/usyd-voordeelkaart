package y40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<y> f89837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<b0> f89838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<d> f89839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<a50.c> f89840e;

    public i(int i11) {
        this.f89836a = i11;
        this.f89837b = new ArrayList();
        this.f89838c = new ArrayList(0);
        this.f89839d = new ArrayList(0);
        List<a50.n> listC = a50.n.f856a.c();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((a50.n) it.next()).g());
        }
        this.f89840e = arrayList;
    }

    public final List<d> a() {
        return this.f89839d;
    }

    public final List<a50.c> b() {
        return this.f89840e;
    }

    public final int c() {
        return this.f89836a;
    }

    public final List<y> d() {
        return this.f89837b;
    }

    public final List<b0> e() {
        return this.f89838c;
    }

    public final void f(int i11) {
        this.f89836a = i11;
    }

    public i() {
        this(0);
    }
}
