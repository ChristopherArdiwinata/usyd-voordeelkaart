package com.modiface.mfecommon.utils;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
class b extends MFEImage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final WeakReference<i> f20737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final l f20739c;

    b(int i11, int i12, @NonNull Bitmap bitmap, @NonNull MFESharedGLTexture mFESharedGLTexture, i iVar) {
        super(i11, i12, bitmap, mFESharedGLTexture);
        this.f20738b = false;
        this.f20737a = new WeakReference<>(iVar);
        l lVar = new l();
        this.f20739c = lVar;
        lVar.b();
    }

    private void a() {
        if (isClosed() || this.f20738b) {
            return;
        }
        boolean zA = this.f20739c.a();
        i iVar = this.f20737a.get();
        if (zA && iVar != null) {
            boolean zA2 = iVar.a(this);
            this.f20738b = zA2;
            if (zA2) {
                this.f20739c.b();
            }
        }
        if (this.f20738b) {
            return;
        }
        super.close(false);
    }

    void b() {
        if (isClosed()) {
            return;
        }
        this.f20739c.a();
        super.close(false);
    }

    void c() {
        this.f20738b = false;
    }

    @Override // com.modiface.mfecommon.utils.MFEImage
    protected void close(boolean z11) {
        if (z11) {
            b();
        } else {
            a();
        }
    }

    @Override // com.modiface.mfecommon.utils.MFEImage
    @NonNull
    public MFEImage createCopy() {
        if (isClosed()) {
            throw new IllegalStateException("Cannot create a copy of a closed image: " + getFrameID());
        }
        if (!this.f20738b) {
            return new b(getWidth(), getHeight(), getBitmap(), getTexture().createCopy(), getFrameID(), this.f20737a.get(), this.f20739c);
        }
        throw new IllegalStateException("Cannot create a copy of an image in the cache: " + getFrameID());
    }

    private b(int i11, int i12, @NonNull Bitmap bitmap, @NonNull MFESharedGLTexture mFESharedGLTexture, int i13, i iVar, @NonNull l lVar) {
        super(i11, i12, bitmap, mFESharedGLTexture, i13);
        this.f20738b = false;
        this.f20737a = new WeakReference<>(iVar);
        this.f20739c = lVar;
        lVar.b();
    }
}
