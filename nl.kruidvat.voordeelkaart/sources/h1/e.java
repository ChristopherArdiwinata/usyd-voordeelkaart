package h1;

import b1.p0;
import h1.f0;

/* JADX INFO: compiled from: AutoValue_JpegBytes2Disk_In.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends f0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r1.b0<byte[]> f33454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.h f33455b;

    e(r1.b0<byte[]> b0Var, p0.h hVar) {
        if (b0Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.f33454a = b0Var;
        throw new NullPointerException("Null outputFileOptions");
    }

    @Override // h1.f0.a
    p0.h a() {
        return this.f33455b;
    }

    @Override // h1.f0.a
    r1.b0<byte[]> b() {
        return this.f33454a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0.a) {
            f0.a aVar = (f0.a) obj;
            if (this.f33454a.equals(aVar.b()) && this.f33455b.equals(aVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f33454a.hashCode() ^ 1000003) * 1000003) ^ this.f33455b.hashCode();
    }

    public String toString() {
        return "In{packet=" + this.f33454a + ", outputFileOptions=" + this.f33455b + "}";
    }
}
