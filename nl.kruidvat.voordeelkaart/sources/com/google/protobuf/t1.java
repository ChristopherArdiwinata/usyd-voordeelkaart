package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSchema.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class t1<T, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f20485a = 100;

    t1() {
    }

    private final void l(B b11, k1 k1Var, int i11) throws IOException {
        while (k1Var.getFieldNumber() != Integer.MAX_VALUE && m(b11, k1Var, i11)) {
        }
    }

    abstract void a(B b11, int i11, int i12);

    abstract void b(B b11, int i11, long j11);

    abstract void c(B b11, int i11, T t11);

    abstract void d(B b11, int i11, i iVar);

    abstract void e(B b11, int i11, long j11);

    abstract B f(Object obj);

    abstract T g(Object obj);

    abstract int h(T t11);

    abstract int i(T t11);

    abstract void j(Object obj);

    abstract T k(T t11, T t12);

    final boolean m(B b11, k1 k1Var, int i11) throws IOException {
        int tag = k1Var.getTag();
        int iA = z1.a(tag);
        int iB = z1.b(tag);
        if (iB == 0) {
            e(b11, iA, k1Var.readInt64());
            return true;
        }
        if (iB == 1) {
            b(b11, iA, k1Var.readFixed64());
            return true;
        }
        if (iB == 2) {
            d(b11, iA, k1Var.readBytes());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            a(b11, iA, k1Var.readFixed32());
            return true;
        }
        B bN = n();
        int iC = z1.c(iA, 4);
        int i12 = i11 + 1;
        if (i12 >= f20485a) {
            throw InvalidProtocolBufferException.i();
        }
        l(bN, k1Var, i12);
        if (iC != k1Var.getTag()) {
            throw InvalidProtocolBufferException.b();
        }
        c(b11, iA, r(bN));
        return true;
    }

    abstract B n();

    abstract void o(Object obj, B b11);

    abstract void p(Object obj, T t11);

    abstract boolean q(k1 k1Var);

    abstract T r(B b11);

    abstract void s(T t11, a2 a2Var) throws IOException;

    abstract void t(T t11, a2 a2Var) throws IOException;
}
