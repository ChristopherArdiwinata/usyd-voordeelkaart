package jq;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c0 f42513a;

    b0(c0 c0Var) {
        Objects.requireNonNull(c0Var);
        this.f42513a = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = this.f42513a.f42520a;
        d0Var.Q().a(d0Var.Q().getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
