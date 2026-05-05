package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: IterableByteBufferInputStream.java */
/* JADX INFO: loaded from: classes4.dex */
class d0 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator<ByteBuffer> f20300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f20301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20302c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f20305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f20306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f20307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f20308i;

    d0(Iterable<ByteBuffer> iterable) {
        this.f20300a = iterable.iterator();
        for (ByteBuffer byteBuffer : iterable) {
            this.f20302c++;
        }
        this.f20303d = -1;
        if (e()) {
            return;
        }
        this.f20301b = b0.f20291e;
        this.f20303d = 0;
        this.f20304e = 0;
        this.f20308i = 0L;
    }

    private boolean e() {
        this.f20303d++;
        if (!this.f20300a.hasNext()) {
            return false;
        }
        ByteBuffer next = this.f20300a.next();
        this.f20301b = next;
        this.f20304e = next.position();
        if (this.f20301b.hasArray()) {
            this.f20305f = true;
            this.f20306g = this.f20301b.array();
            this.f20307h = this.f20301b.arrayOffset();
        } else {
            this.f20305f = false;
            this.f20308i = x1.k(this.f20301b);
            this.f20306g = null;
        }
        return true;
    }

    private void f(int i11) {
        int i12 = this.f20304e + i11;
        this.f20304e = i12;
        if (i12 == this.f20301b.limit()) {
            e();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f20303d == this.f20302c) {
            return -1;
        }
        if (this.f20305f) {
            int i11 = this.f20306g[this.f20304e + this.f20307h] & 255;
            f(1);
            return i11;
        }
        int iW = x1.w(((long) this.f20304e) + this.f20308i) & 255;
        f(1);
        return iW;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        if (this.f20303d == this.f20302c) {
            return -1;
        }
        int iLimit = this.f20301b.limit();
        int i13 = this.f20304e;
        int i14 = iLimit - i13;
        if (i12 > i14) {
            i12 = i14;
        }
        if (this.f20305f) {
            System.arraycopy(this.f20306g, i13 + this.f20307h, bArr, i11, i12);
            f(i12);
            return i12;
        }
        int iPosition = this.f20301b.position();
        e0.b(this.f20301b, this.f20304e);
        this.f20301b.get(bArr, i11, i12);
        e0.b(this.f20301b, iPosition);
        f(i12);
        return i12;
    }
}
