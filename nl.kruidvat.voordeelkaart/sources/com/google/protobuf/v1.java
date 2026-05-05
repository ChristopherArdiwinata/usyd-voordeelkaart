package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSetLiteSchema.java */
/* JADX INFO: loaded from: classes4.dex */
class v1 extends t1<u1, u1> {
    v1() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public u1 g(Object obj) {
        return ((y) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(u1 u1Var) {
        return u1Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(u1 u1Var) {
        return u1Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public u1 k(u1 u1Var, u1 u1Var2) {
        return u1.c().equals(u1Var2) ? u1Var : u1.c().equals(u1Var) ? u1.j(u1Var, u1Var2) : u1Var.i(u1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public u1 n() {
        return u1.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, u1 u1Var) {
        p(obj, u1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, u1 u1Var) {
        ((y) obj).unknownFields = u1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public u1 r(u1 u1Var) {
        u1Var.h();
        return u1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(u1 u1Var, a2 a2Var) throws IOException {
        u1Var.p(a2Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(u1 u1Var, a2 a2Var) throws IOException {
        u1Var.r(a2Var);
    }

    @Override // com.google.protobuf.t1
    void j(Object obj) {
        g(obj).h();
    }

    @Override // com.google.protobuf.t1
    boolean q(k1 k1Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(u1 u1Var, int i11, int i12) {
        u1Var.n(z1.c(i11, 5), Integer.valueOf(i12));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(u1 u1Var, int i11, long j11) {
        u1Var.n(z1.c(i11, 1), Long.valueOf(j11));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(u1 u1Var, int i11, u1 u1Var2) {
        u1Var.n(z1.c(i11, 3), u1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(u1 u1Var, int i11, i iVar) {
        u1Var.n(z1.c(i11, 2), iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(u1 u1Var, int i11, long j11) {
        u1Var.n(z1.c(i11, 0), Long.valueOf(j11));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.t1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public u1 f(Object obj) {
        u1 u1VarG = g(obj);
        if (u1VarG != u1.c()) {
            return u1VarG;
        }
        u1 u1VarK = u1.k();
        p(obj, u1VarK);
        return u1VarK;
    }
}
