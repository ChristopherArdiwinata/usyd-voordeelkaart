package y40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f89908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f89909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private z f89910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<u> f89911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<a50.k> f89912f;

    public w(int i11, String name, int i12, z variance) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(variance, "variance");
        this.f89907a = i11;
        this.f89908b = name;
        this.f89909c = i12;
        this.f89910d = variance;
        this.f89911e = new ArrayList(1);
        List<a50.n> listC = a50.n.f856a.c();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((a50.n) it.next()).o());
        }
        this.f89912f = arrayList;
    }

    public final List<a50.k> a() {
        return this.f89912f;
    }

    public final int b() {
        return this.f89907a;
    }

    public final List<u> c() {
        return this.f89911e;
    }

    public final void d(int i11) {
        this.f89907a = i11;
    }
}
