package i1;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: AutoValue_OutputSurface.java */
/* JADX INFO: loaded from: classes.dex */
final class h extends x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Surface f35869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f35870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35871c;

    h(Surface surface, Size size, int i11) {
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.f35869a = surface;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f35870b = size;
        this.f35871c = i11;
    }

    @Override // i1.x1
    public int b() {
        return this.f35871c;
    }

    @Override // i1.x1
    public Size c() {
        return this.f35870b;
    }

    @Override // i1.x1
    public Surface d() {
        return this.f35869a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x1) {
            x1 x1Var = (x1) obj;
            if (this.f35869a.equals(x1Var.d()) && this.f35870b.equals(x1Var.c()) && this.f35871c == x1Var.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f35869a.hashCode() ^ 1000003) * 1000003) ^ this.f35870b.hashCode()) * 1000003) ^ this.f35871c;
    }

    public String toString() {
        return "OutputSurface{surface=" + this.f35869a + ", size=" + this.f35870b + ", imageFormat=" + this.f35871c + "}";
    }
}
