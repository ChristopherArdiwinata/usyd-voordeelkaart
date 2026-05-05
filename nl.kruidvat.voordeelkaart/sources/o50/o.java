package o50;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.h;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends h.d<o> implements kotlin.reflect.jvm.internal.impl.protobuf.p {
    private static final o N;
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<o> Q = new a();
    private List<d> A;
    private List<o50.b> B;
    private List<o50.b> C;
    private List<o50.b> D;
    private List<o50.b> E;
    private List<o50.b> F;
    private List<o50.b> H;
    private byte L;
    private int M;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f56472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f56474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f56475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<t> f56476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private r f56477k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f56478l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<r> f56479m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<Integer> f56480n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f56481o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<v> f56482p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private v f56483q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f56484r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f56485x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<Integer> f56486y;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<o> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public o c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new o(eVar, fVar);
        }
    }

    static {
        o oVar = new o(true);
        N = oVar;
        oVar.h1();
    }

    private void h1() {
        this.f56471e = 518;
        this.f56472f = 2054;
        this.f56473g = 0;
        this.f56474h = r.T();
        this.f56475i = 0;
        List list = Collections.EMPTY_LIST;
        this.f56476j = list;
        this.f56477k = r.T();
        this.f56478l = 0;
        this.f56479m = list;
        this.f56480n = list;
        this.f56482p = list;
        this.f56483q = v.L();
        this.f56484r = 0;
        this.f56485x = 0;
        this.f56486y = list;
        this.A = list;
        this.B = list;
        this.C = list;
        this.D = list;
        this.E = list;
        this.F = list;
        this.H = list;
    }

    public static b i1() {
        return b.s();
    }

    public static b j1(o oVar) {
        return i1().i(oVar);
    }

    public static o v0() {
        return N;
    }

    public o50.b A0(int i11) {
        return this.E.get(i11);
    }

    public int B0() {
        return this.E.size();
    }

    public List<o50.b> C0() {
        return this.E;
    }

    public int D0() {
        return this.f56471e;
    }

    public o50.b E0(int i11) {
        return this.C.get(i11);
    }

    public int F0() {
        return this.C.size();
    }

    public List<o50.b> G0() {
        return this.C;
    }

    public int H0() {
        return this.f56484r;
    }

    public int I0() {
        return this.f56473g;
    }

    public int J0() {
        return this.f56472f;
    }

    public r K0() {
        return this.f56477k;
    }

    public int L0() {
        return this.f56478l;
    }

    public r M0() {
        return this.f56474h;
    }

    public int N0() {
        return this.f56475i;
    }

    public o50.b O0(int i11) {
        return this.D.get(i11);
    }

    public int P0() {
        return this.D.size();
    }

    public List<o50.b> Q0() {
        return this.D;
    }

    public int R0() {
        return this.f56485x;
    }

    public v S0() {
        return this.f56483q;
    }

    public t T0(int i11) {
        return this.f56476j.get(i11);
    }

    public int U0() {
        return this.f56476j.size();
    }

    public List<t> V0() {
        return this.f56476j;
    }

    public List<Integer> W0() {
        return this.f56486y;
    }

    public boolean X0() {
        return (this.f56470d & 1) == 1;
    }

    public boolean Y0() {
        return (this.f56470d & 256) == 256;
    }

    public boolean Z0() {
        return (this.f56470d & 4) == 4;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        h.d<MessageType>.a aVarS = s();
        if ((this.f56470d & 2) == 2) {
            codedOutputStream.a0(1, this.f56472f);
        }
        if ((this.f56470d & 4) == 4) {
            codedOutputStream.a0(2, this.f56473g);
        }
        if ((this.f56470d & 8) == 8) {
            codedOutputStream.d0(3, this.f56474h);
        }
        for (int i11 = 0; i11 < this.f56476j.size(); i11++) {
            codedOutputStream.d0(4, this.f56476j.get(i11));
        }
        if ((this.f56470d & 32) == 32) {
            codedOutputStream.d0(5, this.f56477k);
        }
        if ((this.f56470d & 128) == 128) {
            codedOutputStream.d0(6, this.f56483q);
        }
        if ((this.f56470d & 256) == 256) {
            codedOutputStream.a0(7, this.f56484r);
        }
        if ((this.f56470d & 512) == 512) {
            codedOutputStream.a0(8, this.f56485x);
        }
        if ((this.f56470d & 16) == 16) {
            codedOutputStream.a0(9, this.f56475i);
        }
        if ((this.f56470d & 64) == 64) {
            codedOutputStream.a0(10, this.f56478l);
        }
        if ((this.f56470d & 1) == 1) {
            codedOutputStream.a0(11, this.f56471e);
        }
        for (int i12 = 0; i12 < this.f56479m.size(); i12++) {
            codedOutputStream.d0(12, this.f56479m.get(i12));
        }
        if (t0().size() > 0) {
            codedOutputStream.o0(106);
            codedOutputStream.o0(this.f56481o);
        }
        for (int i13 = 0; i13 < this.f56480n.size(); i13++) {
            codedOutputStream.b0(this.f56480n.get(i13).intValue());
        }
        for (int i14 = 0; i14 < this.B.size(); i14++) {
            codedOutputStream.d0(14, this.B.get(i14));
        }
        for (int i15 = 0; i15 < this.C.size(); i15++) {
            codedOutputStream.d0(15, this.C.get(i15));
        }
        for (int i16 = 0; i16 < this.D.size(); i16++) {
            codedOutputStream.d0(16, this.D.get(i16));
        }
        for (int i17 = 0; i17 < this.f56482p.size(); i17++) {
            codedOutputStream.d0(17, this.f56482p.get(i17));
        }
        for (int i18 = 0; i18 < this.f56486y.size(); i18++) {
            codedOutputStream.a0(31, this.f56486y.get(i18).intValue());
        }
        for (int i19 = 0; i19 < this.A.size(); i19++) {
            codedOutputStream.d0(32, this.A.get(i19));
        }
        for (int i21 = 0; i21 < this.E.size(); i21++) {
            codedOutputStream.d0(33, this.E.get(i21));
        }
        for (int i22 = 0; i22 < this.F.size(); i22++) {
            codedOutputStream.d0(34, this.F.get(i22));
        }
        for (int i23 = 0; i23 < this.H.size(); i23++) {
            codedOutputStream.d0(35, this.H.get(i23));
        }
        aVarS.a(19000, codedOutputStream);
        codedOutputStream.i0(this.f56469c);
    }

    public boolean a1() {
        return (this.f56470d & 2) == 2;
    }

    public boolean b1() {
        return (this.f56470d & 32) == 32;
    }

    public boolean c1() {
        return (this.f56470d & 64) == 64;
    }

    public boolean d1() {
        return (this.f56470d & 8) == 8;
    }

    public boolean e1() {
        return (this.f56470d & 16) == 16;
    }

    public boolean f1() {
        return (this.f56470d & 512) == 512;
    }

    public o50.b g0(int i11) {
        return this.B.get(i11);
    }

    public boolean g1() {
        return (this.f56470d & 128) == 128;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<o> getParserForType() {
        return Q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.M;
        if (i11 != -1) {
            return i11;
        }
        int iO = (this.f56470d & 2) == 2 ? CodedOutputStream.o(1, this.f56472f) : 0;
        if ((this.f56470d & 4) == 4) {
            iO += CodedOutputStream.o(2, this.f56473g);
        }
        if ((this.f56470d & 8) == 8) {
            iO += CodedOutputStream.s(3, this.f56474h);
        }
        for (int i12 = 0; i12 < this.f56476j.size(); i12++) {
            iO += CodedOutputStream.s(4, this.f56476j.get(i12));
        }
        if ((this.f56470d & 32) == 32) {
            iO += CodedOutputStream.s(5, this.f56477k);
        }
        if ((this.f56470d & 128) == 128) {
            iO += CodedOutputStream.s(6, this.f56483q);
        }
        if ((this.f56470d & 256) == 256) {
            iO += CodedOutputStream.o(7, this.f56484r);
        }
        if ((this.f56470d & 512) == 512) {
            iO += CodedOutputStream.o(8, this.f56485x);
        }
        if ((this.f56470d & 16) == 16) {
            iO += CodedOutputStream.o(9, this.f56475i);
        }
        if ((this.f56470d & 64) == 64) {
            iO += CodedOutputStream.o(10, this.f56478l);
        }
        if ((this.f56470d & 1) == 1) {
            iO += CodedOutputStream.o(11, this.f56471e);
        }
        for (int i13 = 0; i13 < this.f56479m.size(); i13++) {
            iO += CodedOutputStream.s(12, this.f56479m.get(i13));
        }
        int iP = 0;
        for (int i14 = 0; i14 < this.f56480n.size(); i14++) {
            iP += CodedOutputStream.p(this.f56480n.get(i14).intValue());
        }
        int iS = iO + iP;
        if (!t0().isEmpty()) {
            iS = iS + 1 + CodedOutputStream.p(iP);
        }
        this.f56481o = iP;
        for (int i15 = 0; i15 < this.B.size(); i15++) {
            iS += CodedOutputStream.s(14, this.B.get(i15));
        }
        for (int i16 = 0; i16 < this.C.size(); i16++) {
            iS += CodedOutputStream.s(15, this.C.get(i16));
        }
        for (int i17 = 0; i17 < this.D.size(); i17++) {
            iS += CodedOutputStream.s(16, this.D.get(i17));
        }
        for (int i18 = 0; i18 < this.f56482p.size(); i18++) {
            iS += CodedOutputStream.s(17, this.f56482p.get(i18));
        }
        int iP2 = 0;
        for (int i19 = 0; i19 < this.f56486y.size(); i19++) {
            iP2 += CodedOutputStream.p(this.f56486y.get(i19).intValue());
        }
        int size = iS + iP2 + (W0().size() * 2);
        for (int i21 = 0; i21 < this.A.size(); i21++) {
            size += CodedOutputStream.s(32, this.A.get(i21));
        }
        for (int i22 = 0; i22 < this.E.size(); i22++) {
            size += CodedOutputStream.s(33, this.E.get(i22));
        }
        for (int i23 = 0; i23 < this.F.size(); i23++) {
            size += CodedOutputStream.s(34, this.F.get(i23));
        }
        for (int i24 = 0; i24 < this.H.size(); i24++) {
            size += CodedOutputStream.s(35, this.H.get(i24));
        }
        int iN = size + n() + this.f56469c.size();
        this.M = iN;
        return iN;
    }

    public int h0() {
        return this.B.size();
    }

    public List<o50.b> i0() {
        return this.B;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.L;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        if (!Z0()) {
            this.L = (byte) 0;
            return false;
        }
        if (d1() && !M0().isInitialized()) {
            this.L = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < U0(); i11++) {
            if (!T0(i11).isInitialized()) {
                this.L = (byte) 0;
                return false;
            }
        }
        if (b1() && !K0().isInitialized()) {
            this.L = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < s0(); i12++) {
            if (!r0(i12).isInitialized()) {
                this.L = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < p0(); i13++) {
            if (!o0(i13).isInitialized()) {
                this.L = (byte) 0;
                return false;
            }
        }
        if (g1() && !S0().isInitialized()) {
            this.L = (byte) 0;
            return false;
        }
        for (int i14 = 0; i14 < n0(); i14++) {
            if (!m0(i14).isInitialized()) {
                this.L = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < h0(); i15++) {
            if (!g0(i15).isInitialized()) {
                this.L = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < F0(); i16++) {
            if (!E0(i16).isInitialized()) {
                this.L = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < P0(); i17++) {
            if (!O0(i17).isInitialized()) {
                this.L = (byte) 0;
                return false;
            }
        }
        for (int i18 = 0; i18 < B0(); i18++) {
            if (!A0(i18).isInitialized()) {
                this.L = (byte) 0;
                return false;
            }
        }
        for (int i19 = 0; i19 < k0(); i19++) {
            if (!j0(i19).isInitialized()) {
                this.L = (byte) 0;
                return false;
            }
        }
        for (int i21 = 0; i21 < y0(); i21++) {
            if (!x0(i21).isInitialized()) {
                this.L = (byte) 0;
                return false;
            }
        }
        if (m()) {
            this.L = (byte) 1;
            return true;
        }
        this.L = (byte) 0;
        return false;
    }

    public o50.b j0(int i11) {
        return this.F.get(i11);
    }

    public int k0() {
        return this.F.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return i1();
    }

    public List<o50.b> l0() {
        return this.F;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return j1(this);
    }

    public d m0(int i11) {
        return this.A.get(i11);
    }

    public int n0() {
        return this.A.size();
    }

    public v o0(int i11) {
        return this.f56482p.get(i11);
    }

    public int p0() {
        return this.f56482p.size();
    }

    public List<v> q0() {
        return this.f56482p;
    }

    public r r0(int i11) {
        return this.f56479m.get(i11);
    }

    public int s0() {
        return this.f56479m.size();
    }

    public List<Integer> t0() {
        return this.f56480n;
    }

    public List<r> u0() {
        return this.f56479m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public o getDefaultInstanceForType() {
        return N;
    }

    public o50.b x0(int i11) {
        return this.H.get(i11);
    }

    public int y0() {
        return this.H.size();
    }

    public List<o50.b> z0() {
        return this.H;
    }

    private o(h.c<o, ?> cVar) {
        super(cVar);
        this.f56481o = -1;
        this.L = (byte) -1;
        this.M = -1;
        this.f56469c = cVar.e();
    }

    private o(boolean z11) {
        this.f56481o = -1;
        this.L = (byte) -1;
        this.M = -1;
        this.f56469c = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r8v19, types: [o50.r$c] */
    /* JADX WARN: Type inference failed for: r8v26, types: [o50.v$b] */
    /* JADX WARN: Type inference failed for: r8v9, types: [o50.r$c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private o(kotlin.reflect.jvm.internal.impl.protobuf.e r23, kotlin.reflect.jvm.internal.impl.protobuf.f r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o50.o.<init>(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):void");
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<o, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {
        private List<o50.b> A;
        private List<o50.b> B;
        private List<o50.b> C;
        private List<o50.b> D;
        private List<o50.b> E;
        private List<o50.b> F;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56487d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f56490g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f56492i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List<t> f56493j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private r f56494k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f56495l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List<r> f56496m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private List<Integer> f56497n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private List<v> f56498o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private v f56499p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f56500q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f56501r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private List<Integer> f56502x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List<d> f56503y;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56488e = 518;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f56489f = 2054;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private r f56491h = r.T();

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f56493j = list;
            this.f56494k = r.T();
            this.f56496m = list;
            this.f56497n = list;
            this.f56498o = list;
            this.f56499p = v.L();
            this.f56502x = list;
            this.f56503y = list;
            this.A = list;
            this.B = list;
            this.C = list;
            this.D = list;
            this.E = list;
            this.F = list;
            G();
        }

        private void B() {
            if ((this.f56487d & 524288) != 524288) {
                this.D = new ArrayList(this.D);
                this.f56487d |= 524288;
            }
        }

        private void C() {
            if ((this.f56487d & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 131072) {
                this.B = new ArrayList(this.B);
                this.f56487d |= WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
            }
        }

        private void D() {
            if ((this.f56487d & 262144) != 262144) {
                this.C = new ArrayList(this.C);
                this.f56487d |= 262144;
            }
        }

        private void E() {
            if ((this.f56487d & 32) != 32) {
                this.f56493j = new ArrayList(this.f56493j);
                this.f56487d |= 32;
            }
        }

        private void F() {
            if ((this.f56487d & 16384) != 16384) {
                this.f56502x = new ArrayList(this.f56502x);
                this.f56487d |= 16384;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b s() {
            return new b();
        }

        private void t() {
            if ((this.f56487d & WXMediaMessage.THUMB_LENGTH_LIMIT) != 65536) {
                this.A = new ArrayList(this.A);
                this.f56487d |= WXMediaMessage.THUMB_LENGTH_LIMIT;
            }
        }

        private void u() {
            if ((this.f56487d & 1048576) != 1048576) {
                this.E = new ArrayList(this.E);
                this.f56487d |= 1048576;
            }
        }

        private void v() {
            if ((this.f56487d & 32768) != 32768) {
                this.f56503y = new ArrayList(this.f56503y);
                this.f56487d |= 32768;
            }
        }

        private void w() {
            if ((this.f56487d & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 1024) {
                this.f56498o = new ArrayList(this.f56498o);
                this.f56487d |= WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
            }
        }

        private void x() {
            if ((this.f56487d & 512) != 512) {
                this.f56497n = new ArrayList(this.f56497n);
                this.f56487d |= 512;
            }
        }

        private void y() {
            if ((this.f56487d & 256) != 256) {
                this.f56496m = new ArrayList(this.f56496m);
                this.f56487d |= 256;
            }
        }

        private void z() {
            if ((this.f56487d & 2097152) != 2097152) {
                this.F = new ArrayList(this.F);
                this.f56487d |= 2097152;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.o.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.o> r1 = o50.o.Q     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.o r3 = (o50.o) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                if (r3 == 0) goto Le
                r2.i(r3)
            Le:
                return r2
            Lf:
                r3 = move-exception
                goto L1b
            L11:
                r3 = move-exception
                kotlin.reflect.jvm.internal.impl.protobuf.o r4 = r3.a()     // Catch: java.lang.Throwable -> Lf
                o50.o r4 = (o50.o) r4     // Catch: java.lang.Throwable -> Lf
                throw r3     // Catch: java.lang.Throwable -> L19
            L19:
                r3 = move-exception
                r0 = r4
            L1b:
                if (r0 == 0) goto L20
                r2.i(r0)
            L20:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: o50.o.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.o$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public b i(o oVar) {
            if (oVar == o.v0()) {
                return this;
            }
            if (oVar.X0()) {
                N(oVar.D0());
            }
            if (oVar.a1()) {
                Q(oVar.J0());
            }
            if (oVar.Z0()) {
                P(oVar.I0());
            }
            if (oVar.d1()) {
                L(oVar.M0());
            }
            if (oVar.e1()) {
                S(oVar.N0());
            }
            if (!oVar.f56476j.isEmpty()) {
                if (this.f56493j.isEmpty()) {
                    this.f56493j = oVar.f56476j;
                    this.f56487d &= -33;
                } else {
                    E();
                    this.f56493j.addAll(oVar.f56476j);
                }
            }
            if (oVar.b1()) {
                K(oVar.K0());
            }
            if (oVar.c1()) {
                R(oVar.L0());
            }
            if (!oVar.f56479m.isEmpty()) {
                if (this.f56496m.isEmpty()) {
                    this.f56496m = oVar.f56479m;
                    this.f56487d &= -257;
                } else {
                    y();
                    this.f56496m.addAll(oVar.f56479m);
                }
            }
            if (!oVar.f56480n.isEmpty()) {
                if (this.f56497n.isEmpty()) {
                    this.f56497n = oVar.f56480n;
                    this.f56487d &= -513;
                } else {
                    x();
                    this.f56497n.addAll(oVar.f56480n);
                }
            }
            if (!oVar.f56482p.isEmpty()) {
                if (this.f56498o.isEmpty()) {
                    this.f56498o = oVar.f56482p;
                    this.f56487d &= -1025;
                } else {
                    w();
                    this.f56498o.addAll(oVar.f56482p);
                }
            }
            if (oVar.g1()) {
                M(oVar.S0());
            }
            if (oVar.Y0()) {
                O(oVar.H0());
            }
            if (oVar.f1()) {
                T(oVar.R0());
            }
            if (!oVar.f56486y.isEmpty()) {
                if (this.f56502x.isEmpty()) {
                    this.f56502x = oVar.f56486y;
                    this.f56487d &= -16385;
                } else {
                    F();
                    this.f56502x.addAll(oVar.f56486y);
                }
            }
            if (!oVar.A.isEmpty()) {
                if (this.f56503y.isEmpty()) {
                    this.f56503y = oVar.A;
                    this.f56487d &= -32769;
                } else {
                    v();
                    this.f56503y.addAll(oVar.A);
                }
            }
            if (!oVar.B.isEmpty()) {
                if (this.A.isEmpty()) {
                    this.A = oVar.B;
                    this.f56487d &= -65537;
                } else {
                    t();
                    this.A.addAll(oVar.B);
                }
            }
            if (!oVar.C.isEmpty()) {
                if (this.B.isEmpty()) {
                    this.B = oVar.C;
                    this.f56487d &= -131073;
                } else {
                    C();
                    this.B.addAll(oVar.C);
                }
            }
            if (!oVar.D.isEmpty()) {
                if (this.C.isEmpty()) {
                    this.C = oVar.D;
                    this.f56487d &= -262145;
                } else {
                    D();
                    this.C.addAll(oVar.D);
                }
            }
            if (!oVar.E.isEmpty()) {
                if (this.D.isEmpty()) {
                    this.D = oVar.E;
                    this.f56487d &= -524289;
                } else {
                    B();
                    this.D.addAll(oVar.E);
                }
            }
            if (!oVar.F.isEmpty()) {
                if (this.E.isEmpty()) {
                    this.E = oVar.F;
                    this.f56487d &= -1048577;
                } else {
                    u();
                    this.E.addAll(oVar.F);
                }
            }
            if (!oVar.H.isEmpty()) {
                if (this.F.isEmpty()) {
                    this.F = oVar.H;
                    this.f56487d &= -2097153;
                } else {
                    z();
                    this.F.addAll(oVar.H);
                }
            }
            n(oVar);
            j(e().b(oVar.f56469c));
            return this;
        }

        public b K(r rVar) {
            if ((this.f56487d & 64) != 64 || this.f56494k == r.T()) {
                this.f56494k = rVar;
            } else {
                this.f56494k = r.u0(this.f56494k).i(rVar).q();
            }
            this.f56487d |= 64;
            return this;
        }

        public b L(r rVar) {
            if ((this.f56487d & 8) != 8 || this.f56491h == r.T()) {
                this.f56491h = rVar;
            } else {
                this.f56491h = r.u0(this.f56491h).i(rVar).q();
            }
            this.f56487d |= 8;
            return this;
        }

        public b M(v vVar) {
            if ((this.f56487d & 2048) != 2048 || this.f56499p == v.L()) {
                this.f56499p = vVar;
            } else {
                this.f56499p = v.c0(this.f56499p).i(vVar).q();
            }
            this.f56487d |= 2048;
            return this;
        }

        public b N(int i11) {
            this.f56487d |= 1;
            this.f56488e = i11;
            return this;
        }

        public b O(int i11) {
            this.f56487d |= 4096;
            this.f56500q = i11;
            return this;
        }

        public b P(int i11) {
            this.f56487d |= 4;
            this.f56490g = i11;
            return this;
        }

        public b Q(int i11) {
            this.f56487d |= 2;
            this.f56489f = i11;
            return this;
        }

        public b R(int i11) {
            this.f56487d |= 128;
            this.f56495l = i11;
            return this;
        }

        public b S(int i11) {
            this.f56487d |= 16;
            this.f56492i = i11;
            return this;
        }

        public b T(int i11) {
            this.f56487d |= 8192;
            this.f56501r = i11;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public o build() {
            o oVarQ = q();
            if (oVarQ.isInitialized()) {
                return oVarQ;
            }
            throw a.AbstractC0646a.c(oVarQ);
        }

        public o q() {
            o oVar = new o(this);
            int i11 = this.f56487d;
            int i12 = (i11 & 1) != 1 ? 0 : 1;
            oVar.f56471e = this.f56488e;
            if ((i11 & 2) == 2) {
                i12 |= 2;
            }
            oVar.f56472f = this.f56489f;
            if ((i11 & 4) == 4) {
                i12 |= 4;
            }
            oVar.f56473g = this.f56490g;
            if ((i11 & 8) == 8) {
                i12 |= 8;
            }
            oVar.f56474h = this.f56491h;
            if ((i11 & 16) == 16) {
                i12 |= 16;
            }
            oVar.f56475i = this.f56492i;
            if ((this.f56487d & 32) == 32) {
                this.f56493j = Collections.unmodifiableList(this.f56493j);
                this.f56487d &= -33;
            }
            oVar.f56476j = this.f56493j;
            if ((i11 & 64) == 64) {
                i12 |= 32;
            }
            oVar.f56477k = this.f56494k;
            if ((i11 & 128) == 128) {
                i12 |= 64;
            }
            oVar.f56478l = this.f56495l;
            if ((this.f56487d & 256) == 256) {
                this.f56496m = Collections.unmodifiableList(this.f56496m);
                this.f56487d &= -257;
            }
            oVar.f56479m = this.f56496m;
            if ((this.f56487d & 512) == 512) {
                this.f56497n = Collections.unmodifiableList(this.f56497n);
                this.f56487d &= -513;
            }
            oVar.f56480n = this.f56497n;
            if ((this.f56487d & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) == 1024) {
                this.f56498o = Collections.unmodifiableList(this.f56498o);
                this.f56487d &= -1025;
            }
            oVar.f56482p = this.f56498o;
            if ((i11 & 2048) == 2048) {
                i12 |= 128;
            }
            oVar.f56483q = this.f56499p;
            if ((i11 & 4096) == 4096) {
                i12 |= 256;
            }
            oVar.f56484r = this.f56500q;
            if ((i11 & 8192) == 8192) {
                i12 |= 512;
            }
            oVar.f56485x = this.f56501r;
            if ((this.f56487d & 16384) == 16384) {
                this.f56502x = Collections.unmodifiableList(this.f56502x);
                this.f56487d &= -16385;
            }
            oVar.f56486y = this.f56502x;
            if ((this.f56487d & 32768) == 32768) {
                this.f56503y = Collections.unmodifiableList(this.f56503y);
                this.f56487d &= -32769;
            }
            oVar.A = this.f56503y;
            if ((this.f56487d & WXMediaMessage.THUMB_LENGTH_LIMIT) == 65536) {
                this.A = Collections.unmodifiableList(this.A);
                this.f56487d &= -65537;
            }
            oVar.B = this.A;
            if ((this.f56487d & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) == 131072) {
                this.B = Collections.unmodifiableList(this.B);
                this.f56487d &= -131073;
            }
            oVar.C = this.B;
            if ((this.f56487d & 262144) == 262144) {
                this.C = Collections.unmodifiableList(this.C);
                this.f56487d &= -262145;
            }
            oVar.D = this.C;
            if ((this.f56487d & 524288) == 524288) {
                this.D = Collections.unmodifiableList(this.D);
                this.f56487d &= -524289;
            }
            oVar.E = this.D;
            if ((this.f56487d & 1048576) == 1048576) {
                this.E = Collections.unmodifiableList(this.E);
                this.f56487d &= -1048577;
            }
            oVar.F = this.E;
            if ((this.f56487d & 2097152) == 2097152) {
                this.F = Collections.unmodifiableList(this.F);
                this.f56487d &= -2097153;
            }
            oVar.H = this.F;
            oVar.f56470d = i12;
            return oVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b d() {
            return s().i(q());
        }

        private void G() {
        }
    }
}
