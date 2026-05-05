package com.google.protobuf;

import com.google.protobuf.i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: NioByteString.java */
/* JADX INFO: loaded from: classes4.dex */
final class c1 extends i.AbstractC0274i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ByteBuffer f20296e;

    c1(ByteBuffer byteBuffer) {
        b0.b(byteBuffer, "buffer");
        this.f20296e = byteBuffer.slice().order(ByteOrder.nativeOrder());
    }

    private ByteBuffer R(int i11, int i12) {
        if (i11 < this.f20296e.position() || i12 > this.f20296e.limit() || i11 > i12) {
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(i11), Integer.valueOf(i12)));
        }
        ByteBuffer byteBufferSlice = this.f20296e.slice();
        e0.b(byteBufferSlice, i11 - this.f20296e.position());
        e0.a(byteBufferSlice, i12 - this.f20296e.position());
        return byteBufferSlice;
    }

    @Override // com.google.protobuf.i
    protected int A(int i11, int i12, int i13) {
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            i11 = (i11 * 31) + this.f20296e.get(i14);
        }
        return i11;
    }

    @Override // com.google.protobuf.i
    protected int B(int i11, int i12, int i13) {
        return y1.u(i11, this.f20296e, i12, i13 + i12);
    }

    @Override // com.google.protobuf.i
    public i F(int i11, int i12) {
        try {
            return new c1(R(i11, i12));
        } catch (ArrayIndexOutOfBoundsException e11) {
            throw e11;
        } catch (IndexOutOfBoundsException e12) {
            throw new ArrayIndexOutOfBoundsException(e12.getMessage());
        }
    }

    @Override // com.google.protobuf.i
    protected String J(Charset charset) {
        byte[] bArrG;
        int length;
        int iArrayOffset;
        if (this.f20296e.hasArray()) {
            bArrG = this.f20296e.array();
            iArrayOffset = this.f20296e.arrayOffset() + this.f20296e.position();
            length = this.f20296e.remaining();
        } else {
            bArrG = G();
            length = bArrG.length;
            iArrayOffset = 0;
        }
        return new String(bArrG, iArrayOffset, length, charset);
    }

    @Override // com.google.protobuf.i
    void P(h hVar) throws IOException {
        hVar.a(this.f20296e.slice());
    }

    @Override // com.google.protobuf.i.AbstractC0274i
    boolean Q(i iVar, int i11, int i12) {
        return F(0, i12).equals(iVar.F(i11, i12 + i11));
    }

    @Override // com.google.protobuf.i
    public ByteBuffer b() {
        return this.f20296e.asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.i
    public byte d(int i11) {
        try {
            return this.f20296e.get(i11);
        } catch (ArrayIndexOutOfBoundsException e11) {
            throw e11;
        } catch (IndexOutOfBoundsException e12) {
            throw new ArrayIndexOutOfBoundsException(e12.getMessage());
        }
    }

    @Override // com.google.protobuf.i
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (size() != iVar.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        return obj instanceof c1 ? this.f20296e.equals(((c1) obj).f20296e) : obj instanceof l1 ? obj.equals(this) : this.f20296e.equals(iVar.b());
    }

    @Override // com.google.protobuf.i
    protected void o(byte[] bArr, int i11, int i12, int i13) {
        ByteBuffer byteBufferSlice = this.f20296e.slice();
        e0.b(byteBufferSlice, i11);
        byteBufferSlice.get(bArr, i12, i13);
    }

    @Override // com.google.protobuf.i
    public byte q(int i11) {
        return d(i11);
    }

    @Override // com.google.protobuf.i
    public int size() {
        return this.f20296e.remaining();
    }

    @Override // com.google.protobuf.i
    public boolean t() {
        return y1.r(this.f20296e);
    }

    @Override // com.google.protobuf.i
    public j y() {
        return j.j(this.f20296e, true);
    }
}
