package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class q8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f16562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Bundle f16563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f16564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ boolean f16565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ boolean f16566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ String f16567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ w9 f16568i;

    q8(w9 w9Var, String str, String str2, long j11, Bundle bundle, boolean z11, boolean z12, boolean z13, String str3) {
        this.f16560a = str;
        this.f16561b = str2;
        this.f16562c = j11;
        this.f16563d = bundle;
        this.f16564e = z11;
        this.f16565f = z12;
        this.f16566g = z13;
        this.f16567h = str3;
        Objects.requireNonNull(w9Var);
        this.f16568i = w9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16568i.v(this.f16560a, this.f16561b, this.f16562c, this.f16563d, this.f16564e, this.f16565f, this.f16566g, this.f16567h);
    }
}
