package q10;

import java.io.IOException;
import p10.f;
import p10.i;
import p10.n;

/* JADX INFO: compiled from: NullSafeJsonAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b<T> extends f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f<T> f62317a;

    public b(f<T> fVar) {
        this.f62317a = fVar;
    }

    @Override // p10.f
    public T b(i iVar) throws IOException {
        return iVar.d0() == i.b.NULL ? (T) iVar.S() : this.f62317a.b(iVar);
    }

    @Override // p10.f
    public void h(n nVar, T t11) throws IOException {
        if (t11 == null) {
            nVar.z();
        } else {
            this.f62317a.h(nVar, t11);
        }
    }

    public String toString() {
        return this.f62317a + ".nullSafe()";
    }
}
