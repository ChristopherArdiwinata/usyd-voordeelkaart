package kq;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class f0 extends h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f45350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f45351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f45352c;

    f0(Intent intent, Activity activity, int i11) {
        this.f45350a = intent;
        this.f45351b = activity;
        this.f45352c = i11;
    }

    @Override // kq.h0
    public final void a() {
        Intent intent = this.f45350a;
        if (intent != null) {
            this.f45351b.startActivityForResult(intent, this.f45352c);
        }
    }
}
