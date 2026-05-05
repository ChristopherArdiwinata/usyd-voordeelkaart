package a2;

import a2.h;
import android.content.Context;
import androidx.view.LifecycleOwner;
import b1.a2;
import b1.b0;
import b1.c0;
import b1.e0;
import b1.m1;
import b1.o;
import b1.p;
import b1.r;
import b1.x0;
import com.adyen.threeds2.R;
import i1.a0;
import i1.d0;
import i1.d1;
import i1.z;
import j1.v;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t0;
import l1.n;
import l30.j0;
import z30.l;

/* JADX INFO: compiled from: LifecycleCameraProviderImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\b\u0002\u0010#\u001a\u00020\"H\u0000¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001fH\u0017¢\u0006\u0004\b&\u0010\u0003J7\u0010*\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0016\u0010)\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010(0'\"\u0004\u0018\u00010(H\u0017¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R*\u00109\u001a\u0004\u0018\u0001018\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b2\u00103\u0012\u0004\b8\u0010\u0003\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b:\u0010;R$\u0010?\u001a\u0010\u0012\f\u0012\n =*\u0004\u0018\u00010\u001c0\u001c0\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b>\u0010;R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR*\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bH\u0010I\u0012\u0004\bN\u0010\u0003\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR \u0010T\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020Q0O8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bR\u0010SR$\u0010Z\u001a\u0012\u0012\u0004\u0012\u00020V0Uj\b\u0012\u0004\u0012\u00020V`W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\"\u0010a\u001a\u00020[8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b.\u0010^\"\u0004\b_\u0010`R$\u0010b\u001a\u00020[2\u0006\u0010b\u001a\u00020[8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bc\u0010^\"\u0004\bd\u0010`¨\u0006e"}, d2 = {"La2/g;", "", "<init>", "()V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lb1/s;", "primaryCameraSelector", "secondaryCameraSelector", "Lb1/e0;", "primaryCompositionSettings", "secondaryCompositionSettings", "Lb1/m1;", "sessionConfig", "Lb1/i;", "o", "(Landroidx/lifecycle/LifecycleOwner;Lb1/s;Lb1/s;Lb1/e0;Lb1/e0;Lb1/m1;)Lb1/i;", "cameraSelector", "Lb1/p;", "cameraInfo", "Landroidx/camera/core/impl/f;", "r", "(Lb1/s;Lb1/p;)Landroidx/camera/core/impl/f;", "Landroid/content/Context;", "context", "Lb1/c0;", "cameraXConfig", "Lcom/google/common/util/concurrent/f;", "Ljava/lang/Void;", "v", "(Landroid/content/Context;Lb1/c0;)Lcom/google/common/util/concurrent/f;", "Ll30/j0;", "q", "(Lb1/c0;)V", "", "clearConfigProvider", "C", "(Z)Lcom/google/common/util/concurrent/f;", "E", "", "Lb1/a2;", "useCases", "n", "(Landroidx/lifecycle/LifecycleOwner;Lb1/s;[Lb1/a2;)Lb1/i;", "s", "(Lb1/s;)Lb1/p;", "a", "Ljava/lang/Object;", "lock", "Lb1/c0$b;", "b", "Lb1/c0$b;", "u", "()Lb1/c0$b;", "z", "(Lb1/c0$b;)V", "getCameraXConfigProvider$camera_lifecycle_release$annotations", "cameraXConfigProvider", "c", "Lcom/google/common/util/concurrent/f;", "cameraXInitializeFuture", "kotlin.jvm.PlatformType", "d", "cameraXShutdownFuture", "La2/h;", "e", "La2/h;", "lifecycleCameraRepository", "Lb1/b0;", "f", "Lb1/b0;", "cameraX", "g", "Landroid/content/Context;", "getContext$camera_lifecycle_release", "()Landroid/content/Context;", "B", "(Landroid/content/Context;)V", "getContext$camera_lifecycle_release$annotations", "", "Lb1/o;", "Li1/d;", "h", "Ljava/util/Map;", "cameraInfoMap", "Ljava/util/HashSet;", "La2/h$a;", "Lkotlin/collections/HashSet;", "i", "Ljava/util/HashSet;", "lifecycleCameraKeys", "", "j", "I", "()I", "A", "(I)V", "configImplType", "cameraOperatingMode", "t", "y", "camera-lifecycle_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private c0.b cameraXConfigProvider;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private com.google.common.util.concurrent.f<Void> cameraXInitializeFuture;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private com.google.common.util.concurrent.f<Void> cameraXShutdownFuture;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final h lifecycleCameraRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b0 cameraX;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Context context;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Map<o, i1.d> cameraInfoMap;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final HashSet<h.a> lifecycleCameraKeys;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int configImplType;

    /* JADX INFO: compiled from: LifecycleCameraProviderImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements c0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c0 f517a;

        a(c0 c0Var) {
            this.f517a = c0Var;
        }

        @Override // b1.c0.b
        public final c0 getCameraXConfig() {
            return this.f517a;
        }
    }

    /* JADX INFO: compiled from: LifecycleCameraProviderImpl.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"a2/g$b", "Ll1/c;", "Ljava/lang/Void;", "void", "Ll30/j0;", "c", "(Ljava/lang/Void;)V", "", "t", "b", "(Ljava/lang/Throwable;)V", "camera-lifecycle_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements l1.c<Void> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f520c;

        b(b0 b0Var, Context context) {
            this.f519b = b0Var;
            this.f520c = context;
        }

        @Override // l1.c
        public void b(Throwable t11) {
            s.i(t11, "t");
            g.this.C(false);
        }

        @Override // l1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Void r22) {
            g.this.cameraX = this.f519b;
            g.this.B(j1.e.a(this.f520c));
        }
    }

    public g() {
        com.google.common.util.concurrent.f<Void> fVarP = n.p(null);
        s.h(fVarP, "immediateFuture(...)");
        this.cameraXShutdownFuture = fVarP;
        h hVarC = h.c();
        s.h(hVarC, "getInstance(...)");
        this.lifecycleCameraRepository = hVarC;
        this.cameraInfoMap = new HashMap();
        this.lifecycleCameraKeys = new HashSet<>();
        this.configImplType = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(g gVar) {
        gVar.E();
        gVar.lifecycleCameraRepository.i(gVar.lifecycleCameraKeys);
    }

    private final b1.i o(LifecycleOwner lifecycleOwner, b1.s primaryCameraSelector, b1.s secondaryCameraSelector, e0 primaryCompositionSettings, e0 secondaryCompositionSettings, m1 sessionConfig) {
        i1.e0 e0Var;
        i1.d dVar;
        ka.a.c("CX:bindToLifecycle-internal");
        try {
            v.b();
            b0 b0Var = this.cameraX;
            s.f(b0Var);
            i1.e0 e0VarG = primaryCameraSelector.g(b0Var.h().m());
            s.h(e0VarG, "select(...)");
            e0VarG.r(true);
            p pVarS = s(primaryCameraSelector);
            s.g(pVarS, "null cannot be cast to non-null type androidx.camera.core.impl.AdapterCameraInfo");
            i1.d dVar2 = (i1.d) pVarS;
            if (secondaryCameraSelector != null) {
                b0 b0Var2 = this.cameraX;
                s.f(b0Var2);
                i1.e0 e0VarG2 = secondaryCameraSelector.g(b0Var2.h().m());
                e0VarG2.r(false);
                p pVarS2 = s(secondaryCameraSelector);
                s.g(pVarS2, "null cannot be cast to non-null type androidx.camera.core.impl.AdapterCameraInfo");
                e0Var = e0VarG2;
                dVar = (i1.d) pVarS2;
            } else {
                e0Var = null;
                dVar = null;
            }
            o oVarE = o.INSTANCE.e(dVar2, dVar);
            c cVarD = this.lifecycleCameraRepository.d(lifecycleOwner, oVarE);
            Collection<c> collectionF = this.lifecycleCameraRepository.f();
            for (a2 a2Var : sessionConfig.k()) {
                for (c cVar : collectionF) {
                    s.h(cVar, "next(...)");
                    c cVar2 = cVar;
                    if (cVar2.v(a2Var) && !s.e(cVar2.t(), lifecycleOwner)) {
                        t0 t0Var = t0.f45130a;
                        String str = String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{a2Var}, 1));
                        s.h(str, "format(...)");
                        throw new IllegalStateException(str);
                    }
                }
            }
            if (cVarD == null) {
                h hVar = this.lifecycleCameraRepository;
                b0 b0Var3 = this.cameraX;
                s.f(b0Var3);
                cVarD = hVar.b(lifecycleOwner, b0Var3.i().b(e0VarG, e0Var, dVar2, dVar, primaryCompositionSettings, secondaryCompositionSettings));
            }
            if (sessionConfig.k().isEmpty()) {
                s.f(cVarD);
            } else {
                h hVar2 = this.lifecycleCameraRepository;
                s.f(cVarD);
                b0 b0Var4 = this.cameraX;
                s.f(b0Var4);
                hVar2.a(cVarD, sessionConfig, b0Var4.g().f());
                this.lifecycleCameraKeys.add(h.a.a(lifecycleOwner, oVarE));
            }
            ka.a.f();
            return cVarD;
        } catch (Throwable th2) {
            ka.a.f();
            throw th2;
        }
    }

    static /* synthetic */ b1.i p(g gVar, LifecycleOwner lifecycleOwner, b1.s sVar, b1.s sVar2, e0 e0Var, e0 e0Var2, m1 m1Var, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            sVar2 = null;
        }
        b1.s sVar3 = sVar2;
        if ((i11 & 8) != 0) {
            e0Var = e0.f9397d;
        }
        e0 e0Var3 = e0Var;
        if ((i11 & 16) != 0) {
            e0Var2 = e0.f9397d;
        }
        return gVar.o(lifecycleOwner, sVar, sVar3, e0Var3, e0Var2, m1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.camera.core.impl.f r(b1.s cameraSelector, p cameraInfo) {
        Iterator<b1.n> it = cameraSelector.c().iterator();
        s.h(it, "iterator(...)");
        androidx.camera.core.impl.f fVar = null;
        while (it.hasNext()) {
            b1.n next = it.next();
            s.h(next, "next(...)");
            b1.n nVar = next;
            if (!s.e(nVar.a(), b1.n.f9481a)) {
                z zVarA = d1.a(nVar.a());
                Context context = this.context;
                s.f(context);
                androidx.camera.core.impl.f fVarA = zVarA.a(cameraInfo, context);
                if (fVarA == null) {
                    continue;
                } else {
                    if (fVar != null) {
                        throw new IllegalArgumentException("Cannot apply multiple extended camera configs at the same time.");
                    }
                    fVar = fVarA;
                }
            }
        }
        return fVar == null ? a0.a() : fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int t() {
        b0 b0Var = this.cameraX;
        if (b0Var == null) {
            return 0;
        }
        s.f(b0Var);
        return b0Var.g().f().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.google.common.util.concurrent.f w(b0 b0Var, Void r12) {
        return b0Var.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.google.common.util.concurrent.f x(l lVar, Object obj) {
        return (com.google.common.util.concurrent.f) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(int i11) {
        b0 b0Var = this.cameraX;
        if (b0Var == null) {
            return;
        }
        s.f(b0Var);
        b0Var.g().f().h(i11);
    }

    public void A(int i11) {
        this.configImplType = i11;
    }

    public final void B(Context context) {
        this.context = context;
    }

    public final com.google.common.util.concurrent.f<Void> C(boolean clearConfigProvider) {
        com.google.common.util.concurrent.f<Void> fVarP;
        v.f(new Runnable() { // from class: a2.d
            @Override // java.lang.Runnable
            public final void run() {
                g.D(this.f504a);
            }
        });
        b0 b0Var = this.cameraX;
        if (b0Var != null) {
            s.f(b0Var);
            fVarP = b0Var.q();
        } else {
            fVarP = n.p(null);
        }
        s.f(fVarP);
        synchronized (this.lock) {
            if (clearConfigProvider) {
                try {
                    this.cameraXConfigProvider = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.cameraXInitializeFuture = null;
            this.cameraXShutdownFuture = fVarP;
            this.cameraInfoMap.clear();
            this.lifecycleCameraKeys.clear();
            j0 j0Var = j0.f45804a;
        }
        this.cameraX = null;
        this.context = null;
        return fVarP;
    }

    public void E() {
        ka.a.c("CX:unbindAll");
        try {
            v.b();
            y(0);
            this.lifecycleCameraRepository.m(this.lifecycleCameraKeys);
            j0 j0Var = j0.f45804a;
        } finally {
            ka.a.f();
        }
    }

    @Override // b1.r
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getConfigImplType() {
        return this.configImplType;
    }

    public b1.i n(LifecycleOwner lifecycleOwner, b1.s cameraSelector, a2... useCases) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(cameraSelector, "cameraSelector");
        s.i(useCases, "useCases");
        ka.a.c("CX:bindToLifecycle");
        try {
            if (t() == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
            }
            y(1);
            b1.i iVarP = p(this, lifecycleOwner, cameraSelector, null, null, null, new x0(kotlin.collections.n.g0(useCases), null, null, 6, null), 28, null);
            ka.a.f();
            return iVarP;
        } catch (Throwable th2) {
            ka.a.f();
            throw th2;
        }
    }

    public final void q(c0 cameraXConfig) {
        s.i(cameraXConfig, "cameraXConfig");
        ka.a.c("CX:configureInstanceInternal");
        try {
            synchronized (this.lock) {
                n7.g.g(cameraXConfig);
                n7.g.j(getCameraXConfigProvider() == null, "CameraX has already been configured. To use a different configuration, shutdown() must be called.");
                z(new a(cameraXConfig));
                j0 j0Var = j0.f45804a;
            }
        } finally {
            ka.a.f();
        }
    }

    public p s(b1.s cameraSelector) {
        Object dVar;
        s.i(cameraSelector, "cameraSelector");
        ka.a.c("CX:getCameraInfo");
        try {
            b0 b0Var = this.cameraX;
            s.f(b0Var);
            d0 d0VarM = cameraSelector.g(b0Var.h().m()).m();
            s.h(d0VarM, "getCameraInfoInternal(...)");
            androidx.camera.core.impl.f fVarR = r(cameraSelector, d0VarM);
            o.Companion companion = o.INSTANCE;
            String strF = d0VarM.f();
            s.h(strF, "getCameraId(...)");
            o oVarB = companion.b(strF, null, fVarR.a0());
            synchronized (this.lock) {
                try {
                    dVar = this.cameraInfoMap.get(oVarB);
                    if (dVar == null) {
                        dVar = new i1.d(d0VarM, fVarR);
                        this.cameraInfoMap.put(oVarB, dVar);
                    }
                    j0 j0Var = j0.f45804a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return (i1.d) dVar;
        } finally {
            ka.a.f();
        }
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final c0.b getCameraXConfigProvider() {
        return this.cameraXConfigProvider;
    }

    public final com.google.common.util.concurrent.f<Void> v(Context context, c0 cameraXConfig) {
        s.i(context, "context");
        synchronized (this.lock) {
            com.google.common.util.concurrent.f<Void> fVar = this.cameraXInitializeFuture;
            if (fVar != null) {
                s.g(fVar, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<java.lang.Void>");
                return fVar;
            }
            if (cameraXConfig != null) {
                q(cameraXConfig);
            }
            final b0 b0Var = new b0(context, this.cameraXConfigProvider);
            A(b0Var.j());
            l1.d dVarA = l1.d.a(this.cameraXShutdownFuture);
            final l lVar = new l() { // from class: a2.e
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return g.w(b0Var, (Void) obj);
                }
            };
            l1.d dVarE = dVarA.e(new l1.a() { // from class: a2.f
                @Override // l1.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    return g.x(lVar, obj);
                }
            }, k1.a.a());
            s.h(dVarE, "transformAsync(...)");
            this.cameraXInitializeFuture = dVarE;
            n.j(dVarE, new b(b0Var, context), k1.a.a());
            com.google.common.util.concurrent.f<Void> fVarS = n.s(dVarE);
            s.h(fVarS, "nonCancellationPropagating(...)");
            return fVarS;
        }
    }

    public final void z(c0.b bVar) {
        this.cameraXConfigProvider = bVar;
    }
}
