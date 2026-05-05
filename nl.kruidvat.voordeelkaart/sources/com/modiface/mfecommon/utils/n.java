package com.modiface.mfecommon.utils;

import android.opengl.EGLContext;

/* JADX INFO: loaded from: classes4.dex */
public class n extends g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final m f20798m = new m();

    public n(String str) {
        this(str, false);
    }

    @Override // com.modiface.mfecommon.utils.g
    protected void a(EGLContext eGLContext) {
        if (eGLContext != null) {
            throw new IllegalArgumentException("cannot create GL context with a user specified share context in MFEMakeupGLThread");
        }
        super.a(f20798m.a(this));
    }

    @Override // com.modiface.mfecommon.utils.g
    protected void c() {
        super.c();
        f20798m.b(this);
    }

    public n(String str, boolean z11) {
        super(str, null, z11);
    }
}
