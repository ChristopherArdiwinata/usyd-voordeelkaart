package w0;

import android.view.Surface;
import java.util.Objects;
import w0.i;

/* JADX INFO: compiled from: OutputConfigurationCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class n implements i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f82153a;

    n(Object obj) {
        this.f82153a = obj;
    }

    @Override // w0.i.a
    public void b(Surface surface) {
        n7.g.h(surface, "Surface must not be null");
        if (getSurface() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!i()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    public boolean equals(Object obj) {
        if (obj instanceof n) {
            return Objects.equals(this.f82153a, ((n) obj).f82153a);
        }
        return false;
    }

    @Override // w0.i.a
    public Surface getSurface() {
        throw null;
    }

    public int hashCode() {
        return this.f82153a.hashCode();
    }

    boolean i() {
        throw null;
    }

    @Override // w0.i.a
    public void a(long j11) {
    }

    @Override // w0.i.a
    public void g(int i11) {
    }
}
