package io.grpc.internal;

import java.io.InputStream;

/* JADX INFO: compiled from: Framer.java */
/* JADX INFO: loaded from: classes5.dex */
public interface p0 {
    p0 b(c30.l lVar);

    void c(InputStream inputStream);

    void close();

    void flush();

    void g(int i11);

    boolean isClosed();
}
