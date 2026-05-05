package com.google.protobuf;

import com.google.protobuf.z1;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: classes4.dex */
final class k implements k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f20401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20404d = 0;

    /* JADX INFO: compiled from: CodedInputStreamReader.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20405a;

        static {
            int[] iArr = new int[z1.b.values().length];
            f20405a = iArr;
            try {
                iArr[z1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20405a[z1.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20405a[z1.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20405a[z1.b.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20405a[z1.b.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20405a[z1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20405a[z1.b.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20405a[z1.b.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20405a[z1.b.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20405a[z1.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20405a[z1.b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20405a[z1.b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f20405a[z1.b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f20405a[z1.b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f20405a[z1.b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f20405a[z1.b.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f20405a[z1.b.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private k(j jVar) {
        j jVar2 = (j) b0.b(jVar, "input");
        this.f20401a = jVar2;
        jVar2.f20353d = this;
    }

    public static k h(j jVar) {
        k kVar = jVar.f20353d;
        return kVar != null ? kVar : new k(jVar);
    }

    private <T> void i(T t11, m1<T> m1Var, p pVar) throws IOException {
        int i11 = this.f20403c;
        this.f20403c = z1.c(z1.a(this.f20402b), 4);
        try {
            m1Var.b(t11, this, pVar);
            if (this.f20402b == this.f20403c) {
            } else {
                throw InvalidProtocolBufferException.h();
            }
        } finally {
            this.f20403c = i11;
        }
    }

    private <T> void j(T t11, m1<T> m1Var, p pVar) throws IOException {
        int iF = this.f20401a.F();
        j jVar = this.f20401a;
        if (jVar.f20350a >= jVar.f20351b) {
            throw InvalidProtocolBufferException.i();
        }
        int iO = jVar.o(iF);
        this.f20401a.f20350a++;
        m1Var.b(t11, this, pVar);
        this.f20401a.a(0);
        r5.f20350a--;
        this.f20401a.n(iO);
    }

    private Object k(z1.b bVar, Class<?> cls, p pVar) throws IOException {
        switch (a.f20405a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(readBool());
            case 2:
                return readBytes();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(readEnum());
            case 5:
                return Integer.valueOf(readFixed32());
            case 6:
                return Long.valueOf(readFixed64());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(readInt32());
            case 9:
                return Long.valueOf(readInt64());
            case 10:
                return e(cls, pVar);
            case 11:
                return Integer.valueOf(readSFixed32());
            case 12:
                return Long.valueOf(readSFixed64());
            case 13:
                return Integer.valueOf(readSInt32());
            case 14:
                return Long.valueOf(readSInt64());
            case 15:
                return readStringRequireUtf8();
            case 16:
                return Integer.valueOf(readUInt32());
            case 17:
                return Long.valueOf(readUInt64());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private <T> T l(m1<T> m1Var, p pVar) throws IOException {
        T tNewInstance = m1Var.newInstance();
        i(tNewInstance, m1Var, pVar);
        m1Var.makeImmutable(tNewInstance);
        return tNewInstance;
    }

    private <T> T m(m1<T> m1Var, p pVar) throws IOException {
        T tNewInstance = m1Var.newInstance();
        j(tNewInstance, m1Var, pVar);
        m1Var.makeImmutable(tNewInstance);
        return tNewInstance;
    }

    private void o(int i11) throws IOException {
        if (this.f20401a.e() != i11) {
            throw InvalidProtocolBufferException.m();
        }
    }

    private void p(int i11) throws IOException {
        if (z1.b(this.f20402b) != i11) {
            throw InvalidProtocolBufferException.e();
        }
    }

    private void q(int i11) throws IOException {
        if ((i11 & 3) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    private void r(int i11) throws IOException {
        if ((i11 & 7) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.k1
    @Deprecated
    public <T> void a(List<T> list, m1<T> m1Var, p pVar) throws IOException {
        int iE;
        if (z1.b(this.f20402b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i11 = this.f20402b;
        do {
            list.add(l(m1Var, pVar));
            if (this.f20401a.f() || this.f20404d != 0) {
                return;
            } else {
                iE = this.f20401a.E();
            }
        } while (iE == i11);
        this.f20404d = iE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.k1
    public <T> void b(List<T> list, m1<T> m1Var, p pVar) throws IOException {
        int iE;
        if (z1.b(this.f20402b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i11 = this.f20402b;
        do {
            list.add(m(m1Var, pVar));
            if (this.f20401a.f() || this.f20404d != 0) {
                return;
            } else {
                iE = this.f20401a.E();
            }
        } while (iE == i11);
        this.f20404d = iE;
    }

    @Override // com.google.protobuf.k1
    @Deprecated
    public <T> T c(Class<T> cls, p pVar) throws IOException {
        p(3);
        return (T) l(h1.a().c(cls), pVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r7.f20401a.n(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.k1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <K, V> void d(java.util.Map<K, V> r8, com.google.protobuf.n0.a<K, V> r9, com.google.protobuf.p r10) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 2
            r7.p(r0)
            com.google.protobuf.j r1 = r7.f20401a
            int r1 = r1.F()
            com.google.protobuf.j r2 = r7.f20401a
            int r1 = r2.o(r1)
            K r2 = r9.f20437b
            V r3 = r9.f20439d
        L14:
            int r4 = r7.getFieldNumber()     // Catch: java.lang.Throwable -> L3a
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5e
            com.google.protobuf.j r5 = r7.f20401a     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.f()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L26
            goto L5e
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L49
            if (r4 == r0) goto L3c
            boolean r4 = r7.skipField()     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            if (r4 == 0) goto L34
            goto L14
        L34:
            com.google.protobuf.InvalidProtocolBufferException r4 = new com.google.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            throw r4     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
        L3a:
            r8 = move-exception
            goto L67
        L3c:
            com.google.protobuf.z1$b r4 = r9.f20438c     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            V r5 = r9.f20439d     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Object r3 = r7.k(r4, r5, r10)     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L49:
            com.google.protobuf.z1$b r4 = r9.f20436a     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r5 = 0
            java.lang.Object r2 = r7.k(r4, r5, r5)     // Catch: java.lang.Throwable -> L3a com.google.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L51:
            boolean r4 = r7.skipField()     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L58
            goto L14
        L58:
            com.google.protobuf.InvalidProtocolBufferException r8 = new com.google.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L3a
            throw r8     // Catch: java.lang.Throwable -> L3a
        L5e:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L3a
            com.google.protobuf.j r8 = r7.f20401a
            r8.n(r1)
            return
        L67:
            com.google.protobuf.j r9 = r7.f20401a
            r9.n(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.k.d(java.util.Map, com.google.protobuf.n0$a, com.google.protobuf.p):void");
    }

    @Override // com.google.protobuf.k1
    public <T> T e(Class<T> cls, p pVar) throws IOException {
        p(2);
        return (T) m(h1.a().c(cls), pVar);
    }

    @Override // com.google.protobuf.k1
    public <T> void f(T t11, m1<T> m1Var, p pVar) throws IOException {
        p(3);
        i(t11, m1Var, pVar);
    }

    @Override // com.google.protobuf.k1
    public <T> void g(T t11, m1<T> m1Var, p pVar) throws IOException {
        p(2);
        j(t11, m1Var, pVar);
    }

    @Override // com.google.protobuf.k1
    public int getFieldNumber() throws IOException {
        int i11 = this.f20404d;
        if (i11 != 0) {
            this.f20402b = i11;
            this.f20404d = 0;
        } else {
            this.f20402b = this.f20401a.E();
        }
        int i12 = this.f20402b;
        if (i12 == 0 || i12 == this.f20403c) {
            return Integer.MAX_VALUE;
        }
        return z1.a(i12);
    }

    @Override // com.google.protobuf.k1
    public int getTag() {
        return this.f20402b;
    }

    public void n(List<String> list, boolean z11) throws IOException {
        int iE;
        int iE2;
        if (z1.b(this.f20402b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        if (!(list instanceof j0) || z11) {
            do {
                list.add(z11 ? readStringRequireUtf8() : readString());
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE = this.f20401a.E();
                }
            } while (iE == this.f20402b);
            this.f20404d = iE;
            return;
        }
        j0 j0Var = (j0) list;
        do {
            j0Var.z(readBytes());
            if (this.f20401a.f()) {
                return;
            } else {
                iE2 = this.f20401a.E();
            }
        } while (iE2 == this.f20402b);
        this.f20404d = iE2;
    }

    @Override // com.google.protobuf.k1
    public boolean readBool() throws IOException {
        p(0);
        return this.f20401a.p();
    }

    @Override // com.google.protobuf.k1
    public void readBoolList(List<Boolean> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof g)) {
            int iB = z1.b(this.f20402b);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.f20401a.p()));
                    if (this.f20401a.f()) {
                        return;
                    } else {
                        iE = this.f20401a.E();
                    }
                } while (iE == this.f20402b);
                this.f20404d = iE;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE3 = this.f20401a.e() + this.f20401a.F();
            do {
                list.add(Boolean.valueOf(this.f20401a.p()));
            } while (this.f20401a.e() < iE3);
            o(iE3);
            return;
        }
        g gVar = (g) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 0) {
            do {
                gVar.addBoolean(this.f20401a.p());
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE2 = this.f20401a.E();
                }
            } while (iE2 == this.f20402b);
            this.f20404d = iE2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE4 = this.f20401a.e() + this.f20401a.F();
        do {
            gVar.addBoolean(this.f20401a.p());
        } while (this.f20401a.e() < iE4);
        o(iE4);
    }

    @Override // com.google.protobuf.k1
    public i readBytes() throws IOException {
        p(2);
        return this.f20401a.q();
    }

    @Override // com.google.protobuf.k1
    public void readBytesList(List<i> list) throws IOException {
        int iE;
        if (z1.b(this.f20402b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(readBytes());
            if (this.f20401a.f()) {
                return;
            } else {
                iE = this.f20401a.E();
            }
        } while (iE == this.f20402b);
        this.f20404d = iE;
    }

    @Override // com.google.protobuf.k1
    public double readDouble() throws IOException {
        p(1);
        return this.f20401a.r();
    }

    @Override // com.google.protobuf.k1
    public void readDoubleList(List<Double> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof m)) {
            int iB = z1.b(this.f20402b);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.f20401a.r()));
                    if (this.f20401a.f()) {
                        return;
                    } else {
                        iE = this.f20401a.E();
                    }
                } while (iE == this.f20402b);
                this.f20404d = iE;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF = this.f20401a.F();
            r(iF);
            int iE3 = this.f20401a.e() + iF;
            do {
                list.add(Double.valueOf(this.f20401a.r()));
            } while (this.f20401a.e() < iE3);
            return;
        }
        m mVar = (m) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 1) {
            do {
                mVar.addDouble(this.f20401a.r());
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE2 = this.f20401a.E();
                }
            } while (iE2 == this.f20402b);
            this.f20404d = iE2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iF2 = this.f20401a.F();
        r(iF2);
        int iE4 = this.f20401a.e() + iF2;
        do {
            mVar.addDouble(this.f20401a.r());
        } while (this.f20401a.e() < iE4);
    }

    @Override // com.google.protobuf.k1
    public int readEnum() throws IOException {
        p(0);
        return this.f20401a.s();
    }

    @Override // com.google.protobuf.k1
    public void readEnumList(List<Integer> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof a0)) {
            int iB = z1.b(this.f20402b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f20401a.s()));
                    if (this.f20401a.f()) {
                        return;
                    } else {
                        iE = this.f20401a.E();
                    }
                } while (iE == this.f20402b);
                this.f20404d = iE;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE3 = this.f20401a.e() + this.f20401a.F();
            do {
                list.add(Integer.valueOf(this.f20401a.s()));
            } while (this.f20401a.e() < iE3);
            o(iE3);
            return;
        }
        a0 a0Var = (a0) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 0) {
            do {
                a0Var.addInt(this.f20401a.s());
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE2 = this.f20401a.E();
                }
            } while (iE2 == this.f20402b);
            this.f20404d = iE2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE4 = this.f20401a.e() + this.f20401a.F();
        do {
            a0Var.addInt(this.f20401a.s());
        } while (this.f20401a.e() < iE4);
        o(iE4);
    }

    @Override // com.google.protobuf.k1
    public int readFixed32() throws IOException {
        p(5);
        return this.f20401a.t();
    }

    @Override // com.google.protobuf.k1
    public void readFixed32List(List<Integer> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof a0)) {
            int iB = z1.b(this.f20402b);
            if (iB == 2) {
                int iF = this.f20401a.F();
                q(iF);
                int iE3 = this.f20401a.e() + iF;
                do {
                    list.add(Integer.valueOf(this.f20401a.t()));
                } while (this.f20401a.e() < iE3);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f20401a.t()));
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE = this.f20401a.E();
                }
            } while (iE == this.f20402b);
            this.f20404d = iE;
            return;
        }
        a0 a0Var = (a0) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 2) {
            int iF2 = this.f20401a.F();
            q(iF2);
            int iE4 = this.f20401a.e() + iF2;
            do {
                a0Var.addInt(this.f20401a.t());
            } while (this.f20401a.e() < iE4);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            a0Var.addInt(this.f20401a.t());
            if (this.f20401a.f()) {
                return;
            } else {
                iE2 = this.f20401a.E();
            }
        } while (iE2 == this.f20402b);
        this.f20404d = iE2;
    }

    @Override // com.google.protobuf.k1
    public long readFixed64() throws IOException {
        p(1);
        return this.f20401a.u();
    }

    @Override // com.google.protobuf.k1
    public void readFixed64List(List<Long> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof l0)) {
            int iB = z1.b(this.f20402b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f20401a.u()));
                    if (this.f20401a.f()) {
                        return;
                    } else {
                        iE = this.f20401a.E();
                    }
                } while (iE == this.f20402b);
                this.f20404d = iE;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF = this.f20401a.F();
            r(iF);
            int iE3 = this.f20401a.e() + iF;
            do {
                list.add(Long.valueOf(this.f20401a.u()));
            } while (this.f20401a.e() < iE3);
            return;
        }
        l0 l0Var = (l0) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 1) {
            do {
                l0Var.addLong(this.f20401a.u());
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE2 = this.f20401a.E();
                }
            } while (iE2 == this.f20402b);
            this.f20404d = iE2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iF2 = this.f20401a.F();
        r(iF2);
        int iE4 = this.f20401a.e() + iF2;
        do {
            l0Var.addLong(this.f20401a.u());
        } while (this.f20401a.e() < iE4);
    }

    @Override // com.google.protobuf.k1
    public float readFloat() throws IOException {
        p(5);
        return this.f20401a.v();
    }

    @Override // com.google.protobuf.k1
    public void readFloatList(List<Float> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof w)) {
            int iB = z1.b(this.f20402b);
            if (iB == 2) {
                int iF = this.f20401a.F();
                q(iF);
                int iE3 = this.f20401a.e() + iF;
                do {
                    list.add(Float.valueOf(this.f20401a.v()));
                } while (this.f20401a.e() < iE3);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Float.valueOf(this.f20401a.v()));
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE = this.f20401a.E();
                }
            } while (iE == this.f20402b);
            this.f20404d = iE;
            return;
        }
        w wVar = (w) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 2) {
            int iF2 = this.f20401a.F();
            q(iF2);
            int iE4 = this.f20401a.e() + iF2;
            do {
                wVar.addFloat(this.f20401a.v());
            } while (this.f20401a.e() < iE4);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            wVar.addFloat(this.f20401a.v());
            if (this.f20401a.f()) {
                return;
            } else {
                iE2 = this.f20401a.E();
            }
        } while (iE2 == this.f20402b);
        this.f20404d = iE2;
    }

    @Override // com.google.protobuf.k1
    public int readInt32() throws IOException {
        p(0);
        return this.f20401a.w();
    }

    @Override // com.google.protobuf.k1
    public void readInt32List(List<Integer> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof a0)) {
            int iB = z1.b(this.f20402b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f20401a.w()));
                    if (this.f20401a.f()) {
                        return;
                    } else {
                        iE = this.f20401a.E();
                    }
                } while (iE == this.f20402b);
                this.f20404d = iE;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE3 = this.f20401a.e() + this.f20401a.F();
            do {
                list.add(Integer.valueOf(this.f20401a.w()));
            } while (this.f20401a.e() < iE3);
            o(iE3);
            return;
        }
        a0 a0Var = (a0) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 0) {
            do {
                a0Var.addInt(this.f20401a.w());
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE2 = this.f20401a.E();
                }
            } while (iE2 == this.f20402b);
            this.f20404d = iE2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE4 = this.f20401a.e() + this.f20401a.F();
        do {
            a0Var.addInt(this.f20401a.w());
        } while (this.f20401a.e() < iE4);
        o(iE4);
    }

    @Override // com.google.protobuf.k1
    public long readInt64() throws IOException {
        p(0);
        return this.f20401a.x();
    }

    @Override // com.google.protobuf.k1
    public void readInt64List(List<Long> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof l0)) {
            int iB = z1.b(this.f20402b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f20401a.x()));
                    if (this.f20401a.f()) {
                        return;
                    } else {
                        iE = this.f20401a.E();
                    }
                } while (iE == this.f20402b);
                this.f20404d = iE;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE3 = this.f20401a.e() + this.f20401a.F();
            do {
                list.add(Long.valueOf(this.f20401a.x()));
            } while (this.f20401a.e() < iE3);
            o(iE3);
            return;
        }
        l0 l0Var = (l0) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 0) {
            do {
                l0Var.addLong(this.f20401a.x());
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE2 = this.f20401a.E();
                }
            } while (iE2 == this.f20402b);
            this.f20404d = iE2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE4 = this.f20401a.e() + this.f20401a.F();
        do {
            l0Var.addLong(this.f20401a.x());
        } while (this.f20401a.e() < iE4);
        o(iE4);
    }

    @Override // com.google.protobuf.k1
    public int readSFixed32() throws IOException {
        p(5);
        return this.f20401a.y();
    }

    @Override // com.google.protobuf.k1
    public void readSFixed32List(List<Integer> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof a0)) {
            int iB = z1.b(this.f20402b);
            if (iB == 2) {
                int iF = this.f20401a.F();
                q(iF);
                int iE3 = this.f20401a.e() + iF;
                do {
                    list.add(Integer.valueOf(this.f20401a.y()));
                } while (this.f20401a.e() < iE3);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f20401a.y()));
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE = this.f20401a.E();
                }
            } while (iE == this.f20402b);
            this.f20404d = iE;
            return;
        }
        a0 a0Var = (a0) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 2) {
            int iF2 = this.f20401a.F();
            q(iF2);
            int iE4 = this.f20401a.e() + iF2;
            do {
                a0Var.addInt(this.f20401a.y());
            } while (this.f20401a.e() < iE4);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            a0Var.addInt(this.f20401a.y());
            if (this.f20401a.f()) {
                return;
            } else {
                iE2 = this.f20401a.E();
            }
        } while (iE2 == this.f20402b);
        this.f20404d = iE2;
    }

    @Override // com.google.protobuf.k1
    public long readSFixed64() throws IOException {
        p(1);
        return this.f20401a.z();
    }

    @Override // com.google.protobuf.k1
    public void readSFixed64List(List<Long> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof l0)) {
            int iB = z1.b(this.f20402b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f20401a.z()));
                    if (this.f20401a.f()) {
                        return;
                    } else {
                        iE = this.f20401a.E();
                    }
                } while (iE == this.f20402b);
                this.f20404d = iE;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF = this.f20401a.F();
            r(iF);
            int iE3 = this.f20401a.e() + iF;
            do {
                list.add(Long.valueOf(this.f20401a.z()));
            } while (this.f20401a.e() < iE3);
            return;
        }
        l0 l0Var = (l0) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 1) {
            do {
                l0Var.addLong(this.f20401a.z());
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE2 = this.f20401a.E();
                }
            } while (iE2 == this.f20402b);
            this.f20404d = iE2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iF2 = this.f20401a.F();
        r(iF2);
        int iE4 = this.f20401a.e() + iF2;
        do {
            l0Var.addLong(this.f20401a.z());
        } while (this.f20401a.e() < iE4);
    }

    @Override // com.google.protobuf.k1
    public int readSInt32() throws IOException {
        p(0);
        return this.f20401a.A();
    }

    @Override // com.google.protobuf.k1
    public void readSInt32List(List<Integer> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof a0)) {
            int iB = z1.b(this.f20402b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f20401a.A()));
                    if (this.f20401a.f()) {
                        return;
                    } else {
                        iE = this.f20401a.E();
                    }
                } while (iE == this.f20402b);
                this.f20404d = iE;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE3 = this.f20401a.e() + this.f20401a.F();
            do {
                list.add(Integer.valueOf(this.f20401a.A()));
            } while (this.f20401a.e() < iE3);
            o(iE3);
            return;
        }
        a0 a0Var = (a0) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 0) {
            do {
                a0Var.addInt(this.f20401a.A());
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE2 = this.f20401a.E();
                }
            } while (iE2 == this.f20402b);
            this.f20404d = iE2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE4 = this.f20401a.e() + this.f20401a.F();
        do {
            a0Var.addInt(this.f20401a.A());
        } while (this.f20401a.e() < iE4);
        o(iE4);
    }

    @Override // com.google.protobuf.k1
    public long readSInt64() throws IOException {
        p(0);
        return this.f20401a.B();
    }

    @Override // com.google.protobuf.k1
    public void readSInt64List(List<Long> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof l0)) {
            int iB = z1.b(this.f20402b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f20401a.B()));
                    if (this.f20401a.f()) {
                        return;
                    } else {
                        iE = this.f20401a.E();
                    }
                } while (iE == this.f20402b);
                this.f20404d = iE;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE3 = this.f20401a.e() + this.f20401a.F();
            do {
                list.add(Long.valueOf(this.f20401a.B()));
            } while (this.f20401a.e() < iE3);
            o(iE3);
            return;
        }
        l0 l0Var = (l0) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 0) {
            do {
                l0Var.addLong(this.f20401a.B());
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE2 = this.f20401a.E();
                }
            } while (iE2 == this.f20402b);
            this.f20404d = iE2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE4 = this.f20401a.e() + this.f20401a.F();
        do {
            l0Var.addLong(this.f20401a.B());
        } while (this.f20401a.e() < iE4);
        o(iE4);
    }

    @Override // com.google.protobuf.k1
    public String readString() throws IOException {
        p(2);
        return this.f20401a.C();
    }

    @Override // com.google.protobuf.k1
    public void readStringList(List<String> list) throws IOException {
        n(list, false);
    }

    @Override // com.google.protobuf.k1
    public void readStringListRequireUtf8(List<String> list) throws IOException {
        n(list, true);
    }

    @Override // com.google.protobuf.k1
    public String readStringRequireUtf8() throws IOException {
        p(2);
        return this.f20401a.D();
    }

    @Override // com.google.protobuf.k1
    public int readUInt32() throws IOException {
        p(0);
        return this.f20401a.F();
    }

    @Override // com.google.protobuf.k1
    public void readUInt32List(List<Integer> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof a0)) {
            int iB = z1.b(this.f20402b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f20401a.F()));
                    if (this.f20401a.f()) {
                        return;
                    } else {
                        iE = this.f20401a.E();
                    }
                } while (iE == this.f20402b);
                this.f20404d = iE;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE3 = this.f20401a.e() + this.f20401a.F();
            do {
                list.add(Integer.valueOf(this.f20401a.F()));
            } while (this.f20401a.e() < iE3);
            o(iE3);
            return;
        }
        a0 a0Var = (a0) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 0) {
            do {
                a0Var.addInt(this.f20401a.F());
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE2 = this.f20401a.E();
                }
            } while (iE2 == this.f20402b);
            this.f20404d = iE2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE4 = this.f20401a.e() + this.f20401a.F();
        do {
            a0Var.addInt(this.f20401a.F());
        } while (this.f20401a.e() < iE4);
        o(iE4);
    }

    @Override // com.google.protobuf.k1
    public long readUInt64() throws IOException {
        p(0);
        return this.f20401a.G();
    }

    @Override // com.google.protobuf.k1
    public void readUInt64List(List<Long> list) throws IOException {
        int iE;
        int iE2;
        if (!(list instanceof l0)) {
            int iB = z1.b(this.f20402b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f20401a.G()));
                    if (this.f20401a.f()) {
                        return;
                    } else {
                        iE = this.f20401a.E();
                    }
                } while (iE == this.f20402b);
                this.f20404d = iE;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE3 = this.f20401a.e() + this.f20401a.F();
            do {
                list.add(Long.valueOf(this.f20401a.G()));
            } while (this.f20401a.e() < iE3);
            o(iE3);
            return;
        }
        l0 l0Var = (l0) list;
        int iB2 = z1.b(this.f20402b);
        if (iB2 == 0) {
            do {
                l0Var.addLong(this.f20401a.G());
                if (this.f20401a.f()) {
                    return;
                } else {
                    iE2 = this.f20401a.E();
                }
            } while (iE2 == this.f20402b);
            this.f20404d = iE2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE4 = this.f20401a.e() + this.f20401a.F();
        do {
            l0Var.addLong(this.f20401a.G());
        } while (this.f20401a.e() < iE4);
        o(iE4);
    }

    @Override // com.google.protobuf.k1
    public boolean skipField() throws IOException {
        int i11;
        if (this.f20401a.f() || (i11 = this.f20402b) == this.f20403c) {
            return false;
        }
        return this.f20401a.J(i11);
    }
}
