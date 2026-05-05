package com.google.android.gms.common;

import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class a0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a0 f15039e = new a0(true, 3, 1, null, null, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f15040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f15041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Throwable f15042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f15043d;

    private a0(boolean z11, int i11, int i12, String str, Throwable th2, long j11) {
        this.f15040a = z11;
        this.f15043d = i11;
        this.f15041b = str;
        this.f15042c = th2;
    }

    @Deprecated
    static a0 b() {
        return f15039e;
    }

    static a0 c(@NonNull String str) {
        return new a0(false, 1, 5, str, null, -1L);
    }

    static a0 d(@NonNull String str, @NonNull Throwable th2) {
        return new a0(false, 1, 5, str, th2, -1L);
    }

    public static a0 f(int i11, long j11) {
        return new a0(true, i11, 1, null, null, j11);
    }

    static a0 g(int i11, int i12, @NonNull String str, Throwable th2) {
        return new a0(false, i11, i12, str, th2, -1L);
    }

    String a() {
        return this.f15041b;
    }

    final void e() {
        if (this.f15040a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        Throwable th2 = this.f15042c;
        if (th2 != null) {
            Log.d("GoogleCertificatesRslt", a(), th2);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }

    /* synthetic */ a0(boolean z11, int i11, int i12, String str, Throwable th2, long j11, byte[] bArr) {
        this(false, 1, 5, null, null, -1L);
    }
}
