package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class k8 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n8 f15477a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    k8(n8 n8Var, Handler handler) {
        super(null);
        Objects.requireNonNull(n8Var);
        this.f15477a = n8Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z11) {
        this.f15477a.e();
    }
}
