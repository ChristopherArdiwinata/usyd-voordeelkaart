package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f18756b = new j(z.f18940d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f18757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator<h> f18758d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18759a = 0;

    /* JADX INFO: compiled from: ByteString.java */
    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f18760a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18761b;

        a() {
            this.f18761b = h.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f18760a < this.f18761b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h.g
        public byte nextByte() {
            int i11 = this.f18760a;
            if (i11 >= this.f18761b) {
                throw new NoSuchElementException();
            }
            this.f18760a = i11 + 1;
            return h.this.j(i11);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    class b implements Comparator<h> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(h hVar, h hVar2) {
            g it = hVar.iterator();
            g it2 = hVar2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(h.v(it.nextByte())).compareTo(Integer.valueOf(h.v(it2.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(hVar.size()).compareTo(Integer.valueOf(hVar2.size()));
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

        @Override // com.google.crypto.tink.shaded.protobuf.h.f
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
        private final int f18763f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f18764g;

        e(byte[] bArr, int i11, int i12) {
            super(bArr);
            h.d(i11, i11 + i12, bArr.length);
            this.f18763f = i11;
            this.f18764g = i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h.j
        protected int H() {
            return this.f18763f;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h.j, com.google.crypto.tink.shaded.protobuf.h
        public byte b(int i11) {
            h.c(i11, size());
            return this.f18767e[this.f18763f + i11];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h.j, com.google.crypto.tink.shaded.protobuf.h
        protected void i(byte[] bArr, int i11, int i12, int i13) {
            System.arraycopy(this.f18767e, H() + i11, bArr, i12, i13);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h.j, com.google.crypto.tink.shaded.protobuf.h
        byte j(int i11) {
            return this.f18767e[this.f18763f + i11];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h.j, com.google.crypto.tink.shaded.protobuf.h
        public int size() {
            return this.f18764g;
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

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteString.java */
    static final class C0263h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CodedOutputStream f18765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f18766b;

        /* synthetic */ C0263h(int i11, a aVar) {
            this(i11);
        }

        public h a() {
            this.f18765a.c();
            return new j(this.f18766b);
        }

        public CodedOutputStream b() {
            return this.f18765a;
        }

        private C0263h(int i11) {
            byte[] bArr = new byte[i11];
            this.f18766b = bArr;
            this.f18765a = CodedOutputStream.c0(bArr);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    static abstract class i extends h {
        i() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static class j extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final byte[] f18767e;

        j(byte[] bArr) {
            bArr.getClass();
            this.f18767e = bArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        final void F(com.google.crypto.tink.shaded.protobuf.g gVar) throws IOException {
            gVar.a(this.f18767e, H(), size());
        }

        final boolean G(h hVar, int i11, int i12) {
            if (i12 > hVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i12 + size());
            }
            int i13 = i11 + i12;
            if (i13 > hVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i11 + ", " + i12 + ", " + hVar.size());
            }
            if (!(hVar instanceof j)) {
                return hVar.r(i11, i13).equals(r(0, i12));
            }
            j jVar = (j) hVar;
            byte[] bArr = this.f18767e;
            byte[] bArr2 = jVar.f18767e;
            int iH = H() + i12;
            int iH2 = H();
            int iH3 = jVar.H() + i11;
            while (iH2 < iH) {
                if (bArr[iH2] != bArr2[iH3]) {
                    return false;
                }
                iH2++;
                iH3++;
            }
            return true;
        }

        protected int H() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public byte b(int i11) {
            return this.f18767e[i11];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof h) || size() != ((h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iQ = q();
            int iQ2 = jVar.q();
            if (iQ == 0 || iQ2 == 0 || iQ == iQ2) {
                return G(jVar, 0, size());
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        protected void i(byte[] bArr, int i11, int i12, int i13) {
            System.arraycopy(this.f18767e, i11, bArr, i12, i13);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        byte j(int i11) {
            return this.f18767e[i11];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public final boolean l() {
            int iH = H();
            return p1.n(this.f18767e, iH, size() + iH);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public final com.google.crypto.tink.shaded.protobuf.i o() {
            return com.google.crypto.tink.shaded.protobuf.i.j(this.f18767e, H(), size(), true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        protected final int p(int i11, int i12, int i13) {
            return z.i(i11, this.f18767e, H() + i12, i13);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public final h r(int i11, int i12) {
            int iD = h.d(i11, i12, size());
            return iD == 0 ? h.f18756b : new e(this.f18767e, H() + i11, iD);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        public int size() {
            return this.f18767e.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h
        protected final String y(Charset charset) {
            return new String(this.f18767e, H(), size(), charset);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class k implements f {
        private k() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.h.f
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
        f18757c = com.google.crypto.tink.shaded.protobuf.d.c() ? new k(aVar) : new d(aVar);
        f18758d = new b();
    }

    h() {
    }

    private String B() {
        if (size() <= 50) {
            return j1.a(this);
        }
        return j1.a(r(0, 47)) + "...";
    }

    static h C(byte[] bArr) {
        return new j(bArr);
    }

    static h D(byte[] bArr, int i11, int i12) {
        return new e(bArr, i11, i12);
    }

    static void c(int i11, int i12) {
        if (((i12 - (i11 + 1)) | i11) < 0) {
            if (i11 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i11);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i11 + ", " + i12);
        }
    }

    static int d(int i11, int i12, int i13) {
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

    public static h f(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public static h g(byte[] bArr, int i11, int i12) {
        d(i11, i11 + i12, bArr.length);
        return new j(f18757c.copyFrom(bArr, i11, i12));
    }

    public static h h(String str) {
        return new j(str.getBytes(z.f18938b));
    }

    static C0263h n(int i11) {
        return new C0263h(i11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int v(byte b11) {
        return b11 & 255;
    }

    public final String A() {
        return x(z.f18938b);
    }

    abstract void F(com.google.crypto.tink.shaded.protobuf.g gVar) throws IOException;

    public abstract byte b(int i11);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iP = this.f18759a;
        if (iP == 0) {
            int size = size();
            iP = p(size, 0, size);
            if (iP == 0) {
                iP = 1;
            }
            this.f18759a = iP;
        }
        return iP;
    }

    protected abstract void i(byte[] bArr, int i11, int i12, int i13);

    abstract byte j(int i11);

    public abstract boolean l();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    public abstract com.google.crypto.tink.shaded.protobuf.i o();

    protected abstract int p(int i11, int i12, int i13);

    protected final int q() {
        return this.f18759a;
    }

    public abstract h r(int i11, int i12);

    public abstract int size();

    public final byte[] t() {
        int size = size();
        if (size == 0) {
            return z.f18940d;
        }
        byte[] bArr = new byte[size];
        i(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), B());
    }

    public final String x(Charset charset) {
        return size() == 0 ? "" : y(charset);
    }

    protected abstract String y(Charset charset);
}
