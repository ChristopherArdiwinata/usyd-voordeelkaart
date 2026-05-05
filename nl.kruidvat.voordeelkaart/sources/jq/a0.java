package jq;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class a0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f42506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d0 f42507b;

    a0(d0 d0Var, int i11) {
        this.f42506a = i11;
        Objects.requireNonNull(d0Var);
        this.f42507b = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42507b.L(this.f42506a);
    }
}
