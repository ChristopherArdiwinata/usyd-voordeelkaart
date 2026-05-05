package y40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f89852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f89853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<a50.d> f89854c;

    public p(String name) {
        kotlin.jvm.internal.s.i(name, "name");
        this.f89852a = name;
        this.f89853b = new ArrayList(0);
        List<a50.n> listC = a50.n.f856a.c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            ((a50.n) it.next()).b();
        }
        this.f89854c = arrayList;
    }

    public final List<d> a() {
        return this.f89853b;
    }

    public String toString() {
        return this.f89852a;
    }
}
