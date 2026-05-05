package u0;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Pair;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.view.AbstractC1396f0;
import b1.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Camera2CameraInfoImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class y0 implements i1.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f74843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v0.b0 f74844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a1.h f74845c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private x f74847e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final j1.s<b1.t> f74852j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i1.d2 f74854l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final i1.c1 f74855m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final v0.o0 f74856n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final m1.k f74857o;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f74846d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j1.s<Integer> f74848f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private j1.s<Integer> f74849g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private j1.s<Integer> f74850h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j1.s<b1.c2> f74851i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<Pair<i1.l, Executor>> f74853k = null;

    public y0(String str, v0.o0 o0Var, m1.k kVar) throws CameraAccessExceptionCompat {
        String str2 = (String) n7.g.g(str);
        this.f74843a = str2;
        this.f74856n = o0Var;
        v0.b0 b0VarC = o0Var.c(str2);
        this.f74844b = b0VarC;
        this.f74845c = new a1.h(this);
        i1.d2 d2VarA = androidx.camera.camera2.internal.compat.quirk.a.a(str, b0VarC);
        this.f74854l = d2VarA;
        this.f74855m = new l2(str, d2VarA);
        this.f74852j = new j1.s<>(b1.t.a(t.b.CLOSED));
        this.f74857o = kVar;
    }

    private void y() {
        z();
    }

    private void z() {
        String str;
        int iV = v();
        if (iV == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (iV == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (iV == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (iV == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (iV != 4) {
            str = "Unknown value: " + iV;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        b1.y0.e("Camera2CameraInfo", "Device Level: " + str);
    }

    void A(AbstractC1396f0<b1.t> abstractC1396f0) {
        this.f74852j.t(abstractC1396f0);
    }

    @Override // i1.d0
    public Set<Integer> a() {
        int[] iArrD = this.f74844b.e().d();
        if (iArrD == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (int i11 : iArrD) {
            hashSet.add(Integer.valueOf(i11));
        }
        return hashSet;
    }

    @Override // i1.d0
    public Set<b1.f0> b() {
        return w0.e.a(this.f74844b).c();
    }

    @Override // b1.p
    public AbstractC1396f0<b1.t> c() {
        return this.f74852j;
    }

    @Override // b1.p
    public int d() {
        return r(0);
    }

    @Override // i1.d0
    public void e(i1.l lVar) {
        synchronized (this.f74846d) {
            try {
                x xVar = this.f74847e;
                if (xVar != null) {
                    xVar.U(lVar);
                    return;
                }
                List<Pair<i1.l, Executor>> list = this.f74853k;
                if (list == null) {
                    return;
                }
                Iterator<Pair<i1.l, Executor>> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().first == lVar) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // i1.d0
    public String f() {
        return this.f74843a;
    }

    @Override // i1.d0
    public Rect g() {
        Rect rect = (Rect) this.f74844b.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        return ("robolectric".equals(Build.FINGERPRINT) && rect == null) ? new Rect(0, 0, 4000, 3000) : (Rect) n7.g.g(rect);
    }

    @Override // b1.p
    public int h() {
        Integer num = (Integer) this.f74844b.a(CameraCharacteristics.LENS_FACING);
        n7.g.b(num != null, "Unable to get the lens facing of the camera.");
        return g4.a(num.intValue());
    }

    @Override // i1.d0
    public List<Size> i(int i11) {
        Size[] sizeArrA = this.f74844b.e().a(i11);
        return sizeArrA != null ? Arrays.asList(sizeArrA) : Collections.EMPTY_LIST;
    }

    @Override // i1.d0
    public Object j() {
        return this.f74844b.j();
    }

    @Override // i1.d0
    public i1.d2 k() {
        return this.f74854l;
    }

    @Override // i1.d0
    public List<Size> l(int i11) {
        Size[] sizeArrF = this.f74844b.e().f(i11);
        return sizeArrF != null ? Arrays.asList(sizeArrF) : Collections.EMPTY_LIST;
    }

    @Override // i1.d0
    public void m(Executor executor, i1.l lVar) {
        synchronized (this.f74846d) {
            try {
                x xVar = this.f74847e;
                if (xVar != null) {
                    xVar.u(executor, lVar);
                    return;
                }
                if (this.f74853k == null) {
                    this.f74853k = new ArrayList();
                }
                this.f74853k.add(new Pair<>(lVar, executor));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // i1.d0
    public Set<Integer> n() {
        HashSet hashSet = new HashSet();
        int[] iArr = (int[]) this.f74844b.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i11 : iArr) {
                hashSet.add(Integer.valueOf(i11));
            }
        }
        return hashSet;
    }

    @Override // b1.p
    public String q() {
        return v() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // b1.p
    public int r(int i11) {
        return j1.c.a(j1.c.b(i11), u(), 1 == h());
    }

    public a1.h s() {
        return this.f74845c;
    }

    public v0.b0 t() {
        return this.f74844b;
    }

    int u() {
        Integer num = (Integer) this.f74844b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        n7.g.g(num);
        return num.intValue();
    }

    int v() {
        Integer num = (Integer) this.f74844b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        n7.g.g(num);
        return num.intValue();
    }

    public boolean w() {
        return i4.b(this.f74844b);
    }

    void x(x xVar) {
        synchronized (this.f74846d) {
            try {
                this.f74847e = xVar;
                j1.s<b1.c2> sVar = this.f74851i;
                if (sVar != null) {
                    sVar.t(xVar.K().d());
                }
                j1.s<Integer> sVar2 = this.f74848f;
                if (sVar2 != null) {
                    sVar2.t(this.f74847e.I().d());
                }
                j1.s<Integer> sVar3 = this.f74849g;
                if (sVar3 != null) {
                    sVar3.t(this.f74847e.I().e());
                }
                j1.s<Integer> sVar4 = this.f74850h;
                if (sVar4 != null) {
                    sVar4.t(this.f74847e.A().c());
                }
                List<Pair<i1.l, Executor>> list = this.f74853k;
                if (list != null) {
                    for (Pair<i1.l, Executor> pair : list) {
                        this.f74847e.u((Executor) pair.second, (i1.l) pair.first);
                    }
                    this.f74853k = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        y();
    }
}
