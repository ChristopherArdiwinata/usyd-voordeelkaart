package gr;

import android.os.Bundle;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class u extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final sr.k f32973a;

    public u(sr.k kVar) {
        this.f32973a = kVar;
    }

    @Override // gr.s, gr.q
    public final void W2(Status status, tr.i iVar, Bundle bundle) {
        tr.a.b(status, iVar, this.f32973a);
    }
}
