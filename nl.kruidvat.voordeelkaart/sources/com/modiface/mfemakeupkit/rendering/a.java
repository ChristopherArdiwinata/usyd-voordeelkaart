package com.modiface.mfemakeupkit.rendering;

import android.content.Context;
import android.content.res.AssetManager;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.util.Log;
import androidx.annotation.NonNull;
import com.modiface.mfecommon.utils.MFEDebugInfo;
import com.modiface.mfecommon.utils.MFEGLFramebuffer;
import com.modiface.mfecommon.utils.MFEImage;
import com.modiface.mfecommon.utils.MFENativeError;
import com.modiface.mfecommon.utils.MFESharedGLTexture;
import com.modiface.mfemakeupkit.MFEMakeupEngine;
import com.modiface.mfemakeupkit.data.MFEFoundationMatchStatus;
import com.modiface.mfemakeupkit.data.MFEMakeupRenderingParameters;
import com.modiface.mfemakeupkit.data.MFETrackingData;
import com.modiface.mfemakeupkit.effects.MFEMakeupLook;
import com.modiface.mfemakeupkit.effects.MFEMakeupTint;
import com.modiface.mfemakeupkit.effects.MFEParticleEffectsLayer;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static final float A = 0.06f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f20987o = "MFEMakeupRenderEngine";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f20988p = "MFEMakeupRenderThread";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f20989q = "MFEMakeupBackgroundRenderThread";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f20990r = "Makeup Rendering";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f20991s = "Rendering Tracking Data";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f20992t = "MFE Makeup Rendering Engine";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f20993u = "default";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f20994v = "Tints";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f20995w = "Particles";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Set<String> f20996x = new HashSet(Arrays.asList(f20993u, f20994v, f20995w));

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f20997y = "makeup";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f20998z = "before";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.modiface.mfecommon.utils.n f21001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.modiface.mfecommon.utils.n f21002d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<q> f20999a = new WeakReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f21000b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.modiface.mfemakeupkit.mfea.c f21003e = new com.modiface.mfemakeupkit.mfea.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MFEGLFramebuffer f21004f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MFEGLFramebuffer f21005g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.modiface.mfemakeupkit.utils.d f21006h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AtomicReference<MFEMakeupRenderingParameters> f21007i = new AtomicReference<>(new MFEMakeupRenderingParameters(false));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AtomicReference<p> f21008j = new AtomicReference<>(new p(null, 0 == true ? 1 : 0));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f21009k = A;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f21010l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set<String> f21011m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MFEDebugInfo f21012n = new MFEDebugInfo(f20992t);

    /* JADX INFO: renamed from: com.modiface.mfemakeupkit.rendering.a$a, reason: collision with other inner class name */
    class RunnableC0286a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MFEMakeupEngine.Region f21014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AssetManager f21015c;

        /* JADX INFO: renamed from: com.modiface.mfemakeupkit.rendering.a$a$a, reason: collision with other inner class name */
        class RunnableC0287a implements Runnable {
            RunnableC0287a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f21003e.cs1776(a.this.f21012n);
            }
        }

        RunnableC0286a(String str, MFEMakeupEngine.Region region, AssetManager assetManager) {
            this.f21013a = str;
            this.f21014b = region;
            this.f21015c = assetManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f21003e.h(this.f21013a, this.f21014b, this.f21015c, a.this.f21012n);
            a.this.f21002d.d(new RunnableC0287a());
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f21018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f21019b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.modiface.mfemakeupkit.utils.d f21020c;

        b(ArrayList arrayList, o oVar, com.modiface.mfemakeupkit.utils.d dVar) {
            this.f21018a = arrayList;
            this.f21019b = oVar;
            this.f21020c = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zF = false;
            if (a.this.f21000b.get()) {
                this.f21018a.add(new Throwable("cannot apply makeup in background when we are on paused"));
                this.f21019b.a(false, this.f21018a, this.f21020c, null);
                return;
            }
            MFEImage image = this.f21020c.f21117a.getImage();
            MFEGLFramebuffer mFEGLFramebuffer = new MFEGLFramebuffer("before_background");
            MFEGLFramebuffer mFEGLFramebuffer2 = new MFEGLFramebuffer("output_background");
            mFEGLFramebuffer2.generateEmptyWithSize(image.getWidth(), image.getHeight());
            mFEGLFramebuffer.generateEmptyWithSize(image.getWidth(), image.getHeight());
            if (mFEGLFramebuffer2.hasError() || !mFEGLFramebuffer2.isValid() || mFEGLFramebuffer.hasError() || !mFEGLFramebuffer.isValid()) {
                this.f21018a.addAll(mFEGLFramebuffer.getAndClearErrors());
                this.f21018a.addAll(mFEGLFramebuffer2.getAndClearErrors());
                if (!mFEGLFramebuffer2.isValid()) {
                    this.f21018a.add(new Throwable("output framebuffer for applying makeup in background is invalid"));
                }
                if (!mFEGLFramebuffer.isValid()) {
                    this.f21018a.add(new Throwable("before framebuffer for applying makeup in background is invalid"));
                }
                this.f21018a.add(new Throwable("failed to initialize framebuffers to apply makeup in background"));
                this.f21019b.a(false, this.f21018a, this.f21020c, null);
                mFEGLFramebuffer.close();
                mFEGLFramebuffer2.close();
                return;
            }
            if (a.this.f21003e.j()) {
                MFENativeError mFENativeError = new MFENativeError();
                zF = a.this.f21003e.f(mFEGLFramebuffer2, mFEGLFramebuffer, image.getTexture().getTextureId(), this.f21020c.f21117a, (MFEMakeupRenderingParameters) a.this.f21007i.get(), 0.0f, new MFEDebugInfo("background render"), mFENativeError.getNativeState());
                Throwable nativeError = mFENativeError.getNativeError();
                if (nativeError != null) {
                    this.f21018a.add(nativeError);
                }
            } else {
                this.f21018a.add(new Throwable("native state is invalid when applying makeup in background"));
            }
            this.f21019b.a(zF, this.f21018a, this.f21020c, mFEGLFramebuffer2);
            mFEGLFramebuffer.close();
            mFEGLFramebuffer2.close();
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f21022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f21023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.modiface.mfemakeupkit.utils.d f21024c;

        c(ArrayList arrayList, o oVar, com.modiface.mfemakeupkit.utils.d dVar) {
            this.f21022a = arrayList;
            this.f21023b = oVar;
            this.f21024c = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21022a.add(new Throwable("render thread is not setup for applying makeup"));
            this.f21023b.a(false, this.f21022a, this.f21024c, null);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f21026a;

        d(r rVar) {
            this.f21026a = rVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            r rVar = this.f21026a;
            if (rVar != null) {
                rVar.a(a.this.f21005g, a.this.f21004f, a.this.f21006h != null ? a.this.f21006h.f21117a : null);
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MFEMakeupTint.Style f21028a;

        e(MFEMakeupTint.Style style) {
            this.f21028a = style;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f21003e.k(this.f21028a, a.this.f21012n);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21030a;

        f(String str) {
            this.f21030a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f21003e.l(this.f21030a, a.this.f21012n);
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q qVar;
            a.this.f21002d.b(com.modiface.mfecommon.utils.h.f20776b);
            ArrayList<Throwable> arrayList = new ArrayList<>();
            if (a.this.f21004f != null) {
                a.this.f21004f.close();
                arrayList.addAll(a.this.f21004f.getAndClearErrors());
                a.this.f21004f.close();
                a.this.f21004f = null;
            }
            if (a.this.f21005g != null) {
                a.this.f21005g.close();
                arrayList.addAll(a.this.f21005g.getAndClearErrors());
                a.this.f21005g.close();
                a.this.f21005g = null;
            }
            a.this.f21003e.i();
            if (arrayList.isEmpty() || (qVar = (q) a.this.f20999a.get()) == null) {
                return;
            }
            qVar.onRenderingEngineErrors(arrayList);
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f21033a;

        h(Runnable runnable) {
            this.f21033a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            q qVar;
            a.this.f21002d.e(com.modiface.mfecommon.utils.h.f20776b);
            Runnable runnable = this.f21033a;
            if (runnable != null) {
                runnable.run();
            }
            ArrayList<Throwable> arrayList = new ArrayList<>();
            if (a.this.f21004f != null) {
                a.this.f21004f.close();
                arrayList.addAll(a.this.f21004f.getAndClearErrors());
                a.this.f21004f.close();
                a.this.f21004f = null;
            }
            if (a.this.f21005g != null) {
                a.this.f21005g.close();
                arrayList.addAll(a.this.f21005g.getAndClearErrors());
                a.this.f21005g.close();
                a.this.f21005g = null;
            }
            if (a.this.f21003e.j()) {
                a.this.f21003e.c();
            }
            if (arrayList.isEmpty() || (qVar = (q) a.this.f20999a.get()) == null) {
                return;
            }
            qVar.onRenderingEngineErrors(arrayList);
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f21035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f21036b;

        /* JADX INFO: renamed from: com.modiface.mfemakeupkit.rendering.a$i$a, reason: collision with other inner class name */
        class RunnableC0288a implements Runnable {
            RunnableC0288a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f21003e.cs1776(a.this.f21012n);
            }
        }

        i(boolean z11, float f11) {
            this.f21035a = z11;
            this.f21036b = f11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f21035a) {
                a.this.a(this.f21036b);
                a.this.f21002d.d(new RunnableC0288a());
            } else {
                a.this.f21003e.cs1776(a.this.f21012n);
                a.this.a(this.f21036b);
            }
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21039a;

        j(String str) {
            this.f21039a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f21003e.j()) {
                a.this.f21003e.m(this.f21039a);
            }
        }
    }

    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a(0.0f);
        }
    }

    class l implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f21042a;

        l(float f11) {
            this.f21042a = f11;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a(this.f21042a);
        }
    }

    class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.modiface.mfemakeupkit.utils.d f21044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f21045b;

        m(com.modiface.mfemakeupkit.utils.d dVar, float f11) {
            this.f21044a = dVar;
            this.f21045b = f11;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zA;
            com.modiface.mfecommon.utils.q qVar = new com.modiface.mfecommon.utils.q();
            q qVar2 = (q) a.this.f20999a.get();
            if (a.this.f21006h != null && qVar2 != null) {
                a.this.f21006h.f21117a.getImage().close();
            }
            a.this.f21006h = this.f21044a;
            MFEDebugInfo mFEDebugInfo = new MFEDebugInfo(a.f20991s);
            if (a.this.f21000b.get()) {
                zA = false;
            } else {
                ArrayList arrayList = new ArrayList();
                MFENativeError mFENativeError = new MFENativeError();
                a.this.f21003e.e(a.this.f21006h.f21117a, mFEDebugInfo, mFENativeError.getNativeState());
                Throwable nativeError = mFENativeError.getNativeError();
                if (nativeError != null) {
                    arrayList.add(nativeError);
                }
                mFEDebugInfo.addSimpleDebugInfo("total update tracking data time (ms)", qVar.d());
                zA = a.this.a(arrayList, true, this.f21045b);
            }
            a.this.f21012n.addSubDebugInfo(mFEDebugInfo);
            if (qVar2 != null) {
                qVar2.onApplyMakeupWithTrackingDataDone(zA, this.f21044a);
            }
        }
    }

    class n implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.modiface.mfemakeupkit.utils.d f21047a;

        n(com.modiface.mfemakeupkit.utils.d dVar) {
            this.f21047a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            q qVar = (q) a.this.f20999a.get();
            if (qVar != null) {
                qVar.onApplyMakeupWithTrackingDataDone(false, this.f21047a);
                this.f21047a.f21117a.getImage().close();
            }
        }
    }

    public interface o {
        void a(boolean z11, ArrayList<Throwable> arrayList, com.modiface.mfemakeupkit.utils.d dVar, MFEGLFramebuffer mFEGLFramebuffer);
    }

    private static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.modiface.mfemakeupkit.mfea.e f21049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f21050b;

        /* synthetic */ p(com.modiface.mfemakeupkit.mfea.e eVar, RunnableC0286a runnableC0286a) {
            this(eVar);
        }

        private p(com.modiface.mfemakeupkit.mfea.e eVar) {
            this.f21050b = false;
            this.f21049a = eVar;
        }
    }

    public interface q {
        void onApplyMakeupWithTrackingDataDone(boolean z11, @NonNull com.modiface.mfemakeupkit.utils.d dVar);

        void onMakeupApplied(boolean z11, ArrayList<Throwable> arrayList, MFEGLFramebuffer mFEGLFramebuffer, MFEGLFramebuffer mFEGLFramebuffer2, MFETrackingData mFETrackingData, @NonNull MFEFoundationMatchStatus mFEFoundationMatchStatus, boolean z12);

        void onRenderingEngineErrors(@NonNull ArrayList<Throwable> arrayList);
    }

    public interface r {
        void a(MFEGLFramebuffer mFEGLFramebuffer, MFEGLFramebuffer mFEGLFramebuffer2, MFETrackingData mFETrackingData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(Context context, @NonNull MFEMakeupEngine.Region region) {
        AssetManager assets = context.getAssets();
        String[] list = new String[0];
        try {
            list = assets.list("");
        } catch (IOException e11) {
            Log.e(f20987o, "Failed to list available assets", e11);
        }
        for (String str : list) {
            if (f20996x.contains(str)) {
                this.f21011m.add(str);
            }
        }
        String packageName = context.getPackageName();
        com.modiface.mfecommon.utils.n nVar = new com.modiface.mfecommon.utils.n(f20988p);
        this.f21001c = nVar;
        this.f21002d = new com.modiface.mfecommon.utils.n(f20989q);
        nVar.d(new RunnableC0286a(packageName, region, assets));
    }

    public void finalize() throws Throwable {
        b();
        super.finalize();
    }

    public void c(Runnable runnable) {
        this.f21001c.e(runnable);
    }

    public float d() {
        float f11;
        synchronized (this.f21010l) {
            f11 = this.f21009k;
        }
        return f11;
    }

    public void e() {
        this.f21001c.e();
    }

    public void b() {
        this.f21001c.e(new g());
        this.f21001c.a();
    }

    public void c(float f11) {
        synchronized (this.f21010l) {
            this.f21009k = Math.min(1.0f, Math.max(0.0f, f11));
        }
    }

    public void b(Runnable runnable) {
        this.f21001c.d(runnable);
    }

    public void a(Runnable runnable) {
        this.f21000b.set(true);
        this.f21001c.c(new h(runnable));
    }

    public void b(float f11) {
        this.f21001c.d(new l(f11));
    }

    public void b(String str) {
        this.f21001c.d(new f(str));
    }

    public MFEDebugInfo c() {
        return this.f21012n;
    }

    public void a(boolean z11, float f11) {
        this.f21001c.b((EGLContext) null);
        this.f21000b.set(false);
        this.f21001c.d(new i(z11, f11));
    }

    public void a(q qVar) {
        this.f20999a = new WeakReference<>(qVar);
    }

    public void a(@NonNull String str) {
        this.f21001c.d(new j(str));
    }

    public void a(Runnable runnable, Runnable runnable2) {
        if (this.f21001c.a(runnable, runnable2) || runnable2 == null) {
            return;
        }
        runnable2.run();
    }

    public boolean a(EGLSurface eGLSurface, boolean z11) {
        return this.f21001c.a(eGLSurface, z11);
    }

    public void a(long j11) {
        this.f21001c.a(j11);
    }

    public void a(MFEMakeupLook mFEMakeupLook, float f11) throws FileNotFoundException {
        MFEParticleEffectsLayer.Style style;
        MFEParticleEffectsLayer mFEParticleEffectsLayer = mFEMakeupLook.particleEffectsLayer;
        if (mFEParticleEffectsLayer != null && (style = mFEParticleEffectsLayer.style) != MFEParticleEffectsLayer.Style.None && style != MFEParticleEffectsLayer.Style.Custom && !this.f21011m.contains(f20995w)) {
            throw new FileNotFoundException("Cannot find particle effect assets. Did you forget to include the 'Particles' asset directory?");
        }
        this.f21008j.set(new p(new com.modiface.mfemakeupkit.mfea.e(mFEMakeupLook), null));
        b(f11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a() {
        this.f21008j.set(new p(null, 0 == true ? 1 : 0));
        b(0.0f);
    }

    public void a(MFEMakeupRenderingParameters mFEMakeupRenderingParameters) {
        if (mFEMakeupRenderingParameters == null) {
            mFEMakeupRenderingParameters = new MFEMakeupRenderingParameters(false);
        }
        this.f21007i.set(mFEMakeupRenderingParameters);
        this.f21001c.d(new k());
    }

    public void a(@NonNull com.modiface.mfemakeupkit.utils.d dVar, float f11) {
        this.f21001c.a(new m(dVar, f11), new n(dVar));
    }

    public void a(@NonNull com.modiface.mfemakeupkit.utils.d dVar, o oVar) {
        ArrayList arrayList = new ArrayList();
        a(new b(arrayList, oVar, dVar), new c(arrayList, oVar, dVar));
    }

    public com.modiface.mfecommon.utils.c a(@NonNull ArrayList<Throwable> arrayList) {
        com.modiface.mfecommon.utils.c cVar = new com.modiface.mfecommon.utils.c();
        MFEGLFramebuffer mFEGLFramebuffer = this.f21005g;
        if (mFEGLFramebuffer != null && !mFEGLFramebuffer.hasError()) {
            cVar.f20740a = this.f21005g.captureToBitmap();
            if (this.f21005g.hasError()) {
                arrayList.addAll(this.f21005g.getAndClearErrors());
                cVar.f20740a = null;
            }
        }
        MFEGLFramebuffer mFEGLFramebuffer2 = this.f21004f;
        if (mFEGLFramebuffer2 != null && !mFEGLFramebuffer2.hasError()) {
            cVar.f20741b = this.f21004f.captureToBitmap();
            if (this.f21004f.hasError()) {
                arrayList.addAll(this.f21004f.getAndClearErrors());
                cVar.f20741b = null;
            }
        }
        return cVar;
    }

    public void a(r rVar) {
        this.f21001c.d(new d(rVar));
    }

    public void a(MFEMakeupTint.Style style) throws FileNotFoundException {
        if (this.f21011m.contains(f20994v)) {
            this.f21001c.d(new e(style));
            return;
        }
        throw new FileNotFoundException("Cannot find tint effect assets. Did you forget to include the 'Tints' asset directory?");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(ArrayList<Throwable> arrayList, boolean z11, float f11) {
        boolean z12;
        float f12;
        MFEFoundationMatchStatus mFEFoundationMatchStatusG = MFEFoundationMatchStatus.Unavailable;
        boolean zF = false;
        if (this.f21006h == null) {
            q qVar = this.f20999a.get();
            if (qVar != null) {
                qVar.onMakeupApplied(false, arrayList, this.f21005g, this.f21004f, null, mFEFoundationMatchStatusG, z11);
            }
            return false;
        }
        MFEDebugInfo mFEDebugInfo = new MFEDebugInfo(f20990r);
        com.modiface.mfecommon.utils.q qVar2 = new com.modiface.mfecommon.utils.q();
        MFEImage image = this.f21006h.f21117a.getImage();
        MFEGLFramebuffer mFEGLFramebuffer = this.f21004f;
        if (mFEGLFramebuffer == null || mFEGLFramebuffer.hasError()) {
            MFEGLFramebuffer mFEGLFramebuffer2 = this.f21004f;
            if (mFEGLFramebuffer2 != null) {
                mFEGLFramebuffer2.close();
            }
            this.f21004f = new MFEGLFramebuffer(f20997y);
        }
        if (!this.f21004f.hasError()) {
            this.f21004f.generateEmptyWithSize(image.getWidth(), image.getHeight());
        }
        if (this.f21004f.hasError() || !this.f21004f.isValid()) {
            arrayList.addAll(this.f21004f.getAndClearErrors());
            if (!this.f21004f.isValid()) {
                arrayList.add(new Throwable("after render framebuffer is invalid"));
            }
            this.f21004f.close();
            this.f21004f = null;
            z12 = false;
        } else {
            z12 = true;
        }
        MFEGLFramebuffer mFEGLFramebuffer3 = this.f21005g;
        if (mFEGLFramebuffer3 == null || mFEGLFramebuffer3.hasError()) {
            MFEGLFramebuffer mFEGLFramebuffer4 = this.f21005g;
            if (mFEGLFramebuffer4 != null) {
                mFEGLFramebuffer4.close();
            }
            this.f21005g = new MFEGLFramebuffer(f20998z);
        }
        if (!this.f21005g.hasError()) {
            this.f21005g.generateEmptyWithSize(image.getWidth(), image.getHeight());
        }
        if (this.f21005g.hasError() || !this.f21005g.isValid()) {
            arrayList.addAll(this.f21005g.getAndClearErrors());
            if (!this.f21005g.isValid()) {
                arrayList.add(new Throwable("before render framebuffer is invalid"));
            }
            this.f21005g.close();
            this.f21005g = null;
            z12 = false;
        }
        MFESharedGLTexture texture = image.getTexture();
        if (texture.isDeleted()) {
            texture.init(image.getBitmap());
        }
        mFEDebugInfo.addDetailedDebugInfo("initialize buffer time (ms)", qVar2.d());
        qVar2.c();
        if (z12 && this.f21003e.j()) {
            p pVar = this.f21008j.get();
            MFENativeError mFENativeError = new MFENativeError();
            if (!pVar.f21050b) {
                pVar.f21050b = this.f21003e.d(pVar.f21049a, this.f21012n, mFENativeError.getNativeState());
            }
            Throwable nativeError = mFENativeError.getNativeError();
            if (nativeError != null) {
                arrayList.add(nativeError);
            }
            MFENativeError mFENativeError2 = new MFENativeError();
            zF = this.f21003e.f(this.f21004f, this.f21005g, texture.getTextureId(), null, this.f21007i.get(), f11, mFEDebugInfo, mFENativeError2.getNativeState());
            Throwable nativeError2 = mFENativeError2.getNativeError();
            if (nativeError2 != null) {
                arrayList.add(nativeError2);
            }
            if (zF) {
                synchronized (this.f21010l) {
                    f12 = this.f21009k;
                }
                mFEFoundationMatchStatusG = this.f21003e.g(f12, mFEDebugInfo);
            }
        } else if (z12) {
            arrayList.add(new Throwable("invalid native state to apply makeup"));
        }
        boolean z13 = zF;
        mFEDebugInfo.addSimpleDebugInfo("makeup applied", z13);
        mFEDebugInfo.addSimpleDebugInfo("total apply makeup time (ms)", qVar2.d());
        this.f21012n.addSubDebugInfo(mFEDebugInfo);
        q qVar3 = this.f20999a.get();
        if (qVar3 != null) {
            qVar3.onMakeupApplied(z13, arrayList, this.f21005g, this.f21004f, this.f21006h.f21117a, mFEFoundationMatchStatusG, z11);
        }
        return z13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f11) {
        if (this.f21000b.get()) {
            return;
        }
        a(new ArrayList<>(), true, f11);
    }
}
