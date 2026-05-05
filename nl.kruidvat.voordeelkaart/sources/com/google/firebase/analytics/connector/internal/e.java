package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import java.util.Objects;
import lr.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class e implements a.InterfaceC0714a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f18969a;

    public e(f fVar) {
        Objects.requireNonNull(fVar);
        this.f18969a = fVar;
    }

    @Override // mr.w
    public final void a(String str, String str2, Bundle bundle, long j11) {
        if (str == null || !b.c(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j11);
        bundle2.putBundle("params", bundle);
        this.f18969a.a().a(3, bundle2);
    }
}
