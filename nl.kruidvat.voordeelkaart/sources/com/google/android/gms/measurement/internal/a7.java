package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class a7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f15881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f15882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f15883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f15884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ y7 f15885e;

    a7(y7 y7Var, String str, String str2, String str3, long j11) {
        this.f15881a = str;
        this.f15882b = str2;
        this.f15883c = str3;
        this.f15884d = j11;
        Objects.requireNonNull(y7Var);
        this.f15885e = y7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f15881a;
        if (str == null) {
            y7 y7Var = this.f15885e;
            y7Var.y3().t0(this.f15882b, null);
        } else {
            da daVar = new da(this.f15883c, str, this.f15884d);
            y7 y7Var2 = this.f15885e;
            y7Var2.y3().t0(this.f15882b, daVar);
        }
    }
}
