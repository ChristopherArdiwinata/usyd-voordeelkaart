package t1;

import android.opengl.EGLSurface;

/* JADX INFO: compiled from: AutoValue_OutputSurface.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EGLSurface f70331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f70332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f70333c;

    c(EGLSurface eGLSurface, int i11, int i12) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.f70331a = eGLSurface;
        this.f70332b = i11;
        this.f70333c = i12;
    }

    @Override // t1.g
    public EGLSurface a() {
        return this.f70331a;
    }

    @Override // t1.g
    public int b() {
        return this.f70333c;
    }

    @Override // t1.g
    public int c() {
        return this.f70332b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f70331a.equals(gVar.a()) && this.f70332b == gVar.c() && this.f70333c == gVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f70331a.hashCode() ^ 1000003) * 1000003) ^ this.f70332b) * 1000003) ^ this.f70333c;
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.f70331a + ", width=" + this.f70332b + ", height=" + this.f70333c + "}";
    }
}
