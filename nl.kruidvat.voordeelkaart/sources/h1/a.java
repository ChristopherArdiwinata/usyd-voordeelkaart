package h1;

import android.graphics.Bitmap;
import h1.j;

/* JADX INFO: compiled from: AutoValue_Bitmap2JpegBytes_In.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r1.b0<Bitmap> f33429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33430b;

    a(r1.b0<Bitmap> b0Var, int i11) {
        if (b0Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.f33429a = b0Var;
        this.f33430b = i11;
    }

    @Override // h1.j.b
    int a() {
        return this.f33430b;
    }

    @Override // h1.j.b
    r1.b0<Bitmap> b() {
        return this.f33429a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j.b) {
            j.b bVar = (j.b) obj;
            if (this.f33429a.equals(bVar.b()) && this.f33430b == bVar.a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f33429a.hashCode() ^ 1000003) * 1000003) ^ this.f33430b;
    }

    public String toString() {
        return "In{packet=" + this.f33429a + ", jpegQuality=" + this.f33430b + "}";
    }
}
