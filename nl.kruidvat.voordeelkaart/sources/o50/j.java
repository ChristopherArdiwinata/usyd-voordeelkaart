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

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends h.d<j> implements kotlin.reflect.jvm.internal.impl.protobuf.p {
    private static final j F;
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<j> H = new a();
    private List<d> A;
    private List<o50.b> B;
    private List<o50.b> C;
    private byte D;
    private int E;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f56405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f56407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f56408i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<t> f56409j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private r f56410k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f56411l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<r> f56412m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<Integer> f56413n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f56414o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<v> f56415p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<v> f56416q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private u f56417r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<Integer> f56418x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private f f56419y;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<j> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public j c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new j(eVar, fVar);
        }
    }

    static {
        j jVar = new j(true);
        F = jVar;
        jVar.P0();
    }

    private void P0() {
        this.f56404e = 6;
        this.f56405f = 6;
        this.f56406g = 0;
        this.f56407h = r.T();
        this.f56408i = 0;
        List list = Collections.EMPTY_LIST;
        this.f56409j = list;
        this.f56410k = r.T();
        this.f56411l = 0;
        this.f56412m = list;
        this.f56413n = list;
        this.f56415p = list;
        this.f56416q = list;
        this.f56417r = u.q();
        this.f56418x = list;
        this.f56419y = f.o();
        this.A = list;
        this.B = list;
        this.C = list;
    }

    public static b Q0() {
        return b.s();
    }

    public static b R0(j jVar) {
        return Q0().i(jVar);
    }

    public static j T0(InputStream inputStream, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws IOException {
        return H.a(inputStream, fVar);
    }

    public static j m0() {
        return F;
    }

    public List<t> A0() {
        return this.f56409j;
    }

    public u B0() {
        return this.f56417r;
    }

    public v C0(int i11) {
        return this.f56416q.get(i11);
    }

    public int D0() {
        return this.f56416q.size();
    }

    public List<v> E0() {
        return this.f56416q;
    }

    public List<Integer> F0() {
        return this.f56418x;
    }

    public boolean G0() {
        return (this.f56403d & 256) == 256;
    }

    public boolean H0() {
        return (this.f56403d & 1) == 1;
    }

    public boolean I0() {
        return (this.f56403d & 4) == 4;
    }

    public boolean J0() {
        return (this.f56403d & 2) == 2;
    }

    public boolean K0() {
        return (this.f56403d & 32) == 32;
    }

    public boolean L0() {
        return (this.f56403d & 64) == 64;
    }

    public boolean M0() {
        return (this.f56403d & 8) == 8;
    }

    public boolean N0() {
        return (this.f56403d & 16) == 16;
    }

    public boolean O0() {
        return (this.f56403d & 128) == 128;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return Q0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return R0(this);
    }

    public o50.b Z(int i11) {
        return this.B.get(i11);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        h.d<MessageType>.a aVarS = s();
        if ((this.f56403d & 2) == 2) {
            codedOutputStream.a0(1, this.f56405f);
        }
        if ((this.f56403d & 4) == 4) {
            codedOutputStream.a0(2, this.f56406g);
        }
        if ((this.f56403d & 8) == 8) {
            codedOutputStream.d0(3, this.f56407h);
        }
        for (int i11 = 0; i11 < this.f56409j.size(); i11++) {
            codedOutputStream.d0(4, this.f56409j.get(i11));
        }
        if ((this.f56403d & 32) == 32) {
            codedOutputStream.d0(5, this.f56410k);
        }
        for (int i12 = 0; i12 < this.f56416q.size(); i12++) {
            codedOutputStream.d0(6, this.f56416q.get(i12));
        }
        if ((this.f56403d & 16) == 16) {
            codedOutputStream.a0(7, this.f56408i);
        }
        if ((this.f56403d & 64) == 64) {
            codedOutputStream.a0(8, this.f56411l);
        }
        if ((this.f56403d & 1) == 1) {
            codedOutputStream.a0(9, this.f56404e);
        }
        for (int i13 = 0; i13 < this.f56412m.size(); i13++) {
            codedOutputStream.d0(10, this.f56412m.get(i13));
        }
        if (j0().size() > 0) {
            codedOutputStream.o0(90);
            codedOutputStream.o0(this.f56414o);
        }
        for (int i14 = 0; i14 < this.f56413n.size(); i14++) {
            codedOutputStream.b0(this.f56413n.get(i14).intValue());
        }
        for (int i15 = 0; i15 < this.B.size(); i15++) {
            codedOutputStream.d0(12, this.B.get(i15));
        }
        for (int i16 = 0; i16 < this.f56415p.size(); i16++) {
            codedOutputStream.d0(13, this.f56415p.get(i16));
        }
        if ((this.f56403d & 128) == 128) {
            codedOutputStream.d0(30, this.f56417r);
        }
        for (int i17 = 0; i17 < this.f56418x.size(); i17++) {
            codedOutputStream.a0(31, this.f56418x.get(i17).intValue());
        }
        if ((this.f56403d & 256) == 256) {
            codedOutputStream.d0(32, this.f56419y);
        }
        for (int i18 = 0; i18 < this.A.size(); i18++) {
            codedOutputStream.d0(33, this.A.get(i18));
        }
        for (int i19 = 0; i19 < this.C.size(); i19++) {
            codedOutputStream.d0(34, this.C.get(i19));
        }
        aVarS.a(19000, codedOutputStream);
        codedOutputStream.i0(this.f56402c);
    }

    public int a0() {
        return this.B.size();
    }

    public List<o50.b> b0() {
        return this.B;
    }

    public d c0(int i11) {
        return this.A.get(i11);
    }

    public int d0() {
        return this.A.size();
    }

    public v e0(int i11) {
        return this.f56415p.get(i11);
    }

    public int f0() {
        return this.f56415p.size();
    }

    public List<v> g0() {
        return this.f56415p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<j> getParserForType() {
        return H;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.E;
        if (i11 != -1) {
            return i11;
        }
        int iO = (this.f56403d & 2) == 2 ? CodedOutputStream.o(1, this.f56405f) : 0;
        if ((this.f56403d & 4) == 4) {
            iO += CodedOutputStream.o(2, this.f56406g);
        }
        if ((this.f56403d & 8) == 8) {
            iO += CodedOutputStream.s(3, this.f56407h);
        }
        for (int i12 = 0; i12 < this.f56409j.size(); i12++) {
            iO += CodedOutputStream.s(4, this.f56409j.get(i12));
        }
        if ((this.f56403d & 32) == 32) {
            iO += CodedOutputStream.s(5, this.f56410k);
        }
        for (int i13 = 0; i13 < this.f56416q.size(); i13++) {
            iO += CodedOutputStream.s(6, this.f56416q.get(i13));
        }
        if ((this.f56403d & 16) == 16) {
            iO += CodedOutputStream.o(7, this.f56408i);
        }
        if ((this.f56403d & 64) == 64) {
            iO += CodedOutputStream.o(8, this.f56411l);
        }
        if ((this.f56403d & 1) == 1) {
            iO += CodedOutputStream.o(9, this.f56404e);
        }
        for (int i14 = 0; i14 < this.f56412m.size(); i14++) {
            iO += CodedOutputStream.s(10, this.f56412m.get(i14));
        }
        int iP = 0;
        for (int i15 = 0; i15 < this.f56413n.size(); i15++) {
            iP += CodedOutputStream.p(this.f56413n.get(i15).intValue());
        }
        int iS = iO + iP;
        if (!j0().isEmpty()) {
            iS = iS + 1 + CodedOutputStream.p(iP);
        }
        this.f56414o = iP;
        for (int i16 = 0; i16 < this.B.size(); i16++) {
            iS += CodedOutputStream.s(12, this.B.get(i16));
        }
        for (int i17 = 0; i17 < this.f56415p.size(); i17++) {
            iS += CodedOutputStream.s(13, this.f56415p.get(i17));
        }
        if ((this.f56403d & 128) == 128) {
            iS += CodedOutputStream.s(30, this.f56417r);
        }
        int iP2 = 0;
        for (int i18 = 0; i18 < this.f56418x.size(); i18++) {
            iP2 += CodedOutputStream.p(this.f56418x.get(i18).intValue());
        }
        int size = iS + iP2 + (F0().size() * 2);
        if ((this.f56403d & 256) == 256) {
            size += CodedOutputStream.s(32, this.f56419y);
        }
        for (int i19 = 0; i19 < this.A.size(); i19++) {
            size += CodedOutputStream.s(33, this.A.get(i19));
        }
        for (int i21 = 0; i21 < this.C.size(); i21++) {
            size += CodedOutputStream.s(34, this.C.get(i21));
        }
        int iN = size + n() + this.f56402c.size();
        this.E = iN;
        return iN;
    }

    public r h0(int i11) {
        return this.f56412m.get(i11);
    }

    public int i0() {
        return this.f56412m.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.D;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        if (!I0()) {
            this.D = (byte) 0;
            return false;
        }
        if (M0() && !w0().isInitialized()) {
            this.D = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < z0(); i11++) {
            if (!y0(i11).isInitialized()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if (K0() && !u0().isInitialized()) {
            this.D = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < i0(); i12++) {
            if (!h0(i12).isInitialized()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < f0(); i13++) {
            if (!e0(i13).isInitialized()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < D0(); i14++) {
            if (!C0(i14).isInitialized()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if (O0() && !B0().isInitialized()) {
            this.D = (byte) 0;
            return false;
        }
        if (G0() && !l0().isInitialized()) {
            this.D = (byte) 0;
            return false;
        }
        for (int i15 = 0; i15 < d0(); i15++) {
            if (!c0(i15).isInitialized()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < a0(); i16++) {
            if (!Z(i16).isInitialized()) {
                this.D = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < p0(); i17++) {
            if (!o0(i17).isInitialized()) {
                this.D = (byte) 0;
                return false;
            }
        }
        if (m()) {
            this.D = (byte) 1;
            return true;
        }
        this.D = (byte) 0;
        return false;
    }

    public List<Integer> j0() {
        return this.f56413n;
    }

    public List<r> k0() {
        return this.f56412m;
    }

    public f l0() {
        return this.f56419y;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public j getDefaultInstanceForType() {
        return F;
    }

    public o50.b o0(int i11) {
        return this.C.get(i11);
    }

    public int p0() {
        return this.C.size();
    }

    public List<o50.b> q0() {
        return this.C;
    }

    public int r0() {
        return this.f56404e;
    }

    public int s0() {
        return this.f56406g;
    }

    public int t0() {
        return this.f56405f;
    }

    public r u0() {
        return this.f56410k;
    }

    public int v0() {
        return this.f56411l;
    }

    public r w0() {
        return this.f56407h;
    }

    public int x0() {
        return this.f56408i;
    }

    public t y0(int i11) {
        return this.f56409j.get(i11);
    }

    public int z0() {
        return this.f56409j.size();
    }

    private j(h.c<j, ?> cVar) {
        super(cVar);
        this.f56414o = -1;
        this.D = (byte) -1;
        this.E = -1;
        this.f56402c = cVar.e();
    }

    private j(boolean z11) {
        this.f56414o = -1;
        this.D = (byte) -1;
        this.E = -1;
        this.f56402c = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0394  */
    /* JADX WARN: Type inference failed for: r11v19, types: [o50.r$c] */
    /* JADX WARN: Type inference failed for: r11v52, types: [o50.u$b] */
    /* JADX WARN: Type inference failed for: r11v9, types: [o50.r$c] */
    /* JADX WARN: Type inference failed for: r12v33, types: [o50.f$b] */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private j(kotlin.reflect.jvm.internal.impl.protobuf.e r22, kotlin.reflect.jvm.internal.impl.protobuf.f r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o50.j.<init>(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):void");
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<j, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {
        private List<o50.b> A;
        private List<o50.b> B;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56420d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f56423g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f56425i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List<t> f56426j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private r f56427k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f56428l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List<r> f56429m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private List<Integer> f56430n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private List<v> f56431o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private List<v> f56432p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private u f56433q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List<Integer> f56434r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private f f56435x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private List<d> f56436y;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56421e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f56422f = 6;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private r f56424h = r.T();

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f56426j = list;
            this.f56427k = r.T();
            this.f56429m = list;
            this.f56430n = list;
            this.f56431o = list;
            this.f56432p = list;
            this.f56433q = u.q();
            this.f56434r = list;
            this.f56435x = f.o();
            this.f56436y = list;
            this.A = list;
            this.B = list;
            D();
        }

        private void B() {
            if ((this.f56420d & 2048) != 2048) {
                this.f56432p = new ArrayList(this.f56432p);
                this.f56420d |= 2048;
            }
        }

        private void C() {
            if ((this.f56420d & 8192) != 8192) {
                this.f56434r = new ArrayList(this.f56434r);
                this.f56420d |= 8192;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b s() {
            return new b();
        }

        private void t() {
            if ((this.f56420d & WXMediaMessage.THUMB_LENGTH_LIMIT) != 65536) {
                this.A = new ArrayList(this.A);
                this.f56420d |= WXMediaMessage.THUMB_LENGTH_LIMIT;
            }
        }

        private void u() {
            if ((this.f56420d & 32768) != 32768) {
                this.f56436y = new ArrayList(this.f56436y);
                this.f56420d |= 32768;
            }
        }

        private void v() {
            if ((this.f56420d & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 1024) {
                this.f56431o = new ArrayList(this.f56431o);
                this.f56420d |= WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
            }
        }

        private void w() {
            if ((this.f56420d & 512) != 512) {
                this.f56430n = new ArrayList(this.f56430n);
                this.f56420d |= 512;
            }
        }

        private void x() {
            if ((this.f56420d & 256) != 256) {
                this.f56429m = new ArrayList(this.f56429m);
                this.f56420d |= 256;
            }
        }

        private void y() {
            if ((this.f56420d & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 131072) {
                this.B = new ArrayList(this.B);
                this.f56420d |= WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
            }
        }

        private void z() {
            if ((this.f56420d & 32) != 32) {
                this.f56426j = new ArrayList(this.f56426j);
                this.f56420d |= 32;
            }
        }

        public b E(f fVar) {
            if ((this.f56420d & 16384) != 16384 || this.f56435x == f.o()) {
                this.f56435x = fVar;
            } else {
                this.f56435x = f.u(this.f56435x).i(fVar).m();
            }
            this.f56420d |= 16384;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.j.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.j> r1 = o50.j.H     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.j r3 = (o50.j) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.j r4 = (o50.j) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.j.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.j$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b i(j jVar) {
            if (jVar == j.m0()) {
                return this;
            }
            if (jVar.H0()) {
                L(jVar.r0());
            }
            if (jVar.J0()) {
                N(jVar.t0());
            }
            if (jVar.I0()) {
                M(jVar.s0());
            }
            if (jVar.M0()) {
                J(jVar.w0());
            }
            if (jVar.N0()) {
                P(jVar.x0());
            }
            if (!jVar.f56409j.isEmpty()) {
                if (this.f56426j.isEmpty()) {
                    this.f56426j = jVar.f56409j;
                    this.f56420d &= -33;
                } else {
                    z();
                    this.f56426j.addAll(jVar.f56409j);
                }
            }
            if (jVar.K0()) {
                H(jVar.u0());
            }
            if (jVar.L0()) {
                O(jVar.v0());
            }
            if (!jVar.f56412m.isEmpty()) {
                if (this.f56429m.isEmpty()) {
                    this.f56429m = jVar.f56412m;
                    this.f56420d &= -257;
                } else {
                    x();
                    this.f56429m.addAll(jVar.f56412m);
                }
            }
            if (!jVar.f56413n.isEmpty()) {
                if (this.f56430n.isEmpty()) {
                    this.f56430n = jVar.f56413n;
                    this.f56420d &= -513;
                } else {
                    w();
                    this.f56430n.addAll(jVar.f56413n);
                }
            }
            if (!jVar.f56415p.isEmpty()) {
                if (this.f56431o.isEmpty()) {
                    this.f56431o = jVar.f56415p;
                    this.f56420d &= -1025;
                } else {
                    v();
                    this.f56431o.addAll(jVar.f56415p);
                }
            }
            if (!jVar.f56416q.isEmpty()) {
                if (this.f56432p.isEmpty()) {
                    this.f56432p = jVar.f56416q;
                    this.f56420d &= -2049;
                } else {
                    B();
                    this.f56432p.addAll(jVar.f56416q);
                }
            }
            if (jVar.O0()) {
                K(jVar.B0());
            }
            if (!jVar.f56418x.isEmpty()) {
                if (this.f56434r.isEmpty()) {
                    this.f56434r = jVar.f56418x;
                    this.f56420d &= -8193;
                } else {
                    C();
                    this.f56434r.addAll(jVar.f56418x);
                }
            }
            if (jVar.G0()) {
                E(jVar.l0());
            }
            if (!jVar.A.isEmpty()) {
                if (this.f56436y.isEmpty()) {
                    this.f56436y = jVar.A;
                    this.f56420d &= -32769;
                } else {
                    u();
                    this.f56436y.addAll(jVar.A);
                }
            }
            if (!jVar.B.isEmpty()) {
                if (this.A.isEmpty()) {
                    this.A = jVar.B;
                    this.f56420d &= -65537;
                } else {
                    t();
                    this.A.addAll(jVar.B);
                }
            }
            if (!jVar.C.isEmpty()) {
                if (this.B.isEmpty()) {
                    this.B = jVar.C;
                    this.f56420d &= -131073;
                } else {
                    y();
                    this.B.addAll(jVar.C);
                }
            }
            n(jVar);
            j(e().b(jVar.f56402c));
            return this;
        }

        public b H(r rVar) {
            if ((this.f56420d & 64) != 64 || this.f56427k == r.T()) {
                this.f56427k = rVar;
            } else {
                this.f56427k = r.u0(this.f56427k).i(rVar).q();
            }
            this.f56420d |= 64;
            return this;
        }

        public b J(r rVar) {
            if ((this.f56420d & 8) != 8 || this.f56424h == r.T()) {
                this.f56424h = rVar;
            } else {
                this.f56424h = r.u0(this.f56424h).i(rVar).q();
            }
            this.f56420d |= 8;
            return this;
        }

        public b K(u uVar) {
            if ((this.f56420d & 4096) != 4096 || this.f56433q == u.q()) {
                this.f56433q = uVar;
            } else {
                this.f56433q = u.z(this.f56433q).i(uVar).m();
            }
            this.f56420d |= 4096;
            return this;
        }

        public b L(int i11) {
            this.f56420d |= 1;
            this.f56421e = i11;
            return this;
        }

        public b M(int i11) {
            this.f56420d |= 4;
            this.f56423g = i11;
            return this;
        }

        public b N(int i11) {
            this.f56420d |= 2;
            this.f56422f = i11;
            return this;
        }

        public b O(int i11) {
            this.f56420d |= 128;
            this.f56428l = i11;
            return this;
        }

        public b P(int i11) {
            this.f56420d |= 16;
            this.f56425i = i11;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public j build() {
            j jVarQ = q();
            if (jVarQ.isInitialized()) {
                return jVarQ;
            }
            throw a.AbstractC0646a.c(jVarQ);
        }

        public j q() {
            j jVar = new j(this);
            int i11 = this.f56420d;
            int i12 = (i11 & 1) != 1 ? 0 : 1;
            jVar.f56404e = this.f56421e;
            if ((i11 & 2) == 2) {
                i12 |= 2;
            }
            jVar.f56405f = this.f56422f;
            if ((i11 & 4) == 4) {
                i12 |= 4;
            }
            jVar.f56406g = this.f56423g;
            if ((i11 & 8) == 8) {
                i12 |= 8;
            }
            jVar.f56407h = this.f56424h;
            if ((i11 & 16) == 16) {
                i12 |= 16;
            }
            jVar.f56408i = this.f56425i;
            if ((this.f56420d & 32) == 32) {
                this.f56426j = Collections.unmodifiableList(this.f56426j);
                this.f56420d &= -33;
            }
            jVar.f56409j = this.f56426j;
            if ((i11 & 64) == 64) {
                i12 |= 32;
            }
            jVar.f56410k = this.f56427k;
            if ((i11 & 128) == 128) {
                i12 |= 64;
            }
            jVar.f56411l = this.f56428l;
            if ((this.f56420d & 256) == 256) {
                this.f56429m = Collections.unmodifiableList(this.f56429m);
                this.f56420d &= -257;
            }
            jVar.f56412m = this.f56429m;
            if ((this.f56420d & 512) == 512) {
                this.f56430n = Collections.unmodifiableList(this.f56430n);
                this.f56420d &= -513;
            }
            jVar.f56413n = this.f56430n;
            if ((this.f56420d & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) == 1024) {
                this.f56431o = Collections.unmodifiableList(this.f56431o);
                this.f56420d &= -1025;
            }
            jVar.f56415p = this.f56431o;
            if ((this.f56420d & 2048) == 2048) {
                this.f56432p = Collections.unmodifiableList(this.f56432p);
                this.f56420d &= -2049;
            }
            jVar.f56416q = this.f56432p;
            if ((i11 & 4096) == 4096) {
                i12 |= 128;
            }
            jVar.f56417r = this.f56433q;
            if ((this.f56420d & 8192) == 8192) {
                this.f56434r = Collections.unmodifiableList(this.f56434r);
                this.f56420d &= -8193;
            }
            jVar.f56418x = this.f56434r;
            if ((i11 & 16384) == 16384) {
                i12 |= 256;
            }
            jVar.f56419y = this.f56435x;
            if ((this.f56420d & 32768) == 32768) {
                this.f56436y = Collections.unmodifiableList(this.f56436y);
                this.f56420d &= -32769;
            }
            jVar.A = this.f56436y;
            if ((this.f56420d & WXMediaMessage.THUMB_LENGTH_LIMIT) == 65536) {
                this.A = Collections.unmodifiableList(this.A);
                this.f56420d &= -65537;
            }
            jVar.B = this.A;
            if ((this.f56420d & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) == 131072) {
                this.B = Collections.unmodifiableList(this.B);
                this.f56420d &= -131073;
            }
            jVar.C = this.B;
            jVar.f56403d = i12;
            return jVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b d() {
            return s().i(q());
        }

        private void D() {
        }
    }
}
