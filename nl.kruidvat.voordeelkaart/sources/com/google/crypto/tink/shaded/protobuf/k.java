package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.i0;
import com.google.crypto.tink.shaded.protobuf.q1;
import com.google.crypto.tink.shaded.protobuf.r1;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedOutputStreamWriter.java */
/* JADX INFO: loaded from: classes4.dex */
final class k implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f18827a;

    /* JADX INFO: compiled from: CodedOutputStreamWriter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18828a;

        static {
            int[] iArr = new int[q1.b.values().length];
            f18828a = iArr;
            try {
                iArr[q1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18828a[q1.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18828a[q1.b.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18828a[q1.b.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18828a[q1.b.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18828a[q1.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18828a[q1.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18828a[q1.b.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18828a[q1.b.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18828a[q1.b.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f18828a[q1.b.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f18828a[q1.b.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private k(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) z.b(codedOutputStream, "output");
        this.f18827a = codedOutputStream2;
        codedOutputStream2.f18703a = this;
    }

    public static k g(CodedOutputStream codedOutputStream) {
        k kVar = codedOutputStream.f18703a;
        return kVar != null ? kVar : new k(codedOutputStream);
    }

    private <K, V> void h(int i11, i0.a<K, V> aVar, Map<K, V> map) throws IOException {
        int[] iArr = a.f18828a;
        throw null;
    }

    private void i(int i11, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f18827a.K0(i11, (String) obj);
        } else {
            this.f18827a.i0(i11, (h) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public <K, V> void a(int i11, i0.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.f18827a.b0()) {
            h(i11, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f18827a.L0(i11, 2);
            this.f18827a.N0(i0.b(aVar, entry.getKey(), entry.getValue()));
            i0.d(this.f18827a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void b(int i11, Object obj, e1 e1Var) throws IOException {
        this.f18827a.t0(i11, (p0) obj, e1Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void c(int i11, List<?> list, e1 e1Var) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            e(i11, list.get(i12), e1Var);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void d(int i11, h hVar) throws IOException {
        this.f18827a.i0(i11, hVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void e(int i11, Object obj, e1 e1Var) throws IOException {
        this.f18827a.z0(i11, (p0) obj, e1Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void f(int i11, List<?> list, e1 e1Var) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            b(i11, list.get(i12), e1Var);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public r1.a fieldOrder() {
        return r1.a.ASCENDING;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeBool(int i11, boolean z11) throws IOException {
        this.f18827a.g0(i11, z11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeBoolList(int i11, List<Boolean> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.g0(i11, list.get(i12).booleanValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iE = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iE += CodedOutputStream.e(list.get(i13).booleanValue());
        }
        this.f18827a.N0(iE);
        while (i12 < list.size()) {
            this.f18827a.h0(list.get(i12).booleanValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeBytesList(int i11, List<h> list) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f18827a.i0(i11, list.get(i12));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeDouble(int i11, double d11) throws IOException {
        this.f18827a.j0(i11, d11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeDoubleList(int i11, List<Double> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.j0(i11, list.get(i12).doubleValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iJ = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iJ += CodedOutputStream.j(list.get(i13).doubleValue());
        }
        this.f18827a.N0(iJ);
        while (i12 < list.size()) {
            this.f18827a.k0(list.get(i12).doubleValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    @Deprecated
    public void writeEndGroup(int i11) throws IOException {
        this.f18827a.L0(i11, 4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeEnum(int i11, int i12) throws IOException {
        this.f18827a.l0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeEnumList(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.l0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iL = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iL += CodedOutputStream.l(list.get(i13).intValue());
        }
        this.f18827a.N0(iL);
        while (i12 < list.size()) {
            this.f18827a.m0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeFixed32(int i11, int i12) throws IOException {
        this.f18827a.n0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeFixed32List(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.n0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iN = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iN += CodedOutputStream.n(list.get(i13).intValue());
        }
        this.f18827a.N0(iN);
        while (i12 < list.size()) {
            this.f18827a.o0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeFixed64(int i11, long j11) throws IOException {
        this.f18827a.p0(i11, j11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeFixed64List(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.p0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iP = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iP += CodedOutputStream.p(list.get(i13).longValue());
        }
        this.f18827a.N0(iP);
        while (i12 < list.size()) {
            this.f18827a.q0(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeFloat(int i11, float f11) throws IOException {
        this.f18827a.r0(i11, f11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeFloatList(int i11, List<Float> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.r0(i11, list.get(i12).floatValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iR = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iR += CodedOutputStream.r(list.get(i13).floatValue());
        }
        this.f18827a.N0(iR);
        while (i12 < list.size()) {
            this.f18827a.s0(list.get(i12).floatValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeInt32(int i11, int i12) throws IOException {
        this.f18827a.v0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeInt32List(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.v0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iW = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iW += CodedOutputStream.w(list.get(i13).intValue());
        }
        this.f18827a.N0(iW);
        while (i12 < list.size()) {
            this.f18827a.w0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeInt64(int i11, long j11) throws IOException {
        this.f18827a.x0(i11, j11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeInt64List(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.x0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iY = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iY += CodedOutputStream.y(list.get(i13).longValue());
        }
        this.f18827a.N0(iY);
        while (i12 < list.size()) {
            this.f18827a.y0(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public final void writeMessageSetItem(int i11, Object obj) throws IOException {
        if (obj instanceof h) {
            this.f18827a.B0(i11, (h) obj);
        } else {
            this.f18827a.A0(i11, (p0) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeSFixed32(int i11, int i12) throws IOException {
        this.f18827a.C0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeSFixed32List(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.C0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iK = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iK += CodedOutputStream.K(list.get(i13).intValue());
        }
        this.f18827a.N0(iK);
        while (i12 < list.size()) {
            this.f18827a.D0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeSFixed64(int i11, long j11) throws IOException {
        this.f18827a.E0(i11, j11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeSFixed64List(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.E0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iM = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM += CodedOutputStream.M(list.get(i13).longValue());
        }
        this.f18827a.N0(iM);
        while (i12 < list.size()) {
            this.f18827a.F0(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeSInt32(int i11, int i12) throws IOException {
        this.f18827a.G0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeSInt32List(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.G0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iO = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iO += CodedOutputStream.O(list.get(i13).intValue());
        }
        this.f18827a.N0(iO);
        while (i12 < list.size()) {
            this.f18827a.H0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeSInt64(int i11, long j11) throws IOException {
        this.f18827a.I0(i11, j11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeSInt64List(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.I0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iQ = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iQ += CodedOutputStream.Q(list.get(i13).longValue());
        }
        this.f18827a.N0(iQ);
        while (i12 < list.size()) {
            this.f18827a.J0(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    @Deprecated
    public void writeStartGroup(int i11) throws IOException {
        this.f18827a.L0(i11, 3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeString(int i11, String str) throws IOException {
        this.f18827a.K0(i11, str);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeStringList(int i11, List<String> list) throws IOException {
        int i12 = 0;
        if (!(list instanceof e0)) {
            while (i12 < list.size()) {
                this.f18827a.K0(i11, list.get(i12));
                i12++;
            }
        } else {
            e0 e0Var = (e0) list;
            while (i12 < list.size()) {
                i(i11, e0Var.getRaw(i12));
                i12++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeUInt32(int i11, int i12) throws IOException {
        this.f18827a.M0(i11, i12);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeUInt32List(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.M0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iV = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iV += CodedOutputStream.V(list.get(i13).intValue());
        }
        this.f18827a.N0(iV);
        while (i12 < list.size()) {
            this.f18827a.N0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeUInt64(int i11, long j11) throws IOException {
        this.f18827a.O0(i11, j11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1
    public void writeUInt64List(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f18827a.O0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f18827a.L0(i11, 2);
        int iX = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iX += CodedOutputStream.X(list.get(i13).longValue());
        }
        this.f18827a.N0(iX);
        while (i12 < list.size()) {
            this.f18827a.P0(list.get(i12).longValue());
            i12++;
        }
    }
}
