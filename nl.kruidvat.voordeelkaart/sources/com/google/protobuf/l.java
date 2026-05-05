package com.google.protobuf;

import com.google.protobuf.a2;
import com.google.protobuf.n0;
import com.google.protobuf.z1;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedOutputStreamWriter.java */
/* JADX INFO: loaded from: classes4.dex */
final class l implements a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f20409a;

    /* JADX INFO: compiled from: CodedOutputStreamWriter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20410a;

        static {
            int[] iArr = new int[z1.b.values().length];
            f20410a = iArr;
            try {
                iArr[z1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20410a[z1.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20410a[z1.b.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20410a[z1.b.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20410a[z1.b.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20410a[z1.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20410a[z1.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20410a[z1.b.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20410a[z1.b.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20410a[z1.b.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20410a[z1.b.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20410a[z1.b.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private l(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) b0.b(codedOutputStream, "output");
        this.f20409a = codedOutputStream2;
        codedOutputStream2.f20269a = this;
    }

    public static l g(CodedOutputStream codedOutputStream) {
        l lVar = codedOutputStream.f20269a;
        return lVar != null ? lVar : new l(codedOutputStream);
    }

    private <V> void h(int i11, boolean z11, V v11, n0.a<Boolean, V> aVar) throws IOException {
        this.f20409a.W0(i11, 2);
        this.f20409a.Y0(n0.b(aVar, Boolean.valueOf(z11), v11));
        n0.e(this.f20409a, aVar, Boolean.valueOf(z11), v11);
    }

    private <V> void i(int i11, n0.a<Integer, V> aVar, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i12 = 0;
        while (it.hasNext()) {
            iArr[i12] = it.next().intValue();
            i12++;
        }
        Arrays.sort(iArr);
        for (int i13 = 0; i13 < size; i13++) {
            int i14 = iArr[i13];
            V v11 = map.get(Integer.valueOf(i14));
            this.f20409a.W0(i11, 2);
            this.f20409a.Y0(n0.b(aVar, Integer.valueOf(i14), v11));
            n0.e(this.f20409a, aVar, Integer.valueOf(i14), v11);
        }
    }

    private <V> void j(int i11, n0.a<Long, V> aVar, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i12 = 0;
        while (it.hasNext()) {
            jArr[i12] = it.next().longValue();
            i12++;
        }
        Arrays.sort(jArr);
        for (int i13 = 0; i13 < size; i13++) {
            long j11 = jArr[i13];
            V v11 = map.get(Long.valueOf(j11));
            this.f20409a.W0(i11, 2);
            this.f20409a.Y0(n0.b(aVar, Long.valueOf(j11), v11));
            n0.e(this.f20409a, aVar, Long.valueOf(j11), v11);
        }
    }

    private <K, V> void k(int i11, n0.a<K, V> aVar, Map<K, V> map) throws IOException {
        switch (a.f20410a[aVar.f20436a.ordinal()]) {
            case 1:
                V v11 = map.get(Boolean.FALSE);
                if (v11 != null) {
                    h(i11, false, v11, aVar);
                }
                V v12 = map.get(Boolean.TRUE);
                if (v12 != null) {
                    h(i11, true, v12, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                i(i11, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                j(i11, aVar, map);
                return;
            case 12:
                l(i11, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f20436a);
        }
    }

    private <V> void l(int i11, n0.a<String, V> aVar, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i12 = 0;
        while (it.hasNext()) {
            strArr[i12] = it.next();
            i12++;
        }
        Arrays.sort(strArr);
        for (int i13 = 0; i13 < size; i13++) {
            String str = strArr[i13];
            V v11 = map.get(str);
            this.f20409a.W0(i11, 2);
            this.f20409a.Y0(n0.b(aVar, str, v11));
            n0.e(this.f20409a, aVar, str, v11);
        }
    }

    private void m(int i11, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f20409a.U0(i11, (String) obj);
        } else {
            this.f20409a.o0(i11, (i) obj);
        }
    }

    @Override // com.google.protobuf.a2
    public void a(int i11, List<?> list, m1 m1Var) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            e(i11, list.get(i12), m1Var);
        }
    }

    @Override // com.google.protobuf.a2
    public void b(int i11, Object obj, m1 m1Var) throws IOException {
        this.f20409a.B0(i11, (u0) obj, m1Var);
    }

    @Override // com.google.protobuf.a2
    public void c(int i11, i iVar) throws IOException {
        this.f20409a.o0(i11, iVar);
    }

    @Override // com.google.protobuf.a2
    public void d(int i11, List<?> list, m1 m1Var) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            b(i11, list.get(i12), m1Var);
        }
    }

    @Override // com.google.protobuf.a2
    public void e(int i11, Object obj, m1 m1Var) throws IOException {
        this.f20409a.I0(i11, (u0) obj, m1Var);
    }

    @Override // com.google.protobuf.a2
    public <K, V> void f(int i11, n0.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.f20409a.e0()) {
            k(i11, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f20409a.W0(i11, 2);
            this.f20409a.Y0(n0.b(aVar, entry.getKey(), entry.getValue()));
            n0.e(this.f20409a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.a2
    public a2.a fieldOrder() {
        return a2.a.ASCENDING;
    }

    @Override // com.google.protobuf.a2
    public void writeBool(int i11, boolean z11) throws IOException {
        this.f20409a.k0(i11, z11);
    }

    @Override // com.google.protobuf.a2
    public void writeBoolList(int i11, List<Boolean> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.k0(i11, list.get(i12).booleanValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iF = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iF += CodedOutputStream.f(list.get(i13).booleanValue());
        }
        this.f20409a.Y0(iF);
        while (i12 < list.size()) {
            this.f20409a.l0(list.get(i12).booleanValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    public void writeBytesList(int i11, List<i> list) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f20409a.o0(i11, list.get(i12));
        }
    }

    @Override // com.google.protobuf.a2
    public void writeDouble(int i11, double d11) throws IOException {
        this.f20409a.q0(i11, d11);
    }

    @Override // com.google.protobuf.a2
    public void writeDoubleList(int i11, List<Double> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.q0(i11, list.get(i12).doubleValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iK = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iK += CodedOutputStream.k(list.get(i13).doubleValue());
        }
        this.f20409a.Y0(iK);
        while (i12 < list.size()) {
            this.f20409a.r0(list.get(i12).doubleValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    @Deprecated
    public void writeEndGroup(int i11) throws IOException {
        this.f20409a.W0(i11, 4);
    }

    @Override // com.google.protobuf.a2
    public void writeEnum(int i11, int i12) throws IOException {
        this.f20409a.s0(i11, i12);
    }

    @Override // com.google.protobuf.a2
    public void writeEnumList(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.s0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iM = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM += CodedOutputStream.m(list.get(i13).intValue());
        }
        this.f20409a.Y0(iM);
        while (i12 < list.size()) {
            this.f20409a.t0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    public void writeFixed32(int i11, int i12) throws IOException {
        this.f20409a.u0(i11, i12);
    }

    @Override // com.google.protobuf.a2
    public void writeFixed32List(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.u0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iO = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iO += CodedOutputStream.o(list.get(i13).intValue());
        }
        this.f20409a.Y0(iO);
        while (i12 < list.size()) {
            this.f20409a.v0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    public void writeFixed64(int i11, long j11) throws IOException {
        this.f20409a.w0(i11, j11);
    }

    @Override // com.google.protobuf.a2
    public void writeFixed64List(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.w0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iQ = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iQ += CodedOutputStream.q(list.get(i13).longValue());
        }
        this.f20409a.Y0(iQ);
        while (i12 < list.size()) {
            this.f20409a.x0(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    public void writeFloat(int i11, float f11) throws IOException {
        this.f20409a.y0(i11, f11);
    }

    @Override // com.google.protobuf.a2
    public void writeFloatList(int i11, List<Float> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.y0(i11, list.get(i12).floatValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iS = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iS += CodedOutputStream.s(list.get(i13).floatValue());
        }
        this.f20409a.Y0(iS);
        while (i12 < list.size()) {
            this.f20409a.z0(list.get(i12).floatValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    public void writeInt32(int i11, int i12) throws IOException {
        this.f20409a.E0(i11, i12);
    }

    @Override // com.google.protobuf.a2
    public void writeInt32List(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.E0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iX = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iX += CodedOutputStream.x(list.get(i13).intValue());
        }
        this.f20409a.Y0(iX);
        while (i12 < list.size()) {
            this.f20409a.F0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    public void writeInt64(int i11, long j11) throws IOException {
        this.f20409a.G0(i11, j11);
    }

    @Override // com.google.protobuf.a2
    public void writeInt64List(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.G0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iZ = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZ += CodedOutputStream.z(list.get(i13).longValue());
        }
        this.f20409a.Y0(iZ);
        while (i12 < list.size()) {
            this.f20409a.H0(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    public final void writeMessageSetItem(int i11, Object obj) throws IOException {
        if (obj instanceof i) {
            this.f20409a.L0(i11, (i) obj);
        } else {
            this.f20409a.K0(i11, (u0) obj);
        }
    }

    @Override // com.google.protobuf.a2
    public void writeSFixed32(int i11, int i12) throws IOException {
        this.f20409a.M0(i11, i12);
    }

    @Override // com.google.protobuf.a2
    public void writeSFixed32List(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.M0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iM = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iM += CodedOutputStream.M(list.get(i13).intValue());
        }
        this.f20409a.Y0(iM);
        while (i12 < list.size()) {
            this.f20409a.N0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    public void writeSFixed64(int i11, long j11) throws IOException {
        this.f20409a.O0(i11, j11);
    }

    @Override // com.google.protobuf.a2
    public void writeSFixed64List(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.O0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iO = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iO += CodedOutputStream.O(list.get(i13).longValue());
        }
        this.f20409a.Y0(iO);
        while (i12 < list.size()) {
            this.f20409a.P0(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    public void writeSInt32(int i11, int i12) throws IOException {
        this.f20409a.Q0(i11, i12);
    }

    @Override // com.google.protobuf.a2
    public void writeSInt32List(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.Q0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iQ = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iQ += CodedOutputStream.Q(list.get(i13).intValue());
        }
        this.f20409a.Y0(iQ);
        while (i12 < list.size()) {
            this.f20409a.R0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    public void writeSInt64(int i11, long j11) throws IOException {
        this.f20409a.S0(i11, j11);
    }

    @Override // com.google.protobuf.a2
    public void writeSInt64List(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.S0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iS = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iS += CodedOutputStream.S(list.get(i13).longValue());
        }
        this.f20409a.Y0(iS);
        while (i12 < list.size()) {
            this.f20409a.T0(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    @Deprecated
    public void writeStartGroup(int i11) throws IOException {
        this.f20409a.W0(i11, 3);
    }

    @Override // com.google.protobuf.a2
    public void writeString(int i11, String str) throws IOException {
        this.f20409a.U0(i11, str);
    }

    @Override // com.google.protobuf.a2
    public void writeStringList(int i11, List<String> list) throws IOException {
        int i12 = 0;
        if (!(list instanceof j0)) {
            while (i12 < list.size()) {
                this.f20409a.U0(i11, list.get(i12));
                i12++;
            }
        } else {
            j0 j0Var = (j0) list;
            while (i12 < list.size()) {
                m(i11, j0Var.getRaw(i12));
                i12++;
            }
        }
    }

    @Override // com.google.protobuf.a2
    public void writeUInt32(int i11, int i12) throws IOException {
        this.f20409a.X0(i11, i12);
    }

    @Override // com.google.protobuf.a2
    public void writeUInt32List(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.X0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iX = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iX += CodedOutputStream.X(list.get(i13).intValue());
        }
        this.f20409a.Y0(iX);
        while (i12 < list.size()) {
            this.f20409a.Y0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.protobuf.a2
    public void writeUInt64(int i11, long j11) throws IOException {
        this.f20409a.Z0(i11, j11);
    }

    @Override // com.google.protobuf.a2
    public void writeUInt64List(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f20409a.Z0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f20409a.W0(i11, 2);
        int iZ = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZ += CodedOutputStream.Z(list.get(i13).longValue());
        }
        this.f20409a.Y0(iZ);
        while (i12 < list.size()) {
            this.f20409a.a1(list.get(i12).longValue());
            i12++;
        }
    }
}
