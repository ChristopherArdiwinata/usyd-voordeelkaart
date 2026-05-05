package oq;

import com.google.android.gms.common.api.Status;
import java.util.Objects;
import jq.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class p extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ sr.k f58493a;

    p(v vVar, sr.k kVar) {
        this.f58493a = kVar;
        Objects.requireNonNull(vVar);
    }

    @Override // jq.f
    public final void a2(Status status) {
        jq.s.c(status, Boolean.TRUE, this.f58493a);
    }
}
