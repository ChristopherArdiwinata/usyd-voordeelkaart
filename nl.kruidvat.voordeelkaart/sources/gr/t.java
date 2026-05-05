package gr;

import android.os.Bundle;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class t extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final sr.k f32972a;

    t(sr.k kVar) {
        this.f32972a = kVar;
    }

    @Override // gr.s, gr.q
    public final void O1(Status status, boolean z11, Bundle bundle) {
        jq.s.a(status, Boolean.valueOf(z11), this.f32972a);
    }

    @Override // gr.s, gr.q
    public final void Y(int i11, boolean z11, Bundle bundle) {
        jq.s.a(new Status(i11), Boolean.valueOf(z11), this.f32972a);
    }
}
