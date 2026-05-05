package com.modiface.mfemakeupkit.mfea;

import android.content.res.AssetManager;
import com.modiface.mfecommon.utils.MFEDebugInfo;
import com.modiface.mfecommon.utils.MFEGLFramebuffer;
import com.modiface.mfecommon.utils.k;
import com.modiface.mfemakeupkit.MFEMakeupEngine;
import com.modiface.mfemakeupkit.data.MFEFoundationMatchStatus;
import com.modiface.mfemakeupkit.data.MFEMakeupRenderingParameters;
import com.modiface.mfemakeupkit.data.MFETrackingData;
import com.modiface.mfemakeupkit.effects.MFEMakeupTint;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f20985k = 0;

    static {
        k.a("MFEMakeupKit");
        registerNatives();
    }

    private native long a(String str, MFEMakeupEngine.Region region, AssetManager assetManager, MFEDebugInfo mFEDebugInfo);

    private native void b();

    private long getNativeState() {
        return this.f20985k;
    }

    private static native void registerNatives();

    public native void c();

    public native void cs1776(MFEDebugInfo mFEDebugInfo);

    public native boolean d(e eVar, MFEDebugInfo mFEDebugInfo, long j11);

    public native void e(MFETrackingData mFETrackingData, MFEDebugInfo mFEDebugInfo, long j11);

    public native boolean f(MFEGLFramebuffer mFEGLFramebuffer, MFEGLFramebuffer mFEGLFramebuffer2, int i11, MFETrackingData mFETrackingData, MFEMakeupRenderingParameters mFEMakeupRenderingParameters, float f11, MFEDebugInfo mFEDebugInfo, long j11);

    public native MFEFoundationMatchStatus g(float f11, MFEDebugInfo mFEDebugInfo);

    public void h(String str, MFEMakeupEngine.Region region, AssetManager assetManager, MFEDebugInfo mFEDebugInfo) {
        this.f20985k = a(str, region, assetManager, mFEDebugInfo);
    }

    public void i() {
        if (this.f20985k != 0) {
            b();
            this.f20985k = 0L;
        }
    }

    public boolean j() {
        return this.f20985k != 0;
    }

    public native void k(MFEMakeupTint.Style style, MFEDebugInfo mFEDebugInfo);

    public native void l(String str, MFEDebugInfo mFEDebugInfo);

    public native void m(String str);
}
