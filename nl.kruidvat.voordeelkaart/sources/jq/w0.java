package jq;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class w0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ qr.l f42656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y0 f42657b;

    w0(y0 y0Var, qr.l lVar) {
        this.f42656a = lVar;
        Objects.requireNonNull(y0Var);
        this.f42657b = y0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42657b.w3(this.f42656a);
    }
}
