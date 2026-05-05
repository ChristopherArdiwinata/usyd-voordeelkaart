package com.google.protobuf;

import com.google.protobuf.g0;
import com.google.protobuf.u;
import com.google.protobuf.z1;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: classes4.dex */
final class y0<T> implements m1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u0 f20566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t1<?, ?> f20567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q<?> f20569d;

    private y0(t1<?, ?> t1Var, q<?> qVar, u0 u0Var) {
        this.f20567b = t1Var;
        this.f20568c = qVar.e(u0Var);
        this.f20569d = qVar;
        this.f20566a = u0Var;
    }

    private <UT, UB> int d(t1<UT, UB> t1Var, T t11) {
        return t1Var.i(t1Var.g(t11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends u.b<ET>> void e(t1<UT, UB> t1Var, q<ET> qVar, T t11, k1 k1Var, p pVar) throws Throwable {
        t1<UT, UB> t1Var2;
        UB ubF = t1Var.f(t11);
        Object objD = qVar.d(t11);
        while (k1Var.getFieldNumber() != Integer.MAX_VALUE) {
            try {
                t1Var2 = t1Var;
                q<ET> qVar2 = qVar;
                k1 k1Var2 = k1Var;
                p pVar2 = pVar;
                try {
                    if (!g(k1Var2, pVar2, qVar2, objD, t1Var2, ubF)) {
                        t1Var2.o(t11, ubF);
                        return;
                    }
                    k1Var = k1Var2;
                    pVar = pVar2;
                    qVar = qVar2;
                    t1Var = t1Var2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    t1Var2.o(t11, ubF);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                t1Var2 = t1Var;
            }
        }
        t1Var.o(t11, ubF);
    }

    static <T> y0<T> f(t1<?, ?> t1Var, q<?> qVar, u0 u0Var) {
        return new y0<>(t1Var, qVar, u0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends u.b<ET>> boolean g(k1 k1Var, p pVar, q<ET> qVar, u<ET> uVar, t1<UT, UB> t1Var, UB ub2) throws IOException {
        int tag = k1Var.getTag();
        int uInt32 = 0;
        if (tag != z1.f20572a) {
            if (z1.b(tag) != 2) {
                return k1Var.skipField();
            }
            Object objB = qVar.b(pVar, this.f20566a, z1.a(tag));
            if (objB == null) {
                return t1Var.m(ub2, k1Var, 0);
            }
            qVar.h(k1Var, objB, pVar, uVar);
            return true;
        }
        Object objB2 = null;
        i bytes = null;
        while (k1Var.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = k1Var.getTag();
            if (tag2 == z1.f20574c) {
                uInt32 = k1Var.readUInt32();
                objB2 = qVar.b(pVar, this.f20566a, uInt32);
            } else if (tag2 == z1.f20575d) {
                if (objB2 != null) {
                    qVar.h(k1Var, objB2, pVar, uVar);
                } else {
                    bytes = k1Var.readBytes();
                }
            } else if (!k1Var.skipField()) {
                break;
            }
        }
        if (k1Var.getTag() != z1.f20573b) {
            throw InvalidProtocolBufferException.b();
        }
        if (bytes != null) {
            if (objB2 != null) {
                qVar.i(bytes, objB2, pVar, uVar);
            } else {
                t1Var.d(ub2, uInt32, bytes);
            }
        }
        return true;
    }

    private <UT, UB> void h(t1<UT, UB> t1Var, T t11, a2 a2Var) throws IOException {
        t1Var.s(t1Var.g(t11), a2Var);
    }

    @Override // com.google.protobuf.m1
    public void a(T t11, a2 a2Var) throws IOException {
        Iterator itT = this.f20569d.c(t11).t();
        while (itT.hasNext()) {
            Map.Entry entry = (Map.Entry) itT.next();
            u.b bVar = (u.b) entry.getKey();
            if (bVar.getLiteJavaType() != z1.c.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof g0.b) {
                a2Var.writeMessageSetItem(bVar.getNumber(), ((g0.b) entry).a().e());
            } else {
                a2Var.writeMessageSetItem(bVar.getNumber(), entry.getValue());
            }
        }
        h(this.f20567b, t11, a2Var);
    }

    @Override // com.google.protobuf.m1
    public void b(T t11, k1 k1Var, p pVar) throws Throwable {
        e(this.f20567b, this.f20569d, t11, k1Var, pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf A[EDGE_INSN: B:62:0x00cf->B:34:0x00cf BREAK  A[LOOP:1: B:17:0x006f->B:65:0x006f], SYNTHETIC] */
    @Override // com.google.protobuf.m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(T r11, byte[] r12, int r13, int r14, com.google.protobuf.f.b r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.y0.c(java.lang.Object, byte[], int, int, com.google.protobuf.f$b):void");
    }

    @Override // com.google.protobuf.m1
    public boolean equals(T t11, T t12) {
        if (!this.f20567b.g(t11).equals(this.f20567b.g(t12))) {
            return false;
        }
        if (this.f20568c) {
            return this.f20569d.c(t11).equals(this.f20569d.c(t12));
        }
        return true;
    }

    @Override // com.google.protobuf.m1
    public int getSerializedSize(T t11) {
        int iD = d(this.f20567b, t11);
        return this.f20568c ? iD + this.f20569d.c(t11).j() : iD;
    }

    @Override // com.google.protobuf.m1
    public int hashCode(T t11) {
        int iHashCode = this.f20567b.g(t11).hashCode();
        return this.f20568c ? (iHashCode * 53) + this.f20569d.c(t11).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.m1
    public final boolean isInitialized(T t11) {
        return this.f20569d.c(t11).p();
    }

    @Override // com.google.protobuf.m1
    public void makeImmutable(T t11) {
        this.f20567b.j(t11);
        this.f20569d.f(t11);
    }

    @Override // com.google.protobuf.m1
    public void mergeFrom(T t11, T t12) {
        o1.G(this.f20567b, t11, t12);
        if (this.f20568c) {
            o1.E(this.f20569d, t11, t12);
        }
    }

    @Override // com.google.protobuf.m1
    public T newInstance() {
        u0 u0Var = this.f20566a;
        return u0Var instanceof y ? (T) ((y) u0Var).N() : (T) u0Var.newBuilderForType().buildPartial();
    }
}
