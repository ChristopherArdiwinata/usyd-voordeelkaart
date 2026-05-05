package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: BufferedOutputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final OutputStream f14064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f14065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private mn.b f14066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14067d;

    public c(@NonNull OutputStream outputStream, @NonNull mn.b bVar) {
        this(outputStream, bVar, WXMediaMessage.THUMB_LENGTH_LIMIT);
    }

    private void e() throws IOException {
        int i11 = this.f14067d;
        if (i11 > 0) {
            this.f14064a.write(this.f14065b, 0, i11);
            this.f14067d = 0;
        }
    }

    private void f() throws IOException {
        if (this.f14067d == this.f14065b.length) {
            e();
        }
    }

    private void g() {
        byte[] bArr = this.f14065b;
        if (bArr != null) {
            this.f14066c.put(bArr);
            this.f14065b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f14064a.close();
            g();
        } catch (Throwable th2) {
            this.f14064a.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        e();
        this.f14064a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        byte[] bArr = this.f14065b;
        int i12 = this.f14067d;
        this.f14067d = i12 + 1;
        bArr[i12] = (byte) i11;
        f();
    }

    c(@NonNull OutputStream outputStream, mn.b bVar, int i11) {
        this.f14064a = outputStream;
        this.f14066c = bVar;
        this.f14065b = (byte[]) bVar.c(i11, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i11, int i12) throws IOException {
        int i13 = 0;
        do {
            int i14 = i12 - i13;
            int i15 = i11 + i13;
            int i16 = this.f14067d;
            if (i16 == 0 && i14 >= this.f14065b.length) {
                this.f14064a.write(bArr, i15, i14);
                return;
            }
            int iMin = Math.min(i14, this.f14065b.length - i16);
            System.arraycopy(bArr, i15, this.f14065b, this.f14067d, iMin);
            this.f14067d += iMin;
            i13 += iMin;
            f();
        } while (i13 < i12);
    }
}
