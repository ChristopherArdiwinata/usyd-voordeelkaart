package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.b0;
import com.google.crypto.tink.shaded.protobuf.q1;
import com.google.crypto.tink.shaded.protobuf.t;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: classes4.dex */
final class t0<T> implements e1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f18911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k1<?, ?> f18912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f18913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p<?> f18914d;

    private t0(k1<?, ?> k1Var, p<?> pVar, p0 p0Var) {
        this.f18912b = k1Var;
        this.f18913c = pVar.e(p0Var);
        this.f18914d = pVar;
        this.f18911a = p0Var;
    }

    private <UT, UB> int d(k1<UT, UB> k1Var, T t11) {
        return k1Var.i(k1Var.g(t11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends t.b<ET>> void e(k1<UT, UB> k1Var, p<ET> pVar, T t11, d1 d1Var, o oVar) throws Throwable {
        k1<UT, UB> k1Var2;
        UB ubF = k1Var.f(t11);
        Object objD = pVar.d(t11);
        while (d1Var.getFieldNumber() != Integer.MAX_VALUE) {
            try {
                k1Var2 = k1Var;
                p<ET> pVar2 = pVar;
                d1 d1Var2 = d1Var;
                o oVar2 = oVar;
                try {
                    if (!g(d1Var2, oVar2, pVar2, objD, k1Var2, ubF)) {
                        k1Var2.o(t11, ubF);
                        return;
                    }
                    d1Var = d1Var2;
                    oVar = oVar2;
                    pVar = pVar2;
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

    static <T> t0<T> f(k1<?, ?> k1Var, p<?> pVar, p0 p0Var) {
        return new t0<>(k1Var, pVar, p0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends t.b<ET>> boolean g(d1 d1Var, o oVar, p<ET> pVar, t<ET> tVar, k1<UT, UB> k1Var, UB ub2) throws IOException {
        int tag = d1Var.getTag();
        if (tag != q1.f18879a) {
            if (q1.b(tag) != 2) {
                return d1Var.skipField();
            }
            Object objB = pVar.b(oVar, this.f18911a, q1.a(tag));
            if (objB == null) {
                return k1Var.m(ub2, d1Var);
            }
            pVar.h(d1Var, objB, oVar, tVar);
            return true;
        }
        Object objB2 = null;
        int uInt32 = 0;
        h bytes = null;
        while (d1Var.getFieldNumber() != Integer.MAX_VALUE) {
            int tag2 = d1Var.getTag();
            if (tag2 == q1.f18881c) {
                uInt32 = d1Var.readUInt32();
                objB2 = pVar.b(oVar, this.f18911a, uInt32);
            } else if (tag2 == q1.f18882d) {
                if (objB2 != null) {
                    pVar.h(d1Var, objB2, oVar, tVar);
                } else {
                    bytes = d1Var.readBytes();
                }
            } else if (!d1Var.skipField()) {
                break;
            }
        }
        if (d1Var.getTag() != q1.f18880b) {
            throw InvalidProtocolBufferException.b();
        }
        if (bytes != null) {
            if (objB2 != null) {
                pVar.i(bytes, objB2, oVar, tVar);
            } else {
                k1Var.d(ub2, uInt32, bytes);
            }
        }
        return true;
    }

    private <UT, UB> void h(k1<UT, UB> k1Var, T t11, r1 r1Var) throws IOException {
        k1Var.s(k1Var.g(t11), r1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf A[EDGE_INSN: B:62:0x00cf->B:34:0x00cf BREAK  A[LOOP:1: B:17:0x006f->B:65:0x006f], SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.e1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(T r11, byte[] r12, int r13, int r14, com.google.crypto.tink.shaded.protobuf.e.b r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.t0.a(java.lang.Object, byte[], int, int, com.google.crypto.tink.shaded.protobuf.e$b):void");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public void b(T t11, d1 d1Var, o oVar) throws Throwable {
        e(this.f18912b, this.f18914d, t11, d1Var, oVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public void c(T t11, r1 r1Var) throws IOException {
        Iterator itS = this.f18914d.c(t11).s();
        while (itS.hasNext()) {
            Map.Entry entry = (Map.Entry) itS.next();
            t.b bVar = (t.b) entry.getKey();
            if (bVar.getLiteJavaType() != q1.c.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof b0.b) {
                r1Var.writeMessageSetItem(bVar.getNumber(), ((b0.b) entry).a().e());
            } else {
                r1Var.writeMessageSetItem(bVar.getNumber(), entry.getValue());
            }
        }
        h(this.f18912b, t11, r1Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public boolean equals(T t11, T t12) {
        if (!this.f18912b.g(t11).equals(this.f18912b.g(t12))) {
            return false;
        }
        if (this.f18913c) {
            return this.f18914d.c(t11).equals(this.f18914d.c(t12));
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public int getSerializedSize(T t11) {
        int iD = d(this.f18912b, t11);
        return this.f18913c ? iD + this.f18914d.c(t11).j() : iD;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public int hashCode(T t11) {
        int iHashCode = this.f18912b.g(t11).hashCode();
        return this.f18913c ? (iHashCode * 53) + this.f18914d.c(t11).hashCode() : iHashCode;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public final boolean isInitialized(T t11) {
        return this.f18914d.c(t11).o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public void makeImmutable(T t11) {
        this.f18912b.j(t11);
        this.f18914d.f(t11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public void mergeFrom(T t11, T t12) {
        g1.G(this.f18912b, t11, t12);
        if (this.f18913c) {
            g1.E(this.f18914d, t11, t12);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e1
    public T newInstance() {
        p0 p0Var = this.f18911a;
        return p0Var instanceof x ? (T) ((x) p0Var).D() : (T) p0Var.newBuilderForType().buildPartial();
    }
}
