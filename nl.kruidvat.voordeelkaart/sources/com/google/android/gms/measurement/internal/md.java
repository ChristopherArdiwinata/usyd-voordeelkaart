package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class md {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f16418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f16419b;

    /* synthetic */ md(pd pdVar, String str, byte[] bArr) {
        this(pdVar, str);
    }

    private md(pd pdVar, String str) {
        Objects.requireNonNull(pdVar);
        this.f16418a = str;
        this.f16419b = pdVar.e().c();
    }

    /* synthetic */ md(pd pdVar, byte[] bArr) {
        this(pdVar, pdVar.N0().l0());
    }
}
