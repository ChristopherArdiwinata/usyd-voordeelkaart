package jt;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import wt.c0;

/* JADX INFO: compiled from: BinaryKeysetReader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f42677a;

    private b(InputStream inputStream) {
        this.f42677a = inputStream;
    }

    public static p b(byte[] bArr) {
        return new b(new ByteArrayInputStream(bArr));
    }

    @Override // jt.p
    public wt.t a() throws IOException {
        try {
            return wt.t.S(this.f42677a, com.google.crypto.tink.shaded.protobuf.o.b());
        } finally {
            this.f42677a.close();
        }
    }

    @Override // jt.p
    public c0 read() throws IOException {
        try {
            return c0.X(this.f42677a, com.google.crypto.tink.shaded.protobuf.o.b());
        } finally {
            this.f42677a.close();
        }
    }
}
