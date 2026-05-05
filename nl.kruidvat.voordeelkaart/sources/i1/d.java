package i1;

import androidx.view.AbstractC1396f0;

/* JADX INFO: compiled from: AdapterCameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends e1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f35852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h2 f35853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f35855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.camera.core.impl.f f35856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AbstractC1396f0<b1.c2> f35857g;

    public d(d0 d0Var, androidx.camera.core.impl.f fVar) {
        super(d0Var);
        this.f35854d = false;
        this.f35855e = false;
        this.f35857g = null;
        this.f35852b = d0Var;
        this.f35856f = fVar;
        this.f35853c = fVar.H(null);
        w(fVar.T());
        v(fVar.b0());
    }

    public static float t(float f11, float f12, float f13) {
        if (f13 == f12) {
            return 0.0f;
        }
        if (f11 == f13) {
            return 1.0f;
        }
        if (f11 == f12) {
            return 0.0f;
        }
        float f14 = 1.0f / f12;
        return ((1.0f / f11) - f14) / ((1.0f / f13) - f14);
    }

    @Override // i1.e1, i1.d0
    public d0 getImplementation() {
        return this.f35852b;
    }

    public androidx.camera.core.impl.f s() {
        return this.f35856f;
    }

    public h2 u() {
        return this.f35853c;
    }

    public void v(boolean z11) {
        this.f35855e = z11;
    }

    public void w(boolean z11) {
        this.f35854d = z11;
    }
}
