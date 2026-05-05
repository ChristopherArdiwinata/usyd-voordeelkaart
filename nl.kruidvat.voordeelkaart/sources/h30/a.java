package h30;

import c30.f0;
import c30.t;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.e1;
import com.google.protobuf.u0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: ProtoInputStream.java */
/* JADX INFO: loaded from: classes5.dex */
final class a extends InputStream implements t, f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u0 f34248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1<?> f34249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteArrayInputStream f34250c;

    a(u0 u0Var, e1<?> e1Var) {
        this.f34248a = u0Var;
        this.f34249b = e1Var;
    }

    @Override // java.io.InputStream
    public int available() {
        u0 u0Var = this.f34248a;
        if (u0Var != null) {
            return u0Var.getSerializedSize();
        }
        ByteArrayInputStream byteArrayInputStream = this.f34250c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // c30.t
    public int e(OutputStream outputStream) throws IOException {
        u0 u0Var = this.f34248a;
        if (u0Var != null) {
            int serializedSize = u0Var.getSerializedSize();
            this.f34248a.writeTo(outputStream);
            this.f34248a = null;
            return serializedSize;
        }
        ByteArrayInputStream byteArrayInputStream = this.f34250c;
        if (byteArrayInputStream == null) {
            return 0;
        }
        int iA = (int) b.a(byteArrayInputStream, outputStream);
        this.f34250c = null;
        return iA;
    }

    u0 f() {
        u0 u0Var = this.f34248a;
        if (u0Var != null) {
            return u0Var;
        }
        throw new IllegalStateException("message not available");
    }

    e1<?> g() {
        return this.f34249b;
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f34248a != null) {
            this.f34250c = new ByteArrayInputStream(this.f34248a.toByteArray());
            this.f34248a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f34250c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        u0 u0Var = this.f34248a;
        if (u0Var != null) {
            int serializedSize = u0Var.getSerializedSize();
            if (serializedSize == 0) {
                this.f34248a = null;
                this.f34250c = null;
                return -1;
            }
            if (i12 >= serializedSize) {
                CodedOutputStream codedOutputStreamH0 = CodedOutputStream.h0(bArr, i11, serializedSize);
                this.f34248a.d(codedOutputStreamH0);
                codedOutputStreamH0.c0();
                codedOutputStreamH0.d();
                this.f34248a = null;
                this.f34250c = null;
                return serializedSize;
            }
            this.f34250c = new ByteArrayInputStream(this.f34248a.toByteArray());
            this.f34248a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f34250c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i11, i12);
        }
        return -1;
    }
}
