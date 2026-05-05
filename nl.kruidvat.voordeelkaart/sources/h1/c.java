package h1;

import b1.p0;
import h1.y;

/* JADX INFO: compiled from: AutoValue_DngImage2Disk_In.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends y.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.o f33440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0.h f33442c;

    c(androidx.camera.core.o oVar, int i11, p0.h hVar) {
        if (oVar == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.f33440a = oVar;
        this.f33441b = i11;
        throw new NullPointerException("Null outputFileOptions");
    }

    @Override // h1.y.a
    androidx.camera.core.o a() {
        return this.f33440a;
    }

    @Override // h1.y.a
    p0.h b() {
        return this.f33442c;
    }

    @Override // h1.y.a
    int c() {
        return this.f33441b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y.a) {
            y.a aVar = (y.a) obj;
            if (this.f33440a.equals(aVar.a()) && this.f33441b == aVar.c() && this.f33442c.equals(aVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f33440a.hashCode() ^ 1000003) * 1000003) ^ this.f33441b) * 1000003) ^ this.f33442c.hashCode();
    }

    public String toString() {
        return "In{imageProxy=" + this.f33440a + ", rotationDegrees=" + this.f33441b + ", outputFileOptions=" + this.f33442c + "}";
    }
}
