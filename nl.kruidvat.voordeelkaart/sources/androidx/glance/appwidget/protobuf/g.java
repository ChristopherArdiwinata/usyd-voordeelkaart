package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f7368b = new j(y.f7544d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f7369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator<g> f7370d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7371a = 0;

    /* JADX INFO: compiled from: ByteString.java */
    class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f7372a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7373b;

        a() {
            this.f7373b = g.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f7372a < this.f7373b;
        }

        @Override // androidx.glance.appwidget.protobuf.g.InterfaceC0088g
        public byte nextByte() {
            int i11 = this.f7372a;
            if (i11 >= this.f7373b) {
                throw new NoSuchElementException();
            }
            this.f7372a = i11 + 1;
            return g.this.i(i11);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    class b implements Comparator<g> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(g gVar, g gVar2) {
            InterfaceC0088g it = gVar.iterator();
            InterfaceC0088g it2 = gVar2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(g.q(it.nextByte())).compareTo(Integer.valueOf(g.q(it2.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(gVar.size()).compareTo(Integer.valueOf(gVar2.size()));
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    static abstract class c implements InterfaceC0088g {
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

        @Override // androidx.glance.appwidget.protobuf.g.f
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
        private final int f7375f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f7376g;

        e(byte[] bArr, int i11, int i12) {
            super(bArr);
            g.d(i11, i11 + i12, bArr.length);
            this.f7375f = i11;
            this.f7376g = i12;
        }

        @Override // androidx.glance.appwidget.protobuf.g.j
        protected int A() {
            return this.f7375f;
        }

        @Override // androidx.glance.appwidget.protobuf.g.j, androidx.glance.appwidget.protobuf.g
        public byte b(int i11) {
            g.c(i11, size());
            return this.f7379e[this.f7375f + i11];
        }

        @Override // androidx.glance.appwidget.protobuf.g.j, androidx.glance.appwidget.protobuf.g
        byte i(int i11) {
            return this.f7379e[this.f7375f + i11];
        }

        @Override // androidx.glance.appwidget.protobuf.g.j, androidx.glance.appwidget.protobuf.g
        public int size() {
            return this.f7376g;
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private interface f {
        byte[] copyFrom(byte[] bArr, int i11, int i12);
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteString.java */
    public interface InterfaceC0088g extends Iterator<Byte> {
        byte nextByte();
    }

    /* JADX INFO: compiled from: ByteString.java */
    static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CodedOutputStream f7377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f7378b;

        /* synthetic */ h(int i11, a aVar) {
            this(i11);
        }

        public g a() {
            this.f7377a.c();
            return new j(this.f7378b);
        }

        public CodedOutputStream b() {
            return this.f7377a;
        }

        private h(int i11) {
            byte[] bArr = new byte[i11];
            this.f7378b = bArr;
            this.f7377a = CodedOutputStream.f0(bArr);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    static abstract class i extends g {
        /* synthetic */ i(a aVar) {
            this();
        }

        @Override // androidx.glance.appwidget.protobuf.g, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        private i() {
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static class j extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final byte[] f7379e;

        j(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f7379e = bArr;
        }

        protected int A() {
            return 0;
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public byte b(int i11) {
            return this.f7379e[i11];
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof g) || size() != ((g) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iO = o();
            int iO2 = jVar.o();
            if (iO == 0 || iO2 == 0 || iO == iO2) {
                return y(jVar, 0, size());
            }
            return false;
        }

        @Override // androidx.glance.appwidget.protobuf.g
        byte i(int i11) {
            return this.f7379e[i11];
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public final androidx.glance.appwidget.protobuf.h m() {
            return androidx.glance.appwidget.protobuf.h.k(this.f7379e, A(), size(), true);
        }

        @Override // androidx.glance.appwidget.protobuf.g
        protected final int n(int i11, int i12, int i13) {
            return y.h(i11, this.f7379e, A() + i12, i13);
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public final g p(int i11, int i12) {
            int iD = g.d(i11, i12, size());
            return iD == 0 ? g.f7368b : new e(this.f7379e, A() + i11, iD);
        }

        @Override // androidx.glance.appwidget.protobuf.g
        public int size() {
            return this.f7379e.length;
        }

        @Override // androidx.glance.appwidget.protobuf.g
        final void x(androidx.glance.appwidget.protobuf.f fVar) throws IOException {
            fVar.a(this.f7379e, A(), size());
        }

        final boolean y(g gVar, int i11, int i12) {
            if (i12 > gVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i12 + size());
            }
            int i13 = i11 + i12;
            if (i13 > gVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i11 + ", " + i12 + ", " + gVar.size());
            }
            if (!(gVar instanceof j)) {
                return gVar.p(i11, i13).equals(p(0, i12));
            }
            j jVar = (j) gVar;
            byte[] bArr = this.f7379e;
            byte[] bArr2 = jVar.f7379e;
            int iA = A() + i12;
            int iA2 = A();
            int iA3 = jVar.A() + i11;
            while (iA2 < iA) {
                if (bArr[iA2] != bArr2[iA3]) {
                    return false;
                }
                iA2++;
                iA3++;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class k implements f {
        private k() {
        }

        @Override // androidx.glance.appwidget.protobuf.g.f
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
        f7369c = androidx.glance.appwidget.protobuf.d.c() ? new k(aVar) : new d(aVar);
        f7370d = new b();
    }

    g() {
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

    public static g f(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public static g g(byte[] bArr, int i11, int i12) {
        d(i11, i11 + i12, bArr.length);
        return new j(f7369c.copyFrom(bArr, i11, i12));
    }

    public static g h(String str) {
        return new j(str.getBytes(y.f7542b));
    }

    static h l(int i11) {
        return new h(i11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int q(byte b11) {
        return b11 & 255;
    }

    private String r() {
        if (size() <= 50) {
            return j1.a(this);
        }
        return j1.a(p(0, 47)) + "...";
    }

    static g t(byte[] bArr) {
        return new j(bArr);
    }

    static g v(byte[] bArr, int i11, int i12) {
        return new e(bArr, i11, i12);
    }

    public abstract byte b(int i11);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iN = this.f7371a;
        if (iN == 0) {
            int size = size();
            iN = n(size, 0, size);
            if (iN == 0) {
                iN = 1;
            }
            this.f7371a = iN;
        }
        return iN;
    }

    abstract byte i(int i11);

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public InterfaceC0088g iterator() {
        return new a();
    }

    public abstract androidx.glance.appwidget.protobuf.h m();

    protected abstract int n(int i11, int i12, int i13);

    protected final int o() {
        return this.f7371a;
    }

    public abstract g p(int i11, int i12);

    public abstract int size();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), r());
    }

    abstract void x(androidx.glance.appwidget.protobuf.f fVar) throws IOException;
}
