package com.modiface.mfemakeupkit.data;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.modiface.mfecommon.camera.a;
import com.modiface.mfecommon.camera.g;
import com.modiface.mfecommon.utils.MFEDebugInfo;
import com.modiface.mfecommon.utils.MFEImage;
import com.modiface.mfecommon.utils.h;
import com.modiface.mfecommon.utils.q;
import com.modiface.mfemakeupkit.MFEMakeupEngine;
import com.modiface.mfemakeupkit.facetracking.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public class a implements a.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.q f20901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.g f20902c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MFEDebugInfo f20906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f20907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    WeakReference<InterfaceC0284a> f20908i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    WeakReference<InterfaceC0284a> f20909j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    volatile c f20910k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    volatile c f20911l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Handler f20912m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ExecutorService f20913n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    MFETrackingData f20914o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f20900a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f20903d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f20904e = new q();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f20905f = 0.0d;

    /* JADX INFO: renamed from: com.modiface.mfemakeupkit.data.a$a, reason: collision with other inner class name */
    public interface InterfaceC0284a {
        void displayRender();

        void onFaceTrackedOnCameraFrame(@NonNull MFETrackingData mFETrackingData);

        void onProcessCameraFrameErrors(@NonNull ArrayList<Throwable> arrayList);
    }

    public enum b {
        ENGINE_1,
        ENGINE_2
    }

    enum c {
        NONE,
        READY_FOR_FRAME,
        RENDERING_FRAME,
        RENDER_DONE_SUCCESS,
        RENDER_DONE_FAILED
    }

    public a(Context context, MFEMakeupEngine.Region region) {
        MFEDebugInfo mFEDebugInfo = new MFEDebugInfo("FrameSynchronizer");
        this.f20906g = mFEDebugInfo;
        this.f20907h = false;
        this.f20908i = new WeakReference<>(null);
        this.f20909j = new WeakReference<>(null);
        c cVar = c.NONE;
        this.f20910k = cVar;
        this.f20911l = cVar;
        this.f20912m = new Handler(Looper.getMainLooper());
        this.f20913n = Executors.newSingleThreadExecutor();
        this.f20914o = null;
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null when in constructor of FrameSynchronizer");
        }
        if (region == null) {
            throw new IllegalArgumentException("region cannot be null when in constructor of FrameSynchronizer");
        }
        a.g gVar = new a.g(context, g.f20670a);
        this.f20902c = gVar;
        com.modiface.mfecommon.camera.a aVarA = gVar.a();
        if (aVarA != null) {
            mFEDebugInfo.addSubDebugInfo(aVarA.e());
        }
        this.f20901b = new a.q(context, region);
    }

    private void a(MFETrackingData mFETrackingData) {
        if (mFETrackingData == null) {
            return;
        }
        mFETrackingData.getImage().close();
    }

    public void d() {
        if (!h.a()) {
            throw new IllegalStateException("must call stopCameraFrames() of FrameSynchronizer in UI thread");
        }
        synchronized (this.f20900a) {
            try {
                com.modiface.mfecommon.camera.a aVarA = this.f20902c.a();
                if (this.f20907h || aVarA == null) {
                    throw new IllegalStateException("FrameSynchronizer.close() has been called. This method cannot be called after close() is called");
                }
                if (this.f20903d) {
                    aVarA.a(this);
                    this.f20903d = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected void finalize() throws Throwable {
        a();
        super.finalize();
    }

    @Override // com.modiface.mfecommon.camera.a.f
    public void onProcessCameraFrameErrors(@NonNull ArrayList<Throwable> arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        a(arrayList, this.f20908i);
        a(arrayList, this.f20909j);
    }

    private void a(@NonNull MFETrackingData mFETrackingData, @NonNull WeakReference<InterfaceC0284a> weakReference) {
        final InterfaceC0284a interfaceC0284a = weakReference.get();
        if (interfaceC0284a == null) {
            return;
        }
        q qVar = new q();
        final MFETrackingData mFETrackingData2 = new MFETrackingData(mFETrackingData.getImage().createCopy());
        mFETrackingData2.copyFacePointsFrom(mFETrackingData);
        mFETrackingData2.setHasFaceMask(mFETrackingData.getHasFaceMask());
        this.f20906g.addDetailedDebugInfo("tracking data copy time (ms)", qVar.d());
        this.f20912m.post(new Runnable() { // from class: com.modiface.mfemakeupkit.data.c
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC0284a.onFaceTrackedOnCameraFrame(mFETrackingData2);
            }
        });
    }

    public void b(@NonNull MFETrackingData mFETrackingData) {
        synchronized (this.f20900a) {
            try {
                MFETrackingData mFETrackingData2 = this.f20914o;
                if (mFETrackingData2 != mFETrackingData) {
                    a(mFETrackingData2);
                    this.f20914o = mFETrackingData;
                }
                c cVar = this.f20910k;
                c cVar2 = c.NONE;
                if ((cVar == cVar2 || this.f20910k == c.READY_FOR_FRAME) && (this.f20911l == cVar2 || this.f20911l == c.READY_FOR_FRAME)) {
                    if (this.f20910k != cVar2) {
                        this.f20910k = c.RENDERING_FRAME;
                    }
                    if (this.f20911l != cVar2) {
                        this.f20911l = c.RENDERING_FRAME;
                    }
                    MFETrackingData mFETrackingData3 = this.f20914o;
                    this.f20914o = null;
                    a(mFETrackingData3, this.f20908i);
                    a(mFETrackingData3, this.f20909j);
                    a(mFETrackingData3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void c() {
        synchronized (this.f20900a) {
            try {
                c cVar = this.f20910k;
                c cVar2 = c.NONE;
                if (cVar != cVar2) {
                    this.f20910k = c.READY_FOR_FRAME;
                }
                if (this.f20911l != cVar2) {
                    this.f20911l = c.READY_FOR_FRAME;
                }
                a(this.f20914o);
                this.f20914o = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void a(boolean z11, @NonNull b bVar) {
        c cVar;
        c cVar2;
        synchronized (this.f20900a) {
            try {
                int iOrdinal = bVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1 && this.f20911l == c.RENDERING_FRAME) {
                        if (z11) {
                            cVar2 = c.RENDER_DONE_SUCCESS;
                        } else {
                            cVar2 = c.RENDER_DONE_FAILED;
                        }
                        this.f20911l = cVar2;
                    }
                } else if (this.f20910k == c.RENDERING_FRAME) {
                    if (z11) {
                        cVar = c.RENDER_DONE_SUCCESS;
                    } else {
                        cVar = c.RENDER_DONE_FAILED;
                    }
                    this.f20910k = cVar;
                }
                c cVar3 = this.f20910k;
                c cVar4 = c.NONE;
                if ((cVar3 == cVar4 || this.f20910k == c.RENDER_DONE_SUCCESS) && (this.f20911l == cVar4 || this.f20911l == c.RENDER_DONE_SUCCESS)) {
                    InterfaceC0284a interfaceC0284a = this.f20908i.get();
                    InterfaceC0284a interfaceC0284a2 = this.f20909j.get();
                    if (interfaceC0284a != null) {
                        interfaceC0284a.displayRender();
                    }
                    if (interfaceC0284a2 != null) {
                        interfaceC0284a2.displayRender();
                    }
                }
                c cVar5 = this.f20910k;
                c cVar6 = c.RENDERING_FRAME;
                if (cVar5 != cVar6 && this.f20911l != cVar6) {
                    if (this.f20910k != cVar4) {
                        this.f20910k = c.READY_FOR_FRAME;
                    }
                    if (this.f20911l != cVar4) {
                        this.f20911l = c.READY_FOR_FRAME;
                    }
                    MFETrackingData mFETrackingData = this.f20914o;
                    if (mFETrackingData != null) {
                        b(mFETrackingData);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public MFEDebugInfo b() {
        return this.f20906g;
    }

    @NonNull
    public b a(@NonNull InterfaceC0284a interfaceC0284a) {
        synchronized (this.f20900a) {
            try {
                c cVar = this.f20910k;
                c cVar2 = c.NONE;
                if (cVar == cVar2) {
                    this.f20908i = new WeakReference<>(interfaceC0284a);
                    this.f20910k = c.READY_FOR_FRAME;
                    return b.ENGINE_1;
                }
                if (this.f20911l == cVar2) {
                    this.f20909j = new WeakReference<>(interfaceC0284a);
                    this.f20911l = c.READY_FOR_FRAME;
                    return b.ENGINE_2;
                }
                throw new IllegalStateException("Only register up to 2 engines!");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean a() {
        synchronized (this.f20900a) {
            try {
                if (this.f20907h) {
                    return false;
                }
                this.f20902c.b();
                this.f20901b.b();
                this.f20907h = true;
                this.f20903d = false;
                this.f20913n.shutdown();
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void a(Context context) {
        if (h.a()) {
            synchronized (this.f20900a) {
                try {
                    com.modiface.mfecommon.camera.a aVarA = this.f20902c.a();
                    if (!this.f20907h && aVarA != null) {
                        if (!this.f20903d) {
                            aVarA.a(context, this);
                            aVarA.f();
                            this.f20903d = true;
                        }
                    } else {
                        throw new IllegalStateException("FrameSynchronizer.close() has been called. This method cannot be called after close() is called");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        throw new IllegalStateException("must call requestCameraFrames() of FrameSynchronizer in UI thread");
    }

    @Override // com.modiface.mfecommon.camera.a.f
    public void a(@NonNull MFEImage mFEImage) {
        if (this.f20903d) {
            this.f20905f = (this.f20905f * 0.9d) + (this.f20904e.a() * 0.1d);
            this.f20904e.c();
            this.f20906g.addSimpleDebugInfo("camera fps", this.f20905f);
            MFEFaceTrackingParameters mFEFaceTrackingParameters = new MFEFaceTrackingParameters(320, false);
            com.modiface.mfemakeupkit.facetracking.a aVarA = this.f20901b.a();
            if (aVarA != null) {
                final Future<MFETrackingData> futureB = aVarA.b(mFEImage, mFEFaceTrackingParameters);
                this.f20913n.submit(new Runnable() { // from class: com.modiface.mfemakeupkit.data.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f20924a.a(futureB);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Future future) {
        MFETrackingData mFETrackingData;
        try {
            mFETrackingData = (MFETrackingData) future.get();
        } catch (InterruptedException | ExecutionException unused) {
            mFETrackingData = null;
        }
        synchronized (this.f20900a) {
            try {
                if (this.f20903d) {
                    if (mFETrackingData != null) {
                        b(mFETrackingData);
                    }
                    com.modiface.mfecommon.camera.a aVarA = this.f20902c.a();
                    if (aVarA != null) {
                        aVarA.f();
                    }
                }
            } finally {
            }
        }
    }

    private void a(@NonNull ArrayList<Throwable> arrayList, @NonNull WeakReference<InterfaceC0284a> weakReference) {
        InterfaceC0284a interfaceC0284a = weakReference.get();
        if (interfaceC0284a != null) {
            interfaceC0284a.onProcessCameraFrameErrors(arrayList);
        }
    }
}
