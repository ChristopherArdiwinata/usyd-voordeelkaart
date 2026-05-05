package ir;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class p extends jr.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f40034a;

    p(q qVar, h hVar) {
        this.f40034a = hVar;
        Objects.requireNonNull(qVar);
    }

    @Override // jr.y
    public final void P2(jr.b bVar) throws RemoteException {
        this.f40034a.a(new c(bVar));
    }
}
