package com.modiface.mfecommon.utils;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class MFEImage {

    @NonNull
    private final Bitmap mBitmap;
    private final int mFrameID;
    private final int mHeight;
    private boolean mIsClosed;

    @NonNull
    private final MFESharedGLTexture mTexture;
    private final int mWidth;

    public MFEImage(@NonNull Bitmap bitmap) {
        this(bitmap.getWidth(), bitmap.getHeight(), bitmap, new MFESharedGLTexture(bitmap));
    }

    protected void close(boolean z11) {
        if (this.mIsClosed) {
            return;
        }
        this.mTexture.close();
        this.mIsClosed = true;
    }

    @NonNull
    public MFEImage createCopy() {
        if (this.mIsClosed) {
            throw new IllegalStateException("Cannot create a copy of a closed image");
        }
        return new MFEImage(this.mWidth, this.mHeight, this.mBitmap, this.mTexture.createCopy(), this.mFrameID);
    }

    public void finalize() throws Throwable {
        close(true);
        super.finalize();
    }

    @NonNull
    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public int getFrameID() {
        return this.mFrameID;
    }

    public int getHeight() {
        return this.mHeight;
    }

    @NonNull
    public MFESharedGLTexture getTexture() {
        return this.mTexture;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public boolean isClosed() {
        return this.mIsClosed;
    }

    public MFEImage(int i11, int i12, @NonNull Bitmap bitmap, @NonNull MFESharedGLTexture mFESharedGLTexture) {
        this(i11, i12, bitmap, mFESharedGLTexture, f.a());
    }

    protected MFEImage(int i11, int i12, @NonNull Bitmap bitmap, @NonNull MFESharedGLTexture mFESharedGLTexture, int i13) {
        this.mIsClosed = false;
        if (!h.a(bitmap)) {
            this.mWidth = i11;
            this.mHeight = i12;
            this.mBitmap = bitmap;
            this.mTexture = mFESharedGLTexture;
            this.mFrameID = i13;
            return;
        }
        throw new IllegalArgumentException("Invalid bitmap to initialize MFEImage with");
    }

    public void close() {
        close(false);
    }
}
