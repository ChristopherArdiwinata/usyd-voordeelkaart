package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.i0;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: classes4.dex */
final class j implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f18820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18823d = 0;

    private j(i iVar) {
        i iVar2 = (i) z.b(iVar, "input");
        this.f18820a = iVar2;
        iVar2.f18796d = this;
    }

    public static j h(i iVar) {
        j jVar = iVar.f18796d;
        return jVar != null ? jVar : new j(iVar);
    }

    private <T> void i(T t11, e1<T> e1Var, o oVar) throws IOException {
        int i11 = this.f18822c;
        this.f18822c = q1.c(q1.a(this.f18821b), 4);
        try {
            e1Var.b(t11, this, oVar);
            if (this.f18821b == this.f18822c) {
            } else {
                throw InvalidProtocolBufferException.h();
            }
        } finally {
            this.f18822c = i11;
        }
    }

    private <T> void j(T t11, e1<T> e1Var, o oVar) throws IOException {
        int iC = this.f18820a.C();
        i iVar = this.f18820a;
        if (iVar.f18793a >= iVar.f18794b) {
            throw InvalidProtocolBufferException.i();
        }
        int iL = iVar.l(iC);
        this.f18820a.f18793a++;
        e1Var.b(t11, this, oVar);
        this.f18820a.a(0);
        r5.f18793a--;
        this.f18820a.k(iL);
    }

    private <T> T k(e1<T> e1Var, o oVar) throws IOException {
        T tNewInstance = e1Var.newInstance();
        i(tNewInstance, e1Var, oVar);
        e1Var.makeImmutable(tNewInstance);
        return tNewInstance;
    }

    private <T> T l(e1<T> e1Var, o oVar) throws IOException {
        T tNewInstance = e1Var.newInstance();
        j(tNewInstance, e1Var, oVar);
        e1Var.makeImmutable(tNewInstance);
        return tNewInstance;
    }

    private void n(int i11) throws IOException {
        if (this.f18820a.d() != i11) {
            throw InvalidProtocolBufferException.m();
        }
    }

    private void o(int i11) throws IOException {
        if (q1.b(this.f18821b) != i11) {
            throw InvalidProtocolBufferException.e();
        }
    }

    private void p(int i11) throws IOException {
        if ((i11 & 3) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    private void q(int i11) throws IOException {
        if ((i11 & 7) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public <T> void a(T t11, e1<T> e1Var, o oVar) throws IOException {
        o(3);
        i(t11, e1Var, oVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    @Deprecated
    public <T> T b(Class<T> cls, o oVar) throws IOException {
        o(3);
        return (T) k(a1.a().c(cls), oVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public <K, V> void c(Map<K, V> map, i0.a<K, V> aVar, o oVar) throws IOException {
        o(2);
        this.f18820a.l(this.f18820a.C());
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public <T> void d(T t11, e1<T> e1Var, o oVar) throws IOException {
        o(2);
        j(t11, e1Var, oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public <T> void e(List<T> list, e1<T> e1Var, o oVar) throws IOException {
        int iB;
        if (q1.b(this.f18821b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i11 = this.f18821b;
        do {
            list.add(l(e1Var, oVar));
            if (this.f18820a.e() || this.f18823d != 0) {
                return;
            } else {
                iB = this.f18820a.B();
            }
        } while (iB == i11);
        this.f18823d = iB;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public <T> T f(Class<T> cls, o oVar) throws IOException {
        o(2);
        return (T) l(a1.a().c(cls), oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.d1
    @Deprecated
    public <T> void g(List<T> list, e1<T> e1Var, o oVar) throws IOException {
        int iB;
        if (q1.b(this.f18821b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i11 = this.f18821b;
        do {
            list.add(k(e1Var, oVar));
            if (this.f18820a.e() || this.f18823d != 0) {
                return;
            } else {
                iB = this.f18820a.B();
            }
        } while (iB == i11);
        this.f18823d = iB;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int getFieldNumber() throws IOException {
        int i11 = this.f18823d;
        if (i11 != 0) {
            this.f18821b = i11;
            this.f18823d = 0;
        } else {
            this.f18821b = this.f18820a.B();
        }
        int i12 = this.f18821b;
        if (i12 == 0 || i12 == this.f18822c) {
            return Integer.MAX_VALUE;
        }
        return q1.a(i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int getTag() {
        return this.f18821b;
    }

    public void m(List<String> list, boolean z11) throws IOException {
        int iB;
        int iB2;
        if (q1.b(this.f18821b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        if (!(list instanceof e0) || z11) {
            do {
                list.add(z11 ? readStringRequireUtf8() : readString());
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB = this.f18820a.B();
                }
            } while (iB == this.f18821b);
            this.f18823d = iB;
            return;
        }
        e0 e0Var = (e0) list;
        do {
            e0Var.T0(readBytes());
            if (this.f18820a.e()) {
                return;
            } else {
                iB2 = this.f18820a.B();
            }
        } while (iB2 == this.f18821b);
        this.f18823d = iB2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public boolean readBool() throws IOException {
        o(0);
        return this.f18820a.m();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readBoolList(List<Boolean> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof f)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 0) {
                do {
                    list.add(Boolean.valueOf(this.f18820a.m()));
                    if (this.f18820a.e()) {
                        return;
                    } else {
                        iB = this.f18820a.B();
                    }
                } while (iB == this.f18821b);
                this.f18823d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f18820a.d() + this.f18820a.C();
            do {
                list.add(Boolean.valueOf(this.f18820a.m()));
            } while (this.f18820a.d() < iD);
            n(iD);
            return;
        }
        f fVar = (f) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 0) {
            do {
                fVar.addBoolean(this.f18820a.m());
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB2 = this.f18820a.B();
                }
            } while (iB2 == this.f18821b);
            this.f18823d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f18820a.d() + this.f18820a.C();
        do {
            fVar.addBoolean(this.f18820a.m());
        } while (this.f18820a.d() < iD2);
        n(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public h readBytes() throws IOException {
        o(2);
        return this.f18820a.n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readBytesList(List<h> list) throws IOException {
        int iB;
        if (q1.b(this.f18821b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(readBytes());
            if (this.f18820a.e()) {
                return;
            } else {
                iB = this.f18820a.B();
            }
        } while (iB == this.f18821b);
        this.f18823d = iB;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public double readDouble() throws IOException {
        o(1);
        return this.f18820a.o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readDoubleList(List<Double> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof l)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 1) {
                do {
                    list.add(Double.valueOf(this.f18820a.o()));
                    if (this.f18820a.e()) {
                        return;
                    } else {
                        iB = this.f18820a.B();
                    }
                } while (iB == this.f18821b);
                this.f18823d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iC = this.f18820a.C();
            q(iC);
            int iD = this.f18820a.d() + iC;
            do {
                list.add(Double.valueOf(this.f18820a.o()));
            } while (this.f18820a.d() < iD);
            return;
        }
        l lVar = (l) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 1) {
            do {
                lVar.addDouble(this.f18820a.o());
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB2 = this.f18820a.B();
                }
            } while (iB2 == this.f18821b);
            this.f18823d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iC2 = this.f18820a.C();
        q(iC2);
        int iD2 = this.f18820a.d() + iC2;
        do {
            lVar.addDouble(this.f18820a.o());
        } while (this.f18820a.d() < iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int readEnum() throws IOException {
        o(0);
        return this.f18820a.p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readEnumList(List<Integer> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof y)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 0) {
                do {
                    list.add(Integer.valueOf(this.f18820a.p()));
                    if (this.f18820a.e()) {
                        return;
                    } else {
                        iB = this.f18820a.B();
                    }
                } while (iB == this.f18821b);
                this.f18823d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f18820a.d() + this.f18820a.C();
            do {
                list.add(Integer.valueOf(this.f18820a.p()));
            } while (this.f18820a.d() < iD);
            n(iD);
            return;
        }
        y yVar = (y) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 0) {
            do {
                yVar.addInt(this.f18820a.p());
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB2 = this.f18820a.B();
                }
            } while (iB2 == this.f18821b);
            this.f18823d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f18820a.d() + this.f18820a.C();
        do {
            yVar.addInt(this.f18820a.p());
        } while (this.f18820a.d() < iD2);
        n(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int readFixed32() throws IOException {
        o(5);
        return this.f18820a.q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readFixed32List(List<Integer> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof y)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 2) {
                int iC = this.f18820a.C();
                p(iC);
                int iD = this.f18820a.d() + iC;
                do {
                    list.add(Integer.valueOf(this.f18820a.q()));
                } while (this.f18820a.d() < iD);
                return;
            }
            if (iB3 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f18820a.q()));
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB = this.f18820a.B();
                }
            } while (iB == this.f18821b);
            this.f18823d = iB;
            return;
        }
        y yVar = (y) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 2) {
            int iC2 = this.f18820a.C();
            p(iC2);
            int iD2 = this.f18820a.d() + iC2;
            do {
                yVar.addInt(this.f18820a.q());
            } while (this.f18820a.d() < iD2);
            return;
        }
        if (iB4 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            yVar.addInt(this.f18820a.q());
            if (this.f18820a.e()) {
                return;
            } else {
                iB2 = this.f18820a.B();
            }
        } while (iB2 == this.f18821b);
        this.f18823d = iB2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public long readFixed64() throws IOException {
        o(1);
        return this.f18820a.r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readFixed64List(List<Long> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof g0)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 1) {
                do {
                    list.add(Long.valueOf(this.f18820a.r()));
                    if (this.f18820a.e()) {
                        return;
                    } else {
                        iB = this.f18820a.B();
                    }
                } while (iB == this.f18821b);
                this.f18823d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iC = this.f18820a.C();
            q(iC);
            int iD = this.f18820a.d() + iC;
            do {
                list.add(Long.valueOf(this.f18820a.r()));
            } while (this.f18820a.d() < iD);
            return;
        }
        g0 g0Var = (g0) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 1) {
            do {
                g0Var.addLong(this.f18820a.r());
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB2 = this.f18820a.B();
                }
            } while (iB2 == this.f18821b);
            this.f18823d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iC2 = this.f18820a.C();
        q(iC2);
        int iD2 = this.f18820a.d() + iC2;
        do {
            g0Var.addLong(this.f18820a.r());
        } while (this.f18820a.d() < iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public float readFloat() throws IOException {
        o(5);
        return this.f18820a.s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readFloatList(List<Float> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof v)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 2) {
                int iC = this.f18820a.C();
                p(iC);
                int iD = this.f18820a.d() + iC;
                do {
                    list.add(Float.valueOf(this.f18820a.s()));
                } while (this.f18820a.d() < iD);
                return;
            }
            if (iB3 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Float.valueOf(this.f18820a.s()));
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB = this.f18820a.B();
                }
            } while (iB == this.f18821b);
            this.f18823d = iB;
            return;
        }
        v vVar = (v) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 2) {
            int iC2 = this.f18820a.C();
            p(iC2);
            int iD2 = this.f18820a.d() + iC2;
            do {
                vVar.addFloat(this.f18820a.s());
            } while (this.f18820a.d() < iD2);
            return;
        }
        if (iB4 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            vVar.addFloat(this.f18820a.s());
            if (this.f18820a.e()) {
                return;
            } else {
                iB2 = this.f18820a.B();
            }
        } while (iB2 == this.f18821b);
        this.f18823d = iB2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int readInt32() throws IOException {
        o(0);
        return this.f18820a.t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readInt32List(List<Integer> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof y)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 0) {
                do {
                    list.add(Integer.valueOf(this.f18820a.t()));
                    if (this.f18820a.e()) {
                        return;
                    } else {
                        iB = this.f18820a.B();
                    }
                } while (iB == this.f18821b);
                this.f18823d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f18820a.d() + this.f18820a.C();
            do {
                list.add(Integer.valueOf(this.f18820a.t()));
            } while (this.f18820a.d() < iD);
            n(iD);
            return;
        }
        y yVar = (y) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 0) {
            do {
                yVar.addInt(this.f18820a.t());
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB2 = this.f18820a.B();
                }
            } while (iB2 == this.f18821b);
            this.f18823d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f18820a.d() + this.f18820a.C();
        do {
            yVar.addInt(this.f18820a.t());
        } while (this.f18820a.d() < iD2);
        n(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public long readInt64() throws IOException {
        o(0);
        return this.f18820a.u();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readInt64List(List<Long> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof g0)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 0) {
                do {
                    list.add(Long.valueOf(this.f18820a.u()));
                    if (this.f18820a.e()) {
                        return;
                    } else {
                        iB = this.f18820a.B();
                    }
                } while (iB == this.f18821b);
                this.f18823d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f18820a.d() + this.f18820a.C();
            do {
                list.add(Long.valueOf(this.f18820a.u()));
            } while (this.f18820a.d() < iD);
            n(iD);
            return;
        }
        g0 g0Var = (g0) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 0) {
            do {
                g0Var.addLong(this.f18820a.u());
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB2 = this.f18820a.B();
                }
            } while (iB2 == this.f18821b);
            this.f18823d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f18820a.d() + this.f18820a.C();
        do {
            g0Var.addLong(this.f18820a.u());
        } while (this.f18820a.d() < iD2);
        n(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int readSFixed32() throws IOException {
        o(5);
        return this.f18820a.v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readSFixed32List(List<Integer> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof y)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 2) {
                int iC = this.f18820a.C();
                p(iC);
                int iD = this.f18820a.d() + iC;
                do {
                    list.add(Integer.valueOf(this.f18820a.v()));
                } while (this.f18820a.d() < iD);
                return;
            }
            if (iB3 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f18820a.v()));
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB = this.f18820a.B();
                }
            } while (iB == this.f18821b);
            this.f18823d = iB;
            return;
        }
        y yVar = (y) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 2) {
            int iC2 = this.f18820a.C();
            p(iC2);
            int iD2 = this.f18820a.d() + iC2;
            do {
                yVar.addInt(this.f18820a.v());
            } while (this.f18820a.d() < iD2);
            return;
        }
        if (iB4 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            yVar.addInt(this.f18820a.v());
            if (this.f18820a.e()) {
                return;
            } else {
                iB2 = this.f18820a.B();
            }
        } while (iB2 == this.f18821b);
        this.f18823d = iB2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public long readSFixed64() throws IOException {
        o(1);
        return this.f18820a.w();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readSFixed64List(List<Long> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof g0)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 1) {
                do {
                    list.add(Long.valueOf(this.f18820a.w()));
                    if (this.f18820a.e()) {
                        return;
                    } else {
                        iB = this.f18820a.B();
                    }
                } while (iB == this.f18821b);
                this.f18823d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iC = this.f18820a.C();
            q(iC);
            int iD = this.f18820a.d() + iC;
            do {
                list.add(Long.valueOf(this.f18820a.w()));
            } while (this.f18820a.d() < iD);
            return;
        }
        g0 g0Var = (g0) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 1) {
            do {
                g0Var.addLong(this.f18820a.w());
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB2 = this.f18820a.B();
                }
            } while (iB2 == this.f18821b);
            this.f18823d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iC2 = this.f18820a.C();
        q(iC2);
        int iD2 = this.f18820a.d() + iC2;
        do {
            g0Var.addLong(this.f18820a.w());
        } while (this.f18820a.d() < iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int readSInt32() throws IOException {
        o(0);
        return this.f18820a.x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readSInt32List(List<Integer> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof y)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 0) {
                do {
                    list.add(Integer.valueOf(this.f18820a.x()));
                    if (this.f18820a.e()) {
                        return;
                    } else {
                        iB = this.f18820a.B();
                    }
                } while (iB == this.f18821b);
                this.f18823d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f18820a.d() + this.f18820a.C();
            do {
                list.add(Integer.valueOf(this.f18820a.x()));
            } while (this.f18820a.d() < iD);
            n(iD);
            return;
        }
        y yVar = (y) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 0) {
            do {
                yVar.addInt(this.f18820a.x());
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB2 = this.f18820a.B();
                }
            } while (iB2 == this.f18821b);
            this.f18823d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f18820a.d() + this.f18820a.C();
        do {
            yVar.addInt(this.f18820a.x());
        } while (this.f18820a.d() < iD2);
        n(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public long readSInt64() throws IOException {
        o(0);
        return this.f18820a.y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readSInt64List(List<Long> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof g0)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 0) {
                do {
                    list.add(Long.valueOf(this.f18820a.y()));
                    if (this.f18820a.e()) {
                        return;
                    } else {
                        iB = this.f18820a.B();
                    }
                } while (iB == this.f18821b);
                this.f18823d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f18820a.d() + this.f18820a.C();
            do {
                list.add(Long.valueOf(this.f18820a.y()));
            } while (this.f18820a.d() < iD);
            n(iD);
            return;
        }
        g0 g0Var = (g0) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 0) {
            do {
                g0Var.addLong(this.f18820a.y());
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB2 = this.f18820a.B();
                }
            } while (iB2 == this.f18821b);
            this.f18823d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f18820a.d() + this.f18820a.C();
        do {
            g0Var.addLong(this.f18820a.y());
        } while (this.f18820a.d() < iD2);
        n(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public String readString() throws IOException {
        o(2);
        return this.f18820a.z();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readStringList(List<String> list) throws IOException {
        m(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readStringListRequireUtf8(List<String> list) throws IOException {
        m(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public String readStringRequireUtf8() throws IOException {
        o(2);
        return this.f18820a.A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public int readUInt32() throws IOException {
        o(0);
        return this.f18820a.C();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readUInt32List(List<Integer> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof y)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 0) {
                do {
                    list.add(Integer.valueOf(this.f18820a.C()));
                    if (this.f18820a.e()) {
                        return;
                    } else {
                        iB = this.f18820a.B();
                    }
                } while (iB == this.f18821b);
                this.f18823d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f18820a.d() + this.f18820a.C();
            do {
                list.add(Integer.valueOf(this.f18820a.C()));
            } while (this.f18820a.d() < iD);
            n(iD);
            return;
        }
        y yVar = (y) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 0) {
            do {
                yVar.addInt(this.f18820a.C());
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB2 = this.f18820a.B();
                }
            } while (iB2 == this.f18821b);
            this.f18823d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f18820a.d() + this.f18820a.C();
        do {
            yVar.addInt(this.f18820a.C());
        } while (this.f18820a.d() < iD2);
        n(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public long readUInt64() throws IOException {
        o(0);
        return this.f18820a.D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public void readUInt64List(List<Long> list) throws IOException {
        int iB;
        int iB2;
        if (!(list instanceof g0)) {
            int iB3 = q1.b(this.f18821b);
            if (iB3 == 0) {
                do {
                    list.add(Long.valueOf(this.f18820a.D()));
                    if (this.f18820a.e()) {
                        return;
                    } else {
                        iB = this.f18820a.B();
                    }
                } while (iB == this.f18821b);
                this.f18823d = iB;
                return;
            }
            if (iB3 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f18820a.d() + this.f18820a.C();
            do {
                list.add(Long.valueOf(this.f18820a.D()));
            } while (this.f18820a.d() < iD);
            n(iD);
            return;
        }
        g0 g0Var = (g0) list;
        int iB4 = q1.b(this.f18821b);
        if (iB4 == 0) {
            do {
                g0Var.addLong(this.f18820a.D());
                if (this.f18820a.e()) {
                    return;
                } else {
                    iB2 = this.f18820a.B();
                }
            } while (iB2 == this.f18821b);
            this.f18823d = iB2;
            return;
        }
        if (iB4 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f18820a.d() + this.f18820a.C();
        do {
            g0Var.addLong(this.f18820a.D());
        } while (this.f18820a.d() < iD2);
        n(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d1
    public boolean skipField() throws IOException {
        int i11;
        if (this.f18820a.e() || (i11 = this.f18821b) == this.f18822c) {
            return false;
        }
        return this.f18820a.E(i11);
    }
}
