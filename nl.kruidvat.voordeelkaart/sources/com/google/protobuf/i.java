package com.google.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f20331b = new j(b0.f20290d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f20332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator<i> f20333d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20334a = 0;

    /* JADX INFO: compiled from: ByteString.java */
    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f20335a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20336b;

        a() {
            this.f20336b = i.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20335a < this.f20336b;
        }

        @Override // com.google.protobuf.i.g
        public byte nextByte() {
            int i11 = this.f20335a;
            if (i11 >= this.f20336b) {
                throw new NoSuchElementException();
            }
            this.f20335a = i11 + 1;
            return i.this.q(i11);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    class b implements Comparator<i> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            g it = iVar.iterator();
            g it2 = iVar2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(i.H(it.nextByte())).compareTo(Integer.valueOf(i.H(it2.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(iVar.size()).compareTo(Integer.valueOf(iVar2.size()));
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class d implements f {
        private d() {
        }

        @Override // com.google.protobuf.i.f
        public byte[] copyFrom(byte[] bArr, int i11, int i12) {
            return Arrays.copyOfRange(bArr, i11, i12 + i11);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class e extends j {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f20338f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f20339g;

        e(byte[] bArr, int i11, int i12) {
            super(bArr);
            i.g(i11, i11 + i12, bArr.length);
            this.f20338f = i11;
            this.f20339g = i12;
        }

        @Override // com.google.protobuf.i.j
        protected int R() {
            return this.f20338f;
        }

        @Override // com.google.protobuf.i.j, com.google.protobuf.i
        public byte d(int i11) {
            i.f(i11, size());
            return this.f20342e[this.f20338f + i11];
        }

        @Override // com.google.protobuf.i.j, com.google.protobuf.i
        protected void o(byte[] bArr, int i11, int i12, int i13) {
            System.arraycopy(this.f20342e, R() + i11, bArr, i12, i13);
        }

        @Override // com.google.protobuf.i.j, com.google.protobuf.i
        byte q(int i11) {
            return this.f20342e[this.f20338f + i11];
        }

        @Override // com.google.protobuf.i.j, com.google.protobuf.i
        public int size() {
            return this.f20339g;
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private interface f {
        byte[] copyFrom(byte[] bArr, int i11, int i12);
    }

    /* JADX INFO: compiled from: ByteString.java */
    public interface g extends Iterator<Byte> {
        byte nextByte();
    }

    /* JADX INFO: compiled from: ByteString.java */
    static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CodedOutputStream f20340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f20341b;

        /* synthetic */ h(int i11, a aVar) {
            this(i11);
        }

        public i a() {
            this.f20340a.d();
            return new j(this.f20341b);
        }

        public CodedOutputStream b() {
            return this.f20340a;
        }

        private h(int i11) {
            byte[] bArr = new byte[i11];
            this.f20341b = bArr;
            this.f20340a = CodedOutputStream.g0(bArr);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteString.java */
    static abstract class AbstractC0274i extends i {
        AbstractC0274i() {
        }

        abstract boolean Q(i iVar, int i11, int i12);

        @Override // com.google.protobuf.i, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        @Override // com.google.protobuf.i
        protected final int p() {
            return 0;
        }

        @Override // com.google.protobuf.i
        protected final boolean r() {
            return true;
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static class j extends AbstractC0274i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final byte[] f20342e;

        j(byte[] bArr) {
            bArr.getClass();
            this.f20342e = bArr;
        }

        @Override // com.google.protobuf.i
        protected final int A(int i11, int i12, int i13) {
            return b0.i(i11, this.f20342e, R() + i12, i13);
        }

        @Override // com.google.protobuf.i
        protected final int B(int i11, int i12, int i13) {
            int iR = R() + i12;
            return y1.v(i11, this.f20342e, iR, i13 + iR);
        }

        @Override // com.google.protobuf.i
        public final i F(int i11, int i12) {
            int iG = i.g(i11, i12, size());
            return iG == 0 ? i.f20331b : new e(this.f20342e, R() + i11, iG);
        }

        @Override // com.google.protobuf.i
        protected final String J(Charset charset) {
            return new String(this.f20342e, R(), size(), charset);
        }

        @Override // com.google.protobuf.i
        final void P(com.google.protobuf.h hVar) throws IOException {
            hVar.b(this.f20342e, R(), size());
        }

        @Override // com.google.protobuf.i.AbstractC0274i
        final boolean Q(i iVar, int i11, int i12) {
            if (i12 > iVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i12 + size());
            }
            int i13 = i11 + i12;
            if (i13 > iVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i11 + ", " + i12 + ", " + iVar.size());
            }
            if (!(iVar instanceof j)) {
                return iVar.F(i11, i13).equals(F(0, i12));
            }
            j jVar = (j) iVar;
            byte[] bArr = this.f20342e;
            byte[] bArr2 = jVar.f20342e;
            int iR = R() + i12;
            int iR2 = R();
            int iR3 = jVar.R() + i11;
            while (iR2 < iR) {
                if (bArr[iR2] != bArr2[iR3]) {
                    return false;
                }
                iR2++;
                iR3++;
            }
            return true;
        }

        protected int R() {
            return 0;
        }

        @Override // com.google.protobuf.i
        public final ByteBuffer b() {
            return ByteBuffer.wrap(this.f20342e, R(), size()).asReadOnlyBuffer();
        }

        @Override // com.google.protobuf.i
        public byte d(int i11) {
            return this.f20342e[i11];
        }

        @Override // com.google.protobuf.i
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof i) || size() != ((i) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iC = C();
            int iC2 = jVar.C();
            if (iC == 0 || iC2 == 0 || iC == iC2) {
                return Q(jVar, 0, size());
            }
            return false;
        }

        @Override // com.google.protobuf.i
        protected void o(byte[] bArr, int i11, int i12, int i13) {
            System.arraycopy(this.f20342e, i11, bArr, i12, i13);
        }

        @Override // com.google.protobuf.i
        byte q(int i11) {
            return this.f20342e[i11];
        }

        @Override // com.google.protobuf.i
        public int size() {
            return this.f20342e.length;
        }

        @Override // com.google.protobuf.i
        public final boolean t() {
            int iR = R();
            return y1.t(this.f20342e, iR, size() + iR);
        }

        @Override // com.google.protobuf.i
        public final com.google.protobuf.j y() {
            return com.google.protobuf.j.m(this.f20342e, R(), size(), true);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class k implements f {
        private k() {
        }

        @Override // com.google.protobuf.i.f
        public byte[] copyFrom(byte[] bArr, int i11, int i12) {
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            return bArr2;
        }

        /* synthetic */ k(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f20332c = com.google.protobuf.d.c() ? new k(aVar) : new d(aVar);
        f20333d = new b();
    }

    i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int H(byte b11) {
        return b11 & 255;
    }

    private String L() {
        if (size() <= 50) {
            return r1.a(this);
        }
        return r1.a(F(0, 47)) + "...";
    }

    static i M(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new c1(byteBuffer);
        }
        return O(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    static i N(byte[] bArr) {
        return new j(bArr);
    }

    static i O(byte[] bArr, int i11, int i12) {
        return new e(bArr, i11, i12);
    }

    private static i c(Iterator<i> it, int i11) {
        if (i11 < 1) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i11)));
        }
        if (i11 == 1) {
            return it.next();
        }
        int i12 = i11 >>> 1;
        return c(it, i12).h(c(it, i11 - i12));
    }

    static void f(int i11, int i12) {
        if (((i12 - (i11 + 1)) | i11) < 0) {
            if (i11 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i11);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i11 + ", " + i12);
        }
    }

    static int g(int i11, int i12, int i13) {
        int i14 = i12 - i11;
        if ((i11 | i12 | i14 | (i13 - i12)) >= 0) {
            return i14;
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i11 + " < 0");
        }
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i11 + ", " + i12);
        }
        throw new IndexOutOfBoundsException("End index: " + i12 + " >= " + i13);
    }

    public static i i(Iterable<i> iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator<i> it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? f20331b : c(iterable.iterator(), size);
    }

    public static i j(byte[] bArr) {
        return l(bArr, 0, bArr.length);
    }

    public static i l(byte[] bArr, int i11, int i12) {
        g(i11, i11 + i12, bArr.length);
        return new j(f20332c.copyFrom(bArr, i11, i12));
    }

    public static i m(String str) {
        return new j(str.getBytes(b0.f20288b));
    }

    static h x(int i11) {
        return new h(i11, null);
    }

    protected abstract int A(int i11, int i12, int i13);

    protected abstract int B(int i11, int i12, int i13);

    protected final int C() {
        return this.f20334a;
    }

    public final i D(int i11) {
        return F(i11, size());
    }

    public abstract i F(int i11, int i12);

    public final byte[] G() {
        int size = size();
        if (size == 0) {
            return b0.f20290d;
        }
        byte[] bArr = new byte[size];
        o(bArr, 0, 0, size);
        return bArr;
    }

    public final String I(Charset charset) {
        return size() == 0 ? "" : J(charset);
    }

    protected abstract String J(Charset charset);

    public final String K() {
        return I(b0.f20288b);
    }

    abstract void P(com.google.protobuf.h hVar) throws IOException;

    public abstract ByteBuffer b();

    public abstract byte d(int i11);

    public abstract boolean equals(Object obj);

    public final i h(i iVar) {
        if (Integer.MAX_VALUE - size() >= iVar.size()) {
            return l1.U(this, iVar);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + iVar.size());
    }

    public final int hashCode() {
        int iA = this.f20334a;
        if (iA == 0) {
            int size = size();
            iA = A(size, 0, size);
            if (iA == 0) {
                iA = 1;
            }
            this.f20334a = iA;
        }
        return iA;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    @Deprecated
    public final void n(byte[] bArr, int i11, int i12, int i13) {
        g(i11, i11 + i13, size());
        g(i12, i12 + i13, bArr.length);
        if (i13 > 0) {
            o(bArr, i11, i12, i13);
        }
    }

    protected abstract void o(byte[] bArr, int i11, int i12, int i13);

    protected abstract int p();

    abstract byte q(int i11);

    protected abstract boolean r();

    public abstract int size();

    public abstract boolean t();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), L());
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    public abstract com.google.protobuf.j y();
}
