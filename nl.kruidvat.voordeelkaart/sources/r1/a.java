package r1;

import androidx.concurrent.futures.c;
import r1.t;

/* JADX INFO: compiled from: AutoValue_DefaultSurfaceProcessor_PendingSnapshot.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends t.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f64273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f64274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a<Void> f64275c;

    a(int i11, int i12, c.a<Void> aVar) {
        this.f64273a = i11;
        this.f64274b = i12;
        if (aVar == null) {
            throw new NullPointerException("Null completer");
        }
        this.f64275c = aVar;
    }

    @Override // r1.t.b
    c.a<Void> a() {
        return this.f64275c;
    }

    @Override // r1.t.b
    int b() {
        return this.f64273a;
    }

    @Override // r1.t.b
    int c() {
        return this.f64274b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t.b) {
            t.b bVar = (t.b) obj;
            if (this.f64273a == bVar.b() && this.f64274b == bVar.c() && this.f64275c.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f64273a ^ 1000003) * 1000003) ^ this.f64274b) * 1000003) ^ this.f64275c.hashCode();
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f64273a + ", rotationDegrees=" + this.f64274b + ", completer=" + this.f64275c + "}";
    }
}
