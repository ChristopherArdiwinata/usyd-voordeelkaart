package y40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f89918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u f89919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u f89920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e f89921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<d> f89922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<a50.l> f89923g;

    public y(int i11, String name) {
        kotlin.jvm.internal.s.i(name, "name");
        this.f89917a = i11;
        this.f89918b = name;
        this.f89922f = new ArrayList(0);
        List<a50.n> listC = a50.n.f856a.c();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            ((a50.n) it.next()).q();
        }
        this.f89923g = arrayList;
    }

    public final List<d> a() {
        return this.f89922f;
    }

    public final int b() {
        return this.f89917a;
    }

    public final void c(e eVar) {
        this.f89921e = eVar;
    }

    public final void d(int i11) {
        this.f89917a = i11;
    }

    public final void e(u uVar) {
        kotlin.jvm.internal.s.i(uVar, "<set-?>");
        this.f89919c = uVar;
    }

    public final void f(u uVar) {
        this.f89920d = uVar;
    }
}
