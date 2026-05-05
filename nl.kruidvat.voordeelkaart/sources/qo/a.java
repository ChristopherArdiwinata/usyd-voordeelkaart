package qo;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: BufferRecycler.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f63507c = {8000, 8000, 2000, 2000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f63508d = {4000, 4000, 200, 200};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AtomicReferenceArray<byte[]> f63509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final AtomicReferenceArray<char[]> f63510b;

    public a() {
        this(4, 4);
    }

    public final byte[] a(int i11) {
        return b(i11, 0);
    }

    public byte[] b(int i11, int i12) {
        int iF = f(i11);
        if (i12 < iF) {
            i12 = iF;
        }
        byte[] andSet = this.f63509a.getAndSet(i11, null);
        return (andSet == null || andSet.length < i12) ? e(i12) : andSet;
    }

    public final char[] c(int i11) {
        return d(i11, 0);
    }

    public char[] d(int i11, int i12) {
        int iH = h(i11);
        if (i12 < iH) {
            i12 = iH;
        }
        char[] andSet = this.f63510b.getAndSet(i11, null);
        return (andSet == null || andSet.length < i12) ? g(i12) : andSet;
    }

    protected byte[] e(int i11) {
        return new byte[i11];
    }

    protected int f(int i11) {
        return f63507c[i11];
    }

    protected char[] g(int i11) {
        return new char[i11];
    }

    protected int h(int i11) {
        return f63508d[i11];
    }

    public void i(int i11, byte[] bArr) {
        this.f63509a.set(i11, bArr);
    }

    public void j(int i11, char[] cArr) {
        this.f63510b.set(i11, cArr);
    }

    protected a(int i11, int i12) {
        this.f63509a = new AtomicReferenceArray<>(i11);
        this.f63510b = new AtomicReferenceArray<>(i12);
    }
}
