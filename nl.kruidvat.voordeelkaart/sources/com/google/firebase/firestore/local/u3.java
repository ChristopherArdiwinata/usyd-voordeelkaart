package com.google.firebase.firestore.local;

import java.util.Objects;

/* JADX INFO: compiled from: TargetData.java */
/* JADX INFO: loaded from: classes4.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final nv.j0 f19376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f19378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b1 f19379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final pv.v f19380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final pv.v f19381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.protobuf.i f19382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Integer f19383h;

    public u3(nv.j0 j0Var, int i11, long j11, b1 b1Var, pv.v vVar, pv.v vVar2, com.google.protobuf.i iVar, Integer num) {
        this.f19376a = (nv.j0) vv.s.b(j0Var);
        this.f19377b = i11;
        this.f19378c = j11;
        this.f19381f = vVar2;
        this.f19379d = b1Var;
        this.f19380e = (pv.v) vv.s.b(vVar);
        this.f19382g = (com.google.protobuf.i) vv.s.b(iVar);
        this.f19383h = num;
    }

    public Integer a() {
        return this.f19383h;
    }

    public pv.v b() {
        return this.f19381f;
    }

    public b1 c() {
        return this.f19379d;
    }

    public com.google.protobuf.i d() {
        return this.f19382g;
    }

    public long e() {
        return this.f19378c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u3.class == obj.getClass()) {
            u3 u3Var = (u3) obj;
            if (this.f19376a.equals(u3Var.f19376a) && this.f19377b == u3Var.f19377b && this.f19378c == u3Var.f19378c && this.f19379d.equals(u3Var.f19379d) && this.f19380e.equals(u3Var.f19380e) && this.f19381f.equals(u3Var.f19381f) && this.f19382g.equals(u3Var.f19382g) && Objects.equals(this.f19383h, u3Var.f19383h)) {
                return true;
            }
        }
        return false;
    }

    public pv.v f() {
        return this.f19380e;
    }

    public nv.j0 g() {
        return this.f19376a;
    }

    public int h() {
        return this.f19377b;
    }

    public int hashCode() {
        return (((((((((((((this.f19376a.hashCode() * 31) + this.f19377b) * 31) + ((int) this.f19378c)) * 31) + this.f19379d.hashCode()) * 31) + this.f19380e.hashCode()) * 31) + this.f19381f.hashCode()) * 31) + this.f19382g.hashCode()) * 31) + Objects.hashCode(this.f19383h);
    }

    public u3 i(Integer num) {
        return new u3(this.f19376a, this.f19377b, this.f19378c, this.f19379d, this.f19380e, this.f19381f, this.f19382g, num);
    }

    public u3 j(pv.v vVar) {
        return new u3(this.f19376a, this.f19377b, this.f19378c, this.f19379d, this.f19380e, vVar, this.f19382g, this.f19383h);
    }

    public u3 k(com.google.protobuf.i iVar, pv.v vVar) {
        return new u3(this.f19376a, this.f19377b, this.f19378c, this.f19379d, vVar, this.f19381f, iVar, null);
    }

    public u3 l(long j11) {
        return new u3(this.f19376a, this.f19377b, j11, this.f19379d, this.f19380e, this.f19381f, this.f19382g, this.f19383h);
    }

    public String toString() {
        return "TargetData{target=" + this.f19376a + ", targetId=" + this.f19377b + ", sequenceNumber=" + this.f19378c + ", purpose=" + this.f19379d + ", snapshotVersion=" + this.f19380e + ", lastLimboFreeSnapshotVersion=" + this.f19381f + ", resumeToken=" + this.f19382g + ", expectedCount=" + this.f19383h + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u3(nv.j0 j0Var, int i11, long j11, b1 b1Var) {
        pv.v vVar = pv.v.f61980b;
        this(j0Var, i11, j11, b1Var, vVar, vVar, com.google.firebase.firestore.remote.e0.f19484t, null);
    }
}
