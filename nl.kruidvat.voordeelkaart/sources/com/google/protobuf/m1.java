package com.google.protobuf;

import com.google.protobuf.f;
import java.io.IOException;

/* JADX INFO: compiled from: Schema.java */
/* JADX INFO: loaded from: classes4.dex */
interface m1<T> {
    void a(T t11, a2 a2Var) throws IOException;

    void b(T t11, k1 k1Var, p pVar) throws IOException;

    void c(T t11, byte[] bArr, int i11, int i12, f.b bVar) throws IOException;

    boolean equals(T t11, T t12);

    int getSerializedSize(T t11);

    int hashCode(T t11);

    boolean isInitialized(T t11);

    void makeImmutable(T t11);

    void mergeFrom(T t11, T t12);

    T newInstance();
}
