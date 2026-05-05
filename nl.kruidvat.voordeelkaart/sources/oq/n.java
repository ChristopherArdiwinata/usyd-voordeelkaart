package oq;

import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class n extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ sr.k f58488a;

    n(v vVar, sr.k kVar) {
        this.f58488a = kVar;
        Objects.requireNonNull(vVar);
    }

    @Override // oq.b, oq.h
    public final void E2(Status status, nq.g gVar) {
        jq.s.c(status, gVar, this.f58488a);
    }
}
