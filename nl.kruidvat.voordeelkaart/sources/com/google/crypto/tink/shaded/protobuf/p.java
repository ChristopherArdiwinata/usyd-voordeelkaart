package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.t;
import com.google.crypto.tink.shaded.protobuf.t.b;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionSchema.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class p<T extends t.b<T>> {
    p() {
    }

    abstract int a(Map.Entry<?, ?> entry);

    abstract Object b(o oVar, p0 p0Var, int i11);

    abstract t<T> c(Object obj);

    abstract t<T> d(Object obj);

    abstract boolean e(p0 p0Var);

    abstract void f(Object obj);

    abstract <UT, UB> UB g(Object obj, d1 d1Var, Object obj2, o oVar, t<T> tVar, UB ub2, k1<UT, UB> k1Var) throws IOException;

    abstract void h(d1 d1Var, Object obj, o oVar, t<T> tVar) throws IOException;

    abstract void i(h hVar, Object obj, o oVar, t<T> tVar) throws IOException;

    abstract void j(r1 r1Var, Map.Entry<?, ?> entry) throws IOException;
}
