package vu;

import vu.g0;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_DeviceData.java */
/* JADX INFO: loaded from: classes4.dex */
final class d0 extends g0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f81753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f81754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f81755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f81756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f81757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f81758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f81759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f81760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f81761i;

    d0(int i11, String str, int i12, long j11, long j12, boolean z11, int i13, String str2, String str3) {
        this.f81753a = i11;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.f81754b = str;
        this.f81755c = i12;
        this.f81756d = j11;
        this.f81757e = j12;
        this.f81758f = z11;
        this.f81759g = i13;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.f81760h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.f81761i = str3;
    }

    @Override // vu.g0.b
    public int a() {
        return this.f81753a;
    }

    @Override // vu.g0.b
    public int b() {
        return this.f81755c;
    }

    @Override // vu.g0.b
    public long d() {
        return this.f81757e;
    }

    @Override // vu.g0.b
    public boolean e() {
        return this.f81758f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0.b) {
            g0.b bVar = (g0.b) obj;
            if (this.f81753a == bVar.a() && this.f81754b.equals(bVar.g()) && this.f81755c == bVar.b() && this.f81756d == bVar.j() && this.f81757e == bVar.d() && this.f81758f == bVar.e() && this.f81759g == bVar.i() && this.f81760h.equals(bVar.f()) && this.f81761i.equals(bVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // vu.g0.b
    public String f() {
        return this.f81760h;
    }

    @Override // vu.g0.b
    public String g() {
        return this.f81754b;
    }

    @Override // vu.g0.b
    public String h() {
        return this.f81761i;
    }

    public int hashCode() {
        int iHashCode = (((((this.f81753a ^ 1000003) * 1000003) ^ this.f81754b.hashCode()) * 1000003) ^ this.f81755c) * 1000003;
        long j11 = this.f81756d;
        int i11 = (iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f81757e;
        return ((((((((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ (this.f81758f ? 1231 : 1237)) * 1000003) ^ this.f81759g) * 1000003) ^ this.f81760h.hashCode()) * 1000003) ^ this.f81761i.hashCode();
    }

    @Override // vu.g0.b
    public int i() {
        return this.f81759g;
    }

    @Override // vu.g0.b
    public long j() {
        return this.f81756d;
    }

    public String toString() {
        return "DeviceData{arch=" + this.f81753a + ", model=" + this.f81754b + ", availableProcessors=" + this.f81755c + ", totalRam=" + this.f81756d + ", diskSpace=" + this.f81757e + ", isEmulator=" + this.f81758f + ", state=" + this.f81759g + ", manufacturer=" + this.f81760h + ", modelClass=" + this.f81761i + "}";
    }
}
