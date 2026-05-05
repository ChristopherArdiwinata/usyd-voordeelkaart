package v0;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraCaptureSessionCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f77001a;

    /* JADX INFO: compiled from: CameraCaptureSessionCompat.java */
    interface a {
        CameraCaptureSession a();

        int b(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

        int c(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

        int d(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;
    }

    /* JADX INFO: compiled from: CameraCaptureSessionCompat.java */
    static final class b extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CameraCaptureSession.CaptureCallback f77002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f77003b;

        b(Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
            this.f77003b = executor;
            this.f77002a = captureCallback;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureBufferLost(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final Surface surface, final long j11) {
            this.f77003b.execute(new Runnable() { // from class: v0.l
                @Override // java.lang.Runnable
                public final void run() {
                    c.a(this.f77034a.f77002a, cameraCaptureSession, captureRequest, surface, j11);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.f77003b.execute(new Runnable() { // from class: v0.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77015a.f77002a.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final CaptureFailure captureFailure) {
            this.f77003b.execute(new Runnable() { // from class: v0.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77027a.f77002a.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final CaptureResult captureResult) {
            this.f77003b.execute(new Runnable() { // from class: v0.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77019a.f77002a.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(final CameraCaptureSession cameraCaptureSession, final int i11) {
            this.f77003b.execute(new Runnable() { // from class: v0.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77041a.f77002a.onCaptureSequenceAborted(cameraCaptureSession, i11);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(final CameraCaptureSession cameraCaptureSession, final int i11, final long j11) {
            this.f77003b.execute(new Runnable() { // from class: v0.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77023a.f77002a.onCaptureSequenceCompleted(cameraCaptureSession, i11, j11);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final long j11, final long j12) {
            this.f77003b.execute(new Runnable() { // from class: v0.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77008a.f77002a.onCaptureStarted(cameraCaptureSession, captureRequest, j11, j12);
                }
            });
        }
    }

    /* JADX INFO: compiled from: CameraCaptureSessionCompat.java */
    static final class c extends CameraCaptureSession.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CameraCaptureSession.StateCallback f77004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f77005b;

        c(Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.f77005b = executor;
            this.f77004a = stateCallback;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(final CameraCaptureSession cameraCaptureSession) {
            this.f77005b.execute(new Runnable() { // from class: v0.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77045a.f77004a.onActive(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(final CameraCaptureSession cameraCaptureSession) {
            this.f77005b.execute(new Runnable() { // from class: v0.q
                @Override // java.lang.Runnable
                public final void run() {
                    d.a(this.f77060a.f77004a, cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(final CameraCaptureSession cameraCaptureSession) {
            this.f77005b.execute(new Runnable() { // from class: v0.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77049a.f77004a.onClosed(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(final CameraCaptureSession cameraCaptureSession) {
            this.f77005b.execute(new Runnable() { // from class: v0.t
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77070a.f77004a.onConfigureFailed(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(final CameraCaptureSession cameraCaptureSession) {
            this.f77005b.execute(new Runnable() { // from class: v0.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77062a.f77004a.onConfigured(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(final CameraCaptureSession cameraCaptureSession) {
            this.f77005b.execute(new Runnable() { // from class: v0.s
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77064a.f77004a.onReady(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(final CameraCaptureSession cameraCaptureSession, final Surface surface) {
            this.f77005b.execute(new Runnable() { // from class: v0.p
                @Override // java.lang.Runnable
                public final void run() {
                    b.a(this.f77057a.f77004a, cameraCaptureSession, surface);
                }
            });
        }
    }

    private f(CameraCaptureSession cameraCaptureSession, Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f77001a = new u(cameraCaptureSession);
        } else {
            this.f77001a = v.e(cameraCaptureSession, handler);
        }
    }

    public static f e(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new f(cameraCaptureSession, handler);
    }

    public int a(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f77001a.b(list, executor, captureCallback);
    }

    public int b(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f77001a.c(list, executor, captureCallback);
    }

    public int c(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f77001a.d(captureRequest, executor, captureCallback);
    }

    public CameraCaptureSession d() {
        return this.f77001a.a();
    }
}
