package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
import kotlin.reflect.jvm.internal.impl.protobuf.d;

/* JADX INFO: compiled from: RopeByteString.java */
/* JADX INFO: loaded from: classes5.dex */
class s extends kotlin.reflect.jvm.internal.impl.protobuf.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f45222h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f45224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f45225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f45226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f45227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f45228g;

    /* JADX INFO: compiled from: RopeByteString.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Stack<kotlin.reflect.jvm.internal.impl.protobuf.d> f45229a;

        private b() {
            this.f45229a = new Stack<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public kotlin.reflect.jvm.internal.impl.protobuf.d b(kotlin.reflect.jvm.internal.impl.protobuf.d dVar, kotlin.reflect.jvm.internal.impl.protobuf.d dVar2) {
            c(dVar);
            c(dVar2);
            kotlin.reflect.jvm.internal.impl.protobuf.d dVarPop = this.f45229a.pop();
            while (!this.f45229a.isEmpty()) {
                dVarPop = new s(this.f45229a.pop(), dVarPop);
            }
            return dVarPop;
        }

        private void c(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
            if (dVar.l()) {
                e(dVar);
                return;
            }
            if (dVar instanceof s) {
                s sVar = (s) dVar;
                c(sVar.f45224c);
                c(sVar.f45225d);
            } else {
                String strValueOf = String.valueOf(dVar.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
                sb2.append("Has a new type of ByteString been created? Found ");
                sb2.append(strValueOf);
                throw new IllegalArgumentException(sb2.toString());
            }
        }

        private int d(int i11) {
            int iBinarySearch = Arrays.binarySearch(s.f45222h, i11);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void e(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
            int iD = d(dVar.size());
            int i11 = s.f45222h[iD + 1];
            if (this.f45229a.isEmpty() || this.f45229a.peek().size() >= i11) {
                this.f45229a.push(dVar);
                return;
            }
            int i12 = s.f45222h[iD];
            kotlin.reflect.jvm.internal.impl.protobuf.d dVarPop = this.f45229a.pop();
            while (true) {
                if (this.f45229a.isEmpty() || this.f45229a.peek().size() >= i12) {
                    break;
                } else {
                    dVarPop = new s(this.f45229a.pop(), dVarPop);
                }
            }
            s sVar = new s(dVarPop, dVar);
            while (!this.f45229a.isEmpty()) {
                if (this.f45229a.peek().size() >= s.f45222h[d(sVar.size()) + 1]) {
                    break;
                } else {
                    sVar = new s(this.f45229a.pop(), sVar);
                }
            }
            this.f45229a.push(sVar);
        }
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private static class c implements Iterator<n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Stack<s> f45230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n f45231b;

        private n a(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
            while (dVar instanceof s) {
                s sVar = (s) dVar;
                this.f45230a.push(sVar);
                dVar = sVar.f45224c;
            }
            return (n) dVar;
        }

        private n b() {
            while (!this.f45230a.isEmpty()) {
                n nVarA = a(this.f45230a.pop().f45225d);
                if (!nVarA.isEmpty()) {
                    return nVarA;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public n next() {
            n nVar = this.f45231b;
            if (nVar == null) {
                throw new NoSuchElementException();
            }
            this.f45231b = b();
            return nVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f45231b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
            this.f45230a = new Stack<>();
            this.f45231b = a(dVar);
        }
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private class d implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f45232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d.a f45233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f45234c;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f45234c > 0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.d.a
        public byte nextByte() {
            if (!this.f45233b.hasNext()) {
                this.f45233b = this.f45232a.next().iterator();
            }
            this.f45234c--;
            return this.f45233b.nextByte();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private d() {
            c cVar = new c(s.this);
            this.f45232a = cVar;
            this.f45233b = cVar.next().iterator();
            this.f45234c = s.this.size();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        int i12 = 1;
        while (i11 > 0) {
            arrayList.add(Integer.valueOf(i11));
            int i13 = i12 + i11;
            i12 = i11;
            i11 = i13;
        }
        arrayList.add(Integer.MAX_VALUE);
        f45222h = new int[arrayList.size()];
        int i14 = 0;
        while (true) {
            int[] iArr = f45222h;
            if (i14 >= iArr.length) {
                return;
            }
            iArr[i14] = ((Integer) arrayList.get(i14)).intValue();
            i14++;
        }
    }

    static kotlin.reflect.jvm.internal.impl.protobuf.d F(kotlin.reflect.jvm.internal.impl.protobuf.d dVar, kotlin.reflect.jvm.internal.impl.protobuf.d dVar2) {
        s sVar = dVar instanceof s ? (s) dVar : null;
        if (dVar2.size() == 0) {
            return dVar;
        }
        if (dVar.size() == 0) {
            return dVar2;
        }
        int size = dVar.size() + dVar2.size();
        if (size < 128) {
            return G(dVar, dVar2);
        }
        if (sVar != null && sVar.f45225d.size() + dVar2.size() < 128) {
            return new s(sVar.f45224c, G(sVar.f45225d, dVar2));
        }
        if (sVar == null || sVar.f45224c.j() <= sVar.f45225d.j() || sVar.j() <= dVar2.j()) {
            return size >= f45222h[Math.max(dVar.j(), dVar2.j()) + 1] ? new s(dVar, dVar2) : new b().b(dVar, dVar2);
        }
        return new s(sVar.f45224c, new s(sVar.f45225d, dVar2));
    }

    private static n G(kotlin.reflect.jvm.internal.impl.protobuf.d dVar, kotlin.reflect.jvm.internal.impl.protobuf.d dVar2) {
        int size = dVar.size();
        int size2 = dVar2.size();
        byte[] bArr = new byte[size + size2];
        dVar.h(bArr, 0, 0, size);
        dVar2.h(bArr, 0, size, size2);
        return new n(bArr);
    }

    private boolean H(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
        c cVar = new c(this);
        n next = cVar.next();
        c cVar2 = new c(dVar);
        n next2 = cVar2.next();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int size = next.size() - i11;
            int size2 = next2.size() - i12;
            int iMin = Math.min(size, size2);
            if (!(i11 == 0 ? next.C(next2, i12, iMin) : next2.C(next, i11, iMin))) {
                return false;
            }
            i13 += iMin;
            int i14 = this.f45223b;
            if (i13 >= i14) {
                if (i13 == i14) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                next = cVar.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
            if (iMin == size2) {
                next2 = cVar2.next();
                i12 = 0;
            } else {
                i12 += iMin;
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    void A(OutputStream outputStream, int i11, int i12) throws IOException {
        int i13 = i11 + i12;
        int i14 = this.f45226e;
        if (i13 <= i14) {
            this.f45224c.A(outputStream, i11, i12);
        } else {
            if (i11 >= i14) {
                this.f45225d.A(outputStream, i11 - i14, i12);
                return;
            }
            int i15 = i14 - i11;
            this.f45224c.A(outputStream, i11, i15);
            this.f45225d.A(outputStream, 0, i12 - i15);
        }
    }

    public boolean equals(Object obj) {
        int iT;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kotlin.reflect.jvm.internal.impl.protobuf.d)) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.protobuf.d dVar = (kotlin.reflect.jvm.internal.impl.protobuf.d) obj;
        if (this.f45223b != dVar.size()) {
            return false;
        }
        if (this.f45223b == 0) {
            return true;
        }
        if (this.f45228g == 0 || (iT = dVar.t()) == 0 || this.f45228g == iT) {
            return H(dVar);
        }
        return false;
    }

    public int hashCode() {
        int iQ = this.f45228g;
        if (iQ == 0) {
            int i11 = this.f45223b;
            iQ = q(i11, 0, i11);
            if (iQ == 0) {
                iQ = 1;
            }
            this.f45228g = iQ;
        }
        return iQ;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected void i(byte[] bArr, int i11, int i12, int i13) {
        int i14 = i11 + i13;
        int i15 = this.f45226e;
        if (i14 <= i15) {
            this.f45224c.i(bArr, i11, i12, i13);
        } else {
            if (i11 >= i15) {
                this.f45225d.i(bArr, i11 - i15, i12, i13);
                return;
            }
            int i16 = i15 - i11;
            this.f45224c.i(bArr, i11, i12, i16);
            this.f45225d.i(bArr, 0, i12 + i16, i13 - i16);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected int j() {
        return this.f45227f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected boolean l() {
        return this.f45223b >= f45222h[this.f45227f];
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public boolean m() {
        int iR = this.f45224c.r(0, 0, this.f45226e);
        kotlin.reflect.jvm.internal.impl.protobuf.d dVar = this.f45225d;
        return dVar.r(iR, 0, dVar.size()) == 0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d, java.lang.Iterable
    /* JADX INFO: renamed from: n */
    public d.a iterator() {
        return new d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public kotlin.reflect.jvm.internal.impl.protobuf.e o() {
        return kotlin.reflect.jvm.internal.impl.protobuf.e.g(new e());
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected int q(int i11, int i12, int i13) {
        int i14 = i12 + i13;
        int i15 = this.f45226e;
        if (i14 <= i15) {
            return this.f45224c.q(i11, i12, i13);
        }
        if (i12 >= i15) {
            return this.f45225d.q(i11, i12 - i15, i13);
        }
        int i16 = i15 - i12;
        return this.f45225d.q(this.f45224c.q(i11, i12, i16), 0, i13 - i16);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected int r(int i11, int i12, int i13) {
        int i14 = i12 + i13;
        int i15 = this.f45226e;
        if (i14 <= i15) {
            return this.f45224c.r(i11, i12, i13);
        }
        if (i12 >= i15) {
            return this.f45225d.r(i11, i12 - i15, i13);
        }
        int i16 = i15 - i12;
        return this.f45225d.r(this.f45224c.r(i11, i12, i16), 0, i13 - i16);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public int size() {
        return this.f45223b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    protected int t() {
        return this.f45228g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.d
    public String w(String str) throws UnsupportedEncodingException {
        return new String(v(), str);
    }

    private s(kotlin.reflect.jvm.internal.impl.protobuf.d dVar, kotlin.reflect.jvm.internal.impl.protobuf.d dVar2) {
        this.f45228g = 0;
        this.f45224c = dVar;
        this.f45225d = dVar2;
        int size = dVar.size();
        this.f45226e = size;
        this.f45223b = size + dVar2.size();
        this.f45227f = Math.max(dVar.j(), dVar2.j()) + 1;
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private class e extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f45236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n f45237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f45238c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f45239d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f45240e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f45241f;

        public e() {
            f();
        }

        private void e() {
            if (this.f45237b != null) {
                int i11 = this.f45239d;
                int i12 = this.f45238c;
                if (i11 == i12) {
                    this.f45240e += i12;
                    this.f45239d = 0;
                    if (!this.f45236a.hasNext()) {
                        this.f45237b = null;
                        this.f45238c = 0;
                    } else {
                        n next = this.f45236a.next();
                        this.f45237b = next;
                        this.f45238c = next.size();
                    }
                }
            }
        }

        private void f() {
            c cVar = new c(s.this);
            this.f45236a = cVar;
            n next = cVar.next();
            this.f45237b = next;
            this.f45238c = next.size();
            this.f45239d = 0;
            this.f45240e = 0;
        }

        private int g(byte[] bArr, int i11, int i12) {
            int i13 = i12;
            while (true) {
                if (i13 <= 0) {
                    break;
                }
                e();
                if (this.f45237b != null) {
                    int iMin = Math.min(this.f45238c - this.f45239d, i13);
                    if (bArr != null) {
                        this.f45237b.h(bArr, this.f45239d, i11, iMin);
                        i11 += iMin;
                    }
                    this.f45239d += iMin;
                    i13 -= iMin;
                } else if (i13 == i12) {
                    return -1;
                }
            }
            return i12 - i13;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return s.this.size() - (this.f45240e + this.f45239d);
        }

        @Override // java.io.InputStream
        public void mark(int i11) {
            this.f45241f = this.f45240e + this.f45239d;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) {
            bArr.getClass();
            if (i11 < 0 || i12 < 0 || i12 > bArr.length - i11) {
                throw new IndexOutOfBoundsException();
            }
            return g(bArr, i11, i12);
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            f();
            g(null, 0, this.f45241f);
        }

        @Override // java.io.InputStream
        public long skip(long j11) {
            if (j11 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j11 > 2147483647L) {
                j11 = 2147483647L;
            }
            return g(null, 0, (int) j11);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            e();
            n nVar = this.f45237b;
            if (nVar == null) {
                return -1;
            }
            int i11 = this.f45239d;
            this.f45239d = i11 + 1;
            return nVar.B(i11) & 255;
        }
    }
}
