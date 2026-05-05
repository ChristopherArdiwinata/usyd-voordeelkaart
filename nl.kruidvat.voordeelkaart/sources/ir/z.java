package ir;

import android.location.Location;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import ir.c;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class z extends jr.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c.s f40051a;

    z(c cVar, c.s sVar) {
        this.f40051a = sVar;
        Objects.requireNonNull(cVar);
    }

    @Override // jr.h0
    public final void q0(@NonNull Location location) throws RemoteException {
        this.f40051a.a(location);
    }
}
