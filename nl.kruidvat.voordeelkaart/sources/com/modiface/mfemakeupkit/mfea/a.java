package com.modiface.mfemakeupkit.mfea;

import com.modiface.mfecommon.utils.MFEDebugInfo;
import com.modiface.mfecommon.utils.k;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f20983k = 0;

    static {
        k.a("MFEMakeupKit");
        registerNatives();
    }

    private native long a();

    private native void b();

    private long getNativeState() {
        return this.f20983k;
    }

    private static native void registerNatives();

    public native void c(int i11, float[] fArr, float[] fArr2, MFEDebugInfo mFEDebugInfo, long j11);

    public void d() {
        this.f20983k = a();
    }

    public void e() {
        if (this.f20983k != 0) {
            b();
            this.f20983k = 0L;
        }
    }

    public boolean f() {
        return this.f20983k != 0;
    }
}
