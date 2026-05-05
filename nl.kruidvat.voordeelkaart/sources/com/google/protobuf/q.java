package com.google.protobuf;

import com.google.protobuf.u;
import com.google.protobuf.u.b;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionSchema.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class q<T extends u.b<T>> {
    q() {
    }

    abstract int a(Map.Entry<?, ?> entry);

    abstract Object b(p pVar, u0 u0Var, int i11);

    abstract u<T> c(Object obj);

    abstract u<T> d(Object obj);

    abstract boolean e(u0 u0Var);

    abstract void f(Object obj);

    abstract <UT, UB> UB g(Object obj, k1 k1Var, Object obj2, p pVar, u<T> uVar, UB ub2, t1<UT, UB> t1Var) throws IOException;

    abstract void h(k1 k1Var, Object obj, p pVar, u<T> uVar) throws IOException;

    abstract void i(i iVar, Object obj, p pVar, u<T> uVar) throws IOException;

    abstract void j(a2 a2Var, Map.Entry<?, ?> entry) throws IOException;
}
