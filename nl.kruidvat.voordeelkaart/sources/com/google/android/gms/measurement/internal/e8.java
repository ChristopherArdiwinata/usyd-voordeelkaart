package com.google.android.gms.measurement.internal;

import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e8 implements mr.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ w6 f16127a;

    e8(f8 f8Var, w6 w6Var) {
        this.f16127a = w6Var;
        Objects.requireNonNull(f8Var);
    }

    @Override // mr.l
    public final boolean zza() {
        return Log.isLoggable(this.f16127a.a().z(), 3);
    }
}
