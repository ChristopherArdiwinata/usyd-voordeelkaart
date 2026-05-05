package com.google.android.gms.common;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f15170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f15171c;

    /* synthetic */ y(String str, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, byte[] bArr) {
        this.f15169a = str;
        this.f15170b = z11;
        this.f15171c = z14;
    }

    final boolean a() {
        return this.f15171c;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [android.os.IBinder, sq.b] */
    final t b(Context context) {
        return new t(this.f15169a, this.f15170b, false, sq.d.t3(context), false, true, false);
    }
}
