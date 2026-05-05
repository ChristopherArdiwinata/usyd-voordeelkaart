package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ka implements sd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ja f15479a;

    private ka(ja jaVar) {
        byte[] bArr = nb.f15561b;
        this.f15479a = jaVar;
        jaVar.f15465a = this;
    }

    public static ka M(ja jaVar) {
        ka kaVar = jaVar.f15465a;
        return kaVar != null ? kaVar : new ka(jaVar);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void A(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof la)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f15479a.n(i11, Double.doubleToRawLongBits(((Double) list.get(i12)).doubleValue()));
                    i12++;
                }
                return;
            }
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Double) list.get(i14)).getClass();
                i13 += 8;
            }
            jaVar.z(i13);
            while (i12 < list.size()) {
                jaVar.C(Double.doubleToRawLongBits(((Double) list.get(i12)).doubleValue()));
                i12++;
            }
            return;
        }
        la laVar = (la) list;
        if (!z11) {
            while (i12 < laVar.size()) {
                this.f15479a.n(i11, Double.doubleToRawLongBits(laVar.c(i12)));
                i12++;
            }
            return;
        }
        ja jaVar2 = this.f15479a;
        jaVar2.i(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < laVar.size(); i16++) {
            laVar.c(i16);
            i15 += 8;
        }
        jaVar2.z(i15);
        while (i12 < laVar.size()) {
            jaVar2.C(Double.doubleToRawLongBits(laVar.c(i12)));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void B(int i11, List list) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f15479a.q(i11, (fa) list.get(i12));
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void C(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof va)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f15479a.l(i11, Float.floatToRawIntBits(((Float) list.get(i12)).floatValue()));
                    i12++;
                }
                return;
            }
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Float) list.get(i14)).getClass();
                i13 += 4;
            }
            jaVar.z(i13);
            while (i12 < list.size()) {
                jaVar.A(Float.floatToRawIntBits(((Float) list.get(i12)).floatValue()));
                i12++;
            }
            return;
        }
        va vaVar = (va) list;
        if (!z11) {
            while (i12 < vaVar.size()) {
                this.f15479a.l(i11, Float.floatToRawIntBits(vaVar.c(i12)));
                i12++;
            }
            return;
        }
        ja jaVar2 = this.f15479a;
        jaVar2.i(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < vaVar.size(); i16++) {
            vaVar.c(i16);
            i15 += 4;
        }
        jaVar2.z(i15);
        while (i12 < vaVar.size()) {
            jaVar2.A(Float.floatToRawIntBits(vaVar.c(i12)));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void D(int i11, int i12) throws IOException {
        this.f15479a.k(i11, i12);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void E(int i11, List list) throws IOException {
        int i12 = 0;
        if (!(list instanceof tb)) {
            while (i12 < list.size()) {
                this.f15479a.p(i11, (String) list.get(i12));
                i12++;
            }
            return;
        }
        tb tbVar = (tb) list;
        while (i12 < list.size()) {
            Object objE = tbVar.e();
            if (objE instanceof String) {
                this.f15479a.p(i11, (String) objE);
            } else {
                this.f15479a.q(i11, (fa) objE);
            }
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void F(int i11, int i12) throws IOException {
        this.f15479a.k(i11, (i12 >> 31) ^ (i12 + i12));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.measurement.sd
    public final void G(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof v9)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f15479a.o(i11, ((Boolean) list.get(i12)).booleanValue());
                    i12++;
                }
                return;
            }
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Boolean) list.get(i14)).getClass();
                i13++;
            }
            jaVar.z(i13);
            while (i12 < list.size()) {
                jaVar.x(((Boolean) list.get(i12)).booleanValue() ? (byte) 1 : (byte) 0);
                i12++;
            }
            return;
        }
        v9 v9Var = (v9) list;
        if (!z11) {
            while (i12 < v9Var.size()) {
                this.f15479a.o(i11, v9Var.c(i12));
                i12++;
            }
            return;
        }
        ja jaVar2 = this.f15479a;
        jaVar2.i(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < v9Var.size(); i16++) {
            v9Var.c(i16);
            i15++;
        }
        jaVar2.z(i15);
        while (i12 < v9Var.size()) {
            jaVar2.x(v9Var.c(i12) ? (byte) 1 : (byte) 0);
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void H(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof eb)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f15479a.l(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Integer) list.get(i14)).getClass();
                i13 += 4;
            }
            jaVar.z(i13);
            while (i12 < list.size()) {
                jaVar.A(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        eb ebVar = (eb) list;
        if (!z11) {
            while (i12 < ebVar.size()) {
                this.f15479a.l(i11, ebVar.c(i12));
                i12++;
            }
            return;
        }
        ja jaVar2 = this.f15479a;
        jaVar2.i(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < ebVar.size(); i16++) {
            ebVar.c(i16);
            i15 += 4;
        }
        jaVar2.z(i15);
        while (i12 < ebVar.size()) {
            jaVar2.A(ebVar.c(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void I(int i11, Object obj) throws IOException {
        if (obj instanceof fa) {
            this.f15479a.v(i11, (fa) obj);
        } else {
            this.f15479a.u(i11, (jc) obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void J(int i11, boolean z11) throws IOException {
        this.f15479a.o(i11, z11);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void K(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof eb)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f15479a.j(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            int iA = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iA += ja.a(((Integer) list.get(i13)).intValue());
            }
            jaVar.z(iA);
            while (i12 < list.size()) {
                jaVar.y(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        eb ebVar = (eb) list;
        if (!z11) {
            while (i12 < ebVar.size()) {
                this.f15479a.j(i11, ebVar.c(i12));
                i12++;
            }
            return;
        }
        ja jaVar2 = this.f15479a;
        jaVar2.i(i11, 2);
        int iA2 = 0;
        for (int i14 = 0; i14 < ebVar.size(); i14++) {
            iA2 += ja.a(ebVar.c(i14));
        }
        jaVar2.z(iA2);
        while (i12 < ebVar.size()) {
            jaVar2.y(ebVar.c(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void L(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof eb)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f15479a.j(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            int iA = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iA += ja.a(((Integer) list.get(i13)).intValue());
            }
            jaVar.z(iA);
            while (i12 < list.size()) {
                jaVar.y(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        eb ebVar = (eb) list;
        if (!z11) {
            while (i12 < ebVar.size()) {
                this.f15479a.j(i11, ebVar.c(i12));
                i12++;
            }
            return;
        }
        ja jaVar2 = this.f15479a;
        jaVar2.i(i11, 2);
        int iA2 = 0;
        for (int i14 = 0; i14 < ebVar.size(); i14++) {
            iA2 += ja.a(ebVar.c(i14));
        }
        jaVar2.z(iA2);
        while (i12 < ebVar.size()) {
            jaVar2.y(ebVar.c(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void a(int i11, int i12) throws IOException {
        this.f15479a.l(i11, i12);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void b(int i11, bc bcVar, Map map) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            jaVar.z(cc.c(bcVar, entry.getKey(), entry.getValue()));
            cc.b(jaVar, bcVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void c(int i11, Object obj, uc ucVar) throws IOException {
        this.f15479a.t(i11, (jc) obj, ucVar);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void d(int i11, long j11) throws IOException {
        this.f15479a.m(i11, j11);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void e(int i11, long j11) throws IOException {
        this.f15479a.m(i11, (j11 >> 63) ^ (j11 + j11));
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void f(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof xb)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f15479a.n(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Long) list.get(i14)).getClass();
                i13 += 8;
            }
            jaVar.z(i13);
            while (i12 < list.size()) {
                jaVar.C(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        xb xbVar = (xb) list;
        if (!z11) {
            while (i12 < xbVar.size()) {
                this.f15479a.n(i11, xbVar.S(i12));
                i12++;
            }
            return;
        }
        ja jaVar2 = this.f15479a;
        jaVar2.i(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < xbVar.size(); i16++) {
            xbVar.S(i16);
            i15 += 8;
        }
        jaVar2.z(i15);
        while (i12 < xbVar.size()) {
            jaVar2.C(xbVar.S(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    @Deprecated
    public final void g(int i11) throws IOException {
        this.f15479a.i(i11, 3);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    @Deprecated
    public final void h(int i11) throws IOException {
        this.f15479a.i(i11, 4);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void i(int i11, String str) throws IOException {
        this.f15479a.p(i11, str);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void j(int i11, double d11) throws IOException {
        this.f15479a.n(i11, Double.doubleToRawLongBits(d11));
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void k(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof xb)) {
            if (!z11) {
                while (i12 < list.size()) {
                    ja jaVar = this.f15479a;
                    long jLongValue = ((Long) list.get(i12)).longValue();
                    jaVar.m(i11, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i12++;
                }
                return;
            }
            ja jaVar2 = this.f15479a;
            jaVar2.i(i11, 2);
            int iA = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                long jLongValue2 = ((Long) list.get(i13)).longValue();
                iA += ja.a((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            jaVar2.z(iA);
            while (i12 < list.size()) {
                long jLongValue3 = ((Long) list.get(i12)).longValue();
                jaVar2.B((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i12++;
            }
            return;
        }
        xb xbVar = (xb) list;
        if (!z11) {
            while (i12 < xbVar.size()) {
                ja jaVar3 = this.f15479a;
                long jS = xbVar.S(i12);
                jaVar3.m(i11, (jS >> 63) ^ (jS + jS));
                i12++;
            }
            return;
        }
        ja jaVar4 = this.f15479a;
        jaVar4.i(i11, 2);
        int iA2 = 0;
        for (int i14 = 0; i14 < xbVar.size(); i14++) {
            long jS2 = xbVar.S(i14);
            iA2 += ja.a((jS2 >> 63) ^ (jS2 + jS2));
        }
        jaVar4.z(iA2);
        while (i12 < xbVar.size()) {
            long jS3 = xbVar.S(i12);
            jaVar4.B((jS3 >> 63) ^ (jS3 + jS3));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void l(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof eb)) {
            if (!z11) {
                while (i12 < list.size()) {
                    ja jaVar = this.f15479a;
                    int iIntValue = ((Integer) list.get(i12)).intValue();
                    jaVar.k(i11, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i12++;
                }
                return;
            }
            ja jaVar2 = this.f15479a;
            jaVar2.i(i11, 2);
            int iG = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                int iIntValue2 = ((Integer) list.get(i13)).intValue();
                iG += ja.G((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            jaVar2.z(iG);
            while (i12 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i12)).intValue();
                jaVar2.z((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i12++;
            }
            return;
        }
        eb ebVar = (eb) list;
        if (!z11) {
            while (i12 < ebVar.size()) {
                ja jaVar3 = this.f15479a;
                int iC = ebVar.c(i12);
                jaVar3.k(i11, (iC >> 31) ^ (iC + iC));
                i12++;
            }
            return;
        }
        ja jaVar4 = this.f15479a;
        jaVar4.i(i11, 2);
        int iG2 = 0;
        for (int i14 = 0; i14 < ebVar.size(); i14++) {
            int iC2 = ebVar.c(i14);
            iG2 += ja.G((iC2 >> 31) ^ (iC2 + iC2));
        }
        jaVar4.z(iG2);
        while (i12 < ebVar.size()) {
            int iC3 = ebVar.c(i12);
            jaVar4.z((iC3 >> 31) ^ (iC3 + iC3));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void m(int i11, int i12) throws IOException {
        this.f15479a.j(i11, i12);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void n(int i11, Object obj, uc ucVar) throws IOException {
        ja jaVar = this.f15479a;
        jaVar.i(i11, 3);
        ucVar.g((jc) obj, jaVar.f15465a);
        jaVar.i(i11, 4);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void o(int i11, long j11) throws IOException {
        this.f15479a.n(i11, j11);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void p(int i11, float f11) throws IOException {
        this.f15479a.l(i11, Float.floatToRawIntBits(f11));
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void q(int i11, fa faVar) throws IOException {
        this.f15479a.q(i11, faVar);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void r(int i11, long j11) throws IOException {
        this.f15479a.n(i11, j11);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void s(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof xb)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f15479a.m(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            int iA = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iA += ja.a(((Long) list.get(i13)).longValue());
            }
            jaVar.z(iA);
            while (i12 < list.size()) {
                jaVar.B(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        xb xbVar = (xb) list;
        if (!z11) {
            while (i12 < xbVar.size()) {
                this.f15479a.m(i11, xbVar.S(i12));
                i12++;
            }
            return;
        }
        ja jaVar2 = this.f15479a;
        jaVar2.i(i11, 2);
        int iA2 = 0;
        for (int i14 = 0; i14 < xbVar.size(); i14++) {
            iA2 += ja.a(xbVar.S(i14));
        }
        jaVar2.z(iA2);
        while (i12 < xbVar.size()) {
            jaVar2.B(xbVar.S(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void t(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof xb)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f15479a.m(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            int iA = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iA += ja.a(((Long) list.get(i13)).longValue());
            }
            jaVar.z(iA);
            while (i12 < list.size()) {
                jaVar.B(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        xb xbVar = (xb) list;
        if (!z11) {
            while (i12 < xbVar.size()) {
                this.f15479a.m(i11, xbVar.S(i12));
                i12++;
            }
            return;
        }
        ja jaVar2 = this.f15479a;
        jaVar2.i(i11, 2);
        int iA2 = 0;
        for (int i14 = 0; i14 < xbVar.size(); i14++) {
            iA2 += ja.a(xbVar.S(i14));
        }
        jaVar2.z(iA2);
        while (i12 < xbVar.size()) {
            jaVar2.B(xbVar.S(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void u(int i11, int i12) throws IOException {
        this.f15479a.l(i11, i12);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void v(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof eb)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f15479a.l(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Integer) list.get(i14)).getClass();
                i13 += 4;
            }
            jaVar.z(i13);
            while (i12 < list.size()) {
                jaVar.A(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        eb ebVar = (eb) list;
        if (!z11) {
            while (i12 < ebVar.size()) {
                this.f15479a.l(i11, ebVar.c(i12));
                i12++;
            }
            return;
        }
        ja jaVar2 = this.f15479a;
        jaVar2.i(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < ebVar.size(); i16++) {
            ebVar.c(i16);
            i15 += 4;
        }
        jaVar2.z(i15);
        while (i12 < ebVar.size()) {
            jaVar2.A(ebVar.c(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void w(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof xb)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f15479a.n(i11, ((Long) list.get(i12)).longValue());
                    i12++;
                }
                return;
            }
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            int i13 = 0;
            for (int i14 = 0; i14 < list.size(); i14++) {
                ((Long) list.get(i14)).getClass();
                i13 += 8;
            }
            jaVar.z(i13);
            while (i12 < list.size()) {
                jaVar.C(((Long) list.get(i12)).longValue());
                i12++;
            }
            return;
        }
        xb xbVar = (xb) list;
        if (!z11) {
            while (i12 < xbVar.size()) {
                this.f15479a.n(i11, xbVar.S(i12));
                i12++;
            }
            return;
        }
        ja jaVar2 = this.f15479a;
        jaVar2.i(i11, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < xbVar.size(); i16++) {
            xbVar.S(i16);
            i15 += 8;
        }
        jaVar2.z(i15);
        while (i12 < xbVar.size()) {
            jaVar2.C(xbVar.S(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void x(int i11, long j11) throws IOException {
        this.f15479a.m(i11, j11);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void y(int i11, int i12) throws IOException {
        this.f15479a.j(i11, i12);
    }

    @Override // com.google.android.gms.internal.measurement.sd
    public final void z(int i11, List list, boolean z11) throws IOException {
        int i12 = 0;
        if (!(list instanceof eb)) {
            if (!z11) {
                while (i12 < list.size()) {
                    this.f15479a.k(i11, ((Integer) list.get(i12)).intValue());
                    i12++;
                }
                return;
            }
            ja jaVar = this.f15479a;
            jaVar.i(i11, 2);
            int iG = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iG += ja.G(((Integer) list.get(i13)).intValue());
            }
            jaVar.z(iG);
            while (i12 < list.size()) {
                jaVar.z(((Integer) list.get(i12)).intValue());
                i12++;
            }
            return;
        }
        eb ebVar = (eb) list;
        if (!z11) {
            while (i12 < ebVar.size()) {
                this.f15479a.k(i11, ebVar.c(i12));
                i12++;
            }
            return;
        }
        ja jaVar2 = this.f15479a;
        jaVar2.i(i11, 2);
        int iG2 = 0;
        for (int i14 = 0; i14 < ebVar.size(); i14++) {
            iG2 += ja.G(ebVar.c(i14));
        }
        jaVar2.z(iG2);
        while (i12 < ebVar.size()) {
            jaVar2.z(ebVar.c(i12));
            i12++;
        }
    }
}
