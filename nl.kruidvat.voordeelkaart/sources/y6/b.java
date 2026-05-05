package y6;

import androidx.constraintlayout.motion.widget.o;
import r6.k;
import r6.m;
import r6.n;

/* JADX INFO: compiled from: StopLogic.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n f90042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f90043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f90044c;

    public b() {
        n nVar = new n();
        this.f90042a = nVar;
        this.f90044c = nVar;
    }

    @Override // androidx.constraintlayout.motion.widget.o
    public float a() {
        return this.f90044c.a();
    }

    public void b(float f11, float f12, float f13, float f14, float f15, float f16) {
        n nVar = this.f90042a;
        this.f90044c = nVar;
        nVar.d(f11, f12, f13, f14, f15, f16);
    }

    public boolean c() {
        return this.f90044c.b();
    }

    public void d(float f11, float f12, float f13, float f14, float f15, float f16, float f17, int i11) {
        if (this.f90043b == null) {
            this.f90043b = new k();
        }
        k kVar = this.f90043b;
        this.f90044c = kVar;
        kVar.d(f11, f12, f13, f14, f15, f16, f17, i11);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f11) {
        return this.f90044c.getInterpolation(f11);
    }
}
