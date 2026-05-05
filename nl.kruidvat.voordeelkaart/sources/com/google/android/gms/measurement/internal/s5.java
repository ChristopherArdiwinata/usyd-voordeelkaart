package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class s5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r5 f16624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Throwable f16626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f16627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f16628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f16629f;

    /* synthetic */ s5(String str, r5 r5Var, int i11, Throwable th2, byte[] bArr, Map map, byte[] bArr2) {
        kq.q.l(r5Var);
        this.f16624a = r5Var;
        this.f16625b = i11;
        this.f16626c = th2;
        this.f16627d = bArr;
        this.f16628e = str;
        this.f16629f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16624a.a(this.f16628e, this.f16625b, this.f16626c, this.f16627d, this.f16629f);
    }
}
