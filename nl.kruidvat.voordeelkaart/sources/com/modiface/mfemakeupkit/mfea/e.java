package com.modiface.mfemakeupkit.mfea;

import com.modiface.mfecommon.utils.k;
import com.modiface.mfemakeupkit.effects.MFEMakeupLook;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f20986k;

    static {
        k.a("MFEMakeupKit");
        registerNatives();
    }

    public e(MFEMakeupLook mFEMakeupLook) {
        this.f20986k = 0L;
        this.f20986k = a(mFEMakeupLook);
    }

    private native long a(MFEMakeupLook mFEMakeupLook);

    private native void b();

    private long getNativeState() {
        return this.f20986k;
    }

    private static native void registerNatives();

    public void finalize() throws Throwable {
        try {
            if (this.f20986k != 0) {
                b();
                this.f20986k = 0L;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        super.finalize();
    }
}
