package w0;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* JADX INFO: compiled from: OutputConfigurationCompatApi28Impl.java */
/* JADX INFO: loaded from: classes.dex */
class l extends k {

    /* JADX INFO: compiled from: OutputConfigurationCompatApi28Impl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final OutputConfiguration f82151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f82152b = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f82151a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f82151a, aVar.f82151a) && this.f82152b == aVar.f82152b;
        }

        public int hashCode() {
            int iHashCode = this.f82151a.hashCode() ^ 31;
            return Long.hashCode(this.f82152b) ^ ((iHashCode << 5) - iHashCode);
        }
    }

    l(int i11, Surface surface) {
        this(new a(new OutputConfiguration(i11, surface)));
    }

    static l l(OutputConfiguration outputConfiguration) {
        return new l(new a(outputConfiguration));
    }

    @Override // w0.k, w0.j, w0.i.a
    public void c(long j11) {
        ((a) this.f82153a).f82152b = j11;
    }

    @Override // w0.k, w0.j, w0.i.a
    public void d(String str) {
        ((OutputConfiguration) h()).setPhysicalCameraId(str);
    }

    @Override // w0.k, w0.j, w0.i.a
    public String e() {
        return null;
    }

    @Override // w0.k, w0.j, w0.i.a
    public Object h() {
        n7.g.a(this.f82153a instanceof a);
        return ((a) this.f82153a).f82151a;
    }

    l(Object obj) {
        super(obj);
    }
}
