package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g8 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h8 f15381a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g8(h8 h8Var, Handler handler) {
        super(null);
        Objects.requireNonNull(h8Var);
        this.f15381a = h8Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z11) {
        this.f15381a.b().set(true);
    }
}
