package sq;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f69305a;

    f(a aVar) {
        Objects.requireNonNull(aVar);
        this.f69305a = aVar;
    }

    @Override // sq.e
    public final void a(c cVar) {
        a aVar = this.f69305a;
        aVar.l(cVar);
        Iterator it = aVar.n().iterator();
        while (it.hasNext()) {
            ((k) it.next()).b(aVar.k());
        }
        aVar.n().clear();
        aVar.m(null);
    }
}
