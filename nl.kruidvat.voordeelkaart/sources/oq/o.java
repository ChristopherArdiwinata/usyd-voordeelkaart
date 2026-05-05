package oq;

import com.google.android.gms.common.api.Status;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class o extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f58489a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ sr.k f58490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ nq.a f58491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ v f58492h;

    o(v vVar, AtomicReference atomicReference, sr.k kVar, nq.a aVar) {
        this.f58489a = atomicReference;
        this.f58490f = kVar;
        this.f58491g = aVar;
        Objects.requireNonNull(vVar);
        this.f58492h = vVar;
    }

    @Override // oq.b, oq.h
    public final void E2(Status status, nq.g gVar) {
        if (gVar != null) {
            this.f58489a.set(gVar);
        }
        jq.s.c(status, null, this.f58490f);
        if (!status.A() || (gVar != null && gVar.g())) {
            this.f58492h.n(jq.k.c(this.f58491g, nq.a.class.getSimpleName()), 27306);
        }
    }
}
