package jq;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d0 f42668a;

    z(d0 d0Var) {
        Objects.requireNonNull(d0Var);
        this.f42668a = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42668a.K();
    }
}
