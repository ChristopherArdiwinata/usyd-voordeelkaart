package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.i0;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class i implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f7431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7434d = 0;

    private i(h hVar) {
        h hVar2 = (h) y.b(hVar, "input");
        this.f7431a = hVar2;
        hVar2.f7390d = this;
    }

    public static i h(h hVar) {
        i iVar = hVar.f7390d;
        return iVar != null ? iVar : new i(hVar);
    }

    private <T> void i(T t11, e1<T> e1Var, n nVar) throws IOException {
        int i11 = this.f7433c;
        this.f7433c = p1.c(p1.a(this.f7432b), 4);
        try {
            e1Var.b(t11, this, nVar);
            if (this.f7432b == this.f7433c) {
            } else {
                throw InvalidProtocolBufferException.h();
            }
        } finally {
            this.f7433c = i11;
        }
    }

    private <T> void j(T t11, e1<T> e1Var, n nVar) throws IOException {
        int iD = this.f7431a.D();
        h hVar = this.f7431a;
        if (hVar.f7387a >= hVar.f7388b) {
            throw InvalidProtocolBufferException.i();
        }
        int iM = hVar.m(iD);
        this.f7431a.f7387a++;
        e1Var.b(t11, this, nVar);
        this.f7431a.a(0);
        r5.f7387a--;
        this.f7431a.l(iM);
    }

    private <T> T k(e1<T> e1Var, n nVar) throws IOException {
        T tNewInstance = e1Var.newInstance();
        i(tNewInstance, e1Var, nVar);
        e1Var.makeImmutable(tNewInstance);
        return tNewInstance;
    }

    private <T> T l(e1<T> e1Var, n nVar) throws IOException {
        T tNewInstance = e1Var.newInstance();
        j(tNewInstance, e1Var, nVar);
        e1Var.makeImmutable(tNewInstance);
        return tNewInstance;
    }

    private void n(int i11) throws IOException {
        if (this.f7431a.e() != i11) {
            throw InvalidProtocolBufferException.m();
        }
    }

    private void o(int i11) throws IOException {
        if (p1.b(this.f7432b) != i11) {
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

    @Override // androidx.glance.appwidget.protobuf.d1
    public <K, V> void a(Map<K, V> map, i0.a<K, V> aVar, n nVar) throws IOException {
        o(2);
        this.f7431a.m(this.f7431a.D());
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.glance.appwidget.protobuf.d1
    @Deprecated
    public <T> void b(List<T> list, e1<T> e1Var, n nVar) throws IOException {
        int iC;
        if (p1.b(this.f7432b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i11 = this.f7432b;
        do {
            list.add(k(e1Var, nVar));
            if (this.f7431a.f() || this.f7434d != 0) {
                return;
            } else {
                iC = this.f7431a.C();
            }
        } while (iC == i11);
        this.f7434d = iC;
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    @Deprecated
    public <T> T c(Class<T> cls, n nVar) throws IOException {
        o(3);
        return (T) k(a1.a().c(cls), nVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.glance.appwidget.protobuf.d1
    public <T> void d(List<T> list, e1<T> e1Var, n nVar) throws IOException {
        int iC;
        if (p1.b(this.f7432b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i11 = this.f7432b;
        do {
            list.add(l(e1Var, nVar));
            if (this.f7431a.f() || this.f7434d != 0) {
                return;
            } else {
                iC = this.f7431a.C();
            }
        } while (iC == i11);
        this.f7434d = iC;
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public <T> T e(Class<T> cls, n nVar) throws IOException {
        o(2);
        return (T) l(a1.a().c(cls), nVar);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public <T> void f(T t11, e1<T> e1Var, n nVar) throws IOException {
        o(3);
        i(t11, e1Var, nVar);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public <T> void g(T t11, e1<T> e1Var, n nVar) throws IOException {
        o(2);
        j(t11, e1Var, nVar);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public int getFieldNumber() throws IOException {
        int i11 = this.f7434d;
        if (i11 != 0) {
            this.f7432b = i11;
            this.f7434d = 0;
        } else {
            this.f7432b = this.f7431a.C();
        }
        int i12 = this.f7432b;
        if (i12 == 0 || i12 == this.f7433c) {
            return Integer.MAX_VALUE;
        }
        return p1.a(i12);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public int getTag() {
        return this.f7432b;
    }

    public void m(List<String> list, boolean z11) throws IOException {
        int iC;
        int iC2;
        if (p1.b(this.f7432b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        if (!(list instanceof c0) || z11) {
            do {
                list.add(z11 ? readStringRequireUtf8() : readString());
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC = this.f7431a.C();
                }
            } while (iC == this.f7432b);
            this.f7434d = iC;
            return;
        }
        c0 c0Var = (c0) list;
        do {
            c0Var.h0(readBytes());
            if (this.f7431a.f()) {
                return;
            } else {
                iC2 = this.f7431a.C();
            }
        } while (iC2 == this.f7432b);
        this.f7434d = iC2;
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public boolean readBool() throws IOException {
        o(0);
        return this.f7431a.n();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readBoolList(List<Boolean> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof e)) {
            int iB = p1.b(this.f7432b);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.f7431a.n()));
                    if (this.f7431a.f()) {
                        return;
                    } else {
                        iC = this.f7431a.C();
                    }
                } while (iC == this.f7432b);
                this.f7434d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f7431a.e() + this.f7431a.D();
            do {
                list.add(Boolean.valueOf(this.f7431a.n()));
            } while (this.f7431a.e() < iE);
            n(iE);
            return;
        }
        e eVar = (e) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 0) {
            do {
                eVar.addBoolean(this.f7431a.n());
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC2 = this.f7431a.C();
                }
            } while (iC2 == this.f7432b);
            this.f7434d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f7431a.e() + this.f7431a.D();
        do {
            eVar.addBoolean(this.f7431a.n());
        } while (this.f7431a.e() < iE2);
        n(iE2);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public g readBytes() throws IOException {
        o(2);
        return this.f7431a.o();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readBytesList(List<g> list) throws IOException {
        int iC;
        if (p1.b(this.f7432b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(readBytes());
            if (this.f7431a.f()) {
                return;
            } else {
                iC = this.f7431a.C();
            }
        } while (iC == this.f7432b);
        this.f7434d = iC;
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public double readDouble() throws IOException {
        o(1);
        return this.f7431a.p();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readDoubleList(List<Double> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof k)) {
            int iB = p1.b(this.f7432b);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.f7431a.p()));
                    if (this.f7431a.f()) {
                        return;
                    } else {
                        iC = this.f7431a.C();
                    }
                } while (iC == this.f7432b);
                this.f7434d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f7431a.D();
            q(iD);
            int iE = this.f7431a.e() + iD;
            do {
                list.add(Double.valueOf(this.f7431a.p()));
            } while (this.f7431a.e() < iE);
            return;
        }
        k kVar = (k) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 1) {
            do {
                kVar.addDouble(this.f7431a.p());
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC2 = this.f7431a.C();
                }
            } while (iC2 == this.f7432b);
            this.f7434d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f7431a.D();
        q(iD2);
        int iE2 = this.f7431a.e() + iD2;
        do {
            kVar.addDouble(this.f7431a.p());
        } while (this.f7431a.e() < iE2);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public int readEnum() throws IOException {
        o(0);
        return this.f7431a.q();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readEnumList(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof x)) {
            int iB = p1.b(this.f7432b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f7431a.q()));
                    if (this.f7431a.f()) {
                        return;
                    } else {
                        iC = this.f7431a.C();
                    }
                } while (iC == this.f7432b);
                this.f7434d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f7431a.e() + this.f7431a.D();
            do {
                list.add(Integer.valueOf(this.f7431a.q()));
            } while (this.f7431a.e() < iE);
            n(iE);
            return;
        }
        x xVar = (x) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 0) {
            do {
                xVar.addInt(this.f7431a.q());
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC2 = this.f7431a.C();
                }
            } while (iC2 == this.f7432b);
            this.f7434d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f7431a.e() + this.f7431a.D();
        do {
            xVar.addInt(this.f7431a.q());
        } while (this.f7431a.e() < iE2);
        n(iE2);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public int readFixed32() throws IOException {
        o(5);
        return this.f7431a.r();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readFixed32List(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof x)) {
            int iB = p1.b(this.f7432b);
            if (iB == 2) {
                int iD = this.f7431a.D();
                p(iD);
                int iE = this.f7431a.e() + iD;
                do {
                    list.add(Integer.valueOf(this.f7431a.r()));
                } while (this.f7431a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f7431a.r()));
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC = this.f7431a.C();
                }
            } while (iC == this.f7432b);
            this.f7434d = iC;
            return;
        }
        x xVar = (x) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 2) {
            int iD2 = this.f7431a.D();
            p(iD2);
            int iE2 = this.f7431a.e() + iD2;
            do {
                xVar.addInt(this.f7431a.r());
            } while (this.f7431a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            xVar.addInt(this.f7431a.r());
            if (this.f7431a.f()) {
                return;
            } else {
                iC2 = this.f7431a.C();
            }
        } while (iC2 == this.f7432b);
        this.f7434d = iC2;
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public long readFixed64() throws IOException {
        o(1);
        return this.f7431a.s();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readFixed64List(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof g0)) {
            int iB = p1.b(this.f7432b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f7431a.s()));
                    if (this.f7431a.f()) {
                        return;
                    } else {
                        iC = this.f7431a.C();
                    }
                } while (iC == this.f7432b);
                this.f7434d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f7431a.D();
            q(iD);
            int iE = this.f7431a.e() + iD;
            do {
                list.add(Long.valueOf(this.f7431a.s()));
            } while (this.f7431a.e() < iE);
            return;
        }
        g0 g0Var = (g0) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 1) {
            do {
                g0Var.addLong(this.f7431a.s());
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC2 = this.f7431a.C();
                }
            } while (iC2 == this.f7432b);
            this.f7434d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f7431a.D();
        q(iD2);
        int iE2 = this.f7431a.e() + iD2;
        do {
            g0Var.addLong(this.f7431a.s());
        } while (this.f7431a.e() < iE2);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public float readFloat() throws IOException {
        o(5);
        return this.f7431a.t();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readFloatList(List<Float> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof u)) {
            int iB = p1.b(this.f7432b);
            if (iB == 2) {
                int iD = this.f7431a.D();
                p(iD);
                int iE = this.f7431a.e() + iD;
                do {
                    list.add(Float.valueOf(this.f7431a.t()));
                } while (this.f7431a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Float.valueOf(this.f7431a.t()));
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC = this.f7431a.C();
                }
            } while (iC == this.f7432b);
            this.f7434d = iC;
            return;
        }
        u uVar = (u) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 2) {
            int iD2 = this.f7431a.D();
            p(iD2);
            int iE2 = this.f7431a.e() + iD2;
            do {
                uVar.addFloat(this.f7431a.t());
            } while (this.f7431a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            uVar.addFloat(this.f7431a.t());
            if (this.f7431a.f()) {
                return;
            } else {
                iC2 = this.f7431a.C();
            }
        } while (iC2 == this.f7432b);
        this.f7434d = iC2;
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public int readInt32() throws IOException {
        o(0);
        return this.f7431a.u();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readInt32List(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof x)) {
            int iB = p1.b(this.f7432b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f7431a.u()));
                    if (this.f7431a.f()) {
                        return;
                    } else {
                        iC = this.f7431a.C();
                    }
                } while (iC == this.f7432b);
                this.f7434d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f7431a.e() + this.f7431a.D();
            do {
                list.add(Integer.valueOf(this.f7431a.u()));
            } while (this.f7431a.e() < iE);
            n(iE);
            return;
        }
        x xVar = (x) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 0) {
            do {
                xVar.addInt(this.f7431a.u());
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC2 = this.f7431a.C();
                }
            } while (iC2 == this.f7432b);
            this.f7434d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f7431a.e() + this.f7431a.D();
        do {
            xVar.addInt(this.f7431a.u());
        } while (this.f7431a.e() < iE2);
        n(iE2);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public long readInt64() throws IOException {
        o(0);
        return this.f7431a.v();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readInt64List(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof g0)) {
            int iB = p1.b(this.f7432b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f7431a.v()));
                    if (this.f7431a.f()) {
                        return;
                    } else {
                        iC = this.f7431a.C();
                    }
                } while (iC == this.f7432b);
                this.f7434d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f7431a.e() + this.f7431a.D();
            do {
                list.add(Long.valueOf(this.f7431a.v()));
            } while (this.f7431a.e() < iE);
            n(iE);
            return;
        }
        g0 g0Var = (g0) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 0) {
            do {
                g0Var.addLong(this.f7431a.v());
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC2 = this.f7431a.C();
                }
            } while (iC2 == this.f7432b);
            this.f7434d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f7431a.e() + this.f7431a.D();
        do {
            g0Var.addLong(this.f7431a.v());
        } while (this.f7431a.e() < iE2);
        n(iE2);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public int readSFixed32() throws IOException {
        o(5);
        return this.f7431a.w();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readSFixed32List(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof x)) {
            int iB = p1.b(this.f7432b);
            if (iB == 2) {
                int iD = this.f7431a.D();
                p(iD);
                int iE = this.f7431a.e() + iD;
                do {
                    list.add(Integer.valueOf(this.f7431a.w()));
                } while (this.f7431a.e() < iE);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f7431a.w()));
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC = this.f7431a.C();
                }
            } while (iC == this.f7432b);
            this.f7434d = iC;
            return;
        }
        x xVar = (x) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 2) {
            int iD2 = this.f7431a.D();
            p(iD2);
            int iE2 = this.f7431a.e() + iD2;
            do {
                xVar.addInt(this.f7431a.w());
            } while (this.f7431a.e() < iE2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            xVar.addInt(this.f7431a.w());
            if (this.f7431a.f()) {
                return;
            } else {
                iC2 = this.f7431a.C();
            }
        } while (iC2 == this.f7432b);
        this.f7434d = iC2;
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public long readSFixed64() throws IOException {
        o(1);
        return this.f7431a.x();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readSFixed64List(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof g0)) {
            int iB = p1.b(this.f7432b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.f7431a.x()));
                    if (this.f7431a.f()) {
                        return;
                    } else {
                        iC = this.f7431a.C();
                    }
                } while (iC == this.f7432b);
                this.f7434d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.f7431a.D();
            q(iD);
            int iE = this.f7431a.e() + iD;
            do {
                list.add(Long.valueOf(this.f7431a.x()));
            } while (this.f7431a.e() < iE);
            return;
        }
        g0 g0Var = (g0) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 1) {
            do {
                g0Var.addLong(this.f7431a.x());
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC2 = this.f7431a.C();
                }
            } while (iC2 == this.f7432b);
            this.f7434d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.f7431a.D();
        q(iD2);
        int iE2 = this.f7431a.e() + iD2;
        do {
            g0Var.addLong(this.f7431a.x());
        } while (this.f7431a.e() < iE2);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public int readSInt32() throws IOException {
        o(0);
        return this.f7431a.y();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readSInt32List(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof x)) {
            int iB = p1.b(this.f7432b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f7431a.y()));
                    if (this.f7431a.f()) {
                        return;
                    } else {
                        iC = this.f7431a.C();
                    }
                } while (iC == this.f7432b);
                this.f7434d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f7431a.e() + this.f7431a.D();
            do {
                list.add(Integer.valueOf(this.f7431a.y()));
            } while (this.f7431a.e() < iE);
            n(iE);
            return;
        }
        x xVar = (x) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 0) {
            do {
                xVar.addInt(this.f7431a.y());
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC2 = this.f7431a.C();
                }
            } while (iC2 == this.f7432b);
            this.f7434d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f7431a.e() + this.f7431a.D();
        do {
            xVar.addInt(this.f7431a.y());
        } while (this.f7431a.e() < iE2);
        n(iE2);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public long readSInt64() throws IOException {
        o(0);
        return this.f7431a.z();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readSInt64List(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof g0)) {
            int iB = p1.b(this.f7432b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f7431a.z()));
                    if (this.f7431a.f()) {
                        return;
                    } else {
                        iC = this.f7431a.C();
                    }
                } while (iC == this.f7432b);
                this.f7434d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f7431a.e() + this.f7431a.D();
            do {
                list.add(Long.valueOf(this.f7431a.z()));
            } while (this.f7431a.e() < iE);
            n(iE);
            return;
        }
        g0 g0Var = (g0) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 0) {
            do {
                g0Var.addLong(this.f7431a.z());
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC2 = this.f7431a.C();
                }
            } while (iC2 == this.f7432b);
            this.f7434d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f7431a.e() + this.f7431a.D();
        do {
            g0Var.addLong(this.f7431a.z());
        } while (this.f7431a.e() < iE2);
        n(iE2);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public String readString() throws IOException {
        o(2);
        return this.f7431a.A();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readStringList(List<String> list) throws IOException {
        m(list, false);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readStringListRequireUtf8(List<String> list) throws IOException {
        m(list, true);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public String readStringRequireUtf8() throws IOException {
        o(2);
        return this.f7431a.B();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public int readUInt32() throws IOException {
        o(0);
        return this.f7431a.D();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readUInt32List(List<Integer> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof x)) {
            int iB = p1.b(this.f7432b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.f7431a.D()));
                    if (this.f7431a.f()) {
                        return;
                    } else {
                        iC = this.f7431a.C();
                    }
                } while (iC == this.f7432b);
                this.f7434d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f7431a.e() + this.f7431a.D();
            do {
                list.add(Integer.valueOf(this.f7431a.D()));
            } while (this.f7431a.e() < iE);
            n(iE);
            return;
        }
        x xVar = (x) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 0) {
            do {
                xVar.addInt(this.f7431a.D());
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC2 = this.f7431a.C();
                }
            } while (iC2 == this.f7432b);
            this.f7434d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f7431a.e() + this.f7431a.D();
        do {
            xVar.addInt(this.f7431a.D());
        } while (this.f7431a.e() < iE2);
        n(iE2);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public long readUInt64() throws IOException {
        o(0);
        return this.f7431a.E();
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public void readUInt64List(List<Long> list) throws IOException {
        int iC;
        int iC2;
        if (!(list instanceof g0)) {
            int iB = p1.b(this.f7432b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.f7431a.E()));
                    if (this.f7431a.f()) {
                        return;
                    } else {
                        iC = this.f7431a.C();
                    }
                } while (iC == this.f7432b);
                this.f7434d = iC;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iE = this.f7431a.e() + this.f7431a.D();
            do {
                list.add(Long.valueOf(this.f7431a.E()));
            } while (this.f7431a.e() < iE);
            n(iE);
            return;
        }
        g0 g0Var = (g0) list;
        int iB2 = p1.b(this.f7432b);
        if (iB2 == 0) {
            do {
                g0Var.addLong(this.f7431a.E());
                if (this.f7431a.f()) {
                    return;
                } else {
                    iC2 = this.f7431a.C();
                }
            } while (iC2 == this.f7432b);
            this.f7434d = iC2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE2 = this.f7431a.e() + this.f7431a.D();
        do {
            g0Var.addLong(this.f7431a.E());
        } while (this.f7431a.e() < iE2);
        n(iE2);
    }

    @Override // androidx.glance.appwidget.protobuf.d1
    public boolean skipField() throws IOException {
        int i11;
        if (this.f7431a.f() || (i11 = this.f7432b) == this.f7433c) {
            return false;
        }
        return this.f7431a.F(i11);
    }
}
