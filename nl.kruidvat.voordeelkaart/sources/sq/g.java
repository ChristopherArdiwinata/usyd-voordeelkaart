package sq;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f69306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f69307b;

    g(a aVar, Bundle bundle) {
        this.f69306a = bundle;
        Objects.requireNonNull(aVar);
        this.f69307b = aVar;
    }

    @Override // sq.k
    public final int a() {
        return 1;
    }

    @Override // sq.k
    public final void b(c cVar) {
        this.f69307b.k().v(this.f69306a);
    }
}
