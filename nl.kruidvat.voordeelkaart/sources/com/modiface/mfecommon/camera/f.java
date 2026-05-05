package com.modiface.mfecommon.camera;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.opengl.GLES20;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.modiface.mfecommon.camera.MFEAndroidCameraParameters;
import com.modiface.mfecommon.camera.d;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Camera f20652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MFEAndroidCameraParameters f20653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Camera.Size f20654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f20655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MFEAndroidCameraParameters.CameraRotation f20656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SurfaceTexture f20657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f20658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Long f20659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f20660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicReference<b> f20661j;

    class a implements Camera.PictureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f20662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f20663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MFEAndroidCameraParameters.CameraRotation f20664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d.InterfaceC0280d f20665d;

        a(boolean z11, int i11, MFEAndroidCameraParameters.CameraRotation cameraRotation, d.InterfaceC0280d interfaceC0280d) {
            this.f20662a = z11;
            this.f20663b = i11;
            this.f20664c = cameraRotation;
            this.f20665d = interfaceC0280d;
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bArr, Camera camera) {
            Bitmap bitmapDecodeByteArray = bArr != null ? BitmapFactory.decodeByteArray(bArr, 0, bArr.length) : null;
            com.modiface.mfecommon.camera.b bVarA = c.a(this.f20662a, this.f20663b, this.f20664c);
            if (bVarA == null) {
                bVarA = com.modiface.mfecommon.camera.b.ROTATE0_NOFLIP;
            }
            this.f20665d.a(bitmapDecodeByteArray, bVarA);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f20667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f20668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f20669c;

        /* synthetic */ b(int i11, int i12, int i13, a aVar) {
            this(i11, i12, i13);
        }

        private b(int i11, int i12, int i13) {
            this.f20667a = i11;
            this.f20668b = i12;
            this.f20669c = i13;
        }
    }

    public f(int i11) {
        this.f20652a = null;
        this.f20653b = new MFEAndroidCameraParameters();
        this.f20654c = null;
        this.f20655d = null;
        this.f20656e = MFEAndroidCameraParameters.CameraRotation.ROTATE_0;
        this.f20657f = null;
        this.f20658g = 0;
        this.f20659h = null;
        int i12 = 1080;
        this.f20661j = new AtomicReference<>(new b(i12, 1920, 270, null));
        this.f20660i = i11;
    }

    @Override // com.modiface.mfecommon.camera.d
    @NonNull
    public d.c a(@NonNull d.b bVar) {
        d.c cVar = new d.c();
        cVar.f20643a = false;
        String str = "set camera parameters";
        MFEAndroidCameraParameters mFEAndroidCameraParameters = bVar.f20639a;
        this.f20653b = mFEAndroidCameraParameters;
        try {
            Integer numA = c.a(mFEAndroidCameraParameters.isFrontCamera);
            if (numA == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Failed to find ");
                sb2.append(this.f20653b.isFrontCamera ? "front" : "back");
                sb2.append(" camera id");
                cVar.f20644b = sb2.toString();
                return cVar;
            }
            Camera cameraOpen = Camera.open(numA.intValue());
            this.f20652a = cameraOpen;
            if (cameraOpen == null) {
                cVar.f20644b = "Failed to open camera with Camera.open()";
                return cVar;
            }
            try {
                Camera.Parameters parameters = cameraOpen.getParameters();
                if (this.f20653b.shouldZoomIn && parameters.isZoomSupported()) {
                    try {
                        long jRound = Math.round(Math.max(1.0d, Math.min(1.4d, (((((double) parameters.getHorizontalViewAngle()) - 50.0d) * 0.4d) / 20.0d) + 1.0d)) * 100.0d);
                        List<Integer> zoomRatios = parameters.getZoomRatios();
                        if (jRound > 100 && zoomRatios != null) {
                            int maxZoom = parameters.getMaxZoom();
                            int i11 = 1;
                            while (true) {
                                if (i11 < Math.min(maxZoom + 1, zoomRatios.size())) {
                                    if (zoomRatios.get(i11) != null && r13.intValue() >= jRound) {
                                        parameters.setZoom(i11);
                                        break;
                                    }
                                    i11++;
                                } else {
                                    break;
                                }
                            }
                        }
                        this.f20652a.setParameters(parameters);
                        parameters = this.f20652a.getParameters();
                    } catch (Exception e11) {
                        e = e11;
                        str = "set camera parameters";
                        cVar.f20645c = e;
                        cVar.f20644b = "exception thrown when doing " + str;
                        return cVar;
                    }
                }
                b bVar2 = this.f20661j.get();
                MFEAndroidCameraParameters mFEAndroidCameraParameters2 = this.f20653b;
                com.modiface.mfecommon.camera.b bVarA = c.a(mFEAndroidCameraParameters2.isFrontCamera, bVar2.f20669c, mFEAndroidCameraParameters2.cameraRotation);
                MFEAndroidCameraParameters mFEAndroidCameraParameters3 = this.f20653b;
                int i12 = mFEAndroidCameraParameters3.hintWidth;
                int i13 = mFEAndroidCameraParameters3.hintHeight;
                if (i12 == 0) {
                    i12 = bVarA.d() ? bVar2.f20668b : bVar2.f20667a;
                }
                if (i13 == 0) {
                    i13 = bVarA.d() ? bVar2.f20667a : bVar2.f20668b;
                }
                Camera.Size sizeA = c.a(i12, i13, this.f20660i, parameters);
                if (sizeA != null) {
                    parameters.setPreviewSize(sizeA.width, sizeA.height);
                }
                parameters.setPreviewFormat(17);
                List<String> supportedFocusModes = parameters.getSupportedFocusModes();
                if (supportedFocusModes != null) {
                    if (this.f20653b.isContinuousAutoFocusOn) {
                        if (supportedFocusModes.contains("continuous-video")) {
                            parameters.setFocusMode("continuous-video");
                        }
                    } else if (supportedFocusModes.contains("auto")) {
                        parameters.setFocusMode("auto");
                    } else if (supportedFocusModes.contains("fixed")) {
                        parameters.setFocusMode("fixed");
                    }
                }
                this.f20652a.setParameters(parameters);
                Camera.Parameters parameters2 = this.f20652a.getParameters();
                MFEAndroidCameraParametersCallback mFEAndroidCameraParametersCallback = bVar.f20641c;
                if (mFEAndroidCameraParametersCallback != null) {
                    mFEAndroidCameraParametersCallback.onCameraSetParameters(parameters2, this.f20653b);
                    this.f20652a.setParameters(parameters2);
                }
                Camera.Parameters parameters3 = this.f20652a.getParameters();
                if (parameters3 == null) {
                    cVar.f20644b = "Failed to setup camera preview because camera parameter is null";
                    return cVar;
                }
                Camera.Size previewSize = parameters3.getPreviewSize();
                if (previewSize == null) {
                    cVar.f20644b = "Failed to setup camera preview because camera preview size is null";
                    return cVar;
                }
                str = "prepare to start camera preview";
                try {
                    this.f20654c = previewSize;
                    this.f20655d = Boolean.valueOf(this.f20653b.isFrontCamera);
                    this.f20656e = this.f20653b.cameraRotation;
                    if (!bVar.f20642d) {
                        cVar.f20644b = "Failed to start camera preview due to fail to setup EGL that is necessary for initializing surface";
                        return cVar;
                    }
                    int i14 = this.f20658g;
                    if (i14 == 0) {
                        int[] iArr = {i14};
                        GLES20.glGenTextures(1, iArr, 0);
                        this.f20658g = iArr[0];
                    }
                    if (this.f20657f == null && this.f20658g != 0) {
                        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f20658g);
                        this.f20657f = surfaceTexture;
                        surfaceTexture.setOnFrameAvailableListener(bVar.f20640b);
                    }
                    this.f20659h = null;
                    SurfaceTexture surfaceTexture2 = this.f20657f;
                    if (surfaceTexture2 == null) {
                        cVar.f20644b = "Failed to start camera preview due to fail to initialize surface";
                        return cVar;
                    }
                    this.f20652a.setPreviewTexture(surfaceTexture2);
                    this.f20652a.startPreview();
                    cVar.f20643a = true;
                    return cVar;
                } catch (Exception e12) {
                    e = e12;
                    cVar.f20645c = e;
                    cVar.f20644b = "exception thrown when doing " + str;
                    return cVar;
                }
            } catch (Exception e13) {
                e = e13;
            }
        } catch (Exception e14) {
            e = e14;
            str = "get camera id";
        }
    }

    @Override // com.modiface.mfecommon.camera.d
    public boolean b() {
        return true;
    }

    @Override // com.modiface.mfecommon.camera.d
    public d.f d() {
        SurfaceTexture surfaceTexture = this.f20657f;
        d.f fVar = null;
        if (surfaceTexture == null) {
            return null;
        }
        surfaceTexture.updateTexImage();
        long timestamp = surfaceTexture.getTimestamp();
        Long l11 = this.f20659h;
        if (l11 != null && timestamp < l11.longValue()) {
            return null;
        }
        this.f20659h = Long.valueOf(timestamp);
        Boolean bool = this.f20655d;
        if (bool == null) {
            return null;
        }
        MFEAndroidCameraParameters.CameraRotation cameraRotation = this.f20656e;
        if (cameraRotation == null) {
            cameraRotation = MFEAndroidCameraParameters.CameraRotation.ROTATE_0;
        }
        Camera.Size size = this.f20654c;
        if (size != null && size.width > 0 && size.height > 0) {
            com.modiface.mfecommon.camera.b bVarA = c.a(bool.booleanValue(), this.f20661j.get().f20669c, cameraRotation);
            fVar = new d.f();
            fVar.f20648a = this.f20658g;
            fVar.f20649b = bVarA.d() ? size.height : size.width;
            fVar.f20650c = bVarA.d() ? size.width : size.height;
            fVar.f20651d = c.a(bVarA);
        }
        return fVar;
    }

    @Override // com.modiface.mfecommon.camera.d
    public d.a e() {
        d.a aVar = new d.a();
        aVar.f20637a = this.f20657f;
        aVar.f20638b = this.f20658g;
        this.f20657f = null;
        this.f20658g = 0;
        return aVar;
    }

    @Override // com.modiface.mfecommon.camera.d
    public void f() {
        Camera camera = this.f20652a;
        if (camera != null) {
            camera.stopPreview();
            Camera.Parameters parameters = this.f20652a.getParameters();
            if (parameters != null) {
                parameters.setFlashMode(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21728m);
                this.f20652a.setParameters(parameters);
            }
            this.f20652a.startPreview();
        }
    }

    public f() {
        this(-1);
    }

    @Override // com.modiface.mfecommon.camera.d
    public void c() {
    }

    @Override // com.modiface.mfecommon.camera.d
    public void a() {
        Camera camera = this.f20652a;
        if (camera != null) {
            try {
                camera.stopPreview();
            } catch (Exception unused) {
            }
            try {
                this.f20652a.setPreviewTexture(null);
            } catch (Exception unused2) {
            }
            this.f20652a.release();
        }
        this.f20652a = null;
        this.f20654c = null;
        this.f20655d = null;
        this.f20656e = MFEAndroidCameraParameters.CameraRotation.ROTATE_0;
    }

    @Override // com.modiface.mfecommon.camera.d
    public void a(@NonNull Context context) {
        Display defaultDisplay;
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
                return;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i11 = displayMetrics.widthPixels;
            int i12 = displayMetrics.heightPixels;
            int rotation = defaultDisplay.getRotation();
            this.f20661j.set(new b(i11, i12, rotation != 0 ? rotation != 1 ? rotation != 2 ? 270 : 180 : 90 : 0, null));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        r2.setFlashMode(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.f.f21727l);
     */
    @Override // com.modiface.mfecommon.camera.d
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.modiface.mfecommon.camera.d.e a(boolean r10, @androidx.annotation.NonNull com.modiface.mfecommon.camera.d.InterfaceC0280d r11) {
        /*
            r9 = this;
            java.lang.String r0 = "on"
            com.modiface.mfecommon.camera.d$e r1 = new com.modiface.mfecommon.camera.d$e
            r1.<init>()
            r2 = 0
            r1.f20646a = r2
            android.hardware.Camera r2 = r9.f20652a
            if (r2 != 0) goto L18
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "failed to take picture because camera has not started"
            r10.<init>(r11)
            r1.f20647b = r10
            return r1
        L18:
            r2.stopPreview()     // Catch: java.lang.Throwable -> L5f
            com.modiface.mfecommon.camera.MFEAndroidCameraParameters r2 = r9.f20653b     // Catch: java.lang.Throwable -> L5f
            boolean r5 = r2.isFrontCamera     // Catch: java.lang.Throwable -> L5f
            java.util.concurrent.atomic.AtomicReference<com.modiface.mfecommon.camera.f$b> r2 = r9.f20661j     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L5f
            com.modiface.mfecommon.camera.f$b r2 = (com.modiface.mfecommon.camera.f.b) r2     // Catch: java.lang.Throwable -> L5f
            int r6 = r2.f20669c     // Catch: java.lang.Throwable -> L5f
            com.modiface.mfecommon.camera.MFEAndroidCameraParameters r2 = r9.f20653b     // Catch: java.lang.Throwable -> L5f
            com.modiface.mfecommon.camera.MFEAndroidCameraParameters$CameraRotation r7 = r2.cameraRotation     // Catch: java.lang.Throwable -> L5f
            android.hardware.Camera r2 = r9.f20652a     // Catch: java.lang.Throwable -> L5f
            android.hardware.Camera$Parameters r2 = r2.getParameters()     // Catch: java.lang.Throwable -> L5f
            if (r2 == 0) goto L62
            if (r10 == 0) goto L56
            java.util.List r10 = r2.getSupportedFlashModes()     // Catch: java.lang.Throwable -> L56
            if (r10 == 0) goto L56
            java.util.Iterator r10 = r10.iterator()     // Catch: java.lang.Throwable -> L56
        L41:
            boolean r3 = r10.hasNext()     // Catch: java.lang.Throwable -> L56
            if (r3 == 0) goto L56
            java.lang.Object r3 = r10.next()     // Catch: java.lang.Throwable -> L56
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L56
            boolean r3 = r0.equals(r3)     // Catch: java.lang.Throwable -> L56
            if (r3 == 0) goto L41
            r2.setFlashMode(r0)     // Catch: java.lang.Throwable -> L56
        L56:
            r11.a(r2)     // Catch: java.lang.Throwable -> L5f
            android.hardware.Camera r10 = r9.f20652a     // Catch: java.lang.Throwable -> L5f
            r10.setParameters(r2)     // Catch: java.lang.Throwable -> L5f
            goto L62
        L5f:
            r0 = move-exception
            r10 = r0
            goto L75
        L62:
            android.hardware.Camera r10 = r9.f20652a     // Catch: java.lang.Throwable -> L5f
            r10.startPreview()     // Catch: java.lang.Throwable -> L5f
            android.hardware.Camera r10 = r9.f20652a     // Catch: java.lang.Throwable -> L5f
            com.modiface.mfecommon.camera.f$a r3 = new com.modiface.mfecommon.camera.f$a     // Catch: java.lang.Throwable -> L5f
            r4 = r9
            r8 = r11
            r3.<init>(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L5f
            r11 = 0
            r10.takePicture(r11, r11, r3)     // Catch: java.lang.Throwable -> L5f
            goto L77
        L75:
            r1.f20647b = r10
        L77:
            r10 = 1
            r1.f20646a = r10
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.modiface.mfecommon.camera.f.a(boolean, com.modiface.mfecommon.camera.d$d):com.modiface.mfecommon.camera.d$e");
    }
}
