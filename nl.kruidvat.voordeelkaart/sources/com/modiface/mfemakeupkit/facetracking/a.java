package com.modiface.mfemakeupkit.facetracking;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.modiface.mfecommon.utils.MFEDebugInfo;
import com.modiface.mfecommon.utils.MFEImage;
import com.modiface.mfecommon.utils.p;
import com.modiface.mfemakeupkit.MFEMakeupEngine;
import com.modiface.mfemakeupkit.data.MFEFaceTrackingParameters;
import com.modiface.mfemakeupkit.data.MFETrackingData;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class a implements p.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f20929k = "MFEFaceTrackingEngine";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f20930l = "MFEFaceTrackingThread";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f20931m = "MFE Face Tracking Engine";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f20932n = "Face Tracker Initialization";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f20933o = "Face Tracker Load Resources";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f20934p = "Face Tracking";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f20935q = "MFEFaceTrackerBundle";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f20936r = 17;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private static WeakReference<a> f20937s = new WeakReference<>(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static long f20938t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Object f20939u = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.modiface.mfemakeupkit.mfea.b f20940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.modiface.mfecommon.utils.p f20941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MFEDebugInfo f20942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.modiface.mfecommon.utils.q f20943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f20944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f20945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20946g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MFEMakeupEngine.Region f20947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f20948i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f20949j;

    /* JADX INFO: renamed from: com.modiface.mfemakeupkit.facetracking.a$a, reason: collision with other inner class name */
    class RunnableC0285a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicInteger f20950a;

        RunnableC0285a(AtomicInteger atomicInteger) {
            this.f20950a = atomicInteger;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20950a.set(a.this.f20940a.m());
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MFEImage f20952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MFEFaceTrackingParameters f20953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f20954c;

        b(MFEImage mFEImage, MFEFaceTrackingParameters mFEFaceTrackingParameters, r rVar) {
            this.f20952a = mFEImage;
            this.f20953b = mFEFaceTrackingParameters;
            this.f20954c = rVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            MFETrackingData mFETrackingData = new MFETrackingData(this.f20952a);
            if (a.this.f20940a.g()) {
                MFEDebugInfo mFEDebugInfo = new MFEDebugInfo(a.f20934p);
                a.this.f20940a.c(mFETrackingData, this.f20953b, mFEDebugInfo);
                a.this.f20940a.d();
                a aVar = a.this;
                aVar.f20944e = (aVar.f20944e * 0.9d) + (a.this.f20943d.a() * 0.1d);
                a.this.f20943d.c();
                mFEDebugInfo.addSimpleDebugInfo("face tracking fps", a.this.f20944e);
                a.this.f20942c.addSubDebugInfo(mFEDebugInfo);
            }
            this.f20954c.a(mFETrackingData);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handlerB = a.this.f20941b.b();
            if (handlerB != null) {
                handlerB.removeMessages(17);
            }
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AssetManager f20957a;

        d(AssetManager assetManager) {
            this.f20957a = assetManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            MFEDebugInfo mFEDebugInfo = new MFEDebugInfo(a.f20932n);
            a.this.f20940a.e(a.this.f20946g, a.this.f20947h, mFEDebugInfo);
            a.this.f20940a.j(this.f20957a, a.f20935q);
            a.this.f20942c.addSubDebugInfo(mFEDebugInfo);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f20960b;

        e(String str, p pVar) {
            this.f20959a = str;
            this.f20960b = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            MFEDebugInfo mFEDebugInfo = new MFEDebugInfo(a.f20933o);
            a.this.f20940a.h(this.f20959a, mFEDebugInfo);
            a.this.f20948i = this.f20959a;
            a.this.f20942c.addSubDebugInfo(mFEDebugInfo);
            p pVar = this.f20960b;
            if (pVar != null) {
                pVar.a();
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f20962a;

        f(m mVar) {
            this.f20962a = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f20940a.g()) {
                return;
            }
            MFEDebugInfo mFEDebugInfo = new MFEDebugInfo(a.f20932n);
            a.this.f20940a.e(a.this.f20946g, a.this.f20947h, mFEDebugInfo);
            a.this.f20942c.addSubDebugInfo(mFEDebugInfo);
            if (a.this.f20948i != null) {
                MFEDebugInfo mFEDebugInfo2 = new MFEDebugInfo(a.f20933o);
                a.this.f20940a.h(a.this.f20948i, mFEDebugInfo2);
                a.this.f20942c.addSubDebugInfo(mFEDebugInfo2);
            }
            m mVar = this.f20962a;
            if (mVar != null) {
                mVar.a();
            }
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f20964a;

        g(n nVar) {
            this.f20964a = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f20940a.f();
            n nVar = this.f20964a;
            if (nVar != null) {
                nVar.a();
            }
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f20966a;

        h(AtomicBoolean atomicBoolean) {
            this.f20966a = atomicBoolean;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f20966a.set(a.this.f20940a.g());
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f20940a.f();
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20969a;

        j(int i11) {
            this.f20969a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f20940a.l(this.f20969a);
        }
    }

    class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f20971a;

        k(boolean z11) {
            this.f20971a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f20940a.n(this.f20971a);
        }
    }

    class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f20973a;

        l(int i11) {
            this.f20973a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f20940a.o(this.f20973a);
        }
    }

    public interface m {
        void a();
    }

    public interface n {
        void a();
    }

    private static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final MFEImage f20975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        private final MFEFaceTrackingParameters f20976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        private final FutureTask<MFETrackingData> f20977c;

        /* synthetic */ o(MFEImage mFEImage, MFEFaceTrackingParameters mFEFaceTrackingParameters, FutureTask futureTask, d dVar) {
            this(mFEImage, mFEFaceTrackingParameters, futureTask);
        }

        private o(@NonNull MFEImage mFEImage, @NonNull MFEFaceTrackingParameters mFEFaceTrackingParameters, @NonNull FutureTask<MFETrackingData> futureTask) {
            this.f20975a = mFEImage;
            this.f20976b = mFEFaceTrackingParameters;
            this.f20977c = futureTask;
        }
    }

    public interface p {
        void a();
    }

    public static class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f20978a;

        public q(Context context, @NonNull MFEMakeupEngine.Region region) {
            if (context == null) {
                throw new IllegalArgumentException("context cannot be null when getting singleton instance of MFEFaceTrackingEngine");
            }
            synchronized (a.f20939u) {
                try {
                    a aVar = (a) a.f20937s.get();
                    this.f20978a = aVar;
                    if (aVar == null) {
                        this.f20978a = new a(context, region, null);
                        WeakReference unused = a.f20937s = new WeakReference(this.f20978a);
                        long unused2 = a.f20938t = 0L;
                    }
                    a.b(1L);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public a a() {
            return this.f20978a;
        }

        public synchronized void b() {
            if (this.f20978a == null) {
                return;
            }
            synchronized (a.f20939u) {
                try {
                    a.c(1L);
                    long unused = a.f20938t = Math.max(0L, a.f20938t);
                    if (a.f20938t == 0) {
                        if (!this.f20978a.d()) {
                            Log.e("ModiFace", "MFEFaceTrackingEngine already closed when singleton reference release calls close().");
                        }
                        WeakReference unused2 = a.f20937s = new WeakReference(null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f20978a = null;
        }
    }

    public interface r {
        void a(@NonNull MFETrackingData mFETrackingData);
    }

    /* synthetic */ a(Context context, MFEMakeupEngine.Region region, d dVar) {
        this(context, region);
    }

    public void finalize() throws Throwable {
        if (d()) {
            Log.e("ModiFace", "MFEFaceTrackingEngine close() is called in finalize. close() should be explicitly called.");
        }
        super.finalize();
    }

    @Override // com.modiface.mfecommon.utils.p.c
    public boolean handleMessage(Message message) {
        if (message.what != 17) {
            return false;
        }
        ((o) message.obj).f20977c.run();
        return true;
    }

    private a(Context context, @NonNull MFEMakeupEngine.Region region) {
        this.f20940a = new com.modiface.mfemakeupkit.mfea.b();
        this.f20942c = new MFEDebugInfo(f20931m);
        this.f20943d = new com.modiface.mfecommon.utils.q();
        this.f20944e = 0.0d;
        this.f20945f = new AtomicBoolean(false);
        this.f20948i = null;
        this.f20949j = false;
        if (context == null) {
            throw new IllegalArgumentException("cannot pass in null context to MFEFaceTrackingEngine constructor");
        }
        this.f20946g = context.getPackageName();
        this.f20947h = region;
        AssetManager assets = context.getAssets();
        com.modiface.mfecommon.utils.p pVar = new com.modiface.mfecommon.utils.p(f20930l);
        this.f20941b = pVar;
        pVar.a(new d(assets));
        pVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean d() {
        if (this.f20949j) {
            return false;
        }
        this.f20949j = true;
        this.f20941b.b(new i());
        this.f20941b.a();
        return true;
    }

    public MFEDebugInfo e() {
        return this.f20942c;
    }

    public int f() {
        AtomicInteger atomicInteger = new AtomicInteger(1);
        this.f20941b.b(new RunnableC0285a(atomicInteger));
        return atomicInteger.get();
    }

    public boolean g() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f20941b.b(new h(atomicBoolean), true);
        return atomicBoolean.get();
    }

    public void h() {
        if (this.f20945f.get()) {
            return;
        }
        this.f20945f.set(true);
        this.f20941b.b(new c());
    }

    public void i() {
        this.f20945f.set(false);
    }

    static /* synthetic */ long c(long j11) {
        long j12 = f20938t - j11;
        f20938t = j12;
        return j12;
    }

    static /* synthetic */ long b(long j11) {
        long j12 = f20938t + j11;
        f20938t = j12;
        return j12;
    }

    private void b(String str, p pVar) {
        if (this.f20941b.a(new e(str, pVar)) || pVar == null) {
            return;
        }
        pVar.a();
    }

    public void b(int i11) {
        this.f20941b.b(new j(i11));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.content.Context r3, com.modiface.mfemakeupkit.facetracking.a.p r4) {
        /*
            r2 = this;
            java.lang.String r0 = "MFEFaceTrackerBundle"
            if (r3 == 0) goto L28
            r1 = 0
            android.content.res.AssetManager r3 = r3.getAssets()     // Catch: java.io.IOException -> L13
            java.lang.String[] r3 = r3.list(r0)     // Catch: java.io.IOException -> L13
            if (r3 == 0) goto L13
            int r3 = r3.length     // Catch: java.io.IOException -> L13
            if (r3 <= 0) goto L13
            goto L14
        L13:
            r0 = r1
        L14:
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 != 0) goto L20
            java.lang.String r3 = ""
            r2.b(r3, r4)
            return
        L20:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "failed to obtain assets for face tracker"
            r3.<init>(r4)
            throw r3
        L28:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "cannot pass in null context to MFEFaceTrackingEngine constructor"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.modiface.mfemakeupkit.facetracking.a.a(android.content.Context, com.modiface.mfemakeupkit.facetracking.a$p):void");
    }

    public Future<MFETrackingData> b(@NonNull MFEImage mFEImage, @NonNull final MFEFaceTrackingParameters mFEFaceTrackingParameters) {
        final MFEImage mFEImageCreateCopy = mFEImage.createCopy();
        if (this.f20945f.get()) {
            FutureTask futureTask = new FutureTask(new Callable() { // from class: com.modiface.mfemakeupkit.facetracking.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return a.a(mFEImageCreateCopy);
                }
            });
            futureTask.run();
            return futureTask;
        }
        FutureTask futureTask2 = new FutureTask(new Callable() { // from class: com.modiface.mfemakeupkit.facetracking.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f20980a.a(mFEImageCreateCopy, mFEFaceTrackingParameters);
            }
        });
        o oVar = new o(mFEImageCreateCopy, mFEFaceTrackingParameters, futureTask2, null);
        Handler handlerB = this.f20941b.b();
        if (handlerB == null) {
            oVar.f20975a.close();
            oVar.f20977c.cancel(true);
            return null;
        }
        handlerB.sendMessage(handlerB.obtainMessage(17, oVar));
        return futureTask2;
    }

    public void a(String str, p pVar) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                String[] list = file.list();
                if (list != null && list.length > 0) {
                    b(str, pVar);
                    return;
                }
                throw new IllegalStateException("face tracker bundle must not be empty");
            }
            throw new IllegalStateException("path to face tracker bundle does not exist or is not a directory");
        }
        throw new IllegalArgumentException("path to face tracker bundle cannot be null");
    }

    public void a(m mVar) {
        if (this.f20941b.a(new f(mVar)) || mVar == null) {
            return;
        }
        mVar.a();
    }

    public void a(n nVar) {
        if (this.f20941b.a(new g(nVar), true) || nVar == null) {
            return;
        }
        nVar.a();
    }

    public void a(boolean z11) {
        this.f20941b.b(new k(z11));
    }

    public void a(int i11) {
        this.f20941b.b(new l(i11));
    }

    public void a(@NonNull MFEImage mFEImage, @NonNull MFEFaceTrackingParameters mFEFaceTrackingParameters, @NonNull r rVar) {
        if (this.f20941b.a(new b(mFEImage, mFEFaceTrackingParameters, rVar))) {
            return;
        }
        rVar.a(new MFETrackingData(mFEImage));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ MFETrackingData a(MFEImage mFEImage) throws Exception {
        return new MFETrackingData(mFEImage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ MFETrackingData a(MFEImage mFEImage, MFEFaceTrackingParameters mFEFaceTrackingParameters) throws Exception {
        MFETrackingData mFETrackingData = new MFETrackingData(mFEImage);
        if (!this.f20945f.get() && this.f20940a.g()) {
            MFEDebugInfo mFEDebugInfo = new MFEDebugInfo(f20934p);
            this.f20940a.c(mFETrackingData, mFEFaceTrackingParameters, mFEDebugInfo);
            this.f20944e = (this.f20944e * 0.9d) + (this.f20943d.a() * 0.1d);
            this.f20943d.c();
            mFEDebugInfo.addSimpleDebugInfo("face tracking fps", this.f20944e);
            this.f20942c.addSubDebugInfo(mFEDebugInfo);
        }
        return mFETrackingData;
    }
}
