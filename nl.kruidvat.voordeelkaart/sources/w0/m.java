package w0;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: compiled from: OutputConfigurationCompatApi33Impl.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends l {
    m(int i11, Surface surface) {
        this(new OutputConfiguration(i11, surface));
    }

    static m m(OutputConfiguration outputConfiguration) {
        return new m(outputConfiguration);
    }

    @Override // w0.n, w0.i.a
    public void a(long j11) {
        if (j11 == -1) {
            return;
        }
        ((OutputConfiguration) h()).setStreamUseCase(j11);
    }

    @Override // w0.k, w0.n, w0.i.a
    public /* bridge */ /* synthetic */ void b(Surface surface) {
        super.b(surface);
    }

    @Override // w0.l, w0.k, w0.j, w0.i.a
    public void c(long j11) {
        ((OutputConfiguration) h()).setDynamicRangeProfile(j11);
    }

    @Override // w0.l, w0.k, w0.j, w0.i.a
    public /* bridge */ /* synthetic */ void d(String str) {
        super.d(str);
    }

    @Override // w0.l, w0.k, w0.j, w0.i.a
    public /* bridge */ /* synthetic */ String e() {
        return super.e();
    }

    @Override // w0.n
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // w0.k, w0.j, w0.i.a
    public /* bridge */ /* synthetic */ void f() {
        super.f();
    }

    @Override // w0.n, w0.i.a
    public void g(int i11) {
        ((OutputConfiguration) h()).setMirrorMode(i11);
    }

    @Override // w0.j, w0.n, w0.i.a
    public /* bridge */ /* synthetic */ Surface getSurface() {
        return super.getSurface();
    }

    @Override // w0.l, w0.k, w0.j, w0.i.a
    public Object h() {
        n7.g.a(this.f82153a instanceof OutputConfiguration);
        return this.f82153a;
    }

    @Override // w0.n
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    m(Object obj) {
        super(obj);
    }
}
