package com.modiface.mfecommon.camera;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import com.modiface.mfecommon.camera.d;
import com.modiface.mfecommon.camera.h;
import com.modiface.mfecommon.utils.MFEDebugInfo;
import com.modiface.mfecommon.utils.MFEGLFramebuffer;
import com.modiface.mfecommon.utils.MFEGLUtil;
import com.modiface.mfecommon.utils.MFEImage;
import com.modiface.mfecommon.utils.MFENativeError;
import com.modiface.mfecommon.utils.MFESharedGLTexture;
import com.modiface.mfecommon.utils.n;
import com.modiface.mfecommon.utils.p;
import com.modiface.mfecommon.utils.q;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class a implements p.c, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f20586q = "MFEAndroidCamera";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f20587r = 11;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f20588s = 12;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f20589t = 13;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NonNull
    private static WeakReference<a> f20590u = new WeakReference<>(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static long f20591v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Object f20592w = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<MFEAndroidCameraErrorCallback> f20593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference<MFEAndroidCameraParametersCallback> f20594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<WeakReference<f>> f20595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MFEDebugInfo f20596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f20597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicBoolean f20598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f20599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MFEAndroidCameraParameters f20600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MFEGLFramebuffer f20601i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final com.modiface.mfecommon.camera.d f20602j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.modiface.mfecommon.utils.i f20603k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.modiface.mfecommon.mfea.d f20604l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f20605m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.modiface.mfecommon.camera.h f20606n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f20607o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f20608p;

    /* JADX INFO: renamed from: com.modiface.mfecommon.camera.a$a, reason: collision with other inner class name */
    class C0276a implements h.c {
        C0276a() {
        }

        @Override // com.modiface.mfecommon.camera.h.c
        public void a() {
            a.this.i();
        }

        @Override // com.modiface.mfecommon.camera.h.c
        public void b() {
            Handler handlerB;
            if (a.this.f20598f.get() || (handlerB = a.this.f20597e.b()) == null) {
                return;
            }
            handlerB.sendMessage(Message.obtain(handlerB, 11, a.this.f20600h));
            a.this.f20597e.b(com.modiface.mfecommon.utils.h.f20776b);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: com.modiface.mfecommon.camera.a$b$a, reason: collision with other inner class name */
        class RunnableC0277a implements Runnable {
            RunnableC0277a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f20601i != null) {
                    a.this.f20601i.close();
                    if (a.this.f20601i.hasError()) {
                        a.this.f20601i = null;
                    }
                }
                a.this.f20604l.e();
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f20597e.c(new RunnableC0277a());
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicReference f20612a;

        c(AtomicReference atomicReference) {
            this.f20612a = atomicReference;
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handlerB = a.this.f20597e.b();
            if (handlerB != null) {
                handlerB.removeMessages(11);
                handlerB.removeMessages(12);
                handlerB.removeMessages(13);
            }
            this.f20612a.set(a.this.f20602j.e());
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicReference f20614a;

        d(AtomicReference atomicReference) {
            this.f20614a = atomicReference;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.a aVar = (d.a) this.f20614a.get();
            if (aVar == null) {
                return;
            }
            SurfaceTexture surfaceTexture = aVar.f20637a;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
            int i11 = aVar.f20638b;
            if (i11 != 0) {
                GLES20.glDeleteTextures(1, new int[]{i11}, 0);
            }
        }
    }

    public interface f {
        void a(@NonNull MFEImage mFEImage);

        void onProcessCameraFrameErrors(@NonNull ArrayList<Throwable> arrayList);
    }

    public interface h {
        void a(Bitmap bitmap, Throwable th2);

        void a(Camera.Parameters parameters);
    }

    public enum i {
        CONTINUOUS,
        INDIVIDUAL
    }

    /* synthetic */ a(com.modiface.mfecommon.camera.d dVar, C0276a c0276a) {
        this(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        AtomicReference atomicReference = new AtomicReference(null);
        this.f20597e.a((Runnable) new c(atomicReference), true);
        this.f20597e.b(com.modiface.mfecommon.utils.h.f20776b);
        this.f20602j.a();
        this.f20597e.b((Runnable) new d(atomicReference), true);
    }

    private void j() {
        ArrayList<WeakReference> arrayList;
        if (this.f20598f.get() || this.f20606n.a() == h.d.stop) {
            return;
        }
        q qVar = new q();
        d.f fVarD = this.f20602j.d();
        if (fVarD == null || !fVarD.a()) {
            return;
        }
        if (!this.f20604l.f()) {
            this.f20604l.d();
        }
        if (this.f20604l.f()) {
            float fMin = Math.min(MFEGLFramebuffer.getMaxTextureSize() / Math.max(fVarD.f20649b, fVarD.f20650c), 1.0f);
            this.f20603k.a((int) Math.floor(fVarD.f20649b * fMin), (int) Math.floor(fVarD.f20650c * fMin));
            synchronized (this.f20595c) {
                arrayList = new ArrayList(this.f20595c);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            MFEImage mFEImageA = this.f20603k.a();
            MFESharedGLTexture texture = mFEImageA.getTexture();
            Bitmap bitmap = mFEImageA.getBitmap();
            texture.waitForGLFences();
            if (texture.isDeleted()) {
                texture.init(bitmap);
            }
            float[] fArr = new float[8];
            float[] fArr2 = MFEGLUtil.untransformedTextureCoordinates;
            Matrix matrix = new Matrix();
            matrix.postConcat(fVarD.f20651d);
            matrix.mapPoints(fArr, MFEGLUtil.untransformedVertices);
            MFENativeError mFENativeError = new MFENativeError();
            this.f20604l.c(fVarD.f20648a, fArr, fArr2, texture.getTextureId(), bitmap, mFENativeError.getNativeState());
            Throwable nativeError = mFENativeError.getNativeError();
            if (nativeError != null) {
                ArrayList<Throwable> arrayList2 = new ArrayList<>();
                arrayList2.add(nativeError);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f fVar = (f) ((WeakReference) it.next()).get();
                    if (fVar != null) {
                        fVar.onProcessCameraFrameErrors(arrayList2);
                    }
                }
                mFEImageA.close();
                return;
            }
            this.f20596d.addDetailedDebugInfo("camera update texture time (ms)", qVar.d());
            for (WeakReference weakReference : arrayList) {
                if (this.f20598f.get() || this.f20606n.a() == h.d.stop) {
                    break;
                }
                f fVar2 = (f) weakReference.get();
                if (fVar2 != null) {
                    this.f20608p = false;
                    fVar2.a(mFEImageA);
                }
            }
            mFEImageA.close();
        }
    }

    public void finalize() throws Throwable {
        if (d()) {
            Log.e("ModiFace", "MFEAndroidCamera close() is called in finalize. close() should be explicitly called.");
        }
        super.finalize();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.modiface.mfecommon.utils.p.c
    public boolean handleMessage(Message message) {
        MFEAndroidCameraErrorCallback mFEAndroidCameraErrorCallback;
        switch (message.what) {
            case 11:
                if (!this.f20598f.get()) {
                    MFEAndroidCameraParameters mFEAndroidCameraParameters = (MFEAndroidCameraParameters) message.obj;
                    if (mFEAndroidCameraParameters == null) {
                        mFEAndroidCameraParameters = new MFEAndroidCameraParameters();
                    }
                    d.b bVar = new d.b();
                    bVar.f20639a = mFEAndroidCameraParameters;
                    bVar.f20640b = this;
                    bVar.f20642d = this.f20597e.d();
                    bVar.f20641c = this.f20594b.get();
                    d.c cVarA = this.f20602j.a(bVar);
                    if (!cVarA.f20643a && (mFEAndroidCameraErrorCallback = this.f20593a.get()) != null) {
                        mFEAndroidCameraErrorCallback.onCameraFailedToStart(cVarA.f20644b, cVarA.f20645c);
                    }
                    return true;
                }
                return false;
            case 12:
                if ((!this.f20607o || this.f20608p) && !this.f20598f.get()) {
                    j();
                    return true;
                }
                return false;
            case 13:
                Object obj = message.obj;
                if (obj != null) {
                    h hVar = (h) obj;
                    if (!this.f20598f.get()) {
                        d.e eVarA = this.f20602j.a(message.arg1 == 1, new e(hVar));
                        if (!eVarA.f20646a) {
                            hVar.a(null, eVarA.f20647b);
                        }
                        return true;
                    }
                    hVar.a(null, new IllegalStateException("failed to take picture because app is paused"));
                } else if (!this.f20598f.get()) {
                    this.f20602j.f();
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        Handler handlerB;
        if (this.f20598f.get() || (handlerB = this.f20597e.b()) == null || handlerB.hasMessages(12)) {
            return;
        }
        handlerB.sendEmptyMessage(12);
    }

    private a(@NonNull com.modiface.mfecommon.camera.d dVar) {
        this.f20593a = new WeakReference<>(null);
        this.f20594b = new WeakReference<>(null);
        this.f20595c = Collections.synchronizedList(new ArrayList());
        this.f20596d = new MFEDebugInfo("Camera");
        n nVar = new n("MFEAndroidCameraThread");
        this.f20597e = nVar;
        this.f20598f = new AtomicBoolean(false);
        this.f20599g = false;
        this.f20600h = new MFEAndroidCameraParameters();
        this.f20601i = null;
        this.f20603k = new com.modiface.mfecommon.utils.i();
        this.f20604l = new com.modiface.mfecommon.mfea.d();
        this.f20605m = false;
        this.f20607o = false;
        this.f20608p = false;
        this.f20602j = dVar;
        nVar.a(this);
        this.f20606n = new com.modiface.mfecommon.camera.h(new C0276a());
    }

    static /* synthetic */ long c(long j11) {
        long j12 = f20591v - j11;
        f20591v = j12;
        return j12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean d() {
        if (this.f20605m) {
            return false;
        }
        this.f20605m = true;
        g();
        this.f20606n.d();
        try {
            this.f20606n.a(Long.MAX_VALUE, TimeUnit.DAYS);
            this.f20597e.a();
            this.f20602j.c();
            return true;
        } catch (InterruptedException e11) {
            throw new RuntimeException(e11);
        }
    }

    private void h() {
        if (!com.modiface.mfecommon.utils.h.a()) {
            throw new IllegalStateException("must call stopCamera() of MFEAndroidCamera in UI thread");
        }
        this.f20599g = false;
        this.f20606n.f();
    }

    public MFEDebugInfo e() {
        return this.f20596d;
    }

    public void f() {
        if (this.f20607o) {
            this.f20608p = true;
            onFrameAvailable(null);
        }
    }

    public void g() {
        if (!com.modiface.mfecommon.utils.h.a()) {
            throw new IllegalStateException("must call onPause() of MFEAndroidCamera in UI thread");
        }
        if (this.f20598f.get()) {
            return;
        }
        this.f20598f.set(true);
        this.f20606n.b(new b());
    }

    static /* synthetic */ long b(long j11) {
        long j12 = f20591v + j11;
        f20591v = j12;
        return j12;
    }

    public void b(Context context) {
        if (com.modiface.mfecommon.utils.h.a()) {
            if (this.f20598f.get()) {
                this.f20606n.g();
                this.f20597e.b((EGLContext) null);
                this.f20598f.set(false);
                if (this.f20599g) {
                    d(context);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("must call onResume() of MFEAndroidCamera in UI thread");
    }

    public void c(Context context) {
        if (com.modiface.mfecommon.utils.h.a()) {
            if (this.f20599g) {
                h();
                d(context);
                return;
            }
            return;
        }
        throw new IllegalStateException("must call restartCamera() of MFEAndroidCamera in UI thread");
    }

    public void a(MFEAndroidCameraParametersCallback mFEAndroidCameraParametersCallback) {
        if (com.modiface.mfecommon.utils.h.a()) {
            this.f20594b = new WeakReference<>(mFEAndroidCameraParametersCallback);
            return;
        }
        throw new IllegalStateException("must call setParametersCallback() of MFEAndroidCamera on the UI thread");
    }

    public void a(MFEAndroidCameraErrorCallback mFEAndroidCameraErrorCallback) {
        if (com.modiface.mfecommon.utils.h.a()) {
            this.f20593a = new WeakReference<>(mFEAndroidCameraErrorCallback);
            return;
        }
        throw new IllegalStateException("must call setErrorCallback() of MFEAndroidCamera on the UI thread");
    }

    class e implements d.InterfaceC0280d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f20616a;

        /* JADX INFO: renamed from: com.modiface.mfecommon.camera.a$e$a, reason: collision with other inner class name */
        class RunnableC0278a implements Runnable {
            RunnableC0278a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Handler handlerB = a.this.f20597e.b();
                if (handlerB != null) {
                    handlerB.sendEmptyMessage(13);
                }
            }
        }

        e(h hVar) {
            this.f20616a = hVar;
        }

        @Override // com.modiface.mfecommon.camera.d.InterfaceC0280d
        public void a(Bitmap bitmap, @NonNull com.modiface.mfecommon.camera.b bVar) {
            if (bitmap != null) {
                Bitmap bitmapA = com.modiface.mfecommon.utils.h.a(bVar.d() ? bitmap.getHeight() : bitmap.getWidth(), bVar.d() ? bitmap.getWidth() : bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                a.this.f20604l.g(bitmap, bitmapA, bVar.b());
                this.f20616a.a(bitmapA, null);
            } else {
                this.f20616a.a(null, new NullPointerException("failed to take picture, the returned picture is null"));
            }
            if (a.this.f20598f.get()) {
                return;
            }
            com.modiface.mfecommon.utils.h.a(new RunnableC0278a());
        }

        @Override // com.modiface.mfecommon.camera.d.InterfaceC0280d
        public void a(@NonNull Camera.Parameters parameters) {
            this.f20616a.a(parameters);
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f20619a;

        /* JADX INFO: renamed from: com.modiface.mfecommon.camera.a$g$a, reason: collision with other inner class name */
        class C0279a implements com.modiface.mfecommon.camera.e {
            C0279a() {
            }

            @Override // com.modiface.mfecommon.camera.e
            @NonNull
            public com.modiface.mfecommon.camera.d a(@NonNull Context context) {
                return new com.modiface.mfecommon.camera.f();
            }
        }

        public g(@NonNull Context context, @NonNull com.modiface.mfecommon.camera.e eVar) {
            synchronized (a.f20592w) {
                try {
                    a aVar = (a) a.f20590u.get();
                    this.f20619a = aVar;
                    if (aVar == null) {
                        this.f20619a = new a(eVar.a(context), null);
                        WeakReference unused = a.f20590u = new WeakReference(this.f20619a);
                        long unused2 = a.f20591v = 0L;
                    }
                    this.f20619a.a(context);
                    a.b(1L);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public a a() {
            return this.f20619a;
        }

        public synchronized void b() {
            if (this.f20619a == null) {
                return;
            }
            synchronized (a.f20592w) {
                try {
                    a.c(1L);
                    long unused = a.f20591v = Math.max(0L, a.f20591v);
                    if (a.f20591v == 0) {
                        if (!this.f20619a.d()) {
                            Log.e("ModiFace", "MFEAndroidCamera already closed when singleton reference release calls close().");
                        }
                        WeakReference unused2 = a.f20590u = new WeakReference(null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f20619a = null;
        }

        public g(@NonNull Context context) {
            this(context, new C0279a());
        }
    }

    private void d(Context context) {
        if (!com.modiface.mfecommon.utils.h.a()) {
            throw new IllegalStateException("must call startCamera() of MFEAndroidCamera in UI thread");
        }
        if (context != null) {
            if (this.f20602j.b() && b7.a.a(context, "android.permission.CAMERA") != 0) {
                throw new IllegalStateException("camera permission not granted when calling startCamera() in MFEAndroidCamera");
            }
            this.f20599g = true;
            if (this.f20598f.get() || this.f20597e.b() == null) {
                return;
            }
            this.f20606n.e();
            return;
        }
        throw new IllegalArgumentException("context cannot be null when calling startCamera() in MFEAndroidCamera");
    }

    public void a(Context context, MFEAndroidCameraParameters mFEAndroidCameraParameters) {
        if (com.modiface.mfecommon.utils.h.a()) {
            if (mFEAndroidCameraParameters == null) {
                mFEAndroidCameraParameters = new MFEAndroidCameraParameters();
            }
            this.f20600h = mFEAndroidCameraParameters;
            if (this.f20599g) {
                c(context);
                return;
            }
            return;
        }
        throw new IllegalStateException("must call setCameraParameters() of MFEAndroidCamera in UI thread");
    }

    public void a(Context context, f fVar) {
        if (com.modiface.mfecommon.utils.h.a()) {
            synchronized (this.f20595c) {
                try {
                    Iterator<WeakReference<f>> it = this.f20595c.iterator();
                    while (it.hasNext()) {
                        if (it.next().get() == fVar) {
                            return;
                        }
                    }
                    this.f20595c.add(new WeakReference<>(fVar));
                    if (this.f20599g) {
                        return;
                    }
                    d(context);
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        throw new IllegalStateException("must call requestCameraFramesForCallback() of MFEAndroidCamera in UI thread");
    }

    public void a(f fVar) {
        boolean zIsEmpty;
        if (com.modiface.mfecommon.utils.h.a()) {
            synchronized (this.f20595c) {
                try {
                    ListIterator<WeakReference<f>> listIterator = this.f20595c.listIterator();
                    while (listIterator.hasNext()) {
                        if (listIterator.next().get() == fVar) {
                            listIterator.remove();
                        }
                    }
                    zIsEmpty = this.f20595c.isEmpty();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (zIsEmpty) {
                h();
                return;
            }
            return;
        }
        throw new IllegalStateException("must call stopCameraFramesForCallback() of MFEAndroidCamera in UI thread");
    }

    public void a(i iVar) {
        if (iVar == i.INDIVIDUAL) {
            this.f20607o = true;
        } else {
            this.f20607o = false;
            onFrameAvailable(null);
        }
    }

    public void a(boolean z11, @NonNull h hVar) {
        if (com.modiface.mfecommon.utils.h.a()) {
            Handler handlerB = this.f20597e.b();
            if (handlerB != null) {
                if (!handlerB.hasMessages(13)) {
                    handlerB.sendMessage(Message.obtain(handlerB, 13, z11 ? 1 : 0, 0, hVar));
                    return;
                } else {
                    hVar.a(null, new IllegalStateException("failed to take picture because previous call to take picture has not been processed yet"));
                    return;
                }
            }
            hVar.a(null, new IllegalStateException("cannot take picture because initialization failed"));
            return;
        }
        throw new IllegalStateException("must call takePicture() of MFEAndroidCamera in UI thread");
    }

    public void a(Context context) {
        if (context != null) {
            this.f20602j.a(context);
            return;
        }
        throw new IllegalArgumentException("context cannot be null when calling onConfigurationChanged in MFEAndroidCamera");
    }
}
