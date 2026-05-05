package y0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import u0.z0;
import y0.t;

/* JADX INFO: compiled from: RequestMonitor.java */
/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f88538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.google.common.util.concurrent.f<Void>> f88539b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: compiled from: RequestMonitor.java */
    static class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.util.concurrent.f<Void> f88540a = androidx.concurrent.futures.c.a(new c.InterfaceC0062c() { // from class: y0.s
            @Override // androidx.concurrent.futures.c.InterfaceC0062c
            public final Object a(c.a aVar) {
                return t.a.a(this.f88537a, aVar);
            }
        });

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c.a<Void> f88541b;

        a() {
        }

        public static /* synthetic */ Object a(a aVar, c.a aVar2) {
            aVar.f88541b = aVar2;
            return "RequestCompleteListener[" + aVar + "]";
        }

        private void b() {
            c.a<Void> aVar = this.f88541b;
            if (aVar != null) {
                aVar.c(null);
                this.f88541b = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i11) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i11, long j11) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j11, long j12) {
            b();
        }
    }

    public t(boolean z11) {
        this.f88538a = z11;
    }

    public static /* synthetic */ void a(t tVar, a aVar, com.google.common.util.concurrent.f fVar) {
        tVar.getClass();
        Log.d("RequestMonitor", "RequestListener " + aVar + " done " + tVar);
        tVar.f88539b.remove(fVar);
    }

    public static /* synthetic */ Void b(List list) {
        return null;
    }

    private CameraCaptureSession.CaptureCallback c() {
        final a aVar = new a();
        final com.google.common.util.concurrent.f<Void> fVar = aVar.f88540a;
        this.f88539b.add(fVar);
        Log.d("RequestMonitor", "RequestListener " + aVar + " monitoring " + this);
        fVar.h(new Runnable() { // from class: y0.q
            @Override // java.lang.Runnable
            public final void run() {
                t.a(this.f88534a, aVar, fVar);
            }
        }, k1.a.a());
        return aVar;
    }

    public CameraCaptureSession.CaptureCallback d(CameraCaptureSession.CaptureCallback captureCallback) {
        return f() ? z0.b(c(), captureCallback) : captureCallback;
    }

    public com.google.common.util.concurrent.f<Void> e() {
        return this.f88539b.isEmpty() ? l1.n.p(null) : l1.n.s(l1.n.x(l1.n.w(new ArrayList(this.f88539b)), new p0.a() { // from class: y0.r
            @Override // p0.a
            public final Object apply(Object obj) {
                return t.b((List) obj);
            }
        }, k1.a.a()));
    }

    public boolean f() {
        return this.f88538a;
    }

    public void g() {
        LinkedList linkedList = new LinkedList(this.f88539b);
        while (!linkedList.isEmpty()) {
            com.google.common.util.concurrent.f fVar = (com.google.common.util.concurrent.f) linkedList.poll();
            Objects.requireNonNull(fVar);
            fVar.cancel(true);
        }
    }
}
