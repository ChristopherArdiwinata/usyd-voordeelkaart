package kq;

import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g0 extends h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f45369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ jq.i f45370b;

    g0(Intent intent, jq.i iVar, int i11) {
        this.f45369a = intent;
        this.f45370b = iVar;
    }

    @Override // kq.h0
    public final void a() {
        Intent intent = this.f45369a;
        if (intent != null) {
            this.f45370b.startActivityForResult(intent, 2);
        }
    }
}
