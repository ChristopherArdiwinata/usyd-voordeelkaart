package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ed implements r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f16143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ pd f16144c;

    ed(pd pdVar, String str, List list) {
        this.f16142a = str;
        this.f16143b = list;
        Objects.requireNonNull(pdVar);
        this.f16144c = pdVar;
    }

    @Override // com.google.android.gms.measurement.internal.r5
    public final void a(String str, int i11, Throwable th2, byte[] bArr, Map map) {
        this.f16144c.A(true, i11, th2, bArr, this.f16142a, this.f16143b);
    }
}
