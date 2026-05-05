package a2;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.view.InterfaceC1417x;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.m0;
import b1.a2;
import b1.m1;
import b1.p;
import b1.x0;
import e1.ResolvedFeatureGroup;
import i1.d0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: LifecycleCamera.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC1417x, b1.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LifecycleOwner f498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CameraUseCaseAdapter f499c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f497a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f500d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f501e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f502f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private m1 f503g = null;

    c(LifecycleOwner lifecycleOwner, CameraUseCaseAdapter cameraUseCaseAdapter) {
        this.f498b = lifecycleOwner;
        this.f499c = cameraUseCaseAdapter;
        if (lifecycleOwner.getLifecycle().getState().b(Lifecycle.State.STARTED)) {
            cameraUseCaseAdapter.v();
        } else {
            cameraUseCaseAdapter.G();
        }
        lifecycleOwner.getLifecycle().a(this);
    }

    public static /* synthetic */ void e(ResolvedFeatureGroup resolvedFeatureGroup, m1 m1Var) {
        HashSet hashSet = new HashSet();
        if (resolvedFeatureGroup != null) {
            hashSet.addAll(resolvedFeatureGroup.a());
        }
        m1Var.d().accept(hashSet);
    }

    @Override // b1.i
    public p b() {
        return this.f499c.b();
    }

    void n(final m1 m1Var) throws CameraUseCaseAdapter.CameraException {
        synchronized (this.f497a) {
            try {
                if (this.f503g == null) {
                    this.f503g = m1Var;
                } else if (m1Var.getIsLegacy()) {
                    if (!this.f503g.getIsLegacy()) {
                        throw new IllegalStateException("Cannot bind use cases when a SessionConfig is already bound to this LifecycleOwner. Please unbind first");
                    }
                    ArrayList arrayList = new ArrayList(this.f503g.k());
                    arrayList.addAll(m1Var.k());
                    this.f503g = new x0(arrayList, m1Var.getViewPort(), m1Var.c());
                } else {
                    if (this.f503g.getIsLegacy()) {
                        throw new IllegalStateException("Cannot bind the SessionConfig when use cases are bound to this LifecycleOwner already. Please unbind first");
                    }
                    this.f503g = m1Var;
                    CameraUseCaseAdapter cameraUseCaseAdapter = this.f499c;
                    cameraUseCaseAdapter.e0(cameraUseCaseAdapter.N());
                }
                this.f499c.l0(m1Var.getViewPort());
                this.f499c.h0(m1Var.c());
                this.f499c.k0(m1Var.getSessionType());
                this.f499c.j0(m1Var.f());
                final ResolvedFeatureGroup resolvedFeatureGroupB = ResolvedFeatureGroup.b(m1Var, (d0) b());
                m1Var.getFeatureSelectionListenerExecutor().execute(new Runnable() { // from class: a2.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.e(resolvedFeatureGroupB, m1Var);
                    }
                });
                this.f499c.g(m1Var.k(), resolvedFeatureGroupB);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @m0(Lifecycle.a.ON_DESTROY)
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        synchronized (this.f497a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f499c;
            cameraUseCaseAdapter.e0(cameraUseCaseAdapter.N());
        }
    }

    @m0(Lifecycle.a.ON_PAUSE)
    public void onPause(LifecycleOwner lifecycleOwner) {
        this.f499c.j(false);
    }

    @m0(Lifecycle.a.ON_RESUME)
    public void onResume(LifecycleOwner lifecycleOwner) {
        this.f499c.j(true);
    }

    @m0(Lifecycle.a.ON_START)
    public void onStart(LifecycleOwner lifecycleOwner) {
        synchronized (this.f497a) {
            try {
                if (!this.f501e && !this.f502f) {
                    this.f499c.v();
                    this.f500d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @m0(Lifecycle.a.ON_STOP)
    public void onStop(LifecycleOwner lifecycleOwner) {
        synchronized (this.f497a) {
            try {
                if (!this.f501e && !this.f502f) {
                    this.f499c.G();
                    this.f500d = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public CameraUseCaseAdapter s() {
        return this.f499c;
    }

    public LifecycleOwner t() {
        LifecycleOwner lifecycleOwner;
        synchronized (this.f497a) {
            lifecycleOwner = this.f498b;
        }
        return lifecycleOwner;
    }

    public List<a2> u() {
        List<a2> listUnmodifiableList;
        synchronized (this.f497a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f499c.N());
        }
        return listUnmodifiableList;
    }

    public boolean v(a2 a2Var) {
        boolean zContains;
        synchronized (this.f497a) {
            zContains = this.f499c.N().contains(a2Var);
        }
        return zContains;
    }

    boolean w() {
        boolean zM;
        synchronized (this.f497a) {
            m1 m1Var = this.f503g;
            zM = m1Var == null ? false : m1Var.getIsLegacy();
        }
        return zM;
    }

    public void x() {
        synchronized (this.f497a) {
            try {
                if (this.f501e) {
                    return;
                }
                onStop(this.f498b);
                this.f501e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    void y() {
        synchronized (this.f497a) {
            CameraUseCaseAdapter cameraUseCaseAdapter = this.f499c;
            cameraUseCaseAdapter.e0(cameraUseCaseAdapter.N());
            this.f503g = null;
        }
    }

    public void z() {
        synchronized (this.f497a) {
            try {
                if (this.f501e) {
                    this.f501e = false;
                    if (this.f498b.getLifecycle().getState().b(Lifecycle.State.STARTED)) {
                        onStart(this.f498b);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
