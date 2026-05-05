package ir;

import java.util.Objects;
import jr.z0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class i0 extends z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f39997a;

    i0(c cVar, d dVar) {
        this.f39997a = dVar;
        Objects.requireNonNull(cVar);
    }

    @Override // jr.c
    public final void deactivate() {
        this.f39997a.deactivate();
    }

    @Override // jr.c
    public final void l0(jr.q qVar) {
        this.f39997a.a(new c0(this, qVar));
    }
}
