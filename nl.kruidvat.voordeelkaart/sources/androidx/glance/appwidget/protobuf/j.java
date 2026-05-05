package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.i0;
import androidx.glance.appwidget.protobuf.p1;
import androidx.glance.appwidget.protobuf.q1;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedOutputStreamWriter.java */
/* JADX INFO: loaded from: classes3.dex */
final class j implements q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f7440a;

    /* JADX INFO: compiled from: CodedOutputStreamWriter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7441a;

        static {
            int[] iArr = new int[p1.b.values().length];
            f7441a = iArr;
            try {
                iArr[p1.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7441a[p1.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7441a[p1.b.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7441a[p1.b.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7441a[p1.b.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7441a[p1.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7441a[p1.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7441a[p1.b.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7441a[p1.b.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7441a[p1.b.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7441a[p1.b.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7441a[p1.b.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private j(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) y.b(codedOutputStream, "output");
        this.f7440a = codedOutputStream2;
        codedOutputStream2.f7329a = this;
    }

    private void A(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.F0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iL = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iL += CodedOutputStream.L(list.get(i13).intValue());
        }
        this.f7440a.Q0(iL);
        while (i12 < list.size()) {
            this.f7440a.G0(list.get(i12).intValue());
            i12++;
        }
    }

    private void B(int i11, g0 g0Var, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < g0Var.size()) {
                this.f7440a.H0(i11, g0Var.getLong(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iN = 0;
        for (int i13 = 0; i13 < g0Var.size(); i13++) {
            iN += CodedOutputStream.N(g0Var.getLong(i13));
        }
        this.f7440a.Q0(iN);
        while (i12 < g0Var.size()) {
            this.f7440a.I0(g0Var.getLong(i12));
            i12++;
        }
    }

    private void C(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.H0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iN = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iN += CodedOutputStream.N(list.get(i13).longValue());
        }
        this.f7440a.Q0(iN);
        while (i12 < list.size()) {
            this.f7440a.I0(list.get(i12).longValue());
            i12++;
        }
    }

    private void D(int i11, x xVar, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < xVar.size()) {
                this.f7440a.J0(i11, xVar.getInt(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iP = 0;
        for (int i13 = 0; i13 < xVar.size(); i13++) {
            iP += CodedOutputStream.P(xVar.getInt(i13));
        }
        this.f7440a.Q0(iP);
        while (i12 < xVar.size()) {
            this.f7440a.K0(xVar.getInt(i12));
            i12++;
        }
    }

    private void F(int i11, g0 g0Var, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < g0Var.size()) {
                this.f7440a.L0(i11, g0Var.getLong(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iR = 0;
        for (int i13 = 0; i13 < g0Var.size(); i13++) {
            iR += CodedOutputStream.R(g0Var.getLong(i13));
        }
        this.f7440a.Q0(iR);
        while (i12 < g0Var.size()) {
            this.f7440a.M0(g0Var.getLong(i12));
            i12++;
        }
    }

    private void G(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.L0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iR = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iR += CodedOutputStream.R(list.get(i13).longValue());
        }
        this.f7440a.Q0(iR);
        while (i12 < list.size()) {
            this.f7440a.M0(list.get(i12).longValue());
            i12++;
        }
    }

    private void H(int i11, x xVar, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < xVar.size()) {
                this.f7440a.P0(i11, xVar.getInt(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iW = 0;
        for (int i13 = 0; i13 < xVar.size(); i13++) {
            iW += CodedOutputStream.W(xVar.getInt(i13));
        }
        this.f7440a.Q0(iW);
        while (i12 < xVar.size()) {
            this.f7440a.Q0(xVar.getInt(i12));
            i12++;
        }
    }

    private void J(int i11, g0 g0Var, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < g0Var.size()) {
                this.f7440a.R0(i11, g0Var.getLong(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iY = 0;
        for (int i13 = 0; i13 < g0Var.size(); i13++) {
            iY += CodedOutputStream.Y(g0Var.getLong(i13));
        }
        this.f7440a.Q0(iY);
        while (i12 < g0Var.size()) {
            this.f7440a.S0(g0Var.getLong(i12));
            i12++;
        }
    }

    private void K(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.R0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iY = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iY += CodedOutputStream.Y(list.get(i13).longValue());
        }
        this.f7440a.Q0(iY);
        while (i12 < list.size()) {
            this.f7440a.S0(list.get(i12).longValue());
            i12++;
        }
    }

    public static j g(CodedOutputStream codedOutputStream) {
        j jVar = codedOutputStream.f7329a;
        return jVar != null ? jVar : new j(codedOutputStream);
    }

    private void h(int i11, e eVar, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < eVar.size()) {
                this.f7440a.j0(i11, eVar.getBoolean(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iE = 0;
        for (int i13 = 0; i13 < eVar.size(); i13++) {
            iE += CodedOutputStream.e(eVar.getBoolean(i13));
        }
        this.f7440a.Q0(iE);
        while (i12 < eVar.size()) {
            this.f7440a.k0(eVar.getBoolean(i12));
            i12++;
        }
    }

    private void i(int i11, List<Boolean> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.j0(i11, list.get(i12).booleanValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iE = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iE += CodedOutputStream.e(list.get(i13).booleanValue());
        }
        this.f7440a.Q0(iE);
        while (i12 < list.size()) {
            this.f7440a.k0(list.get(i12).booleanValue());
            i12++;
        }
    }

    private <K, V> void j(int i11, i0.a<K, V> aVar, Map<K, V> map) throws IOException {
        int[] iArr = a.f7441a;
        throw null;
    }

    private void k(int i11, k kVar, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < kVar.size()) {
                this.f7440a.m0(i11, kVar.getDouble(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iJ = 0;
        for (int i13 = 0; i13 < kVar.size(); i13++) {
            iJ += CodedOutputStream.j(kVar.getDouble(i13));
        }
        this.f7440a.Q0(iJ);
        while (i12 < kVar.size()) {
            this.f7440a.n0(kVar.getDouble(i12));
            i12++;
        }
    }

    private void l(int i11, List<Double> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.m0(i11, list.get(i12).doubleValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iJ = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iJ += CodedOutputStream.j(list.get(i13).doubleValue());
        }
        this.f7440a.Q0(iJ);
        while (i12 < list.size()) {
            this.f7440a.n0(list.get(i12).doubleValue());
            i12++;
        }
    }

    private void m(int i11, x xVar, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < xVar.size()) {
                this.f7440a.o0(i11, xVar.getInt(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iL = 0;
        for (int i13 = 0; i13 < xVar.size(); i13++) {
            iL += CodedOutputStream.l(xVar.getInt(i13));
        }
        this.f7440a.Q0(iL);
        while (i12 < xVar.size()) {
            this.f7440a.p0(xVar.getInt(i12));
            i12++;
        }
    }

    private void n(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.o0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iL = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iL += CodedOutputStream.l(list.get(i13).intValue());
        }
        this.f7440a.Q0(iL);
        while (i12 < list.size()) {
            this.f7440a.p0(list.get(i12).intValue());
            i12++;
        }
    }

    private void o(int i11, x xVar, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < xVar.size()) {
                this.f7440a.q0(i11, xVar.getInt(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iN = 0;
        for (int i13 = 0; i13 < xVar.size(); i13++) {
            iN += CodedOutputStream.n(xVar.getInt(i13));
        }
        this.f7440a.Q0(iN);
        while (i12 < xVar.size()) {
            this.f7440a.r0(xVar.getInt(i12));
            i12++;
        }
    }

    private void p(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.q0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iN = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iN += CodedOutputStream.n(list.get(i13).intValue());
        }
        this.f7440a.Q0(iN);
        while (i12 < list.size()) {
            this.f7440a.r0(list.get(i12).intValue());
            i12++;
        }
    }

    private void q(int i11, g0 g0Var, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < g0Var.size()) {
                this.f7440a.s0(i11, g0Var.getLong(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iP = 0;
        for (int i13 = 0; i13 < g0Var.size(); i13++) {
            iP += CodedOutputStream.p(g0Var.getLong(i13));
        }
        this.f7440a.Q0(iP);
        while (i12 < g0Var.size()) {
            this.f7440a.t0(g0Var.getLong(i12));
            i12++;
        }
    }

    private void r(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.s0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iP = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iP += CodedOutputStream.p(list.get(i13).longValue());
        }
        this.f7440a.Q0(iP);
        while (i12 < list.size()) {
            this.f7440a.t0(list.get(i12).longValue());
            i12++;
        }
    }

    private void s(int i11, u uVar, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < uVar.size()) {
                this.f7440a.u0(i11, uVar.getFloat(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iR = 0;
        for (int i13 = 0; i13 < uVar.size(); i13++) {
            iR += CodedOutputStream.r(uVar.getFloat(i13));
        }
        this.f7440a.Q0(iR);
        while (i12 < uVar.size()) {
            this.f7440a.v0(uVar.getFloat(i12));
            i12++;
        }
    }

    private void t(int i11, List<Float> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.u0(i11, list.get(i12).floatValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iR = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iR += CodedOutputStream.r(list.get(i13).floatValue());
        }
        this.f7440a.Q0(iR);
        while (i12 < list.size()) {
            this.f7440a.v0(list.get(i12).floatValue());
            i12++;
        }
    }

    private void u(int i11, x xVar, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < xVar.size()) {
                this.f7440a.y0(i11, xVar.getInt(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iW = 0;
        for (int i13 = 0; i13 < xVar.size(); i13++) {
            iW += CodedOutputStream.w(xVar.getInt(i13));
        }
        this.f7440a.Q0(iW);
        while (i12 < xVar.size()) {
            this.f7440a.z0(xVar.getInt(i12));
            i12++;
        }
    }

    private void v(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.y0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iW = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iW += CodedOutputStream.w(list.get(i13).intValue());
        }
        this.f7440a.Q0(iW);
        while (i12 < list.size()) {
            this.f7440a.z0(list.get(i12).intValue());
            i12++;
        }
    }

    private void w(int i11, g0 g0Var, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < g0Var.size()) {
                this.f7440a.A0(i11, g0Var.getLong(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iY = 0;
        for (int i13 = 0; i13 < g0Var.size(); i13++) {
            iY += CodedOutputStream.y(g0Var.getLong(i13));
        }
        this.f7440a.Q0(iY);
        while (i12 < g0Var.size()) {
            this.f7440a.B0(g0Var.getLong(i12));
            i12++;
        }
    }

    private void x(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.A0(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iY = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iY += CodedOutputStream.y(list.get(i13).longValue());
        }
        this.f7440a.Q0(iY);
        while (i12 < list.size()) {
            this.f7440a.B0(list.get(i12).longValue());
            i12++;
        }
    }

    private void y(int i11, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f7440a.N0(i11, (String) obj);
        } else {
            this.f7440a.l0(i11, (g) obj);
        }
    }

    private void z(int i11, x xVar, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < xVar.size()) {
                this.f7440a.F0(i11, xVar.getInt(i12));
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iL = 0;
        for (int i13 = 0; i13 < xVar.size(); i13++) {
            iL += CodedOutputStream.L(xVar.getInt(i13));
        }
        this.f7440a.Q0(iL);
        while (i12 < xVar.size()) {
            this.f7440a.G0(xVar.getInt(i12));
            i12++;
        }
    }

    public void E(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.J0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iP = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iP += CodedOutputStream.P(list.get(i13).intValue());
        }
        this.f7440a.Q0(iP);
        while (i12 < list.size()) {
            this.f7440a.K0(list.get(i12).intValue());
            i12++;
        }
    }

    public void I(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.f7440a.P0(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.f7440a.O0(i11, 2);
        int iW = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iW += CodedOutputStream.W(list.get(i13).intValue());
        }
        this.f7440a.Q0(iW);
        while (i12 < list.size()) {
            this.f7440a.Q0(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void a(int i11, Object obj, e1 e1Var) throws IOException {
        this.f7440a.w0(i11, (p0) obj, e1Var);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void b(int i11, Object obj, e1 e1Var) throws IOException {
        this.f7440a.C0(i11, (p0) obj, e1Var);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void c(int i11, g gVar) throws IOException {
        this.f7440a.l0(i11, gVar);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void d(int i11, List<?> list, e1 e1Var) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            a(i11, list.get(i12), e1Var);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public <K, V> void e(int i11, i0.a<K, V> aVar, Map<K, V> map) throws IOException {
        if (this.f7440a.d0()) {
            j(i11, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f7440a.O0(i11, 2);
            this.f7440a.Q0(i0.b(aVar, entry.getKey(), entry.getValue()));
            i0.d(this.f7440a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void f(int i11, List<?> list, e1 e1Var) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            b(i11, list.get(i12), e1Var);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public q1.a fieldOrder() {
        return q1.a.ASCENDING;
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeBool(int i11, boolean z11) throws IOException {
        this.f7440a.j0(i11, z11);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeBoolList(int i11, List<Boolean> list, boolean z11) throws IOException {
        if (list instanceof e) {
            h(i11, (e) list, z11);
        } else {
            i(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeBytesList(int i11, List<g> list) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f7440a.l0(i11, list.get(i12));
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeDouble(int i11, double d11) throws IOException {
        this.f7440a.m0(i11, d11);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeDoubleList(int i11, List<Double> list, boolean z11) throws IOException {
        if (list instanceof k) {
            k(i11, (k) list, z11);
        } else {
            l(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    @Deprecated
    public void writeEndGroup(int i11) throws IOException {
        this.f7440a.O0(i11, 4);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeEnum(int i11, int i12) throws IOException {
        this.f7440a.o0(i11, i12);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeEnumList(int i11, List<Integer> list, boolean z11) throws IOException {
        if (list instanceof x) {
            m(i11, (x) list, z11);
        } else {
            n(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeFixed32(int i11, int i12) throws IOException {
        this.f7440a.q0(i11, i12);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeFixed32List(int i11, List<Integer> list, boolean z11) throws IOException {
        if (list instanceof x) {
            o(i11, (x) list, z11);
        } else {
            p(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeFixed64(int i11, long j11) throws IOException {
        this.f7440a.s0(i11, j11);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeFixed64List(int i11, List<Long> list, boolean z11) throws IOException {
        if (list instanceof g0) {
            q(i11, (g0) list, z11);
        } else {
            r(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeFloat(int i11, float f11) throws IOException {
        this.f7440a.u0(i11, f11);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeFloatList(int i11, List<Float> list, boolean z11) throws IOException {
        if (list instanceof u) {
            s(i11, (u) list, z11);
        } else {
            t(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeInt32(int i11, int i12) throws IOException {
        this.f7440a.y0(i11, i12);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeInt32List(int i11, List<Integer> list, boolean z11) throws IOException {
        if (list instanceof x) {
            u(i11, (x) list, z11);
        } else {
            v(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeInt64(int i11, long j11) throws IOException {
        this.f7440a.A0(i11, j11);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeInt64List(int i11, List<Long> list, boolean z11) throws IOException {
        if (list instanceof g0) {
            w(i11, (g0) list, z11);
        } else {
            x(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public final void writeMessageSetItem(int i11, Object obj) throws IOException {
        if (obj instanceof g) {
            this.f7440a.E0(i11, (g) obj);
        } else {
            this.f7440a.D0(i11, (p0) obj);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeSFixed32(int i11, int i12) throws IOException {
        this.f7440a.F0(i11, i12);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeSFixed32List(int i11, List<Integer> list, boolean z11) throws IOException {
        if (list instanceof x) {
            z(i11, (x) list, z11);
        } else {
            A(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeSFixed64(int i11, long j11) throws IOException {
        this.f7440a.H0(i11, j11);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeSFixed64List(int i11, List<Long> list, boolean z11) throws IOException {
        if (list instanceof g0) {
            B(i11, (g0) list, z11);
        } else {
            C(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeSInt32(int i11, int i12) throws IOException {
        this.f7440a.J0(i11, i12);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeSInt32List(int i11, List<Integer> list, boolean z11) throws IOException {
        if (list instanceof x) {
            D(i11, (x) list, z11);
        } else {
            E(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeSInt64(int i11, long j11) throws IOException {
        this.f7440a.L0(i11, j11);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeSInt64List(int i11, List<Long> list, boolean z11) throws IOException {
        if (list instanceof g0) {
            F(i11, (g0) list, z11);
        } else {
            G(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    @Deprecated
    public void writeStartGroup(int i11) throws IOException {
        this.f7440a.O0(i11, 3);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeString(int i11, String str) throws IOException {
        this.f7440a.N0(i11, str);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeStringList(int i11, List<String> list) throws IOException {
        int i12 = 0;
        if (!(list instanceof c0)) {
            while (i12 < list.size()) {
                this.f7440a.N0(i11, list.get(i12));
                i12++;
            }
        } else {
            c0 c0Var = (c0) list;
            while (i12 < list.size()) {
                y(i11, c0Var.getRaw(i12));
                i12++;
            }
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeUInt32(int i11, int i12) throws IOException {
        this.f7440a.P0(i11, i12);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeUInt32List(int i11, List<Integer> list, boolean z11) throws IOException {
        if (list instanceof x) {
            H(i11, (x) list, z11);
        } else {
            I(i11, list, z11);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeUInt64(int i11, long j11) throws IOException {
        this.f7440a.R0(i11, j11);
    }

    @Override // androidx.glance.appwidget.protobuf.q1
    public void writeUInt64List(int i11, List<Long> list, boolean z11) throws IOException {
        if (list instanceof g0) {
            J(i11, (g0) list, z11);
        } else {
            K(i11, list, z11);
        }
    }
}
