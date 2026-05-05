package b1;

import android.os.Handler;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.k;
import i1.b0;
import i1.c0;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraXConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements m1.n<b0> {
    static final k.a<c0.a> Q = k.a.a("camerax.core.appConfig.cameraFactoryProvider", c0.a.class);
    static final k.a<b0.a> R = k.a.a("camerax.core.appConfig.deviceSurfaceManagerProvider", b0.a.class);
    static final k.a<e0.c> S = k.a.a("camerax.core.appConfig.useCaseConfigFactoryProvider", e0.c.class);
    static final k.a<Executor> T = k.a.a("camerax.core.appConfig.cameraExecutor", Executor.class);
    static final k.a<Handler> U = k.a.a("camerax.core.appConfig.schedulerHandler", Handler.class);
    static final k.a<Integer> V;
    static final k.a<s> W;
    static final k.a<Long> X;
    static final k.a<i1> Y;
    static final k.a<i1.a2> Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    static final k.a<Integer> f9380a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    static final k.a<Boolean> f9381b0;
    private final androidx.camera.core.impl.t P;

    /* JADX INFO: compiled from: CameraXConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.core.impl.s f9382a;

        public a() {
            this(androidx.camera.core.impl.s.k0());
        }

        public c0 a() {
            return new c0(androidx.camera.core.impl.t.j0(this.f9382a));
        }

        public androidx.camera.core.impl.r b() {
            return this.f9382a;
        }

        public a c(c0.a aVar) {
            b().t(c0.Q, aVar);
            return this;
        }

        public a d(int i11) {
            b().t(c0.f9380a0, Integer.valueOf(i11));
            return this;
        }

        public a e(b0.a aVar) {
            b().t(c0.R, aVar);
            return this;
        }

        public a f(boolean z11) {
            b().t(c0.f9381b0, Boolean.valueOf(z11));
            return this;
        }

        public a g(Class<b0> cls) {
            b().t(m1.n.N, cls);
            if (b().g(m1.n.M, null) == null) {
                h(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a h(String str) {
            b().t(m1.n.M, str);
            return this;
        }

        public a i(e0.c cVar) {
            b().t(c0.S, cVar);
            return this;
        }

        private a(androidx.camera.core.impl.s sVar) {
            this.f9382a = sVar;
            Class cls = (Class) sVar.g(m1.n.N, null);
            if (cls == null || cls.equals(b0.class)) {
                g(b0.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: compiled from: CameraXConfig.java */
    public interface b {
        c0 getCameraXConfig();
    }

    static {
        Class cls = Integer.TYPE;
        V = k.a.a("camerax.core.appConfig.minimumLoggingLevel", cls);
        W = k.a.a("camerax.core.appConfig.availableCamerasLimiter", s.class);
        X = k.a.a("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE);
        Y = k.a.a("camerax.core.appConfig.cameraProviderInitRetryPolicy", i1.class);
        Z = k.a.a("camerax.core.appConfig.quirksSettings", i1.a2.class);
        f9380a0 = k.a.a("camerax.core.appConfig.configImplType", cls);
        f9381b0 = k.a.a("camerax.core.appConfig.repeatingStreamForced", Boolean.TYPE);
    }

    c0(androidx.camera.core.impl.t tVar) {
        this.P = tVar;
    }

    public s h0(s sVar) {
        return (s) this.P.g(W, sVar);
    }

    public Executor i0(Executor executor) {
        return (Executor) this.P.g(T, executor);
    }

    public c0.a j0(c0.a aVar) {
        return (c0.a) this.P.g(Q, aVar);
    }

    public long k0() {
        return ((Long) this.P.g(X, -1L)).longValue();
    }

    public i1 l0() {
        i1 i1Var = (i1) this.P.g(Y, i1.f9440b);
        Objects.requireNonNull(i1Var);
        return i1Var;
    }

    @Override // androidx.camera.core.impl.v
    public androidx.camera.core.impl.k m() {
        return this.P;
    }

    public int m0() {
        return ((Integer) this.P.g(f9380a0, -1)).intValue();
    }

    public b0.a n0(b0.a aVar) {
        return (b0.a) this.P.g(R, aVar);
    }

    public i1.a2 o0() {
        return (i1.a2) this.P.g(Z, null);
    }

    public Handler p0(Handler handler) {
        return (Handler) this.P.g(U, handler);
    }

    public e0.c q0(e0.c cVar) {
        return (e0.c) this.P.g(S, cVar);
    }

    public boolean r0() {
        return ((Boolean) this.P.g(f9381b0, Boolean.TRUE)).booleanValue();
    }
}
