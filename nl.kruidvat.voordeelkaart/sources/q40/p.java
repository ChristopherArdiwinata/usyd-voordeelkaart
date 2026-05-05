package q40;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f62459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f62460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z30.l<t50.c, Boolean> f62461c;

    /* JADX WARN: Multi-variable type inference failed */
    public p(h delegate, boolean z11, z30.l<? super t50.c, Boolean> fqNameFilter) {
        s.i(delegate, "delegate");
        s.i(fqNameFilter, "fqNameFilter");
        this.f62459a = delegate;
        this.f62460b = z11;
        this.f62461c = fqNameFilter;
    }

    private final boolean b(c cVar) {
        t50.c cVarE = cVar.e();
        return cVarE != null && this.f62461c.invoke(cVarE).booleanValue();
    }

    @Override // q40.h
    public boolean isEmpty() {
        boolean z11;
        h hVar = this.f62459a;
        if ((hVar instanceof Collection) && ((Collection) hVar).isEmpty()) {
            z11 = false;
        } else {
            Iterator<c> it = hVar.iterator();
            while (it.hasNext()) {
                if (b(it.next())) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        }
        return this.f62460b ? !z11 : z11;
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        h hVar = this.f62459a;
        ArrayList arrayList = new ArrayList();
        for (c cVar : hVar) {
            if (b(cVar)) {
                arrayList.add(cVar);
            }
        }
        return arrayList.iterator();
    }

    @Override // q40.h
    public c k(t50.c fqName) {
        s.i(fqName, "fqName");
        if (this.f62461c.invoke(fqName).booleanValue()) {
            return this.f62459a.k(fqName);
        }
        return null;
    }

    @Override // q40.h
    public boolean v0(t50.c fqName) {
        s.i(fqName, "fqName");
        if (this.f62461c.invoke(fqName).booleanValue()) {
            return this.f62459a.v0(fqName);
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(h delegate, z30.l<? super t50.c, Boolean> fqNameFilter) {
        this(delegate, false, fqNameFilter);
        s.i(delegate, "delegate");
        s.i(fqNameFilter, "fqNameFilter");
    }
}
