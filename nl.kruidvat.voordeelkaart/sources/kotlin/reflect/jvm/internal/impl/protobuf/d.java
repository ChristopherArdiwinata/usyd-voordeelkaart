package kotlin.reflect.jvm.internal.impl.protobuf;

import com.adjust.sdk.Constants;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements Iterable<Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f45156a = new n(new byte[0]);

    /* JADX INFO: compiled from: ByteString.java */
    public interface a extends Iterator<Byte> {
        byte nextByte();
    }

    d() {
    }

    private static d a(Iterator<d> it, int i11) {
        if (i11 == 1) {
            return it.next();
        }
        int i12 = i11 >>> 1;
        return a(it, i12).b(a(it, i11 - i12));
    }

    public static d c(Iterable<d> iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            arrayList = new ArrayList();
            Iterator<d> it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return arrayList.isEmpty() ? f45156a : a(arrayList.iterator(), arrayList.size());
    }

    public static d d(byte[] bArr) {
        return f(bArr, 0, bArr.length);
    }

    public static d f(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        return new n(bArr2);
    }

    public static d g(String str) {
        try {
            return new n(str.getBytes(Constants.ENCODING));
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException("UTF-8 not supported?", e11);
        }
    }

    public static b p() {
        return new b(128);
    }

    abstract void A(OutputStream outputStream, int i11, int i12) throws IOException;

    public d b(d dVar) {
        int size = size();
        int size2 = dVar.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            return s.F(this, dVar);
        }
        StringBuilder sb2 = new StringBuilder(53);
        sb2.append("ByteString would be too long: ");
        sb2.append(size);
        sb2.append("+");
        sb2.append(size2);
        throw new IllegalArgumentException(sb2.toString());
    }

    public void h(byte[] bArr, int i11, int i12, int i13) {
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i12 < 0) {
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Target offset < 0: ");
            sb3.append(i12);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        if (i13 < 0) {
            StringBuilder sb4 = new StringBuilder(23);
            sb4.append("Length < 0: ");
            sb4.append(i13);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i14 = i11 + i13;
        if (i14 > size()) {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Source end offset < 0: ");
            sb5.append(i14);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
        int i15 = i12 + i13;
        if (i15 <= bArr.length) {
            if (i13 > 0) {
                i(bArr, i11, i12, i13);
            }
        } else {
            StringBuilder sb6 = new StringBuilder(34);
            sb6.append("Target end offset < 0: ");
            sb6.append(i15);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
    }

    protected abstract void i(byte[] bArr, int i11, int i12, int i13);

    public boolean isEmpty() {
        return size() == 0;
    }

    protected abstract int j();

    protected abstract boolean l();

    public abstract boolean m();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: n */
    public abstract a iterator();

    public abstract e o();

    protected abstract int q(int i11, int i12, int i13);

    protected abstract int r(int i11, int i12, int i13);

    public abstract int size();

    protected abstract int t();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public byte[] v() {
        int size = size();
        if (size == 0) {
            return i.f45206a;
        }
        byte[] bArr = new byte[size];
        i(bArr, 0, 0, size);
        return bArr;
    }

    public abstract String w(String str) throws UnsupportedEncodingException;

    public String x() {
        try {
            return w(Constants.ENCODING);
        } catch (UnsupportedEncodingException e11) {
            throw new RuntimeException("UTF-8 not supported?", e11);
        }
    }

    void y(OutputStream outputStream, int i11, int i12) throws IOException {
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i12 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i12);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i13 = i11 + i12;
        if (i13 <= size()) {
            if (i12 > 0) {
                A(outputStream, i11, i12);
            }
        } else {
            StringBuilder sb4 = new StringBuilder(39);
            sb4.append("Source end offset exceeded: ");
            sb4.append(i13);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f45157f = new byte[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f45158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<d> f45159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f45160c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f45161d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f45162e;

        b(int i11) {
            if (i11 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f45158a = i11;
            this.f45159b = new ArrayList<>();
            this.f45161d = new byte[i11];
        }

        private byte[] e(byte[] bArr, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i11));
            return bArr2;
        }

        private void f(int i11) {
            this.f45159b.add(new n(this.f45161d));
            int length = this.f45160c + this.f45161d.length;
            this.f45160c = length;
            this.f45161d = new byte[Math.max(this.f45158a, Math.max(i11, length >>> 1))];
            this.f45162e = 0;
        }

        private void g() {
            int i11 = this.f45162e;
            byte[] bArr = this.f45161d;
            if (i11 >= bArr.length) {
                this.f45159b.add(new n(this.f45161d));
                this.f45161d = f45157f;
            } else if (i11 > 0) {
                this.f45159b.add(new n(e(bArr, i11)));
            }
            this.f45160c += this.f45162e;
            this.f45162e = 0;
        }

        public synchronized int k() {
            return this.f45160c + this.f45162e;
        }

        public synchronized d s() {
            g();
            return d.c(this.f45159b);
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(k()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i11) {
            try {
                if (this.f45162e == this.f45161d.length) {
                    f(1);
                }
                byte[] bArr = this.f45161d;
                int i12 = this.f45162e;
                this.f45162e = i12 + 1;
                bArr[i12] = (byte) i11;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i11, int i12) {
            try {
                byte[] bArr2 = this.f45161d;
                int length = bArr2.length;
                int i13 = this.f45162e;
                if (i12 <= length - i13) {
                    System.arraycopy(bArr, i11, bArr2, i13, i12);
                    this.f45162e += i12;
                } else {
                    int length2 = bArr2.length - i13;
                    System.arraycopy(bArr, i11, bArr2, i13, length2);
                    int i14 = i12 - length2;
                    f(i14);
                    System.arraycopy(bArr, i11 + length2, this.f45161d, 0, i14);
                    this.f45162e = i14;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
