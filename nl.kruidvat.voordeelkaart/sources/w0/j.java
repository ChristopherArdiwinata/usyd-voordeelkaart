package w0;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* JADX INFO: compiled from: OutputConfigurationCompatApi24Impl.java */
/* JADX INFO: loaded from: classes.dex */
class j extends n {

    /* JADX INFO: compiled from: OutputConfigurationCompatApi24Impl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final OutputConfiguration f82144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f82145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f82146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f82147d = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f82144a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f82144a, aVar.f82144a) && this.f82146c == aVar.f82146c && this.f82147d == aVar.f82147d && Objects.equals(this.f82145b, aVar.f82145b);
        }

        public int hashCode() {
            int iHashCode = this.f82144a.hashCode() ^ 31;
            int i11 = (this.f82146c ? 1 : 0) ^ ((iHashCode << 5) - iHashCode);
            int i12 = (i11 << 5) - i11;
            String str = this.f82145b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i12;
            return Long.hashCode(this.f82147d) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    j(int i11, Surface surface) {
        this(new a(new OutputConfiguration(i11, surface)));
    }

    static j j(OutputConfiguration outputConfiguration) {
        return new j(new a(outputConfiguration));
    }

    @Override // w0.i.a
    public void c(long j11) {
        ((a) this.f82153a).f82147d = j11;
    }

    @Override // w0.i.a
    public void d(String str) {
        ((a) this.f82153a).f82145b = str;
    }

    @Override // w0.i.a
    public String e() {
        return ((a) this.f82153a).f82145b;
    }

    @Override // w0.i.a
    public void f() {
        ((a) this.f82153a).f82146c = true;
    }

    @Override // w0.n, w0.i.a
    public Surface getSurface() {
        return ((OutputConfiguration) h()).getSurface();
    }

    @Override // w0.i.a
    public Object h() {
        n7.g.a(this.f82153a instanceof a);
        return ((a) this.f82153a).f82144a;
    }

    @Override // w0.n
    boolean i() {
        return ((a) this.f82153a).f82146c;
    }

    j(Object obj) {
        super(obj);
    }
}
