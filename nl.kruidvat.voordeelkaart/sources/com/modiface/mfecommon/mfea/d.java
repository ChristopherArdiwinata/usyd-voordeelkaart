package com.modiface.mfecommon.mfea;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f20688k = 0;

    private native long a();

    private native void b();

    private long getNativeState() {
        return this.f20688k;
    }

    public static native void registerNatives();

    public native void c(int i11, float[] fArr, float[] fArr2, int i12, Bitmap bitmap, long j11);

    public void d() {
        this.f20688k = a();
    }

    public void e() {
        if (this.f20688k != 0) {
            b();
            this.f20688k = 0L;
        }
    }

    public boolean f() {
        return this.f20688k != 0;
    }

    public native void g(Bitmap bitmap, Bitmap bitmap2, int i11);
}
