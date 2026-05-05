package nv;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nv.g0;

/* JADX INFO: compiled from: EventManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements g0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0 f55295a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<com.google.firebase.firestore.g<Void>> f55297c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private x f55298d = x.UNKNOWN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<d0, b> f55296b = new HashMap();

    /* JADX INFO: compiled from: EventManager.java */
    public static class a {
    }

    /* JADX INFO: compiled from: EventManager.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<c0> f55299a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private q0 f55300b;

        b() {
        }
    }

    public h(g0 g0Var) {
        this.f55295a = g0Var;
        g0Var.s(this);
    }

    private void d() {
        Iterator<com.google.firebase.firestore.g<Void>> it = this.f55297c.iterator();
        while (it.hasNext()) {
            it.next().a(null, null);
        }
    }

    @Override // nv.g0.b
    public void a(x xVar) {
        this.f55298d = xVar;
        Iterator<b> it = this.f55296b.values().iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            Iterator it2 = it.next().f55299a.iterator();
            while (it2.hasNext()) {
                if (((c0) it2.next()).c(xVar)) {
                    z11 = true;
                }
            }
        }
        if (z11) {
            d();
        }
    }

    @Override // nv.g0.b
    public void b(d0 d0Var, io.grpc.x xVar) {
        b bVar = this.f55296b.get(d0Var);
        if (bVar != null) {
            Iterator it = bVar.f55299a.iterator();
            while (it.hasNext()) {
                ((c0) it.next()).b(vv.a0.m(xVar));
            }
        }
        this.f55296b.remove(d0Var);
    }

    @Override // nv.g0.b
    public void c(List<q0> list) {
        boolean z11 = false;
        for (q0 q0Var : list) {
            b bVar = this.f55296b.get(q0Var.g());
            if (bVar != null) {
                Iterator it = bVar.f55299a.iterator();
                while (it.hasNext()) {
                    if (((c0) it.next()).d(q0Var)) {
                        z11 = true;
                    }
                }
                bVar.f55300b = q0Var;
            }
        }
        if (z11) {
            d();
        }
    }
}
