package jq;

import android.app.Dialog;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class h1 extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f42579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ i1 f42580b;

    h1(i1 i1Var, Dialog dialog) {
        this.f42579a = dialog;
        Objects.requireNonNull(i1Var);
        this.f42580b = i1Var;
    }

    @Override // jq.k0
    public final void a() {
        this.f42580b.f42583b.r();
        Dialog dialog = this.f42579a;
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }
}
