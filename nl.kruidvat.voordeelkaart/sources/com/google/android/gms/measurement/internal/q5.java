package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f16549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f16550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f16551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Bundle f16552d;

    public q5(@NonNull String str, @NonNull String str2, Bundle bundle, long j11) {
        this.f16549a = str;
        this.f16550b = str2;
        this.f16552d = bundle;
        this.f16551c = j11;
    }

    public static q5 a(g0 g0Var) {
        return new q5(g0Var.f16198a, g0Var.f16200c, g0Var.f16199b.A(), g0Var.f16201d);
    }

    public final g0 b() {
        return new g0(this.f16549a, new e0(new Bundle(this.f16552d)), this.f16550b, this.f16551c);
    }

    public final String toString() {
        String str = this.f16550b;
        String string = this.f16552d.toString();
        int length = String.valueOf(str).length();
        String str2 = this.f16549a;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
        sb2.append("origin=");
        sb2.append(str);
        sb2.append(",name=");
        sb2.append(str2);
        sb2.append(",params=");
        sb2.append(string);
        return sb2.toString();
    }
}
