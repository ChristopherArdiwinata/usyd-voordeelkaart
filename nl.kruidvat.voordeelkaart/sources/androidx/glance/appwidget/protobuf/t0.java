package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.a0;
import androidx.glance.appwidget.protobuf.p1;
import androidx.glance.appwidget.protobuf.s;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: classes3.dex */
final class t0<T> implements e1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f7521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k1<?, ?> f7522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o<?> f7524d;

    private t0(k1<?, ?> k1Var, o<?> oVar, p0 p0Var) {
        this.f7522b = k1Var;
        this.f7523c = oVar.e(p0Var);
        this.f7524d = oVar;
        this.f7521a = p0Var;
    }

    private <UT, UB> int c(k1<UT, UB> k1Var, T t11) {
        return k1Var.i(k1Var.g(t11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends s.b<ET>> void d(k1<UT, UB> k1Var, o<ET> oVar, T t11, d1 d1Var, n nVar) throws Throwable {
        k1<UT, UB> k1Var2;
        UB ubF = k1Var.f(t11);
        Object objD = oVar.d(t11);
        while (d1Var.getFieldNumber() != Integer.MAX_VALUE) {
            try {
                k1Var2 = k1Var;
                o<ET> oVar2 = oVar;
                d1 d1Var2 = d1Var;
                n nVar2 = nVar;
                try {
                    if (!f(d1Var2, nVar2, oVar2, objD, k1Var2, ubF)) {
                        k1Var2.o(t11, ubF);
                        return;
                    }
                    d1Var = d1Var2;
                    nVar = nVar2;
                    oVar = oVar2;
                    k1Var = k1Var2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    k1Var2.o(t11, ubF);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                k1Var2 = k1Var;
            }
        }
        k1Var.o(t11, ubF);
    }

    static <T> t0<T> e(k1<?, ?> k1Var, o<?> oVar, p0 p0Var) {
        return new t0<>(k1Var, oVar, p0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends s.b<ET>> boolean f(d1 d1Var, n nVar, o<ET> oVar, s<ET> sVar, k1<UT, UB> k1Var, UB ub2) throws IOException {
        int tag = d1Var.getTag();
        int uInt32 = 0;
        if (tag != p1.f7486a) {
            if (p1.b(tag) != 2) {
                return d1Var.skipField();
            }
            Object objB = oVar.b(nVar, this.f7521a, p1.a(tag));
            if (objB == null) {
                return k1Var.m(ub2, d1Var, 0);
            }
            oVar.h(d1Var, objB, nVar, sVar);
            return true;
        }
        Object objB2 = null;
        g bytes = null;
        while (d1Var.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = d1Var.getTag();
            if (tag2 == p1.f7488c) {
                uInt32 = d1Var.readUInt32();
                objB2 = oVar.b(nVar, this.f7521a, uInt32);
            } else if (tag2 == p1.f7489d) {
                if (objB2 != null) {
                    oVar.h(d1Var, objB2, nVar, sVar);
                } else {
                    bytes = d1Var.readBytes();
                }
            } else if (!d1Var.skipField()) {
                break;
            }
        }
        if (d1Var.getTag() != p1.f7487b) {
            throw InvalidProtocolBufferException.b();
        }
        if (bytes != null) {
            if (objB2 != null) {
                oVar.i(bytes, objB2, nVar, sVar);
            } else {
                k1Var.d(ub2, uInt32, bytes);
            }
        }
        return true;
    }

    private <UT, UB> void g(k1<UT, UB> k1Var, T t11, q1 q1Var) throws IOException {
        k1Var.s(k1Var.g(t11), q1Var);
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public void a(T t11, q1 q1Var) throws IOException {
        Iterator itS = this.f7524d.c(t11).s();
        while (itS.hasNext()) {
            Map.Entry entry = (Map.Entry) itS.next();
            s.b bVar = (s.b) entry.getKey();
            if (bVar.getLiteJavaType() != p1.c.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof a0.b) {
                q1Var.writeMessageSetItem(bVar.getNumber(), ((a0.b) entry).a().e());
            } else {
                q1Var.writeMessageSetItem(bVar.getNumber(), entry.getValue());
            }
        }
        g(this.f7522b, t11, q1Var);
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public void b(T t11, d1 d1Var, n nVar) throws Throwable {
        d(this.f7522b, this.f7524d, t11, d1Var, nVar);
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public boolean equals(T t11, T t12) {
        if (!this.f7522b.g(t11).equals(this.f7522b.g(t12))) {
            return false;
        }
        if (this.f7523c) {
            return this.f7524d.c(t11).equals(this.f7524d.c(t12));
        }
        return true;
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public int getSerializedSize(T t11) {
        int iC = c(this.f7522b, t11);
        return this.f7523c ? iC + this.f7524d.c(t11).j() : iC;
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public int hashCode(T t11) {
        int iHashCode = this.f7522b.g(t11).hashCode();
        return this.f7523c ? (iHashCode * 53) + this.f7524d.c(t11).hashCode() : iHashCode;
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public final boolean isInitialized(T t11) {
        return this.f7524d.c(t11).o();
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public void makeImmutable(T t11) {
        this.f7522b.j(t11);
        this.f7524d.f(t11);
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public void mergeFrom(T t11, T t12) {
        g1.G(this.f7522b, t11, t12);
        if (this.f7523c) {
            g1.E(this.f7524d, t11, t12);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    public T newInstance() {
        p0 p0Var = this.f7521a;
        return p0Var instanceof w ? (T) ((w) p0Var).F() : (T) p0Var.newBuilderForType().buildPartial();
    }
}
