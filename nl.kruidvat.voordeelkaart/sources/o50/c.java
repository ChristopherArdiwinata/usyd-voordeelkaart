package o50;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends h.d<c> implements kotlin.reflect.jvm.internal.impl.protobuf.p {
    private static final c Z;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<c> f56281d1 = new a();
    private List<h> A;
    private List<Integer> B;
    private int C;
    private int D;
    private r E;
    private int F;
    private List<o50.b> H;
    private u L;
    private List<Integer> M;
    private x N;
    private List<d> Q;
    private byte X;
    private int Y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f56285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<t> f56287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<r> f56288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<Integer> f56289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f56290k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<Integer> f56291l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f56292m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<r> f56293n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<Integer> f56294o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f56295p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<e> f56296q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<j> f56297r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<o> f56298x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<s> f56299y;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<c> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public c c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new c(eVar, fVar);
        }
    }

    /* JADX INFO: renamed from: o50.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum EnumC0877c implements i.a {
        CLASS(0, 0),
        INTERFACE(1, 1),
        ENUM_CLASS(2, 2),
        ENUM_ENTRY(3, 3),
        ANNOTATION_CLASS(4, 4),
        OBJECT(5, 5),
        COMPANION_OBJECT(6, 6);

        private static i.b<EnumC0877c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: o50.c$c$a */
        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a implements i.b<EnumC0877c> {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public EnumC0877c findValueByNumber(int i11) {
                return EnumC0877c.a(i11);
            }
        }

        EnumC0877c(int i11, int i12) {
            this.value = i12;
        }

        public static EnumC0877c a(int i11) {
            switch (i11) {
                case 0:
                    return CLASS;
                case 1:
                    return INTERFACE;
                case 2:
                    return ENUM_CLASS;
                case 3:
                    return ENUM_ENTRY;
                case 4:
                    return ANNOTATION_CLASS;
                case 5:
                    return OBJECT;
                case 6:
                    return COMPANION_OBJECT;
                default:
                    return null;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    static {
        c cVar = new c(true);
        Z = cVar;
        cVar.k1();
    }

    private void k1() {
        this.f56284e = 6;
        this.f56285f = 0;
        this.f56286g = 0;
        List list = Collections.EMPTY_LIST;
        this.f56287h = list;
        this.f56288i = list;
        this.f56289j = list;
        this.f56291l = list;
        this.f56293n = list;
        this.f56294o = list;
        this.f56296q = list;
        this.f56297r = list;
        this.f56298x = list;
        this.f56299y = list;
        this.A = list;
        this.B = list;
        this.D = 0;
        this.E = r.T();
        this.F = 0;
        this.H = list;
        this.L = u.q();
        this.M = list;
        this.N = x.o();
        this.Q = list;
    }

    public static b l1() {
        return b.s();
    }

    public static b m1(c cVar) {
        return l1().i(cVar);
    }

    public static c o1(InputStream inputStream, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws IOException {
        return f56281d1.a(inputStream, fVar);
    }

    public static c x0() {
        return Z;
    }

    public int A0() {
        return this.A.size();
    }

    public List<h> B0() {
        return this.A;
    }

    public int C0() {
        return this.f56284e;
    }

    public int D0() {
        return this.f56285f;
    }

    public j E0(int i11) {
        return this.f56297r.get(i11);
    }

    public int F0() {
        return this.f56297r.size();
    }

    public List<j> G0() {
        return this.f56297r;
    }

    public int H0() {
        return this.D;
    }

    public r I0() {
        return this.E;
    }

    public int J0() {
        return this.F;
    }

    public List<Integer> K0() {
        return this.f56291l;
    }

    public o L0(int i11) {
        return this.f56298x.get(i11);
    }

    public int M0() {
        return this.f56298x.size();
    }

    public List<o> N0() {
        return this.f56298x;
    }

    public List<Integer> O0() {
        return this.B;
    }

    public r P0(int i11) {
        return this.f56288i.get(i11);
    }

    public int Q0() {
        return this.f56288i.size();
    }

    public List<Integer> R0() {
        return this.f56289j;
    }

    public List<r> S0() {
        return this.f56288i;
    }

    public s T0(int i11) {
        return this.f56299y.get(i11);
    }

    public int U0() {
        return this.f56299y.size();
    }

    public List<s> V0() {
        return this.f56299y;
    }

    public t W0(int i11) {
        return this.f56287h.get(i11);
    }

    public int X0() {
        return this.f56287h.size();
    }

    public List<t> Y0() {
        return this.f56287h;
    }

    public u Z0() {
        return this.L;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        h.d<MessageType>.a aVarS = s();
        if ((this.f56283d & 1) == 1) {
            codedOutputStream.a0(1, this.f56284e);
        }
        if (R0().size() > 0) {
            codedOutputStream.o0(18);
            codedOutputStream.o0(this.f56290k);
        }
        for (int i11 = 0; i11 < this.f56289j.size(); i11++) {
            codedOutputStream.b0(this.f56289j.get(i11).intValue());
        }
        if ((this.f56283d & 2) == 2) {
            codedOutputStream.a0(3, this.f56285f);
        }
        if ((this.f56283d & 4) == 4) {
            codedOutputStream.a0(4, this.f56286g);
        }
        for (int i12 = 0; i12 < this.f56287h.size(); i12++) {
            codedOutputStream.d0(5, this.f56287h.get(i12));
        }
        for (int i13 = 0; i13 < this.f56288i.size(); i13++) {
            codedOutputStream.d0(6, this.f56288i.get(i13));
        }
        if (K0().size() > 0) {
            codedOutputStream.o0(58);
            codedOutputStream.o0(this.f56292m);
        }
        for (int i14 = 0; i14 < this.f56291l.size(); i14++) {
            codedOutputStream.b0(this.f56291l.get(i14).intValue());
        }
        for (int i15 = 0; i15 < this.f56296q.size(); i15++) {
            codedOutputStream.d0(8, this.f56296q.get(i15));
        }
        for (int i16 = 0; i16 < this.f56297r.size(); i16++) {
            codedOutputStream.d0(9, this.f56297r.get(i16));
        }
        for (int i17 = 0; i17 < this.f56298x.size(); i17++) {
            codedOutputStream.d0(10, this.f56298x.get(i17));
        }
        for (int i18 = 0; i18 < this.f56299y.size(); i18++) {
            codedOutputStream.d0(11, this.f56299y.get(i18));
        }
        for (int i19 = 0; i19 < this.A.size(); i19++) {
            codedOutputStream.d0(13, this.A.get(i19));
        }
        if (O0().size() > 0) {
            codedOutputStream.o0(130);
            codedOutputStream.o0(this.C);
        }
        for (int i21 = 0; i21 < this.B.size(); i21++) {
            codedOutputStream.b0(this.B.get(i21).intValue());
        }
        if ((this.f56283d & 8) == 8) {
            codedOutputStream.a0(17, this.D);
        }
        if ((this.f56283d & 16) == 16) {
            codedOutputStream.d0(18, this.E);
        }
        if ((this.f56283d & 32) == 32) {
            codedOutputStream.a0(19, this.F);
        }
        for (int i22 = 0; i22 < this.f56293n.size(); i22++) {
            codedOutputStream.d0(20, this.f56293n.get(i22));
        }
        if (v0().size() > 0) {
            codedOutputStream.o0(170);
            codedOutputStream.o0(this.f56295p);
        }
        for (int i23 = 0; i23 < this.f56294o.size(); i23++) {
            codedOutputStream.b0(this.f56294o.get(i23).intValue());
        }
        for (int i24 = 0; i24 < this.H.size(); i24++) {
            codedOutputStream.d0(25, this.H.get(i24));
        }
        if ((this.f56283d & 64) == 64) {
            codedOutputStream.d0(30, this.L);
        }
        for (int i25 = 0; i25 < this.M.size(); i25++) {
            codedOutputStream.a0(31, this.M.get(i25).intValue());
        }
        if ((this.f56283d & 128) == 128) {
            codedOutputStream.d0(32, this.N);
        }
        for (int i26 = 0; i26 < this.Q.size(); i26++) {
            codedOutputStream.d0(33, this.Q.get(i26));
        }
        aVarS.a(19000, codedOutputStream);
        codedOutputStream.i0(this.f56282c);
    }

    public List<Integer> a1() {
        return this.M;
    }

    public x b1() {
        return this.N;
    }

    public boolean c1() {
        return (this.f56283d & 4) == 4;
    }

    public boolean d1() {
        return (this.f56283d & 1) == 1;
    }

    public boolean e1() {
        return (this.f56283d & 2) == 2;
    }

    public boolean f1() {
        return (this.f56283d & 8) == 8;
    }

    public boolean g1() {
        return (this.f56283d & 16) == 16;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<c> getParserForType() {
        return f56281d1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.Y;
        if (i11 != -1) {
            return i11;
        }
        int iO = (this.f56283d & 1) == 1 ? CodedOutputStream.o(1, this.f56284e) : 0;
        int iP = 0;
        for (int i12 = 0; i12 < this.f56289j.size(); i12++) {
            iP += CodedOutputStream.p(this.f56289j.get(i12).intValue());
        }
        int iS = iO + iP;
        if (!R0().isEmpty()) {
            iS = iS + 1 + CodedOutputStream.p(iP);
        }
        this.f56290k = iP;
        if ((this.f56283d & 2) == 2) {
            iS += CodedOutputStream.o(3, this.f56285f);
        }
        if ((this.f56283d & 4) == 4) {
            iS += CodedOutputStream.o(4, this.f56286g);
        }
        for (int i13 = 0; i13 < this.f56287h.size(); i13++) {
            iS += CodedOutputStream.s(5, this.f56287h.get(i13));
        }
        for (int i14 = 0; i14 < this.f56288i.size(); i14++) {
            iS += CodedOutputStream.s(6, this.f56288i.get(i14));
        }
        int iP2 = 0;
        for (int i15 = 0; i15 < this.f56291l.size(); i15++) {
            iP2 += CodedOutputStream.p(this.f56291l.get(i15).intValue());
        }
        int iS2 = iS + iP2;
        if (!K0().isEmpty()) {
            iS2 = iS2 + 1 + CodedOutputStream.p(iP2);
        }
        this.f56292m = iP2;
        for (int i16 = 0; i16 < this.f56296q.size(); i16++) {
            iS2 += CodedOutputStream.s(8, this.f56296q.get(i16));
        }
        for (int i17 = 0; i17 < this.f56297r.size(); i17++) {
            iS2 += CodedOutputStream.s(9, this.f56297r.get(i17));
        }
        for (int i18 = 0; i18 < this.f56298x.size(); i18++) {
            iS2 += CodedOutputStream.s(10, this.f56298x.get(i18));
        }
        for (int i19 = 0; i19 < this.f56299y.size(); i19++) {
            iS2 += CodedOutputStream.s(11, this.f56299y.get(i19));
        }
        for (int i21 = 0; i21 < this.A.size(); i21++) {
            iS2 += CodedOutputStream.s(13, this.A.get(i21));
        }
        int iP3 = 0;
        for (int i22 = 0; i22 < this.B.size(); i22++) {
            iP3 += CodedOutputStream.p(this.B.get(i22).intValue());
        }
        int iS3 = iS2 + iP3;
        if (!O0().isEmpty()) {
            iS3 = iS3 + 2 + CodedOutputStream.p(iP3);
        }
        this.C = iP3;
        if ((this.f56283d & 8) == 8) {
            iS3 += CodedOutputStream.o(17, this.D);
        }
        if ((this.f56283d & 16) == 16) {
            iS3 += CodedOutputStream.s(18, this.E);
        }
        if ((this.f56283d & 32) == 32) {
            iS3 += CodedOutputStream.o(19, this.F);
        }
        for (int i23 = 0; i23 < this.f56293n.size(); i23++) {
            iS3 += CodedOutputStream.s(20, this.f56293n.get(i23));
        }
        int iP4 = 0;
        for (int i24 = 0; i24 < this.f56294o.size(); i24++) {
            iP4 += CodedOutputStream.p(this.f56294o.get(i24).intValue());
        }
        int iS4 = iS3 + iP4;
        if (!v0().isEmpty()) {
            iS4 = iS4 + 2 + CodedOutputStream.p(iP4);
        }
        this.f56295p = iP4;
        for (int i25 = 0; i25 < this.H.size(); i25++) {
            iS4 += CodedOutputStream.s(25, this.H.get(i25));
        }
        if ((this.f56283d & 64) == 64) {
            iS4 += CodedOutputStream.s(30, this.L);
        }
        int iP5 = 0;
        for (int i26 = 0; i26 < this.M.size(); i26++) {
            iP5 += CodedOutputStream.p(this.M.get(i26).intValue());
        }
        int size = iS4 + iP5 + (a1().size() * 2);
        if ((this.f56283d & 128) == 128) {
            size += CodedOutputStream.s(32, this.N);
        }
        for (int i27 = 0; i27 < this.Q.size(); i27++) {
            size += CodedOutputStream.s(33, this.Q.get(i27));
        }
        int iN = size + n() + this.f56282c.size();
        this.Y = iN;
        return iN;
    }

    public boolean h1() {
        return (this.f56283d & 32) == 32;
    }

    public boolean i1() {
        return (this.f56283d & 64) == 64;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.X;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        if (!e1()) {
            this.X = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < X0(); i11++) {
            if (!W0(i11).isInitialized()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < Q0(); i12++) {
            if (!P0(i12).isInitialized()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < u0(); i13++) {
            if (!t0(i13).isInitialized()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < r0(); i14++) {
            if (!q0(i14).isInitialized()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < F0(); i15++) {
            if (!E0(i15).isInitialized()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < M0(); i16++) {
            if (!L0(i16).isInitialized()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < U0(); i17++) {
            if (!T0(i17).isInitialized()) {
                this.X = (byte) 0;
                return false;
            }
        }
        for (int i18 = 0; i18 < A0(); i18++) {
            if (!z0(i18).isInitialized()) {
                this.X = (byte) 0;
                return false;
            }
        }
        if (g1() && !I0().isInitialized()) {
            this.X = (byte) 0;
            return false;
        }
        for (int i19 = 0; i19 < l0(); i19++) {
            if (!k0(i19).isInitialized()) {
                this.X = (byte) 0;
                return false;
            }
        }
        if (i1() && !Z0().isInitialized()) {
            this.X = (byte) 0;
            return false;
        }
        for (int i21 = 0; i21 < p0(); i21++) {
            if (!o0(i21).isInitialized()) {
                this.X = (byte) 0;
                return false;
            }
        }
        if (m()) {
            this.X = (byte) 1;
            return true;
        }
        this.X = (byte) 0;
        return false;
    }

    public boolean j1() {
        return (this.f56283d & 128) == 128;
    }

    public o50.b k0(int i11) {
        return this.H.get(i11);
    }

    public int l0() {
        return this.H.size();
    }

    public List<o50.b> m0() {
        return this.H;
    }

    public int n0() {
        return this.f56286g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return l1();
    }

    public d o0(int i11) {
        return this.Q.get(i11);
    }

    public int p0() {
        return this.Q.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return m1(this);
    }

    public e q0(int i11) {
        return this.f56296q.get(i11);
    }

    public int r0() {
        return this.f56296q.size();
    }

    public List<e> s0() {
        return this.f56296q;
    }

    public r t0(int i11) {
        return this.f56293n.get(i11);
    }

    public int u0() {
        return this.f56293n.size();
    }

    public List<Integer> v0() {
        return this.f56294o;
    }

    public List<r> w0() {
        return this.f56293n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public c getDefaultInstanceForType() {
        return Z;
    }

    public h z0(int i11) {
        return this.A.get(i11);
    }

    private c(h.c<c, ?> cVar) {
        super(cVar);
        this.f56290k = -1;
        this.f56292m = -1;
        this.f56295p = -1;
        this.C = -1;
        this.X = (byte) -1;
        this.Y = -1;
        this.f56282c = cVar.e();
    }

    private c(boolean z11) {
        this.f56290k = -1;
        this.f56292m = -1;
        this.f56295p = -1;
        this.C = -1;
        this.X = (byte) -1;
        this.Y = -1;
        this.f56282c = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<c, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {
        private r A;
        private int B;
        private List<o50.b> C;
        private u D;
        private List<Integer> E;
        private x F;
        private List<d> H;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56300d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56301e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f56302f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f56303g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List<t> f56304h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List<r> f56305i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List<Integer> f56306j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private List<Integer> f56307k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private List<r> f56308l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List<Integer> f56309m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private List<e> f56310n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private List<j> f56311o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private List<o> f56312p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private List<s> f56313q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List<h> f56314r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private List<Integer> f56315x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f56316y;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f56304h = list;
            this.f56305i = list;
            this.f56306j = list;
            this.f56307k = list;
            this.f56308l = list;
            this.f56309m = list;
            this.f56310n = list;
            this.f56311o = list;
            this.f56312p = list;
            this.f56313q = list;
            this.f56314r = list;
            this.f56315x = list;
            this.A = r.T();
            this.C = list;
            this.D = u.q();
            this.E = list;
            this.F = x.o();
            this.H = list;
            K();
        }

        private void B() {
            if ((this.f56300d & 64) != 64) {
                this.f56307k = new ArrayList(this.f56307k);
                this.f56300d |= 64;
            }
        }

        private void C() {
            if ((this.f56300d & 2048) != 2048) {
                this.f56312p = new ArrayList(this.f56312p);
                this.f56300d |= 2048;
            }
        }

        private void D() {
            if ((this.f56300d & 16384) != 16384) {
                this.f56315x = new ArrayList(this.f56315x);
                this.f56300d |= 16384;
            }
        }

        private void E() {
            if ((this.f56300d & 32) != 32) {
                this.f56306j = new ArrayList(this.f56306j);
                this.f56300d |= 32;
            }
        }

        private void F() {
            if ((this.f56300d & 16) != 16) {
                this.f56305i = new ArrayList(this.f56305i);
                this.f56300d |= 16;
            }
        }

        private void G() {
            if ((this.f56300d & 4096) != 4096) {
                this.f56313q = new ArrayList(this.f56313q);
                this.f56300d |= 4096;
            }
        }

        private void H() {
            if ((this.f56300d & 8) != 8) {
                this.f56304h = new ArrayList(this.f56304h);
                this.f56300d |= 8;
            }
        }

        private void J() {
            if ((this.f56300d & 1048576) != 1048576) {
                this.E = new ArrayList(this.E);
                this.f56300d |= 1048576;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b s() {
            return new b();
        }

        private void t() {
            if ((this.f56300d & 262144) != 262144) {
                this.C = new ArrayList(this.C);
                this.f56300d |= 262144;
            }
        }

        private void u() {
            if ((this.f56300d & 4194304) != 4194304) {
                this.H = new ArrayList(this.H);
                this.f56300d |= 4194304;
            }
        }

        private void v() {
            if ((this.f56300d & 512) != 512) {
                this.f56310n = new ArrayList(this.f56310n);
                this.f56300d |= 512;
            }
        }

        private void w() {
            if ((this.f56300d & 256) != 256) {
                this.f56309m = new ArrayList(this.f56309m);
                this.f56300d |= 256;
            }
        }

        private void x() {
            if ((this.f56300d & 128) != 128) {
                this.f56308l = new ArrayList(this.f56308l);
                this.f56300d |= 128;
            }
        }

        private void y() {
            if ((this.f56300d & 8192) != 8192) {
                this.f56314r = new ArrayList(this.f56314r);
                this.f56300d |= 8192;
            }
        }

        private void z() {
            if ((this.f56300d & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 1024) {
                this.f56311o = new ArrayList(this.f56311o);
                this.f56300d |= WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.c.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.c> r1 = o50.c.f56281d1     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.c r3 = (o50.c) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.c r4 = (o50.c) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.c.b.A(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.c$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public b i(c cVar) {
            if (cVar == c.x0()) {
                return this;
            }
            if (cVar.d1()) {
                R(cVar.C0());
            }
            if (cVar.e1()) {
                S(cVar.D0());
            }
            if (cVar.c1()) {
                Q(cVar.n0());
            }
            if (!cVar.f56287h.isEmpty()) {
                if (this.f56304h.isEmpty()) {
                    this.f56304h = cVar.f56287h;
                    this.f56300d &= -9;
                } else {
                    H();
                    this.f56304h.addAll(cVar.f56287h);
                }
            }
            if (!cVar.f56288i.isEmpty()) {
                if (this.f56305i.isEmpty()) {
                    this.f56305i = cVar.f56288i;
                    this.f56300d &= -17;
                } else {
                    F();
                    this.f56305i.addAll(cVar.f56288i);
                }
            }
            if (!cVar.f56289j.isEmpty()) {
                if (this.f56306j.isEmpty()) {
                    this.f56306j = cVar.f56289j;
                    this.f56300d &= -33;
                } else {
                    E();
                    this.f56306j.addAll(cVar.f56289j);
                }
            }
            if (!cVar.f56291l.isEmpty()) {
                if (this.f56307k.isEmpty()) {
                    this.f56307k = cVar.f56291l;
                    this.f56300d &= -65;
                } else {
                    B();
                    this.f56307k.addAll(cVar.f56291l);
                }
            }
            if (!cVar.f56293n.isEmpty()) {
                if (this.f56308l.isEmpty()) {
                    this.f56308l = cVar.f56293n;
                    this.f56300d &= -129;
                } else {
                    x();
                    this.f56308l.addAll(cVar.f56293n);
                }
            }
            if (!cVar.f56294o.isEmpty()) {
                if (this.f56309m.isEmpty()) {
                    this.f56309m = cVar.f56294o;
                    this.f56300d &= -257;
                } else {
                    w();
                    this.f56309m.addAll(cVar.f56294o);
                }
            }
            if (!cVar.f56296q.isEmpty()) {
                if (this.f56310n.isEmpty()) {
                    this.f56310n = cVar.f56296q;
                    this.f56300d &= -513;
                } else {
                    v();
                    this.f56310n.addAll(cVar.f56296q);
                }
            }
            if (!cVar.f56297r.isEmpty()) {
                if (this.f56311o.isEmpty()) {
                    this.f56311o = cVar.f56297r;
                    this.f56300d &= -1025;
                } else {
                    z();
                    this.f56311o.addAll(cVar.f56297r);
                }
            }
            if (!cVar.f56298x.isEmpty()) {
                if (this.f56312p.isEmpty()) {
                    this.f56312p = cVar.f56298x;
                    this.f56300d &= -2049;
                } else {
                    C();
                    this.f56312p.addAll(cVar.f56298x);
                }
            }
            if (!cVar.f56299y.isEmpty()) {
                if (this.f56313q.isEmpty()) {
                    this.f56313q = cVar.f56299y;
                    this.f56300d &= -4097;
                } else {
                    G();
                    this.f56313q.addAll(cVar.f56299y);
                }
            }
            if (!cVar.A.isEmpty()) {
                if (this.f56314r.isEmpty()) {
                    this.f56314r = cVar.A;
                    this.f56300d &= -8193;
                } else {
                    y();
                    this.f56314r.addAll(cVar.A);
                }
            }
            if (!cVar.B.isEmpty()) {
                if (this.f56315x.isEmpty()) {
                    this.f56315x = cVar.B;
                    this.f56300d &= -16385;
                } else {
                    D();
                    this.f56315x.addAll(cVar.B);
                }
            }
            if (cVar.f1()) {
                T(cVar.H0());
            }
            if (cVar.g1()) {
                N(cVar.I0());
            }
            if (cVar.h1()) {
                U(cVar.J0());
            }
            if (!cVar.H.isEmpty()) {
                if (this.C.isEmpty()) {
                    this.C = cVar.H;
                    this.f56300d &= -262145;
                } else {
                    t();
                    this.C.addAll(cVar.H);
                }
            }
            if (cVar.i1()) {
                O(cVar.Z0());
            }
            if (!cVar.M.isEmpty()) {
                if (this.E.isEmpty()) {
                    this.E = cVar.M;
                    this.f56300d &= -1048577;
                } else {
                    J();
                    this.E.addAll(cVar.M);
                }
            }
            if (cVar.j1()) {
                P(cVar.b1());
            }
            if (!cVar.Q.isEmpty()) {
                if (this.H.isEmpty()) {
                    this.H = cVar.Q;
                    this.f56300d &= -4194305;
                } else {
                    u();
                    this.H.addAll(cVar.Q);
                }
            }
            n(cVar);
            j(e().b(cVar.f56282c));
            return this;
        }

        public b N(r rVar) {
            if ((this.f56300d & WXMediaMessage.THUMB_LENGTH_LIMIT) != 65536 || this.A == r.T()) {
                this.A = rVar;
            } else {
                this.A = r.u0(this.A).i(rVar).q();
            }
            this.f56300d |= WXMediaMessage.THUMB_LENGTH_LIMIT;
            return this;
        }

        public b O(u uVar) {
            if ((this.f56300d & 524288) != 524288 || this.D == u.q()) {
                this.D = uVar;
            } else {
                this.D = u.z(this.D).i(uVar).m();
            }
            this.f56300d |= 524288;
            return this;
        }

        public b P(x xVar) {
            if ((this.f56300d & 2097152) != 2097152 || this.F == x.o()) {
                this.F = xVar;
            } else {
                this.F = x.t(this.F).i(xVar).m();
            }
            this.f56300d |= 2097152;
            return this;
        }

        public b Q(int i11) {
            this.f56300d |= 4;
            this.f56303g = i11;
            return this;
        }

        public b R(int i11) {
            this.f56300d |= 1;
            this.f56301e = i11;
            return this;
        }

        public b S(int i11) {
            this.f56300d |= 2;
            this.f56302f = i11;
            return this;
        }

        public b T(int i11) {
            this.f56300d |= 32768;
            this.f56316y = i11;
            return this;
        }

        public b U(int i11) {
            this.f56300d |= WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
            this.B = i11;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public c build() {
            c cVarQ = q();
            if (cVarQ.isInitialized()) {
                return cVarQ;
            }
            throw a.AbstractC0646a.c(cVarQ);
        }

        public c q() {
            c cVar = new c(this);
            int i11 = this.f56300d;
            int i12 = (i11 & 1) != 1 ? 0 : 1;
            cVar.f56284e = this.f56301e;
            if ((i11 & 2) == 2) {
                i12 |= 2;
            }
            cVar.f56285f = this.f56302f;
            if ((i11 & 4) == 4) {
                i12 |= 4;
            }
            cVar.f56286g = this.f56303g;
            if ((this.f56300d & 8) == 8) {
                this.f56304h = Collections.unmodifiableList(this.f56304h);
                this.f56300d &= -9;
            }
            cVar.f56287h = this.f56304h;
            if ((this.f56300d & 16) == 16) {
                this.f56305i = Collections.unmodifiableList(this.f56305i);
                this.f56300d &= -17;
            }
            cVar.f56288i = this.f56305i;
            if ((this.f56300d & 32) == 32) {
                this.f56306j = Collections.unmodifiableList(this.f56306j);
                this.f56300d &= -33;
            }
            cVar.f56289j = this.f56306j;
            if ((this.f56300d & 64) == 64) {
                this.f56307k = Collections.unmodifiableList(this.f56307k);
                this.f56300d &= -65;
            }
            cVar.f56291l = this.f56307k;
            if ((this.f56300d & 128) == 128) {
                this.f56308l = Collections.unmodifiableList(this.f56308l);
                this.f56300d &= -129;
            }
            cVar.f56293n = this.f56308l;
            if ((this.f56300d & 256) == 256) {
                this.f56309m = Collections.unmodifiableList(this.f56309m);
                this.f56300d &= -257;
            }
            cVar.f56294o = this.f56309m;
            if ((this.f56300d & 512) == 512) {
                this.f56310n = Collections.unmodifiableList(this.f56310n);
                this.f56300d &= -513;
            }
            cVar.f56296q = this.f56310n;
            if ((this.f56300d & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) == 1024) {
                this.f56311o = Collections.unmodifiableList(this.f56311o);
                this.f56300d &= -1025;
            }
            cVar.f56297r = this.f56311o;
            if ((this.f56300d & 2048) == 2048) {
                this.f56312p = Collections.unmodifiableList(this.f56312p);
                this.f56300d &= -2049;
            }
            cVar.f56298x = this.f56312p;
            if ((this.f56300d & 4096) == 4096) {
                this.f56313q = Collections.unmodifiableList(this.f56313q);
                this.f56300d &= -4097;
            }
            cVar.f56299y = this.f56313q;
            if ((this.f56300d & 8192) == 8192) {
                this.f56314r = Collections.unmodifiableList(this.f56314r);
                this.f56300d &= -8193;
            }
            cVar.A = this.f56314r;
            if ((this.f56300d & 16384) == 16384) {
                this.f56315x = Collections.unmodifiableList(this.f56315x);
                this.f56300d &= -16385;
            }
            cVar.B = this.f56315x;
            if ((i11 & 32768) == 32768) {
                i12 |= 8;
            }
            cVar.D = this.f56316y;
            if ((i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) == 65536) {
                i12 |= 16;
            }
            cVar.E = this.A;
            if ((i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) == 131072) {
                i12 |= 32;
            }
            cVar.F = this.B;
            if ((this.f56300d & 262144) == 262144) {
                this.C = Collections.unmodifiableList(this.C);
                this.f56300d &= -262145;
            }
            cVar.H = this.C;
            if ((i11 & 524288) == 524288) {
                i12 |= 64;
            }
            cVar.L = this.D;
            if ((this.f56300d & 1048576) == 1048576) {
                this.E = Collections.unmodifiableList(this.E);
                this.f56300d &= -1048577;
            }
            cVar.M = this.E;
            if ((i11 & 2097152) == 2097152) {
                i12 |= 128;
            }
            cVar.N = this.F;
            if ((this.f56300d & 4194304) == 4194304) {
                this.H = Collections.unmodifiableList(this.H);
                this.f56300d &= -4194305;
            }
            cVar.Q = this.H;
            cVar.f56283d = i12;
            return cVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public b d() {
            return s().i(q());
        }

        private void K() {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private c(kotlin.reflect.jvm.internal.impl.protobuf.e r22, kotlin.reflect.jvm.internal.impl.protobuf.f r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o50.c.<init>(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):void");
    }
}
