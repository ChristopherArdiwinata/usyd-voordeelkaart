package sq;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f69311a;

    j(a aVar) {
        Objects.requireNonNull(aVar);
        this.f69311a = aVar;
    }

    @Override // sq.k
    public final int a() {
        return 5;
    }

    @Override // sq.k
    public final void b(c cVar) {
        this.f69311a.k().onResume();
    }
}
