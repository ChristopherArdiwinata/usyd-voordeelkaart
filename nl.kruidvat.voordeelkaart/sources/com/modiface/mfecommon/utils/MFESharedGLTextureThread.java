package com.modiface.mfecommon.utils;

import android.graphics.Bitmap;
import android.opengl.EGLContext;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class MFESharedGLTextureThread {
    private boolean mIsClosed;
    private boolean mIsPaused;
    private long mNativeState;
    private final n mThread;

    @NonNull
    private static WeakReference<MFESharedGLTextureThread> mInstanceRef = new WeakReference<>(null);
    private static long mInstanceRefCount = 0;
    private static final Object mInstanceLock = new Object();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MFESharedGLTextureThread mFESharedGLTextureThread = MFESharedGLTextureThread.this;
            mFESharedGLTextureThread.mNativeState = mFESharedGLTextureThread.jniInit();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFESharedGLTextureThread.this.mNativeState != 0) {
                MFESharedGLTextureThread.this.jniDestroy();
            }
            MFESharedGLTextureThread.this.mNativeState = 0L;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFESharedGLTextureThread.this.mNativeState != 0) {
                MFESharedGLTextureThread.this.jniOnPause();
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bitmap f20722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f20723b;

        d(Bitmap bitmap, long j11) {
            this.f20722a = bitmap;
            this.f20723b = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFESharedGLTextureThread.this.mNativeState != 0) {
                MFESharedGLTextureThread.this.jniCreateTexture(this.f20722a, this.f20723b);
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f20725a;

        e(long j11) {
            this.f20725a = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFESharedGLTextureThread.this.mNativeState != 0) {
                MFESharedGLTextureThread.this.jniDeleteTexture(this.f20725a);
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f20727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f20728b;

        f(long j11, long j12) {
            this.f20727a = j11;
            this.f20728b = j12;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFESharedGLTextureThread.this.mNativeState != 0) {
                MFESharedGLTextureThread.this.jniCopyTexture(this.f20727a, this.f20728b);
            }
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicInteger f20730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f20731b;

        g(AtomicInteger atomicInteger, long j11) {
            this.f20730a = atomicInteger;
            this.f20731b = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFESharedGLTextureThread.this.mNativeState != 0) {
                this.f20730a.set(MFESharedGLTextureThread.this.jniGetTextureId(this.f20731b));
            }
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f20733a;

        h(long j11) {
            this.f20733a = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFESharedGLTextureThread.this.mNativeState != 0) {
                MFESharedGLTextureThread.this.jniTrackFence(this.f20733a);
            }
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MFESharedGLTextureThread.this.mNativeState != 0) {
                MFESharedGLTextureThread.this.jniUntrackDeletedFences();
            }
        }
    }

    static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MFESharedGLTextureThread f20736a;

        j() {
            synchronized (MFESharedGLTextureThread.mInstanceLock) {
                try {
                    MFESharedGLTextureThread mFESharedGLTextureThread = (MFESharedGLTextureThread) MFESharedGLTextureThread.mInstanceRef.get();
                    this.f20736a = mFESharedGLTextureThread;
                    if (mFESharedGLTextureThread == null) {
                        this.f20736a = new MFESharedGLTextureThread(null);
                        WeakReference unused = MFESharedGLTextureThread.mInstanceRef = new WeakReference(this.f20736a);
                        long unused2 = MFESharedGLTextureThread.mInstanceRefCount = 0L;
                    }
                    MFESharedGLTextureThread.access$314(1L);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        MFESharedGLTextureThread a() {
            return this.f20736a;
        }

        synchronized void b() {
            if (this.f20736a == null) {
                return;
            }
            synchronized (MFESharedGLTextureThread.mInstanceLock) {
                try {
                    MFESharedGLTextureThread.access$322(1L);
                    long unused = MFESharedGLTextureThread.mInstanceRefCount = Math.max(0L, MFESharedGLTextureThread.mInstanceRefCount);
                    if (MFESharedGLTextureThread.mInstanceRefCount == 0) {
                        this.f20736a.close();
                        WeakReference unused2 = MFESharedGLTextureThread.mInstanceRef = new WeakReference(null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f20736a = null;
        }
    }

    /* synthetic */ MFESharedGLTextureThread(a aVar) {
        this();
    }

    static /* synthetic */ long access$314(long j11) {
        long j12 = mInstanceRefCount + j11;
        mInstanceRefCount = j12;
        return j12;
    }

    static /* synthetic */ long access$322(long j11) {
        long j12 = mInstanceRefCount - j11;
        mInstanceRefCount = j12;
        return j12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close() {
        if (this.mIsClosed) {
            return;
        }
        this.mThread.e(new b());
        this.mThread.a();
        this.mIsClosed = true;
    }

    private long getNativeState() {
        return this.mNativeState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void jniCopyTexture(long j11, long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public native void jniCreateTexture(Bitmap bitmap, long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public native void jniDeleteTexture(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public native void jniDestroy();

    /* JADX INFO: Access modifiers changed from: private */
    public native int jniGetTextureId(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public native long jniInit();

    /* JADX INFO: Access modifiers changed from: private */
    public native void jniOnPause();

    /* JADX INFO: Access modifiers changed from: private */
    public native void jniTrackFence(long j11);

    /* JADX INFO: Access modifiers changed from: private */
    public native void jniUntrackDeletedFences();

    public static void onPause() {
        synchronized (mInstanceLock) {
            try {
                MFESharedGLTextureThread mFESharedGLTextureThread = mInstanceRef.get();
                if (mFESharedGLTextureThread != null) {
                    mFESharedGLTextureThread.onPausePrivate();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void onPausePrivate() {
        if (!com.modiface.mfecommon.utils.h.a()) {
            throw new IllegalStateException("must call onPause() in UI thread");
        }
        if (this.mIsPaused) {
            return;
        }
        this.mThread.c(new c());
        this.mIsPaused = true;
    }

    public static void onResume() {
        synchronized (mInstanceLock) {
            try {
                MFESharedGLTextureThread mFESharedGLTextureThread = mInstanceRef.get();
                if (mFESharedGLTextureThread != null) {
                    mFESharedGLTextureThread.onResumePrivate();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void onResumePrivate() {
        if (!com.modiface.mfecommon.utils.h.a()) {
            throw new IllegalStateException("must call onResume() in UI thread");
        }
        if (this.mIsPaused) {
            this.mThread.b((EGLContext) null);
            this.mIsPaused = false;
        }
    }

    public static native void registerNatives();

    void copyTexture(long j11, long j12) {
        this.mThread.e(new f(j11, j12));
    }

    void createTexture(Bitmap bitmap, long j11) {
        this.mThread.e(new d(bitmap, j11));
    }

    void deleteTexture(long j11) {
        this.mThread.e(new e(j11));
    }

    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    int getTextureId(long j11) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.mThread.e(new g(atomicInteger, j11));
        return atomicInteger.get();
    }

    void trackFence(long j11) {
        this.mThread.e(new h(j11));
    }

    void untrackDeletedFences() {
        this.mThread.e(new i());
    }

    private MFESharedGLTextureThread() {
        this.mNativeState = 0L;
        n nVar = new n("MFETextureThread");
        this.mThread = nVar;
        this.mIsPaused = false;
        this.mIsClosed = false;
        nVar.e(new a());
    }
}
