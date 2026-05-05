package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class k3 extends b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mr.w f15475a;

    k3(mr.w wVar) {
        this.f15475a = wVar;
    }

    @Override // com.google.android.gms.internal.measurement.c2
    public final void G(String str, String str2, Bundle bundle, long j11) {
        this.f15475a.a(str, str2, bundle, j11);
    }

    @Override // com.google.android.gms.internal.measurement.c2
    public final int h() {
        return System.identityHashCode(this.f15475a);
    }
}
