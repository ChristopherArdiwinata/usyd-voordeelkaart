package h1;

import h1.u0;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_ProcessingNode_In.java */
/* JADX INFO: loaded from: classes.dex */
final class g extends u0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r1.u<u0.b> f33468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r1.u<u0.b> f33469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<Integer> f33471d;

    g(r1.u<u0.b> uVar, r1.u<u0.b> uVar2, int i11, List<Integer> list) {
        if (uVar == null) {
            throw new NullPointerException("Null edge");
        }
        this.f33468a = uVar;
        if (uVar2 == null) {
            throw new NullPointerException("Null postviewEdge");
        }
        this.f33469b = uVar2;
        this.f33470c = i11;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.f33471d = list;
    }

    @Override // h1.u0.a
    r1.u<u0.b> a() {
        return this.f33468a;
    }

    @Override // h1.u0.a
    int b() {
        return this.f33470c;
    }

    @Override // h1.u0.a
    List<Integer> c() {
        return this.f33471d;
    }

    @Override // h1.u0.a
    r1.u<u0.b> d() {
        return this.f33469b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u0.a) {
            u0.a aVar = (u0.a) obj;
            if (this.f33468a.equals(aVar.a()) && this.f33469b.equals(aVar.d()) && this.f33470c == aVar.b() && this.f33471d.equals(aVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f33468a.hashCode() ^ 1000003) * 1000003) ^ this.f33469b.hashCode()) * 1000003) ^ this.f33470c) * 1000003) ^ this.f33471d.hashCode();
    }

    public String toString() {
        return "In{edge=" + this.f33468a + ", postviewEdge=" + this.f33469b + ", inputFormat=" + this.f33470c + ", outputFormats=" + this.f33471d + "}";
    }
}
