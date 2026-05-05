package com.modiface.mfemakeupkit;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.Camera;
import androidx.annotation.NonNull;
import com.modiface.mfecommon.camera.MFEAndroidCameraErrorCallback;
import com.modiface.mfecommon.camera.MFEAndroidCameraParameters;
import com.modiface.mfecommon.camera.MFEAndroidCameraParametersCallback;
import com.modiface.mfecommon.camera.a;
import com.modiface.mfecommon.utils.MFEDebugInfo;
import com.modiface.mfecommon.utils.MFEGLFramebuffer;
import com.modiface.mfecommon.utils.MFEGLUtil;
import com.modiface.mfecommon.utils.MFEImage;
import com.modiface.mfecommon.utils.MFENativeError;
import com.modiface.mfecommon.utils.MFESharedGLTexture;
import com.modiface.mfecommon.utils.MFESharedGLTextureThread;
import com.modiface.mfemakeupkit.b;
import com.modiface.mfemakeupkit.data.MFEFaceTrackingParameters;
import com.modiface.mfemakeupkit.data.MFEFoundationMatchStatus;
import com.modiface.mfemakeupkit.data.MFEMakeupRenderingParameters;
import com.modiface.mfemakeupkit.data.MFETrackingData;
import com.modiface.mfemakeupkit.data.a;
import com.modiface.mfemakeupkit.effects.MFEMakeupLook;
import com.modiface.mfemakeupkit.effects.MFEMakeupTint;
import com.modiface.mfemakeupkit.facetracking.a;
import com.modiface.mfemakeupkit.rendering.a;
import com.modiface.mfemakeupkit.video.MFEVideoRecordingError;
import com.modiface.mfemakeupkit.widgets.MFEMakeupView;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class MFEMakeupEngine implements a.q, b.f, a.InterfaceC0284a {
    private static final String TAG = "MFEMakeupEngine";
    private static final String kMFEMakeupEngineDebugInfoName = "MFE Makeup Engine";
    private WeakReference<v> mCallbackRef;
    private WeakReference<MFEMakeupEngineImageProcessedCallback> mCameraImageProcessedCallbackRef;
    private final a.g mCameraRef;
    private boolean mClosed;
    private final AtomicReference<u> mCurrentInputState;
    private final MFEDebugInfo mDebugInfo;
    private boolean mDetectFaceMasks;
    private WeakReference<MFEMakeupEngineDetectionCallback> mDetectionCallbackRef;
    private AtomicBoolean mDrawBlankScreenWhenPaused;

    @NonNull
    private final a.b mEnginePosition;
    private WeakReference<MFEMakeupEngineErrorCallback> mErrorCallbackRef;

    @NonNull
    private MFEFoundationMatchStatus mFMStatus;
    private final Object mFMStatusLock;

    @NonNull
    private WeakReference<FoundationMatchStatusUpdateListener> mFMStatusUpdateListener;
    private final Object mFMStatusUpdateListenerLock;
    private WeakReference<MFEFaceMaskCallback> mFaceMaskCallbackRef;
    private boolean mFaceMaskHandlerNeedsUpdate;
    private final a.q mFaceTrackingEngineRef;

    @NonNull
    private final com.modiface.mfemakeupkit.data.a mFrameSynchronizer;
    private boolean mHasFaceMask;
    private final CopyOnWriteArrayList<WeakReference<MFEMakeupEngineInternalUpdateCallback>> mInternalUpdateCallbackRefs;
    private final boolean mIsGLES3Supported;
    private final AtomicBoolean mIsPaused;
    private final com.modiface.mfemakeupkit.rendering.a mMakeupRenderingEngine;
    private final CopyOnWriteArrayList<WeakReference<MFEMakeupView>> mMakeupViewRefs;
    private com.modiface.mfemakeupkit.utils.e mRenderTime;
    private MFEMakeupTint mTintEffect;
    private com.modiface.mfemakeupkit.video.e mVideoRecorder;
    public final Region serverRegion;

    public interface ApplyMakeupToPhotoCompletionHandler {
        void onMakeupAppliedToPhoto(Bitmap bitmap, Bitmap bitmap2, Throwable th2);
    }

    public interface CaptureOutputCompletionHandler {
        void onCapturedOutput(Bitmap bitmap, Bitmap bitmap2);
    }

    public enum ErrorSeverity {
        Fatal,
        Recoverable,
        Warning
    }

    public enum ErrorType {
        CaptureOutput,
        RenderInBackground,
        CameraFrameProcessing,
        Render,
        SurfaceSetup,
        SurfaceRender
    }

    public interface FaceTrackedOnPhotoCompletionHandler {
        void onFaceTrackedOnPhoto(Bitmap bitmap, MFETrackingData mFETrackingData);
    }

    public interface FoundationMatchStatusUpdateListener {
        void onUpdateFoundationMatchStatus(@NonNull MFEFoundationMatchStatus mFEFoundationMatchStatus);
    }

    public interface MFEFaceMaskCallback {
        void onFaceMaskStatusChanged(boolean z11);
    }

    public interface MFEMakeupEngineDetectionCallback {
        void onMFEMakeupFinishedDetection(MFETrackingData mFETrackingData);
    }

    public interface MFEMakeupEngineErrorCallback {
        void onMakeupEngineError(@NonNull ErrorSeverity errorSeverity, @NonNull ErrorType errorType, @NonNull ArrayList<Throwable> arrayList);
    }

    public interface MFEMakeupEngineImageProcessedCallback {
        void onMFEMakeupFinishedProcessingImage(MFETrackingData mFETrackingData);
    }

    interface MFEMakeupEngineInternalUpdateCallback {
        void onEngineMakeupApplied(MFEGLFramebuffer mFEGLFramebuffer, MFEGLFramebuffer mFEGLFramebuffer2);
    }

    public interface MFEMakeupEngineLoadResourcesCallback {
        void onMFEMakeupFinishedLoadResources();
    }

    public interface RecordVideoOutputCompletionHandler {
        void onVideoRecorded(File file, boolean z11, long j11, long j12, @NonNull List<MFEVideoRecordingError> list);
    }

    public enum Region {
        US,
        Europe,
        China
    }

    public interface RunningWithPictureCompletionHandler {
        void onRunningWithPictureDone(Bitmap bitmap, MFETrackingData mFETrackingData, Throwable th2);
    }

    public interface TakePictureCameraParametersCallback {
        void onTakePictureFromCameraSetCameraParameters(Camera.Parameters parameters);
    }

    public interface TakePictureFromCameraCompletionHandler {
        void onTakePictureFromCameraDone(Bitmap bitmap, Bitmap bitmap2, Throwable th2);
    }

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CaptureOutputCompletionHandler f20811a;

        a(CaptureOutputCompletionHandler captureOutputCompletionHandler) {
            this.f20811a = captureOutputCompletionHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            MFEMakeupEngineErrorCallback mFEMakeupEngineErrorCallback;
            ArrayList<Throwable> arrayList = new ArrayList<>();
            com.modiface.mfecommon.utils.c cVarA = MFEMakeupEngine.this.mMakeupRenderingEngine.a(arrayList);
            if (cVarA != null) {
                this.f20811a.onCapturedOutput(cVarA.f20740a, cVarA.f20741b);
            } else {
                this.f20811a.onCapturedOutput(null, null);
            }
            if (arrayList.isEmpty() || (mFEMakeupEngineErrorCallback = (MFEMakeupEngineErrorCallback) MFEMakeupEngine.this.mErrorCallbackRef.get()) == null) {
                return;
            }
            mFEMakeupEngineErrorCallback.onMakeupEngineError(ErrorSeverity.Recoverable, ErrorType.CaptureOutput, arrayList);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CaptureOutputCompletionHandler f20813a;

        b(CaptureOutputCompletionHandler captureOutputCompletionHandler) {
            this.f20813a = captureOutputCompletionHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20813a.onCapturedOutput(null, null);
        }
    }

    class c implements a.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ApplyMakeupToPhotoCompletionHandler f20815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bitmap f20816b;

        class a implements a.o {
            a() {
            }

            @Override // com.modiface.mfemakeupkit.rendering.a.o
            public void a(boolean z11, ArrayList<Throwable> arrayList, com.modiface.mfemakeupkit.utils.d dVar, MFEGLFramebuffer mFEGLFramebuffer) {
                Bitmap bitmapCaptureToBitmap;
                MFEMakeupEngineErrorCallback mFEMakeupEngineErrorCallback;
                if (!z11 || mFEGLFramebuffer == null) {
                    bitmapCaptureToBitmap = null;
                } else {
                    bitmapCaptureToBitmap = mFEGLFramebuffer.captureToBitmap();
                    if (mFEGLFramebuffer.hasError()) {
                        arrayList.addAll(mFEGLFramebuffer.getAndClearErrors());
                        bitmapCaptureToBitmap = null;
                    }
                }
                if (bitmapCaptureToBitmap != null) {
                    c cVar = c.this;
                    cVar.f20815a.onMakeupAppliedToPhoto(cVar.f20816b, bitmapCaptureToBitmap, null);
                } else {
                    c cVar2 = c.this;
                    cVar2.f20815a.onMakeupAppliedToPhoto(cVar2.f20816b, null, new Exception("failed to apply makeup to photo"));
                }
                if (arrayList.isEmpty() || (mFEMakeupEngineErrorCallback = (MFEMakeupEngineErrorCallback) MFEMakeupEngine.this.mErrorCallbackRef.get()) == null) {
                    return;
                }
                mFEMakeupEngineErrorCallback.onMakeupEngineError(ErrorSeverity.Recoverable, ErrorType.RenderInBackground, arrayList);
            }
        }

        c(ApplyMakeupToPhotoCompletionHandler applyMakeupToPhotoCompletionHandler, Bitmap bitmap) {
            this.f20815a = applyMakeupToPhotoCompletionHandler;
            this.f20816b = bitmap;
        }

        @Override // com.modiface.mfemakeupkit.facetracking.a.r
        public void a(@NonNull MFETrackingData mFETrackingData) {
            MFEMakeupEngine.this.mMakeupRenderingEngine.a(new com.modiface.mfemakeupkit.utils.d(mFETrackingData, new y(z.STATIC, null, null)), new a());
        }
    }

    class d implements a.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FaceTrackedOnPhotoCompletionHandler f20819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bitmap f20820b;

        d(FaceTrackedOnPhotoCompletionHandler faceTrackedOnPhotoCompletionHandler, Bitmap bitmap) {
            this.f20819a = faceTrackedOnPhotoCompletionHandler;
            this.f20820b = bitmap;
        }

        @Override // com.modiface.mfemakeupkit.facetracking.a.r
        public void a(@NonNull MFETrackingData mFETrackingData) {
            this.f20819a.onFaceTrackedOnPhoto(this.f20820b, mFETrackingData);
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f20833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f20834b;

        g(File file, boolean z11) {
            this.f20833a = file;
            this.f20834b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFEMakeupEngine.this.mVideoRecorder != null) {
                MFEMakeupEngine.this.mVideoRecorder.i();
                MFEMakeupEngine.this.mVideoRecorder.e().f();
                MFEMakeupEngine.this.mVideoRecorder = null;
            }
            MFEMakeupEngine.this.mVideoRecorder = new com.modiface.mfemakeupkit.video.e(this.f20833a, this.f20834b);
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecordVideoOutputCompletionHandler f20836a;

        h(RecordVideoOutputCompletionHandler recordVideoOutputCompletionHandler) {
            this.f20836a = recordVideoOutputCompletionHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFEMakeupEngine.this.mVideoRecorder == null) {
                RecordVideoOutputCompletionHandler recordVideoOutputCompletionHandler = this.f20836a;
                if (recordVideoOutputCompletionHandler != null) {
                    recordVideoOutputCompletionHandler.onVideoRecorded(null, false, 0L, 0L, new ArrayList());
                    return;
                }
                return;
            }
            MFEMakeupEngine.this.mVideoRecorder.i();
            MFEMakeupEngine.this.mVideoRecorder.e().f();
            File file = MFEMakeupEngine.this.mVideoRecorder.f21146j;
            com.modiface.mfemakeupkit.video.h hVar = MFEMakeupEngine.this.mVideoRecorder.f21147k;
            boolean z11 = hVar.f21197c;
            long j11 = hVar.f21195a;
            long j12 = hVar.f21196b;
            List<MFEVideoRecordingError> listC = MFEMakeupEngine.this.mVideoRecorder.c();
            MFEMakeupEngine.this.mVideoRecorder = null;
            RecordVideoOutputCompletionHandler recordVideoOutputCompletionHandler2 = this.f20836a;
            if (recordVideoOutputCompletionHandler2 != null) {
                recordVideoOutputCompletionHandler2.onVideoRecorded(file, z11, j11, j12, listC);
            }
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecordVideoOutputCompletionHandler f20838a;

        i(RecordVideoOutputCompletionHandler recordVideoOutputCompletionHandler) {
            this.f20838a = recordVideoOutputCompletionHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFEMakeupEngine.this.mVideoRecorder == null) {
                RecordVideoOutputCompletionHandler recordVideoOutputCompletionHandler = this.f20838a;
                if (recordVideoOutputCompletionHandler != null) {
                    recordVideoOutputCompletionHandler.onVideoRecorded(null, false, 0L, 0L, new ArrayList());
                    return;
                }
                return;
            }
            MFEMakeupEngine.this.mVideoRecorder.i();
            File file = MFEMakeupEngine.this.mVideoRecorder.f21146j;
            com.modiface.mfemakeupkit.video.h hVar = MFEMakeupEngine.this.mVideoRecorder.f21147k;
            boolean z11 = hVar.f21197c;
            long j11 = hVar.f21195a;
            long j12 = hVar.f21196b;
            List<MFEVideoRecordingError> listC = MFEMakeupEngine.this.mVideoRecorder.c();
            MFEMakeupEngine.this.mVideoRecorder = null;
            RecordVideoOutputCompletionHandler recordVideoOutputCompletionHandler2 = this.f20838a;
            if (recordVideoOutputCompletionHandler2 != null) {
                recordVideoOutputCompletionHandler2.onVideoRecorded(file, z11, j11, j12, listC);
            }
        }
    }

    class j implements a.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.modiface.mfemakeupkit.b f20840a;

        j(com.modiface.mfemakeupkit.b bVar) {
            this.f20840a = bVar;
        }

        @Override // com.modiface.mfemakeupkit.rendering.a.r
        public void a(MFEGLFramebuffer mFEGLFramebuffer, MFEGLFramebuffer mFEGLFramebuffer2, MFETrackingData mFETrackingData) {
            this.f20840a.a(mFEGLFramebuffer, mFEGLFramebuffer2, mFETrackingData != null ? mFETrackingData.getFirstFacePoints() : null);
            int i11 = 1;
            for (WeakReference weakReference : MFEMakeupEngine.this.mMakeupViewRefs) {
                if (weakReference != null) {
                    MFEMakeupView mFEMakeupView = (MFEMakeupView) weakReference.get();
                    if (mFEMakeupView != null && mFEMakeupView.getMakeupSurface() == this.f20840a) {
                        MFEDebugInfo debugInfo = mFEMakeupView.getDebugInfo();
                        MFEMakeupEngine.this.mDebugInfo.addSubDebugInfo(debugInfo.getNewCopy(debugInfo.name + " " + i11));
                        return;
                    }
                    i11++;
                }
            }
        }
    }

    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFEMakeupEngine.this.mVideoRecorder != null) {
                MFEMakeupEngine.this.mVideoRecorder.i();
                MFEMakeupEngine.this.mVideoRecorder.e().f();
                MFEMakeupEngine.this.mVideoRecorder = null;
            }
        }
    }

    class l extends ArrayList<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Throwable f20843a;

        l(Throwable th2) {
            this.f20843a = th2;
            add(th2);
        }
    }

    class m implements a.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MFEMakeupEngineLoadResourcesCallback f20845a;

        m(MFEMakeupEngineLoadResourcesCallback mFEMakeupEngineLoadResourcesCallback) {
            this.f20845a = mFEMakeupEngineLoadResourcesCallback;
        }

        @Override // com.modiface.mfemakeupkit.facetracking.a.p
        public void a() {
            MFEMakeupEngineLoadResourcesCallback mFEMakeupEngineLoadResourcesCallback = this.f20845a;
            if (mFEMakeupEngineLoadResourcesCallback != null) {
                mFEMakeupEngineLoadResourcesCallback.onMFEMakeupFinishedLoadResources();
            }
        }
    }

    class n implements a.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MFEMakeupEngineLoadResourcesCallback f20847a;

        n(MFEMakeupEngineLoadResourcesCallback mFEMakeupEngineLoadResourcesCallback) {
            this.f20847a = mFEMakeupEngineLoadResourcesCallback;
        }

        @Override // com.modiface.mfemakeupkit.facetracking.a.p
        public void a() {
            MFEMakeupEngineLoadResourcesCallback mFEMakeupEngineLoadResourcesCallback = this.f20847a;
            if (mFEMakeupEngineLoadResourcesCallback != null) {
                mFEMakeupEngineLoadResourcesCallback.onMFEMakeupFinishedLoadResources();
            }
        }
    }

    class o implements a.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f20849a;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.f20849a.a();
            }
        }

        o(x xVar) {
            this.f20849a = xVar;
        }

        @Override // com.modiface.mfemakeupkit.facetracking.a.m
        public void a() {
            if (this.f20849a != null) {
                com.modiface.mfecommon.utils.h.a(new a());
            }
        }
    }

    class p implements a.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f20852a;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                p.this.f20852a.a();
            }
        }

        p(w wVar) {
            this.f20852a = wVar;
        }

        @Override // com.modiface.mfemakeupkit.facetracking.a.n
        public void a() {
            if (this.f20852a != null) {
                com.modiface.mfecommon.utils.h.a(new a());
            }
        }
    }

    class q implements Runnable {
        q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FoundationMatchStatusUpdateListener foundationMatchStatusUpdateListener;
            MFEFoundationMatchStatus mFEFoundationMatchStatus;
            synchronized (MFEMakeupEngine.this.mFMStatusUpdateListenerLock) {
                foundationMatchStatusUpdateListener = (FoundationMatchStatusUpdateListener) MFEMakeupEngine.this.mFMStatusUpdateListener.get();
            }
            if (foundationMatchStatusUpdateListener != null) {
                synchronized (MFEMakeupEngine.this.mFMStatusLock) {
                    mFEFoundationMatchStatus = MFEMakeupEngine.this.mFMStatus;
                }
                foundationMatchStatusUpdateListener.onUpdateFoundationMatchStatus(mFEFoundationMatchStatus);
            }
        }
    }

    class r implements Runnable {
        r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFEMakeupEngine.this.mVideoRecorder != null) {
                MFEMakeupEngine.this.mVideoRecorder.e().d();
                MFEMakeupEngine.this.mVideoRecorder.f();
                MFEMakeupEngine.this.mVideoRecorder.e().b();
            }
            MFEMakeupEngine.this.mFrameSynchronizer.c();
        }
    }

    class s implements Runnable {
        s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFEMakeupEngine.this.mVideoRecorder != null) {
                MFEMakeupEngine.this.mVideoRecorder.e().e();
                MFEMakeupEngine.this.mVideoRecorder.h();
            }
        }
    }

    class t implements a.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MFEMakeupEngineDetectionCallback f20858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MFEMakeupEngineImageProcessedCallback f20859b;

        t(MFEMakeupEngineDetectionCallback mFEMakeupEngineDetectionCallback, MFEMakeupEngineImageProcessedCallback mFEMakeupEngineImageProcessedCallback) {
            this.f20858a = mFEMakeupEngineDetectionCallback;
            this.f20859b = mFEMakeupEngineImageProcessedCallback;
        }

        @Override // com.modiface.mfemakeupkit.facetracking.a.r
        public void a(@NonNull MFETrackingData mFETrackingData) {
            if (MFEMakeupEngine.this.mIsPaused.get() || MFEMakeupEngine.this.mCurrentInputState.get() != u.STATIC_IMAGE) {
                mFETrackingData.getImage().close();
            } else {
                MFEMakeupEngine.this.onFaceTrackedOnImage(new com.modiface.mfemakeupkit.utils.d(mFETrackingData, new y(z.STATIC, this.f20858a, this.f20859b)), false);
            }
        }
    }

    private enum u {
        NONE,
        CAMERA_LIVE_FEED,
        STATIC_IMAGE
    }

    public interface v {
        void a(Bitmap bitmap, Bitmap bitmap2);
    }

    public interface w {
        void a();
    }

    public interface x {
        void a();
    }

    protected static class y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final z f20865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final MFEMakeupEngineDetectionCallback f20866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final MFEMakeupEngineImageProcessedCallback f20867c;

        y(z zVar, MFEMakeupEngineDetectionCallback mFEMakeupEngineDetectionCallback, MFEMakeupEngineImageProcessedCallback mFEMakeupEngineImageProcessedCallback) {
            this.f20865a = zVar;
            this.f20866b = mFEMakeupEngineDetectionCallback;
            this.f20867c = mFEMakeupEngineImageProcessedCallback;
        }
    }

    protected enum z {
        STATIC,
        LIVE
    }

    static {
        com.modiface.mfecommon.utils.k.a("MFEMakeupKit");
        MFENativeError.registerNatives();
        MFEGLFramebuffer.registerNatives();
        MFESharedGLTexture.registerNatives();
        MFESharedGLTextureThread.registerNatives();
        com.modiface.mfecommon.mfea.d.registerNatives();
    }

    public MFEMakeupEngine(Context context, Region region) {
        this(context, region, null);
    }

    private void callOnPauseOnMakeupViewsOnRenderThread() {
        MFEMakeupView mFEMakeupView;
        for (WeakReference<MFEMakeupView> weakReference : this.mMakeupViewRefs) {
            if (weakReference != null && (mFEMakeupView = weakReference.get()) != null) {
                if (this.mDrawBlankScreenWhenPaused.get()) {
                    mFEMakeupView.getMakeupSurface().a();
                }
                mFEMakeupView.getMakeupSurface().d();
            }
        }
    }

    private void callOnResumeOnMakeupViewsOnRenderThread() {
        MFEMakeupView mFEMakeupView;
        for (WeakReference<MFEMakeupView> weakReference : this.mMakeupViewRefs) {
            if (weakReference != null && (mFEMakeupView = weakReference.get()) != null) {
                mFEMakeupView.getMakeupSurface().e();
            }
        }
    }

    @NonNull
    public static n7.c<MFEMakeupEngine, MFEMakeupEngine> createSynchronizedEngines(Context context, Region region, MFEMakeupEngineErrorCallback mFEMakeupEngineErrorCallback) {
        MFEMakeupEngine mFEMakeupEngine = new MFEMakeupEngine(context, region, mFEMakeupEngineErrorCallback);
        return n7.c.a(mFEMakeupEngine, new MFEMakeupEngine(context, region, mFEMakeupEngineErrorCallback, mFEMakeupEngine.mFrameSynchronizer));
    }

    public static String getVersion() {
        return com.modiface.mfemakeupkit.a.f20876f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFaceTrackedOnImage(com.modiface.mfemakeupkit.utils.d dVar, boolean z11) {
        Object obj;
        if (dVar == null || (obj = dVar.f21118b) == null) {
            return;
        }
        MFEMakeupEngineDetectionCallback mFEMakeupEngineDetectionCallback = ((y) obj).f20866b;
        if (mFEMakeupEngineDetectionCallback != null) {
            mFEMakeupEngineDetectionCallback.onMFEMakeupFinishedDetection(dVar.f21117a);
        }
        if (this.mDetectFaceMasks) {
            boolean hasFaceMask = dVar.f21117a.getHasFaceMask();
            if (this.mFaceMaskHandlerNeedsUpdate || hasFaceMask != this.mHasFaceMask) {
                this.mHasFaceMask = hasFaceMask;
                MFEFaceMaskCallback mFEFaceMaskCallback = this.mFaceMaskCallbackRef.get();
                if (mFEFaceMaskCallback != null) {
                    mFEFaceMaskCallback.onFaceMaskStatusChanged(hasFaceMask);
                }
                this.mFaceMaskHandlerNeedsUpdate = false;
            }
        }
        this.mMakeupRenderingEngine.a(dVar, this.mRenderTime.a());
    }

    void addInternalUpdateCallback(MFEMakeupEngineInternalUpdateCallback mFEMakeupEngineInternalUpdateCallback) {
        this.mInternalUpdateCallbackRefs.add(new WeakReference<>(mFEMakeupEngineInternalUpdateCallback));
    }

    public void applyMakeupToPhotoInBackground(Bitmap bitmap, boolean z11, ApplyMakeupToPhotoCompletionHandler applyMakeupToPhotoCompletionHandler) {
        if (applyMakeupToPhotoCompletionHandler == null) {
            return;
        }
        if (bitmap == null || bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            throw new IllegalArgumentException("Invalid bitmap to apply makeup on");
        }
        com.modiface.mfemakeupkit.facetracking.a aVarA = this.mFaceTrackingEngineRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        aVarA.a(new MFEImage(bitmap), new MFEFaceTrackingParameters(z11 ? 320 : 0, true), new c(applyMakeupToPhotoCompletionHandler, bitmap));
    }

    public void attachMakeupView(MFEMakeupView mFEMakeupView) {
        if (!com.modiface.mfecommon.utils.h.a()) {
            throw new IllegalStateException("must call addMakeupView() of MFEMakeupEngine in UI thread");
        }
        if (mFEMakeupView == null) {
            throw new IllegalArgumentException("makeup view must not be null when calling addMakeupView() of MFEMakeupEngine");
        }
        for (WeakReference<MFEMakeupView> weakReference : this.mMakeupViewRefs) {
            if (weakReference != null && weakReference.get() == mFEMakeupView) {
                return;
            }
        }
        mFEMakeupView.getMakeupSurface().a(this);
        this.mMakeupViewRefs.add(new WeakReference<>(mFEMakeupView));
    }

    public void captureOutputWithCompletionHandler(CaptureOutputCompletionHandler captureOutputCompletionHandler) {
        if (captureOutputCompletionHandler == null) {
            return;
        }
        this.mMakeupRenderingEngine.a(new a(captureOutputCompletionHandler), new b(captureOutputCompletionHandler));
    }

    public void clearMakeupLook() {
        this.mMakeupRenderingEngine.a();
    }

    public synchronized void close() {
        if (this.mClosed) {
            return;
        }
        this.mClosed = true;
        callOnPauseOnMakeupViewsOnRenderThread();
        this.mMakeupRenderingEngine.b(new k());
        this.mMakeupRenderingEngine.b();
        this.mCameraRef.b();
        this.mFaceTrackingEngineRef.b();
        this.mFrameSynchronizer.d();
        this.mFrameSynchronizer.a();
        this.mRenderTime.c();
    }

    public void disableFaceTracking(w wVar) {
        com.modiface.mfemakeupkit.facetracking.a aVarA = this.mFaceTrackingEngineRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        aVarA.a(new p(wVar));
    }

    @Override // com.modiface.mfemakeupkit.data.a.InterfaceC0284a
    public void displayRender() {
        MFEMakeupView mFEMakeupView;
        for (WeakReference<MFEMakeupView> weakReference : this.mMakeupViewRefs) {
            if (weakReference != null && (mFEMakeupView = weakReference.get()) != null) {
                mFEMakeupView.getMakeupSurface().h();
            }
        }
    }

    public void enableFaceTracking(x xVar) {
        com.modiface.mfemakeupkit.facetracking.a aVarA = this.mFaceTrackingEngineRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        aVarA.a(new o(xVar));
    }

    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    public MFEDebugInfo getDebugInfo() {
        MFEDebugInfo newCopy = this.mDebugInfo.getNewCopy();
        newCopy.addSubDebugInfo(this.mFrameSynchronizer.b());
        com.modiface.mfemakeupkit.facetracking.a aVarA = this.mFaceTrackingEngineRef.a();
        if (aVarA != null) {
            newCopy.addSubDebugInfo(aVarA.e());
        }
        newCopy.addSubDebugInfo(this.mMakeupRenderingEngine.c());
        return newCopy;
    }

    public int getFaceTrackingMaxFaces() {
        com.modiface.mfemakeupkit.facetracking.a aVarA = this.mFaceTrackingEngineRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        return aVarA.f();
    }

    public float getFoundationMatchThreshold() {
        return this.mMakeupRenderingEngine.d();
    }

    public MFEMakeupTint getTintEffect() {
        return this.mTintEffect;
    }

    public boolean isFaceTrackingEnabled() {
        com.modiface.mfemakeupkit.facetracking.a aVarA = this.mFaceTrackingEngineRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        return aVarA.g();
    }

    public boolean isGLES3Supported() {
        return this.mIsGLES3Supported;
    }

    public void loadResources(Context context, MFEMakeupEngineLoadResourcesCallback mFEMakeupEngineLoadResourcesCallback) {
        com.modiface.mfemakeupkit.facetracking.a aVarA = this.mFaceTrackingEngineRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        aVarA.a(context, new m(mFEMakeupEngineLoadResourcesCallback));
    }

    @Override // com.modiface.mfemakeupkit.rendering.a.q
    public void onApplyMakeupWithTrackingDataDone(boolean z11, @NonNull com.modiface.mfemakeupkit.utils.d dVar) {
        Object obj;
        MFEMakeupEngineImageProcessedCallback mFEMakeupEngineImageProcessedCallback;
        this.mFrameSynchronizer.a(z11, this.mEnginePosition);
        if (this.mIsPaused.get() || (obj = dVar.f21118b) == null || (mFEMakeupEngineImageProcessedCallback = ((y) obj).f20867c) == null) {
            return;
        }
        mFEMakeupEngineImageProcessedCallback.onMFEMakeupFinishedProcessingImage(dVar.f21117a);
    }

    public void onConfigurationChanged(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null when calling onConfigurationChanged() in MFEMakeupEngine");
        }
        com.modiface.mfecommon.camera.a aVarA = this.mCameraRef.a();
        if (aVarA != null) {
            aVarA.a(context);
        }
    }

    @Override // com.modiface.mfemakeupkit.data.a.InterfaceC0284a
    public void onFaceTrackedOnCameraFrame(@NonNull MFETrackingData mFETrackingData) {
        if (this.mIsPaused.get() || this.mCurrentInputState.get() != u.CAMERA_LIVE_FEED) {
            mFETrackingData.getImage().close();
        } else {
            onFaceTrackedOnImage(new com.modiface.mfemakeupkit.utils.d(mFETrackingData, new y(z.LIVE, this.mDetectionCallbackRef.get(), this.mCameraImageProcessedCallbackRef.get())), true);
        }
    }

    @Override // com.modiface.mfemakeupkit.b.f
    public void onMFEMakeupSurfaceRenderFrameError(com.modiface.mfemakeupkit.b bVar, Throwable th2) {
        MFEMakeupEngineErrorCallback mFEMakeupEngineErrorCallback = this.mErrorCallbackRef.get();
        if (mFEMakeupEngineErrorCallback != null) {
            mFEMakeupEngineErrorCallback.onMakeupEngineError(ErrorSeverity.Warning, ErrorType.SurfaceRender, new l(th2));
        }
    }

    @Override // com.modiface.mfemakeupkit.b.f
    public void onMFEMakeupSurfaceSetSurfaceError(com.modiface.mfemakeupkit.b bVar, ArrayList<Throwable> arrayList) {
        MFEMakeupEngineErrorCallback mFEMakeupEngineErrorCallback = this.mErrorCallbackRef.get();
        if (mFEMakeupEngineErrorCallback != null) {
            mFEMakeupEngineErrorCallback.onMakeupEngineError(ErrorSeverity.Recoverable, ErrorType.SurfaceSetup, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014c  */
    @Override // com.modiface.mfemakeupkit.rendering.a.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMakeupApplied(boolean r22, java.util.ArrayList<java.lang.Throwable> r23, com.modiface.mfecommon.utils.MFEGLFramebuffer r24, com.modiface.mfecommon.utils.MFEGLFramebuffer r25, com.modiface.mfemakeupkit.data.MFETrackingData r26, @androidx.annotation.NonNull com.modiface.mfemakeupkit.data.MFEFoundationMatchStatus r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.modiface.mfemakeupkit.MFEMakeupEngine.onMakeupApplied(boolean, java.util.ArrayList, com.modiface.mfecommon.utils.MFEGLFramebuffer, com.modiface.mfecommon.utils.MFEGLFramebuffer, com.modiface.mfemakeupkit.data.MFETrackingData, com.modiface.mfemakeupkit.data.MFEFoundationMatchStatus, boolean):void");
    }

    public void onPause() {
        this.mIsPaused.set(true);
        com.modiface.mfecommon.camera.a aVarA = this.mCameraRef.a();
        if (aVarA != null) {
            aVarA.g();
        }
        callOnPauseOnMakeupViewsOnRenderThread();
        com.modiface.mfemakeupkit.facetracking.a aVarA2 = this.mFaceTrackingEngineRef.a();
        if (aVarA2 != null) {
            aVarA2.h();
        }
        this.mMakeupRenderingEngine.a(new r());
        MFESharedGLTextureThread.onPause();
    }

    @Override // com.modiface.mfemakeupkit.data.a.InterfaceC0284a
    public void onProcessCameraFrameErrors(@NonNull ArrayList<Throwable> arrayList) {
        MFEMakeupEngineErrorCallback mFEMakeupEngineErrorCallback;
        if (arrayList.isEmpty() || (mFEMakeupEngineErrorCallback = this.mErrorCallbackRef.get()) == null) {
            return;
        }
        mFEMakeupEngineErrorCallback.onMakeupEngineError(ErrorSeverity.Warning, ErrorType.CameraFrameProcessing, arrayList);
    }

    @Override // com.modiface.mfemakeupkit.rendering.a.q
    public void onRenderingEngineErrors(@NonNull ArrayList<Throwable> arrayList) {
        MFEMakeupEngineErrorCallback mFEMakeupEngineErrorCallback;
        if (arrayList.isEmpty() || (mFEMakeupEngineErrorCallback = this.mErrorCallbackRef.get()) == null) {
            return;
        }
        mFEMakeupEngineErrorCallback.onMakeupEngineError(ErrorSeverity.Warning, ErrorType.Render, arrayList);
    }

    public void onResume(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null when calling onResume() in MFEMakeupEngine");
        }
        MFESharedGLTextureThread.onResume();
        this.mMakeupRenderingEngine.a(this.mCurrentInputState.get() == u.CAMERA_LIVE_FEED, this.mRenderTime.a());
        com.modiface.mfemakeupkit.facetracking.a aVarA = this.mFaceTrackingEngineRef.a();
        if (aVarA != null) {
            aVarA.i();
        }
        this.mMakeupRenderingEngine.b(new s());
        callOnResumeOnMakeupViewsOnRenderThread();
        com.modiface.mfecommon.camera.a aVarA2 = this.mCameraRef.a();
        if (aVarA2 != null) {
            aVarA2.b(context);
        }
        this.mIsPaused.set(false);
    }

    public void requestRender() {
        this.mMakeupRenderingEngine.b(this.mRenderTime.a());
    }

    @Override // com.modiface.mfemakeupkit.b.f
    public void requestToRender(com.modiface.mfemakeupkit.b bVar) {
        if (bVar == null) {
            return;
        }
        this.mMakeupRenderingEngine.a(new j(bVar));
    }

    public void restartCamera(Context context) {
        if (!com.modiface.mfecommon.utils.h.a()) {
            throw new IllegalStateException("must call restartCamera() of MFEMakeupEngine in UI thread");
        }
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null when calling restartCamera() in MFEMakeupEngine");
        }
        com.modiface.mfecommon.camera.a aVarA = this.mCameraRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        aVarA.c(context);
    }

    public void setCallback(v vVar) {
        this.mCallbackRef = new WeakReference<>(vVar);
    }

    public void setCameraErrorCallback(MFEAndroidCameraErrorCallback mFEAndroidCameraErrorCallback) {
        com.modiface.mfecommon.camera.a aVarA = this.mCameraRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        aVarA.a(mFEAndroidCameraErrorCallback);
    }

    public void setCameraParameters(Context context, MFEAndroidCameraParameters mFEAndroidCameraParameters) {
        com.modiface.mfecommon.camera.a aVarA = this.mCameraRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        aVarA.a(context, mFEAndroidCameraParameters);
    }

    public void setCameraParametersCallback(MFEAndroidCameraParametersCallback mFEAndroidCameraParametersCallback) {
        com.modiface.mfecommon.camera.a aVarA = this.mCameraRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        aVarA.a(mFEAndroidCameraParametersCallback);
    }

    public void setDetectFaceMasks(boolean z11) {
        this.mDetectFaceMasks = z11;
        this.mFaceTrackingEngineRef.a().a(z11);
    }

    public void setDetectionCallbackForCameraFeed(MFEMakeupEngineDetectionCallback mFEMakeupEngineDetectionCallback) {
        this.mDetectionCallbackRef = new WeakReference<>(mFEMakeupEngineDetectionCallback);
    }

    public void setDrawBlankScreenWhenPaused(boolean z11) {
        this.mDrawBlankScreenWhenPaused.set(z11);
    }

    public void setErrorCallback(MFEMakeupEngineErrorCallback mFEMakeupEngineErrorCallback) {
        this.mErrorCallbackRef = new WeakReference<>(mFEMakeupEngineErrorCallback);
    }

    public void setFaceMaskCallback(MFEFaceMaskCallback mFEFaceMaskCallback) {
        this.mFaceMaskCallbackRef = new WeakReference<>(mFEFaceMaskCallback);
    }

    public void setFaceMaskDetectionInterval(int i11) {
        this.mFaceTrackingEngineRef.a().a(i11);
    }

    public void setFaceTrackingMaxFaces(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException("maxFaces must be a non-zero positive number");
        }
        com.modiface.mfemakeupkit.facetracking.a aVarA = this.mFaceTrackingEngineRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        aVarA.b(i11);
    }

    public void setFoundationMatchStatusUpdateListener(FoundationMatchStatusUpdateListener foundationMatchStatusUpdateListener) {
        synchronized (this.mFMStatusUpdateListenerLock) {
            this.mFMStatusUpdateListener = new WeakReference<>(foundationMatchStatusUpdateListener);
        }
        this.mMakeupRenderingEngine.b(new q());
    }

    public void setFoundationMatchThreshold(float f11) {
        this.mMakeupRenderingEngine.c(f11);
    }

    public void setImageProcessedCallbackForCameraFeed(MFEMakeupEngineImageProcessedCallback mFEMakeupEngineImageProcessedCallback) {
        this.mCameraImageProcessedCallbackRef = new WeakReference<>(mFEMakeupEngineImageProcessedCallback);
    }

    public void setMFELiveMakeupAssetsPath(@NonNull String str) {
        this.mMakeupRenderingEngine.a(str);
    }

    public void setMakeupLook(MFEMakeupLook mFEMakeupLook) throws FileNotFoundException {
        this.mMakeupRenderingEngine.a(mFEMakeupLook, this.mRenderTime.a());
        this.mRenderTime.b();
    }

    public void setMakeupRenderingParameters(MFEMakeupRenderingParameters mFEMakeupRenderingParameters) {
        this.mMakeupRenderingEngine.a(mFEMakeupRenderingParameters);
    }

    public void setTintEffect(MFEMakeupTint mFEMakeupTint) throws FileNotFoundException {
        if (mFEMakeupTint.isValid()) {
            MFEMakeupTint mFEMakeupTint2 = new MFEMakeupTint(mFEMakeupTint);
            this.mTintEffect = mFEMakeupTint2;
            if (mFEMakeupTint.style != MFEMakeupTint.Style.Custom) {
                this.mMakeupRenderingEngine.a(mFEMakeupTint2.style);
            } else {
                this.mMakeupRenderingEngine.b(mFEMakeupTint2.lutImagePath);
            }
        }
    }

    public void startRecordingOutputToVideoFile(File file, boolean z11) {
        this.mMakeupRenderingEngine.b(new g(file, z11));
    }

    public void startRunningWithCamera(Context context) {
        if (!com.modiface.mfecommon.utils.h.a()) {
            throw new IllegalStateException("must call startRunningWithCamera() of MFEMakeupEngine in UI thread");
        }
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null when calling startRunningWithCamera() in MFEMakeupEngine");
        }
        com.modiface.mfecommon.camera.a aVarA = this.mCameraRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        this.mFaceMaskHandlerNeedsUpdate = true;
        this.mCurrentInputState.set(u.CAMERA_LIVE_FEED);
        this.mFrameSynchronizer.a(context);
    }

    public void startRunningWithPhoto(Bitmap bitmap, boolean z11) {
        startRunningWithPhoto(bitmap, z11, null, null);
    }

    public void startRunningWithPictureFromCamera(boolean z11, TakePictureCameraParametersCallback takePictureCameraParametersCallback, boolean z12, RunningWithPictureCompletionHandler runningWithPictureCompletionHandler) {
        if (runningWithPictureCompletionHandler == null) {
            return;
        }
        if (!com.modiface.mfecommon.utils.h.a()) {
            throw new IllegalStateException("must call startRunningWithPictureFromCamera() of MFEMakeupEngine in UI thread");
        }
        com.modiface.mfecommon.camera.a aVarA = this.mCameraRef.a();
        if (aVarA == null) {
            runningWithPictureCompletionHandler.onRunningWithPictureDone(null, null, new IllegalStateException("failed to take picture because camera is not previously turned on or has failed to turn on"));
        } else {
            aVarA.a(z11, new f(takePictureCameraParametersCallback, runningWithPictureCompletionHandler, z12));
        }
    }

    public void stopRecording(RecordVideoOutputCompletionHandler recordVideoOutputCompletionHandler) {
        this.mMakeupRenderingEngine.a(new h(recordVideoOutputCompletionHandler), new i(recordVideoOutputCompletionHandler));
    }

    public void takePictureFromCameraWithCompletionHandler(boolean z11, TakePictureCameraParametersCallback takePictureCameraParametersCallback, TakePictureFromCameraCompletionHandler takePictureFromCameraCompletionHandler) {
        if (takePictureFromCameraCompletionHandler == null) {
            return;
        }
        if (!com.modiface.mfecommon.utils.h.a()) {
            throw new IllegalStateException("must call takePictureFromCameraWithCompletionHandler() of MFEMakeupEngine in UI thread");
        }
        com.modiface.mfecommon.camera.a aVarA = this.mCameraRef.a();
        if (aVarA == null) {
            takePictureFromCameraCompletionHandler.onTakePictureFromCameraDone(null, null, new IllegalStateException("failed to take picture because camera is not previously turned on or has failed to turn on"));
        } else {
            aVarA.a(z11, new e(takePictureCameraParametersCallback, takePictureFromCameraCompletionHandler));
        }
    }

    public void trackFaceOnPhotoInBackground(Bitmap bitmap, boolean z11, FaceTrackedOnPhotoCompletionHandler faceTrackedOnPhotoCompletionHandler) {
        if (faceTrackedOnPhotoCompletionHandler == null) {
            return;
        }
        if (bitmap == null || bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            throw new IllegalArgumentException("Invalid bitmap to apply makeup on");
        }
        com.modiface.mfemakeupkit.facetracking.a aVarA = this.mFaceTrackingEngineRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        aVarA.a(new MFEImage(bitmap), new MFEFaceTrackingParameters(z11 ? 320 : 0, true), new d(faceTrackedOnPhotoCompletionHandler, bitmap));
    }

    class e implements a.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TakePictureCameraParametersCallback f20822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TakePictureFromCameraCompletionHandler f20823b;

        class a implements ApplyMakeupToPhotoCompletionHandler {
            a() {
            }

            @Override // com.modiface.mfemakeupkit.MFEMakeupEngine.ApplyMakeupToPhotoCompletionHandler
            public void onMakeupAppliedToPhoto(Bitmap bitmap, Bitmap bitmap2, Throwable th2) {
                if (th2 != null) {
                    e.this.f20823b.onTakePictureFromCameraDone(bitmap, null, th2);
                } else if (bitmap2 != null) {
                    e.this.f20823b.onTakePictureFromCameraDone(bitmap, bitmap2, null);
                } else {
                    e.this.f20823b.onTakePictureFromCameraDone(bitmap, null, new Exception("failed to apply makeup to photo taken from camera"));
                }
            }
        }

        e(TakePictureCameraParametersCallback takePictureCameraParametersCallback, TakePictureFromCameraCompletionHandler takePictureFromCameraCompletionHandler) {
            this.f20822a = takePictureCameraParametersCallback;
            this.f20823b = takePictureFromCameraCompletionHandler;
        }

        @Override // com.modiface.mfecommon.camera.a.h
        public void a(Camera.Parameters parameters) {
            TakePictureCameraParametersCallback takePictureCameraParametersCallback = this.f20822a;
            if (takePictureCameraParametersCallback != null) {
                takePictureCameraParametersCallback.onTakePictureFromCameraSetCameraParameters(parameters);
            }
        }

        @Override // com.modiface.mfecommon.camera.a.h
        public void a(Bitmap bitmap, Throwable th2) {
            if (th2 != null) {
                this.f20823b.onTakePictureFromCameraDone(null, null, th2);
                return;
            }
            if (bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
                MFEMakeupEngine.this.applyMakeupToPhotoInBackground(bitmap, true, new a());
            } else {
                this.f20823b.onTakePictureFromCameraDone(null, null, new NullPointerException("take picture from camera image null or invalid"));
            }
        }
    }

    class f implements a.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TakePictureCameraParametersCallback f20826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RunningWithPictureCompletionHandler f20827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f20828c;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Bitmap f20830a;

            /* JADX INFO: renamed from: com.modiface.mfemakeupkit.MFEMakeupEngine$f$a$a, reason: collision with other inner class name */
            class C0282a implements MFEMakeupEngineImageProcessedCallback {
                C0282a() {
                }

                @Override // com.modiface.mfemakeupkit.MFEMakeupEngine.MFEMakeupEngineImageProcessedCallback
                public void onMFEMakeupFinishedProcessingImage(MFETrackingData mFETrackingData) {
                    a aVar = a.this;
                    f.this.f20827b.onRunningWithPictureDone(aVar.f20830a, mFETrackingData, null);
                }
            }

            a(Bitmap bitmap) {
                this.f20830a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = f.this;
                MFEMakeupEngine.this.startRunningWithPhoto(this.f20830a, fVar.f20828c, null, new C0282a());
            }
        }

        f(TakePictureCameraParametersCallback takePictureCameraParametersCallback, RunningWithPictureCompletionHandler runningWithPictureCompletionHandler, boolean z11) {
            this.f20826a = takePictureCameraParametersCallback;
            this.f20827b = runningWithPictureCompletionHandler;
            this.f20828c = z11;
        }

        @Override // com.modiface.mfecommon.camera.a.h
        public void a(Camera.Parameters parameters) {
            TakePictureCameraParametersCallback takePictureCameraParametersCallback = this.f20826a;
            if (takePictureCameraParametersCallback != null) {
                takePictureCameraParametersCallback.onTakePictureFromCameraSetCameraParameters(parameters);
            }
        }

        @Override // com.modiface.mfecommon.camera.a.h
        public void a(Bitmap bitmap, Throwable th2) {
            if (th2 != null) {
                this.f20827b.onRunningWithPictureDone(null, null, th2);
                return;
            }
            if (bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
                com.modiface.mfecommon.utils.h.a(new a(bitmap));
            } else {
                this.f20827b.onRunningWithPictureDone(null, null, new NullPointerException("take picture from camera image null or invalid"));
            }
        }
    }

    public MFEMakeupEngine(Context context, Region region, MFEMakeupEngineErrorCallback mFEMakeupEngineErrorCallback) {
        this(context, region, mFEMakeupEngineErrorCallback, new com.modiface.mfemakeupkit.data.a(context, region));
    }

    public void startRunningWithPhoto(Bitmap bitmap, boolean z11, MFEMakeupEngineDetectionCallback mFEMakeupEngineDetectionCallback, MFEMakeupEngineImageProcessedCallback mFEMakeupEngineImageProcessedCallback) {
        if (!com.modiface.mfecommon.utils.h.a()) {
            throw new IllegalStateException("must call startRunningWithPhoto() of MFEMakeupEngine in UI thread");
        }
        if (com.modiface.mfecommon.utils.h.a(bitmap)) {
            throw new IllegalArgumentException("Invalid bitmap to apply makeup on");
        }
        com.modiface.mfemakeupkit.facetracking.a aVarA = this.mFaceTrackingEngineRef.a();
        if (this.mClosed || aVarA == null) {
            throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
        }
        this.mCurrentInputState.set(u.STATIC_IMAGE);
        this.mFrameSynchronizer.d();
        MFEFaceTrackingParameters mFEFaceTrackingParameters = new MFEFaceTrackingParameters(z11 ? 320 : 0, true);
        MFEImage mFEImage = new MFEImage(bitmap);
        this.mFaceMaskHandlerNeedsUpdate = true;
        aVarA.a(mFEImage, mFEFaceTrackingParameters, new t(mFEMakeupEngineDetectionCallback, mFEMakeupEngineImageProcessedCallback));
    }

    private MFEMakeupEngine(Context context, Region region, MFEMakeupEngineErrorCallback mFEMakeupEngineErrorCallback, @NonNull com.modiface.mfemakeupkit.data.a aVar) {
        this.mInternalUpdateCallbackRefs = new CopyOnWriteArrayList<>();
        this.mMakeupViewRefs = new CopyOnWriteArrayList<>();
        this.mDetectionCallbackRef = new WeakReference<>(null);
        this.mCameraImageProcessedCallbackRef = new WeakReference<>(null);
        this.mCallbackRef = new WeakReference<>(null);
        this.mFaceMaskCallbackRef = new WeakReference<>(null);
        this.mErrorCallbackRef = new WeakReference<>(null);
        this.mDebugInfo = new MFEDebugInfo(kMFEMakeupEngineDebugInfoName);
        this.mVideoRecorder = null;
        this.mIsPaused = new AtomicBoolean(false);
        this.mDrawBlankScreenWhenPaused = new AtomicBoolean(true);
        this.mCurrentInputState = new AtomicReference<>(u.NONE);
        this.mClosed = false;
        this.mFaceMaskHandlerNeedsUpdate = false;
        this.mDetectFaceMasks = false;
        this.mHasFaceMask = false;
        this.mFMStatusUpdateListener = new WeakReference<>(null);
        this.mFMStatusUpdateListenerLock = new Object();
        this.mFMStatus = MFEFoundationMatchStatus.Unavailable;
        this.mFMStatusLock = new Object();
        this.mTintEffect = new MFEMakeupTint(MFEMakeupTint.Style.None);
        this.mRenderTime = new com.modiface.mfemakeupkit.utils.e();
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null when calling MFEMakeupEngine constructor");
        }
        if (region != null) {
            setErrorCallback(mFEMakeupEngineErrorCallback);
            this.mIsGLES3Supported = MFEGLUtil.isGLES3Supported(context);
            this.mFrameSynchronizer = aVar;
            this.serverRegion = region;
            a.g gVar = new a.g(context, com.modiface.mfecommon.camera.g.f20670a);
            this.mCameraRef = gVar;
            com.modiface.mfecommon.camera.a aVarA = gVar.a();
            if (aVarA != null) {
                aVarA.a(a.i.INDIVIDUAL);
            }
            this.mFaceTrackingEngineRef = new a.q(context, region);
            com.modiface.mfemakeupkit.rendering.a aVar2 = new com.modiface.mfemakeupkit.rendering.a(context, region);
            this.mMakeupRenderingEngine = aVar2;
            aVar2.a(this);
            this.mEnginePosition = aVar.a(this);
            aVar2.a(new MFEMakeupRenderingParameters(false));
            this.mRenderTime.b();
            return;
        }
        throw new IllegalArgumentException("region cannot be null when calling MFEMakeupEngine constructor");
    }

    public void disableFaceTracking() {
        disableFaceTracking(null);
    }

    public void enableFaceTracking() {
        enableFaceTracking(null);
    }

    public void loadResources(String str, MFEMakeupEngineLoadResourcesCallback mFEMakeupEngineLoadResourcesCallback) {
        com.modiface.mfemakeupkit.facetracking.a aVarA = this.mFaceTrackingEngineRef.a();
        if (!this.mClosed && aVarA != null) {
            aVarA.a(str, new n(mFEMakeupEngineLoadResourcesCallback));
            return;
        }
        throw new IllegalStateException("MFEMakeupEngine.close() has been called. This method cannot be called after close() is called");
    }
}
