package com.modiface.mfemakeupkit.widgets;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import com.modiface.mfecommon.utils.MFEDebugInfo;
import com.modiface.mfecommon.utils.h;
import com.modiface.mfecommon.utils.k;
import com.modiface.mfecommon.utils.q;
import com.modiface.mfemakeupkit.b;
import com.modiface.mfemakeupkit.data.MFEFacePoints;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class MFEMakeupView extends TextureView implements TextureView.SurfaceTextureListener, b.e {
    private static final String TAG = "MFEMakeupView";
    private static final String kMFEDisplayMakeupDebugInfoName = "Display";
    private static final String kMFEMakeupViewDebugInfoName = "MFE Makeup View";
    private static final String kMFESurfaceTextureDebugInfoName = "Surface Texture";
    private final MFEDebugInfo mDebugInfo;
    private double mDisplayFPS;
    private final q mDisplayTimer;
    private final b mMakeupSurface;
    private AtomicReference<MFEMakeupZoomArea> mZoomAreaRef;

    class a extends b {
        a() {
        }

        @Override // com.modiface.mfemakeupkit.b
        protected float[] a(int i11, int i12, int i13, int i14, MFEFacePoints mFEFacePoints) {
            MFEMakeupZoomArea mFEMakeupZoomArea = (MFEMakeupZoomArea) MFEMakeupView.this.mZoomAreaRef.get();
            if (mFEMakeupZoomArea == null) {
                mFEMakeupZoomArea = MFEMakeupZoomArea.None;
            }
            RectF rectF = new RectF();
            MFEMakeupView.this.jniCalculateZoomArea(mFEMakeupZoomArea, i11, i12, mFEFacePoints, rectF);
            RectF rectF2 = new RectF(h.a(rectF.width(), rectF.height(), i13, i14));
            rectF2.offset(rectF.left, rectF.top);
            return rectF2.isEmpty() ? super.a(i11, i12, i13, i14, mFEFacePoints) : h.a(rectF2, i11, i12);
        }
    }

    static {
        k.a("MFEMakeupKit");
        registerNatives();
    }

    public MFEMakeupView(Context context) {
        super(context);
        this.mMakeupSurface = new a();
        this.mDebugInfo = new MFEDebugInfo(kMFEMakeupViewDebugInfoName);
        this.mDisplayTimer = new q();
        this.mDisplayFPS = 0.0d;
        this.mZoomAreaRef = new AtomicReference<>(MFEMakeupZoomArea.None);
        init();
    }

    private void init() {
        setSurfaceTextureListener(this);
        this.mMakeupSurface.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void jniCalculateZoomArea(MFEMakeupZoomArea mFEMakeupZoomArea, int i11, int i12, MFEFacePoints mFEFacePoints, RectF rectF);

    private static native void registerNatives();

    private void setNewSurfaceTexture(SurfaceTexture surfaceTexture, int i11, int i12) {
        MFEDebugInfo mFEDebugInfo = new MFEDebugInfo(kMFESurfaceTextureDebugInfoName);
        mFEDebugInfo.addSimpleDebugInfo("available", true);
        mFEDebugInfo.addDetailedDebugInfo(OTUXParamsKeys.OT_UX_WIDTH, i11);
        mFEDebugInfo.addDetailedDebugInfo(OTUXParamsKeys.OT_UX_HEIGHT, i12);
        this.mMakeupSurface.a(surfaceTexture, i11, i12);
        this.mDebugInfo.addSubDebugInfo(mFEDebugInfo);
    }

    public void clear() {
        this.mMakeupSurface.a();
    }

    public MFEDebugInfo getDebugInfo() {
        return this.mDebugInfo.getNewCopy();
    }

    @Override // com.modiface.mfemakeupkit.b.e
    public MFEDebugInfo getDebugInfoToPopulateOn() {
        return new MFEDebugInfo(kMFEDisplayMakeupDebugInfoName);
    }

    public b getMakeupSurface() {
        return this.mMakeupSurface;
    }

    @Override // com.modiface.mfemakeupkit.b.e
    public void onRenderDone(MFEDebugInfo mFEDebugInfo) {
        this.mDisplayFPS = (this.mDisplayFPS * 0.9d) + (this.mDisplayTimer.a() * 0.1d);
        this.mDisplayTimer.c();
        mFEDebugInfo.addSimpleDebugInfo("display FPS", this.mDisplayFPS);
        this.mDebugInfo.addSubDebugInfo(mFEDebugInfo);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
        setNewSurfaceTexture(surfaceTexture, i11, i12);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.mMakeupSurface.b();
        MFEDebugInfo mFEDebugInfo = new MFEDebugInfo(kMFESurfaceTextureDebugInfoName);
        mFEDebugInfo.addSimpleDebugInfo("available", false);
        this.mDebugInfo.addSubDebugInfo(mFEDebugInfo);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
        setNewSurfaceTexture(surfaceTexture, i11, i12);
    }

    public void setShowBefore(boolean z11) {
        this.mMakeupSurface.a(z11);
    }

    public void setZoomArea(MFEMakeupZoomArea mFEMakeupZoomArea) {
        if (mFEMakeupZoomArea == null) {
            mFEMakeupZoomArea = MFEMakeupZoomArea.None;
        }
        this.mZoomAreaRef.set(mFEMakeupZoomArea);
        this.mMakeupSurface.g();
    }

    public MFEMakeupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMakeupSurface = new a();
        this.mDebugInfo = new MFEDebugInfo(kMFEMakeupViewDebugInfoName);
        this.mDisplayTimer = new q();
        this.mDisplayFPS = 0.0d;
        this.mZoomAreaRef = new AtomicReference<>(MFEMakeupZoomArea.None);
        init();
    }

    public MFEMakeupView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.mMakeupSurface = new a();
        this.mDebugInfo = new MFEDebugInfo(kMFEMakeupViewDebugInfoName);
        this.mDisplayTimer = new q();
        this.mDisplayFPS = 0.0d;
        this.mZoomAreaRef = new AtomicReference<>(MFEMakeupZoomArea.None);
        init();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
