package jq;

import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class v0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y0 f42653a;

    v0(y0 y0Var) {
        Objects.requireNonNull(y0Var);
        this.f42653a = y0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42653a.x3().d(new ConnectionResult(4));
    }
}
