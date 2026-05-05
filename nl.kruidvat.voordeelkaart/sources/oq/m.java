package oq;

import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class m extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ sr.k f58487a;

    m(v vVar, sr.k kVar) {
        this.f58487a = kVar;
        Objects.requireNonNull(vVar);
    }

    @Override // oq.b, oq.h
    public final void t1(Status status, nq.b bVar) {
        jq.s.c(status, bVar, this.f58487a);
    }
}
