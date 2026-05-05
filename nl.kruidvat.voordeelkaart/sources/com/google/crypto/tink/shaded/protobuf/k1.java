package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSchema.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class k1<T, B> {
    k1() {
    }

    abstract void a(B b11, int i11, int i12);

    abstract void b(B b11, int i11, long j11);

    abstract void c(B b11, int i11, T t11);

    abstract void d(B b11, int i11, h hVar);

    abstract void e(B b11, int i11, long j11);

    abstract B f(Object obj);

    abstract T g(Object obj);

    abstract int h(T t11);

    abstract int i(T t11);

    abstract void j(Object obj);

    abstract T k(T t11, T t12);

    final void l(B b11, d1 d1Var) throws IOException {
        while (d1Var.getFieldNumber() != Integer.MAX_VALUE && m(b11, d1Var)) {
        }
    }

    final boolean m(B b11, d1 d1Var) throws IOException {
        int tag = d1Var.getTag();
        int iA = q1.a(tag);
        int iB = q1.b(tag);
        if (iB == 0) {
            e(b11, iA, d1Var.readInt64());
            return true;
        }
        if (iB == 1) {
            b(b11, iA, d1Var.readFixed64());
            return true;
        }
        if (iB == 2) {
            d(b11, iA, d1Var.readBytes());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            a(b11, iA, d1Var.readFixed32());
            return true;
        }
        B bN = n();
        int iC = q1.c(iA, 4);
        l(bN, d1Var);
        if (iC != d1Var.getTag()) {
            throw InvalidProtocolBufferException.b();
        }
        c(b11, iA, r(bN));
        return true;
    }

    abstract B n();

    abstract void o(Object obj, B b11);

    abstract void p(Object obj, T t11);

    abstract boolean q(d1 d1Var);

    abstract T r(B b11);

    abstract void s(T t11, r1 r1Var) throws IOException;

    abstract void t(T t11, r1 r1Var) throws IOException;
}
