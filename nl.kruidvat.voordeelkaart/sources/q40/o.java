package q40;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<h> f62458a;

    /* JADX WARN: Multi-variable type inference failed */
    public o(List<? extends h> delegates) {
        s.i(delegates, "delegates");
        this.f62458a = delegates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c d(t50.c cVar, h it) {
        s.i(it, "it");
        return it.k(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w60.h f(h it) {
        s.i(it, "it");
        return u.e0(it);
    }

    @Override // q40.h
    public boolean isEmpty() {
        List<h> list = this.f62458a;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((h) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return w60.k.L(u.e0(this.f62458a), n.f62457a).iterator();
    }

    @Override // q40.h
    public c k(t50.c fqName) {
        s.i(fqName, "fqName");
        return (c) w60.k.K(w60.k.T(u.e0(this.f62458a), new m(fqName)));
    }

    @Override // q40.h
    public boolean v0(t50.c fqName) {
        s.i(fqName, "fqName");
        Iterator it = u.e0(this.f62458a).iterator();
        while (it.hasNext()) {
            if (((h) it.next()).v0(fqName)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(h... delegates) {
        this((List<? extends h>) kotlin.collections.n.i1(delegates));
        s.i(delegates, "delegates");
    }
}
