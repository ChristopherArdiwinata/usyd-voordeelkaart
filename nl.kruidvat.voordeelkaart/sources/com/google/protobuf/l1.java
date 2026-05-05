package com.google.protobuf;

import com.google.protobuf.i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: RopeByteString.java */
/* JADX INFO: loaded from: classes4.dex */
final class l1 extends i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int[] f20414j = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f20415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i f20416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i f20417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f20418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f20419i;

    /* JADX INFO: compiled from: RopeByteString.java */
    class a extends i.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f20420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        i.g f20421b = b();

        a() {
            this.f20420a = new c(l1.this, null);
        }

        private i.g b() {
            if (this.f20420a.hasNext()) {
                return this.f20420a.next().iterator();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20421b != null;
        }

        @Override // com.google.protobuf.i.g
        public byte nextByte() {
            i.g gVar = this.f20421b;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            byte bNextByte = gVar.nextByte();
            if (!this.f20421b.hasNext()) {
                this.f20421b = b();
            }
            return bNextByte;
        }
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private static final class c implements Iterator<i.AbstractC0274i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque<l1> f20424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i.AbstractC0274i f20425b;

        /* synthetic */ c(i iVar, a aVar) {
            this(iVar);
        }

        private i.AbstractC0274i a(i iVar) {
            while (iVar instanceof l1) {
                l1 l1Var = (l1) iVar;
                this.f20424a.push(l1Var);
                iVar = l1Var.f20416f;
            }
            return (i.AbstractC0274i) iVar;
        }

        private i.AbstractC0274i b() {
            i.AbstractC0274i abstractC0274iA;
            do {
                ArrayDeque<l1> arrayDeque = this.f20424a;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                abstractC0274iA = a(this.f20424a.pop().f20417g);
            } while (abstractC0274iA.isEmpty());
            return abstractC0274iA;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public i.AbstractC0274i next() {
            i.AbstractC0274i abstractC0274i = this.f20425b;
            if (abstractC0274i == null) {
                throw new NoSuchElementException();
            }
            this.f20425b = b();
            return abstractC0274i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20425b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(i iVar) {
            if (!(iVar instanceof l1)) {
                this.f20424a = null;
                this.f20425b = (i.AbstractC0274i) iVar;
                return;
            }
            l1 l1Var = (l1) iVar;
            ArrayDeque<l1> arrayDeque = new ArrayDeque<>(l1Var.p());
            this.f20424a = arrayDeque;
            arrayDeque.push(l1Var);
            this.f20425b = a(l1Var.f20416f);
        }
    }

    /* synthetic */ l1(i iVar, i iVar2, a aVar) {
        this(iVar, iVar2);
    }

    static i U(i iVar, i iVar2) {
        if (iVar2.size() == 0) {
            return iVar;
        }
        if (iVar.size() == 0) {
            return iVar2;
        }
        int size = iVar.size() + iVar2.size();
        if (size < 128) {
            return V(iVar, iVar2);
        }
        if (iVar instanceof l1) {
            l1 l1Var = (l1) iVar;
            if (l1Var.f20417g.size() + iVar2.size() < 128) {
                return new l1(l1Var.f20416f, V(l1Var.f20417g, iVar2));
            }
            if (l1Var.f20416f.p() > l1Var.f20417g.p() && l1Var.p() > iVar2.p()) {
                return new l1(l1Var.f20416f, new l1(l1Var.f20417g, iVar2));
            }
        }
        return size >= X(Math.max(iVar.p(), iVar2.p()) + 1) ? new l1(iVar, iVar2) : new b(null).b(iVar, iVar2);
    }

    private static i V(i iVar, i iVar2) {
        int size = iVar.size();
        int size2 = iVar2.size();
        byte[] bArr = new byte[size + size2];
        iVar.n(bArr, 0, 0, size);
        iVar2.n(bArr, 0, size, size2);
        return i.N(bArr);
    }

    private boolean W(i iVar) {
        a aVar = null;
        c cVar = new c(this, aVar);
        i.AbstractC0274i next = cVar.next();
        c cVar2 = new c(iVar, aVar);
        i.AbstractC0274i next2 = cVar2.next();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int size = next.size() - i11;
            int size2 = next2.size() - i12;
            int iMin = Math.min(size, size2);
            if (!(i11 == 0 ? next.Q(next2, i12, iMin) : next2.Q(next, i11, iMin))) {
                return false;
            }
            i13 += iMin;
            int i14 = this.f20415e;
            if (i13 >= i14) {
                if (i13 == i14) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                i11 = 0;
                next = cVar.next();
            } else {
                i11 += iMin;
                next = next;
            }
            if (iMin == size2) {
                next2 = cVar2.next();
                i12 = 0;
            } else {
                i12 += iMin;
            }
        }
    }

    static int X(int i11) {
        int[] iArr = f20414j;
        if (i11 >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i11];
    }

    @Override // com.google.protobuf.i
    protected int A(int i11, int i12, int i13) {
        int i14 = i12 + i13;
        int i15 = this.f20418h;
        if (i14 <= i15) {
            return this.f20416f.A(i11, i12, i13);
        }
        if (i12 >= i15) {
            return this.f20417g.A(i11, i12 - i15, i13);
        }
        int i16 = i15 - i12;
        return this.f20417g.A(this.f20416f.A(i11, i12, i16), 0, i13 - i16);
    }

    @Override // com.google.protobuf.i
    protected int B(int i11, int i12, int i13) {
        int i14 = i12 + i13;
        int i15 = this.f20418h;
        if (i14 <= i15) {
            return this.f20416f.B(i11, i12, i13);
        }
        if (i12 >= i15) {
            return this.f20417g.B(i11, i12 - i15, i13);
        }
        int i16 = i15 - i12;
        return this.f20417g.B(this.f20416f.B(i11, i12, i16), 0, i13 - i16);
    }

    @Override // com.google.protobuf.i
    public i F(int i11, int i12) {
        int iG = i.g(i11, i12, this.f20415e);
        if (iG == 0) {
            return i.f20331b;
        }
        if (iG == this.f20415e) {
            return this;
        }
        int i13 = this.f20418h;
        return i12 <= i13 ? this.f20416f.F(i11, i12) : i11 >= i13 ? this.f20417g.F(i11 - i13, i12 - i13) : new l1(this.f20416f.D(i11), this.f20417g.F(0, i12 - this.f20418h));
    }

    @Override // com.google.protobuf.i
    protected String J(Charset charset) {
        return new String(G(), charset);
    }

    @Override // com.google.protobuf.i
    void P(h hVar) throws IOException {
        this.f20416f.P(hVar);
        this.f20417g.P(hVar);
    }

    public List<ByteBuffer> T() {
        ArrayList arrayList = new ArrayList();
        c cVar = new c(this, null);
        while (cVar.hasNext()) {
            arrayList.add(cVar.next().b());
        }
        return arrayList;
    }

    @Override // com.google.protobuf.i
    public ByteBuffer b() {
        return ByteBuffer.wrap(G()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.i
    public byte d(int i11) {
        i.f(i11, this.f20415e);
        return q(i11);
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
        if (this.f20415e != iVar.size()) {
            return false;
        }
        if (this.f20415e == 0) {
            return true;
        }
        int iC = C();
        int iC2 = iVar.C();
        if (iC == 0 || iC2 == 0 || iC == iC2) {
            return W(iVar);
        }
        return false;
    }

    @Override // com.google.protobuf.i
    protected void o(byte[] bArr, int i11, int i12, int i13) {
        int i14 = i11 + i13;
        int i15 = this.f20418h;
        if (i14 <= i15) {
            this.f20416f.o(bArr, i11, i12, i13);
        } else {
            if (i11 >= i15) {
                this.f20417g.o(bArr, i11 - i15, i12, i13);
                return;
            }
            int i16 = i15 - i11;
            this.f20416f.o(bArr, i11, i12, i16);
            this.f20417g.o(bArr, 0, i12 + i16, i13 - i16);
        }
    }

    @Override // com.google.protobuf.i
    protected int p() {
        return this.f20419i;
    }

    @Override // com.google.protobuf.i
    byte q(int i11) {
        int i12 = this.f20418h;
        return i11 < i12 ? this.f20416f.q(i11) : this.f20417g.q(i11 - i12);
    }

    @Override // com.google.protobuf.i
    protected boolean r() {
        return this.f20415e >= X(this.f20419i);
    }

    @Override // com.google.protobuf.i
    public int size() {
        return this.f20415e;
    }

    @Override // com.google.protobuf.i
    public boolean t() {
        int iB = this.f20416f.B(0, 0, this.f20418h);
        i iVar = this.f20417g;
        return iVar.B(iB, 0, iVar.size()) == 0;
    }

    @Override // com.google.protobuf.i, java.lang.Iterable
    /* JADX INFO: renamed from: v */
    public i.g iterator() {
        return new a();
    }

    @Override // com.google.protobuf.i
    public j y() {
        return j.i(T(), true);
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayDeque<i> f20423a;

        private b() {
            this.f20423a = new ArrayDeque<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public i b(i iVar, i iVar2) {
            c(iVar);
            c(iVar2);
            i iVarPop = this.f20423a.pop();
            while (!this.f20423a.isEmpty()) {
                iVarPop = new l1(this.f20423a.pop(), iVarPop, null);
            }
            return iVarPop;
        }

        private void c(i iVar) {
            if (iVar.r()) {
                e(iVar);
                return;
            }
            if (iVar instanceof l1) {
                l1 l1Var = (l1) iVar;
                c(l1Var.f20416f);
                c(l1Var.f20417g);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + iVar.getClass());
            }
        }

        private int d(int i11) {
            int iBinarySearch = Arrays.binarySearch(l1.f20414j, i11);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void e(i iVar) {
            a aVar;
            int iD = d(iVar.size());
            int iX = l1.X(iD + 1);
            if (this.f20423a.isEmpty() || this.f20423a.peek().size() >= iX) {
                this.f20423a.push(iVar);
                return;
            }
            int iX2 = l1.X(iD);
            i iVarPop = this.f20423a.pop();
            while (true) {
                aVar = null;
                if (this.f20423a.isEmpty() || this.f20423a.peek().size() >= iX2) {
                    break;
                } else {
                    iVarPop = new l1(this.f20423a.pop(), iVarPop, aVar);
                }
            }
            l1 l1Var = new l1(iVarPop, iVar, aVar);
            while (!this.f20423a.isEmpty()) {
                if (this.f20423a.peek().size() >= l1.X(d(l1Var.size()) + 1)) {
                    break;
                } else {
                    l1Var = new l1(this.f20423a.pop(), l1Var, aVar);
                }
            }
            this.f20423a.push(l1Var);
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    private l1(i iVar, i iVar2) {
        this.f20416f = iVar;
        this.f20417g = iVar2;
        int size = iVar.size();
        this.f20418h = size;
        this.f20415e = size + iVar2.size();
        this.f20419i = Math.max(iVar.p(), iVar2.p()) + 1;
    }
}
