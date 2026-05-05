package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class fd implements r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ sd f16192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ pd f16193c;

    fd(pd pdVar, String str, sd sdVar) {
        this.f16191a = str;
        this.f16192b = sdVar;
        Objects.requireNonNull(pdVar);
        this.f16193c = pdVar;
    }

    @Override // com.google.android.gms.measurement.internal.r5
    public final void a(String str, int i11, Throwable th2, byte[] bArr, Map map) {
        this.f16193c.v(this.f16191a, i11, th2, bArr, this.f16192b);
    }
}
