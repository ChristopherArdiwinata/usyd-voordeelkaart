package vu;

import vu.g0;

/* JADX INFO: compiled from: AutoValue_StaticSessionData.java */
/* JADX INFO: loaded from: classes4.dex */
final class b0 extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0.a f81719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0.c f81720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g0.b f81721c;

    b0(g0.a aVar, g0.c cVar, g0.b bVar) {
        if (aVar == null) {
            throw new NullPointerException("Null appData");
        }
        this.f81719a = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null osData");
        }
        this.f81720b = cVar;
        if (bVar == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.f81721c = bVar;
    }

    @Override // vu.g0
    public g0.a a() {
        return this.f81719a;
    }

    @Override // vu.g0
    public g0.b c() {
        return this.f81721c;
    }

    @Override // vu.g0
    public g0.c d() {
        return this.f81720b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0) {
            g0 g0Var = (g0) obj;
            if (this.f81719a.equals(g0Var.a()) && this.f81720b.equals(g0Var.d()) && this.f81721c.equals(g0Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f81719a.hashCode() ^ 1000003) * 1000003) ^ this.f81720b.hashCode()) * 1000003) ^ this.f81721c.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f81719a + ", osData=" + this.f81720b + ", deviceData=" + this.f81721c + "}";
    }
}
