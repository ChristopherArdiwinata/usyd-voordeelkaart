package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class s8 extends ContentObserver {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    s8(u8 u8Var, Handler handler) {
        super(null);
        Objects.requireNonNull(u8Var);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z11) {
        j9.c();
    }
}
