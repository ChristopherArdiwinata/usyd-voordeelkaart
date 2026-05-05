package ir;

import android.os.RemoteException;
import ir.c;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class y extends jr.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c.r f40050a;

    y(c cVar, c.r rVar) {
        this.f40050a = rVar;
        Objects.requireNonNull(cVar);
    }

    @Override // jr.e0
    public final boolean zzb() throws RemoteException {
        return this.f40050a.a();
    }
}
