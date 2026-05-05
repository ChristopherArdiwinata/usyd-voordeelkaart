package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.NoSuchElementException;
import kotlin.reflect.jvm.internal.impl.protobuf.d;

/* JADX INFO: compiled from: LiteralByteString.java */
/* JADX INFO: loaded from: classes5.dex */
class n extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final byte[] f45217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f45218c = 0;

    /* JADX INFO: compiled from: LiteralByteString.java */
    private class b implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f45219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f45220b;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f45219a < this.f45220b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.d.a
        public byte nextByte() {
            try {
                byte[] bArr = n.this.f45217b;
                int i11 = this.f45219a;
                this.f45219a = i11 + 1;
                return bArr[i11];
            } catch (ArrayIndexOutOfBoundsException e11) {
                throw new NoSuchElementException(e11.getMessage());
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            this.f45219a = 0;
            this.f45220b = n.this.size();
        }
    }

    n(byte[] bArr) {
        this.f45217b = bArr;
    }

    static int F(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    void A(OutputStream outputStream, int i11, int i12) throws IOException {
        outputStream.write(this.f45217b, D() + i11, i12);
    }

    public byte B(int i11) {
        return this.f45217b[i11];
    }

    boolean C(n nVar, int i11, int i12) {
        if (i12 > nVar.size()) {
            int size = size();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i12);
            sb2.append(size);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i11 + i12 > nVar.size()) {
            int size2 = nVar.size();
            StringBuilder sb3 = new StringBuilder(59);
            sb3.append("Ran off end of other: ");
            sb3.append(i11);
            sb3.append(", ");
            sb3.append(i12);
            sb3.append(", ");
            sb3.append(size2);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.f45217b;
        byte[] bArr2 = nVar.f45217b;
        int iD = D() + i12;
        int iD2 = D();
        int iD3 = nVar.D() + i11;
        while (iD2 < iD) {
            if (bArr[iD2] != bArr2[iD3]) {
                return false;
            }
            iD2++;
            iD3++;
        }
        return true;
    }

    protected int D() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d) || size() != ((d) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof n) {
            return C((n) obj, 0, size());
        }
        if (obj instanceof s) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
        sb2.append("Has a new type of ByteString been created? Found ");
        sb2.append(strValueOf);
        throw new IllegalArgumentException(sb2.toString());
    }

    public int hashCode() {
        int iQ = this.f45218c;
        if (iQ == 0) {
            int size = size();
            iQ = q(size, 0, size);
            if (iQ == 0) {
                iQ = 1;
            }
            this.f45218c = iQ;
        }
        return iQ;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected void i(byte[] bArr, int i11, int i12, int i13) {
        System.arraycopy(this.f45217b, i11, bArr, i12, i13);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected int j() {
        return 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected boolean l() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public boolean m() {
        int iD = D();
        return v.f(this.f45217b, iD, size() + iD);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d, java.lang.Iterable
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public d.a iterator() {
        return new b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public e o() {
        return e.h(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected int q(int i11, int i12, int i13) {
        return F(i11, this.f45217b, D() + i12, i13);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected int r(int i11, int i12, int i13) {
        int iD = D() + i12;
        return v.g(i11, this.f45217b, iD, i13 + iD);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public int size() {
        return this.f45217b.length;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected int t() {
        return this.f45218c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public String w(String str) throws UnsupportedEncodingException {
        return new String(this.f45217b, D(), size(), str);
    }
}
