package h1;

import android.util.Size;
import h1.b1;
import h1.x;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_CaptureNode_In.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends x.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Size f33431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f33432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<Integer> f33433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f33434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b1.v0 f33435j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final k0 f33436k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final r1.u<v0> f33437l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final r1.u<b1.a> f33438m;

    b(Size size, int i11, List<Integer> list, boolean z11, b1.v0 v0Var, k0 k0Var, r1.u<v0> uVar, r1.u<b1.a> uVar2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f33431f = size;
        this.f33432g = i11;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.f33433h = list;
        this.f33434i = z11;
        this.f33435j = v0Var;
        this.f33436k = k0Var;
        if (uVar == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.f33437l = uVar;
        if (uVar2 == null) {
            throw new NullPointerException("Null errorEdge");
        }
        this.f33438m = uVar2;
    }

    @Override // h1.x.c
    r1.u<b1.a> b() {
        return this.f33438m;
    }

    @Override // h1.x.c
    b1.v0 c() {
        return this.f33435j;
    }

    @Override // h1.x.c
    int d() {
        return this.f33432g;
    }

    @Override // h1.x.c
    List<Integer> e() {
        return this.f33433h;
    }

    public boolean equals(Object obj) {
        b1.v0 v0Var;
        k0 k0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x.c) {
            x.c cVar = (x.c) obj;
            if (this.f33431f.equals(cVar.k()) && this.f33432g == cVar.d() && this.f33433h.equals(cVar.e()) && this.f33434i == cVar.m() && ((v0Var = this.f33435j) != null ? v0Var.equals(cVar.c()) : cVar.c() == null) && ((k0Var = this.f33436k) != null ? k0Var.equals(cVar.f()) : cVar.f() == null) && this.f33437l.equals(cVar.h()) && this.f33438m.equals(cVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // h1.x.c
    k0 f() {
        return this.f33436k;
    }

    @Override // h1.x.c
    r1.u<v0> h() {
        return this.f33437l;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f33431f.hashCode() ^ 1000003) * 1000003) ^ this.f33432g) * 1000003) ^ this.f33433h.hashCode()) * 1000003) ^ (this.f33434i ? 1231 : 1237)) * 1000003;
        b1.v0 v0Var = this.f33435j;
        int iHashCode2 = (iHashCode ^ (v0Var == null ? 0 : v0Var.hashCode())) * 1000003;
        k0 k0Var = this.f33436k;
        return ((((iHashCode2 ^ (k0Var != null ? k0Var.hashCode() : 0)) * 1000003) ^ this.f33437l.hashCode()) * 1000003) ^ this.f33438m.hashCode();
    }

    @Override // h1.x.c
    Size k() {
        return this.f33431f;
    }

    @Override // h1.x.c
    boolean m() {
        return this.f33434i;
    }

    public String toString() {
        return "In{size=" + this.f33431f + ", inputFormat=" + this.f33432g + ", outputFormats=" + this.f33433h + ", virtualCamera=" + this.f33434i + ", imageReaderProxyProvider=" + this.f33435j + ", postviewSettings=" + this.f33436k + ", requestEdge=" + this.f33437l + ", errorEdge=" + this.f33438m + "}";
    }
}
