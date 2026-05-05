package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class sd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f16655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.x6 f16656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f16658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final mr.b0 f16659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f16660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f16661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f16662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f16663i;

    /* synthetic */ sd(long j11, com.google.android.gms.internal.measurement.x6 x6Var, String str, Map map, mr.b0 b0Var, long j12, long j13, long j14, int i11, byte[] bArr) {
        this.f16655a = j11;
        this.f16656b = x6Var;
        this.f16657c = str;
        this.f16658d = map;
        this.f16659e = b0Var;
        this.f16660f = j12;
        this.f16661g = j13;
        this.f16662h = j14;
        this.f16663i = i11;
    }

    public final bd a() {
        return new bd(this.f16657c, this.f16658d, this.f16659e, null);
    }

    public final wc b() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f16658d.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        long j11 = this.f16655a;
        com.google.android.gms.internal.measurement.x6 x6Var = this.f16656b;
        String str = this.f16657c;
        mr.b0 b0Var = this.f16659e;
        return new wc(j11, x6Var.f(), str, bundle, b0Var.zza(), this.f16661g, "");
    }

    public final long c() {
        return this.f16655a;
    }

    public final com.google.android.gms.internal.measurement.x6 d() {
        return this.f16656b;
    }

    public final String e() {
        return this.f16657c;
    }

    public final mr.b0 f() {
        return this.f16659e;
    }

    public final long g() {
        return this.f16660f;
    }

    public final long h() {
        return this.f16662h;
    }

    public final int i() {
        return this.f16663i;
    }
}
