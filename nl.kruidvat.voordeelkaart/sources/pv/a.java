package pv;

import java.util.List;
import pv.p;

/* JADX INFO: compiled from: AutoValue_FieldIndex.java */
/* JADX INFO: loaded from: classes4.dex */
final class a extends p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f61937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f61938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<p.c> f61939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p.b f61940f;

    a(int i11, String str, List<p.c> list, p.b bVar) {
        this.f61937c = i11;
        if (str == null) {
            throw new NullPointerException("Null collectionGroup");
        }
        this.f61938d = str;
        if (list == null) {
            throw new NullPointerException("Null segments");
        }
        this.f61939e = list;
        if (bVar == null) {
            throw new NullPointerException("Null indexState");
        }
        this.f61940f = bVar;
    }

    @Override // pv.p
    public String d() {
        return this.f61938d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f61937c == pVar.f() && this.f61938d.equals(pVar.d()) && this.f61939e.equals(pVar.h()) && this.f61940f.equals(pVar.g())) {
                return true;
            }
        }
        return false;
    }

    @Override // pv.p
    public int f() {
        return this.f61937c;
    }

    @Override // pv.p
    public p.b g() {
        return this.f61940f;
    }

    @Override // pv.p
    public List<p.c> h() {
        return this.f61939e;
    }

    public int hashCode() {
        return ((((((this.f61937c ^ 1000003) * 1000003) ^ this.f61938d.hashCode()) * 1000003) ^ this.f61939e.hashCode()) * 1000003) ^ this.f61940f.hashCode();
    }

    public String toString() {
        return "FieldIndex{indexId=" + this.f61937c + ", collectionGroup=" + this.f61938d + ", segments=" + this.f61939e + ", indexState=" + this.f61940f + "}";
    }
}
