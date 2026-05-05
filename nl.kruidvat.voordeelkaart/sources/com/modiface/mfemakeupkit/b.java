package com.modiface.mfemakeupkit;

import android.opengl.EGLContext;
import com.modiface.mfecommon.utils.MFEDebugInfo;
import com.modiface.mfecommon.utils.MFEGLFramebuffer;
import com.modiface.mfecommon.utils.g;
import com.modiface.mfecommon.utils.n;
import com.modiface.mfemakeupkit.data.MFEFacePoints;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f20877j = "Surface";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f20878k = "MFEMakeupSurface";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static AtomicLong f20879l = new AtomicLong(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.modiface.mfemakeupkit.mfea.a f20880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f20881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f20882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicInteger f20883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AtomicInteger f20884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f20885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WeakReference<e> f20886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WeakReference<f> f20887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20888i;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f20880a.e();
        }
    }

    /* JADX INFO: renamed from: com.modiface.mfemakeupkit.b$b, reason: collision with other inner class name */
    class RunnableC0283b implements Runnable {
        RunnableC0283b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f20880a.e();
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MFEGLFramebuffer f20891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MFEGLFramebuffer f20892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f20893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MFEFacePoints f20894d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Long f20895e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f20896f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ AtomicLong f20897g;

        c(MFEGLFramebuffer mFEGLFramebuffer, MFEGLFramebuffer mFEGLFramebuffer2, long j11, MFEFacePoints mFEFacePoints, Long l11, boolean z11, AtomicLong atomicLong) {
            this.f20891a = mFEGLFramebuffer;
            this.f20892b = mFEGLFramebuffer2;
            this.f20893c = j11;
            this.f20894d = mFEFacePoints;
            this.f20895e = l11;
            this.f20896f = z11;
            this.f20897g = atomicLong;
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x014e  */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r3v9 */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 462
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.modiface.mfemakeupkit.b.c.run():void");
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f20888i) {
                b.this.f20885f.e();
                b.this.f20888i = false;
            }
        }
    }

    public interface e {
        MFEDebugInfo getDebugInfoToPopulateOn();

        void onRenderDone(MFEDebugInfo mFEDebugInfo);
    }

    interface f {
        void onMFEMakeupSurfaceRenderFrameError(b bVar, Throwable th2);

        void onMFEMakeupSurfaceSetSurfaceError(b bVar, ArrayList<Throwable> arrayList);

        void requestToRender(b bVar);
    }

    protected b() {
        this(false);
    }

    public void finalize() throws Throwable {
        f();
        super.finalize();
    }

    void h() {
        this.f20885f.c(new d(), true);
    }

    protected b(boolean z11) {
        this.f20880a = new com.modiface.mfemakeupkit.mfea.a();
        this.f20881b = new AtomicBoolean(false);
        this.f20882c = null;
        this.f20883d = new AtomicInteger(0);
        this.f20884e = new AtomicInteger(0);
        this.f20886g = new WeakReference<>(null);
        this.f20887h = new WeakReference<>(null);
        this.f20888i = false;
        this.f20885f = new n(c(), z11);
    }

    private static String c() {
        return "MFESurfGL" + f20879l.getAndIncrement();
    }

    public void b() {
        a((Object) null, 0, 0);
    }

    void d() {
        this.f20885f.c(new RunnableC0283b());
    }

    void e() {
        this.f20885f.b((EGLContext) null);
        ArrayList<Throwable> arrayList = new ArrayList<>();
        boolean zA = this.f20885f.a(this.f20882c, arrayList);
        if (arrayList.isEmpty()) {
            return;
        }
        a(zA, arrayList);
    }

    void f() {
        this.f20885f.e(new a());
        this.f20885f.a();
    }

    public void g() {
        f fVar = this.f20887h.get();
        if (fVar != null) {
            fVar.requestToRender(this);
        }
    }

    void a(f fVar) {
        this.f20887h = new WeakReference<>(fVar);
    }

    long a(MFEGLFramebuffer mFEGLFramebuffer, MFEGLFramebuffer mFEGLFramebuffer2, MFEFacePoints mFEFacePoints) {
        return a(mFEGLFramebuffer, mFEGLFramebuffer2, null, mFEFacePoints, true, 0L);
    }

    long a(MFEGLFramebuffer mFEGLFramebuffer, MFEGLFramebuffer mFEGLFramebuffer2, Long l11, MFEFacePoints mFEFacePoints, boolean z11, long j11) {
        AtomicLong atomicLong = new AtomicLong(0L);
        this.f20885f.e(new c(mFEGLFramebuffer, mFEGLFramebuffer2, j11, mFEFacePoints, l11, z11, atomicLong));
        return atomicLong.get();
    }

    public void a(boolean z11) {
        this.f20881b.set(z11);
        g();
    }

    public void a(e eVar) {
        this.f20886g = new WeakReference<>(eVar);
    }

    public void a(Object obj, int i11, int i12) {
        f fVar = this.f20887h.get();
        ArrayList<Throwable> arrayList = new ArrayList<>();
        boolean zA = this.f20885f.a(obj, arrayList);
        if (!arrayList.isEmpty()) {
            a(zA, arrayList);
        }
        this.f20882c = obj;
        this.f20883d.set(i11);
        this.f20884e.set(i12);
        if (fVar != null) {
            fVar.requestToRender(this);
        }
    }

    public void a() {
        a((MFEGLFramebuffer) null, (MFEGLFramebuffer) null, (MFEFacePoints) null);
    }

    protected float[] a(int i11, int i12, int i13, int i14) {
        return new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    }

    protected float[] a(int i11, int i12, int i13, int i14, MFEFacePoints mFEFacePoints) {
        return new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    }

    protected void a(boolean z11, ArrayList<Throwable> arrayList) {
        f fVar = this.f20887h.get();
        if (fVar != null) {
            fVar.onMFEMakeupSurfaceSetSurfaceError(this, arrayList);
        }
    }

    protected void a(Throwable th2) {
        f fVar = this.f20887h.get();
        if (fVar != null) {
            fVar.onMFEMakeupSurfaceRenderFrameError(this, th2);
        }
    }
}
