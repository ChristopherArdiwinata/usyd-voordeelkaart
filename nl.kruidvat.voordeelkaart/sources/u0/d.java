package u0;

import android.util.Size;
import androidx.camera.core.impl.e0;
import java.util.List;
import u0.t0;

/* JADX INFO: compiled from: AutoValue_Camera2CameraImpl_UseCaseInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends t0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f74321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f74322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.camera.core.impl.w f74323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.camera.core.impl.d0<?> f74324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f74325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.camera.core.impl.x f74326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<e0.b> f74327g;

    d(String str, Class<?> cls, androidx.camera.core.impl.w wVar, androidx.camera.core.impl.d0<?> d0Var, Size size, androidx.camera.core.impl.x xVar, List<e0.b> list) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.f74321a = str;
        if (cls == null) {
            throw new NullPointerException("Null useCaseType");
        }
        this.f74322b = cls;
        if (wVar == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.f74323c = wVar;
        if (d0Var == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.f74324d = d0Var;
        this.f74325e = size;
        this.f74326f = xVar;
        this.f74327g = list;
    }

    @Override // u0.t0.k
    List<e0.b> c() {
        return this.f74327g;
    }

    @Override // u0.t0.k
    androidx.camera.core.impl.w d() {
        return this.f74323c;
    }

    @Override // u0.t0.k
    androidx.camera.core.impl.x e() {
        return this.f74326f;
    }

    public boolean equals(Object obj) {
        Size size;
        androidx.camera.core.impl.x xVar;
        List<e0.b> list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof t0.k) {
            t0.k kVar = (t0.k) obj;
            if (this.f74321a.equals(kVar.h()) && this.f74322b.equals(kVar.i()) && this.f74323c.equals(kVar.d()) && this.f74324d.equals(kVar.g()) && ((size = this.f74325e) != null ? size.equals(kVar.f()) : kVar.f() == null) && ((xVar = this.f74326f) != null ? xVar.equals(kVar.e()) : kVar.e() == null) && ((list = this.f74327g) != null ? list.equals(kVar.c()) : kVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // u0.t0.k
    Size f() {
        return this.f74325e;
    }

    @Override // u0.t0.k
    androidx.camera.core.impl.d0<?> g() {
        return this.f74324d;
    }

    @Override // u0.t0.k
    String h() {
        return this.f74321a;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f74321a.hashCode() ^ 1000003) * 1000003) ^ this.f74322b.hashCode()) * 1000003) ^ this.f74323c.hashCode()) * 1000003) ^ this.f74324d.hashCode()) * 1000003;
        Size size = this.f74325e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        androidx.camera.core.impl.x xVar = this.f74326f;
        int iHashCode3 = (iHashCode2 ^ (xVar == null ? 0 : xVar.hashCode())) * 1000003;
        List<e0.b> list = this.f74327g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // u0.t0.k
    Class<?> i() {
        return this.f74322b;
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.f74321a + ", useCaseType=" + this.f74322b + ", sessionConfig=" + this.f74323c + ", useCaseConfig=" + this.f74324d + ", surfaceResolution=" + this.f74325e + ", streamSpec=" + this.f74326f + ", captureTypes=" + this.f74327g + "}";
    }
}
