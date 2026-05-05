package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.e;
import java.io.IOException;

/* JADX INFO: compiled from: Schema.java */
/* JADX INFO: loaded from: classes4.dex */
interface e1<T> {
    void a(T t11, byte[] bArr, int i11, int i12, e.b bVar) throws IOException;

    void b(T t11, d1 d1Var, o oVar) throws IOException;

    void c(T t11, r1 r1Var) throws IOException;

    boolean equals(T t11, T t12);

    int getSerializedSize(T t11);

    int hashCode(T t11);

    boolean isInitialized(T t11);

    void makeImmutable(T t11);

    void mergeFrom(T t11, T t12);

    T newInstance();
}
