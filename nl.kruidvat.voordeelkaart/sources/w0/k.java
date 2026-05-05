package w0;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* JADX INFO: compiled from: OutputConfigurationCompatApi26Impl.java */
/* JADX INFO: loaded from: classes.dex */
class k extends j {

    /* JADX INFO: compiled from: OutputConfigurationCompatApi26Impl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final OutputConfiguration f82148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f82149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f82150c = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f82148a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f82148a, aVar.f82148a) && this.f82150c == aVar.f82150c && Objects.equals(this.f82149b, aVar.f82149b);
        }

        public int hashCode() {
            int iHashCode = this.f82148a.hashCode() ^ 31;
            int i11 = (iHashCode << 5) - iHashCode;
            String str = this.f82149b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i11;
            return Long.hashCode(this.f82150c) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    k(int i11, Surface surface) {
        this(new a(new OutputConfiguration(i11, surface)));
    }

    static k k(OutputConfiguration outputConfiguration) {
        return new k(new a(outputConfiguration));
    }

    @Override // w0.n, w0.i.a
    public void b(Surface surface) {
        ((OutputConfiguration) h()).addSurface(surface);
    }

    @Override // w0.j, w0.i.a
    public void c(long j11) {
        ((a) this.f82153a).f82150c = j11;
    }

    @Override // w0.j, w0.i.a
    public void d(String str) {
        ((a) this.f82153a).f82149b = str;
    }

    @Override // w0.j, w0.i.a
    public String e() {
        return ((a) this.f82153a).f82149b;
    }

    @Override // w0.j, w0.i.a
    public void f() {
        ((OutputConfiguration) h()).enableSurfaceSharing();
    }

    @Override // w0.j, w0.i.a
    public Object h() {
        n7.g.a(this.f82153a instanceof a);
        return ((a) this.f82153a).f82148a;
    }

    @Override // w0.j, w0.n
    final boolean i() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    k(Object obj) {
        super(obj);
    }
}
