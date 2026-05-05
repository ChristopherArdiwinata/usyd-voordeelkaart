package yq;

import com.google.android.gms.common.api.Status;
import jq.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
final class v extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Object f91141a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ sr.k f91142f;

    v(Object obj, sr.k kVar) {
        this.f91141a = obj;
        this.f91142f = kVar;
    }

    @Override // jq.f
    public final void a2(Status status) {
        jq.s.a(status, this.f91141a, this.f91142f);
    }
}
