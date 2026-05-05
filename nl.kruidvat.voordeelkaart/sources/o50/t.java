package o50;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends h.d<t> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final t f56606n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<t> f56607o = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f56611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f56612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f56613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<r> f56614i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<Integer> f56615j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f56616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f56617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f56618m;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<t> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public t c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new t(eVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements i.a {
        IN(0, 0),
        OUT(1, 1),
        INV(2, 2);

        private static i.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a implements i.b<c> {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c findValueByNumber(int i11) {
                return c.a(i11);
            }
        }

        c(int i11, int i12) {
            this.value = i12;
        }

        public static c a(int i11) {
            if (i11 == 0) {
                return IN;
            }
            if (i11 == 1) {
                return OUT;
            }
            if (i11 != 2) {
                return null;
            }
            return INV;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    static {
        t tVar = new t(true);
        f56606n = tVar;
        tVar.U();
    }

    public static t G() {
        return f56606n;
    }

    private void U() {
        this.f56610e = 0;
        this.f56611f = 0;
        this.f56612g = false;
        this.f56613h = c.INV;
        List list = Collections.EMPTY_LIST;
        this.f56614i = list;
        this.f56615j = list;
    }

    public static b V() {
        return b.s();
    }

    public static b W(t tVar) {
        return V().i(tVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public t getDefaultInstanceForType() {
        return f56606n;
    }

    public int I() {
        return this.f56610e;
    }

    public int J() {
        return this.f56611f;
    }

    public boolean K() {
        return this.f56612g;
    }

    public r L(int i11) {
        return this.f56614i.get(i11);
    }

    public int M() {
        return this.f56614i.size();
    }

    public List<Integer> N() {
        return this.f56615j;
    }

    public List<r> O() {
        return this.f56614i;
    }

    public c P() {
        return this.f56613h;
    }

    public boolean Q() {
        return (this.f56609d & 1) == 1;
    }

    public boolean R() {
        return (this.f56609d & 2) == 2;
    }

    public boolean S() {
        return (this.f56609d & 4) == 4;
    }

    public boolean T() {
        return (this.f56609d & 8) == 8;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return V();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return W(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        h.d<MessageType>.a aVarS = s();
        if ((this.f56609d & 1) == 1) {
            codedOutputStream.a0(1, this.f56610e);
        }
        if ((this.f56609d & 2) == 2) {
            codedOutputStream.a0(2, this.f56611f);
        }
        if ((this.f56609d & 4) == 4) {
            codedOutputStream.L(3, this.f56612g);
        }
        if ((this.f56609d & 8) == 8) {
            codedOutputStream.S(4, this.f56613h.getNumber());
        }
        for (int i11 = 0; i11 < this.f56614i.size(); i11++) {
            codedOutputStream.d0(5, this.f56614i.get(i11));
        }
        if (N().size() > 0) {
            codedOutputStream.o0(50);
            codedOutputStream.o0(this.f56616k);
        }
        for (int i12 = 0; i12 < this.f56615j.size(); i12++) {
            codedOutputStream.b0(this.f56615j.get(i12).intValue());
        }
        aVarS.a(1000, codedOutputStream);
        codedOutputStream.i0(this.f56608c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<t> getParserForType() {
        return f56607o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56618m;
        if (i11 != -1) {
            return i11;
        }
        int iO = (this.f56609d & 1) == 1 ? CodedOutputStream.o(1, this.f56610e) : 0;
        if ((this.f56609d & 2) == 2) {
            iO += CodedOutputStream.o(2, this.f56611f);
        }
        if ((this.f56609d & 4) == 4) {
            iO += CodedOutputStream.a(3, this.f56612g);
        }
        if ((this.f56609d & 8) == 8) {
            iO += CodedOutputStream.h(4, this.f56613h.getNumber());
        }
        for (int i12 = 0; i12 < this.f56614i.size(); i12++) {
            iO += CodedOutputStream.s(5, this.f56614i.get(i12));
        }
        int iP = 0;
        for (int i13 = 0; i13 < this.f56615j.size(); i13++) {
            iP += CodedOutputStream.p(this.f56615j.get(i13).intValue());
        }
        int iP2 = iO + iP;
        if (!N().isEmpty()) {
            iP2 = iP2 + 1 + CodedOutputStream.p(iP);
        }
        this.f56616k = iP;
        int iN = iP2 + n() + this.f56608c.size();
        this.f56618m = iN;
        return iN;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56617l;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        if (!Q()) {
            this.f56617l = (byte) 0;
            return false;
        }
        if (!R()) {
            this.f56617l = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < M(); i11++) {
            if (!L(i11).isInitialized()) {
                this.f56617l = (byte) 0;
                return false;
            }
        }
        if (m()) {
            this.f56617l = (byte) 1;
            return true;
        }
        this.f56617l = (byte) 0;
        return false;
    }

    private t(h.c<t, ?> cVar) {
        super(cVar);
        this.f56616k = -1;
        this.f56617l = (byte) -1;
        this.f56618m = -1;
        this.f56608c = cVar.e();
    }

    private t(boolean z11) {
        this.f56616k = -1;
        this.f56617l = (byte) -1;
        this.f56618m = -1;
        this.f56608c = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private t(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56616k = -1;
        this.f56617l = (byte) -1;
        this.f56618m = -1;
        U();
        d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
        CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 8) {
                            this.f56609d |= 1;
                            this.f56610e = eVar.s();
                        } else if (iK == 16) {
                            this.f56609d |= 2;
                            this.f56611f = eVar.s();
                        } else if (iK == 24) {
                            this.f56609d |= 4;
                            this.f56612g = eVar.k();
                        } else if (iK == 32) {
                            int iN = eVar.n();
                            c cVarA = c.a(iN);
                            if (cVarA == null) {
                                codedOutputStreamJ.o0(iK);
                                codedOutputStreamJ.o0(iN);
                            } else {
                                this.f56609d |= 8;
                                this.f56613h = cVarA;
                            }
                        } else if (iK == 42) {
                            if ((i11 & 16) != 16) {
                                this.f56614i = new ArrayList();
                                i11 |= 16;
                            }
                            this.f56614i.add((r) eVar.u(r.B, fVar));
                        } else if (iK == 48) {
                            if ((i11 & 32) != 32) {
                                this.f56615j = new ArrayList();
                                i11 |= 32;
                            }
                            this.f56615j.add(Integer.valueOf(eVar.s()));
                        } else if (iK != 50) {
                            if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                            }
                        } else {
                            int iJ = eVar.j(eVar.A());
                            if ((i11 & 32) != 32 && eVar.e() > 0) {
                                this.f56615j = new ArrayList();
                                i11 |= 32;
                            }
                            while (eVar.e() > 0) {
                                this.f56615j.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ);
                        }
                    }
                    z11 = true;
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.i(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
                }
            } catch (Throwable th2) {
                if ((i11 & 16) == 16) {
                    this.f56614i = Collections.unmodifiableList(this.f56614i);
                }
                if ((i11 & 32) == 32) {
                    this.f56615j = Collections.unmodifiableList(this.f56615j);
                }
                try {
                    codedOutputStreamJ.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56608c = bVarP.s();
                    throw th3;
                }
                this.f56608c = bVarP.s();
                g();
                throw th2;
            }
        }
        if ((i11 & 16) == 16) {
            this.f56614i = Collections.unmodifiableList(this.f56614i);
        }
        if ((i11 & 32) == 32) {
            this.f56615j = Collections.unmodifiableList(this.f56615j);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56608c = bVarP.s();
            throw th4;
        }
        this.f56608c = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<t, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56619d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56620e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f56621f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f56622g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private c f56623h = c.INV;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List<r> f56624i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List<Integer> f56625j;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f56624i = list;
            this.f56625j = list;
            v();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b s() {
            return new b();
        }

        private void t() {
            if ((this.f56619d & 32) != 32) {
                this.f56625j = new ArrayList(this.f56625j);
                this.f56619d |= 32;
            }
        }

        private void u() {
            if ((this.f56619d & 16) != 16) {
                this.f56624i = new ArrayList(this.f56624i);
                this.f56619d |= 16;
            }
        }

        public b B(boolean z11) {
            this.f56619d |= 4;
            this.f56622g = z11;
            return this;
        }

        public b C(c cVar) {
            cVar.getClass();
            this.f56619d |= 8;
            this.f56623h = cVar;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public t build() {
            t tVarQ = q();
            if (tVarQ.isInitialized()) {
                return tVarQ;
            }
            throw a.AbstractC0646a.c(tVarQ);
        }

        public t q() {
            t tVar = new t(this);
            int i11 = this.f56619d;
            int i12 = (i11 & 1) != 1 ? 0 : 1;
            tVar.f56610e = this.f56620e;
            if ((i11 & 2) == 2) {
                i12 |= 2;
            }
            tVar.f56611f = this.f56621f;
            if ((i11 & 4) == 4) {
                i12 |= 4;
            }
            tVar.f56612g = this.f56622g;
            if ((i11 & 8) == 8) {
                i12 |= 8;
            }
            tVar.f56613h = this.f56623h;
            if ((this.f56619d & 16) == 16) {
                this.f56624i = Collections.unmodifiableList(this.f56624i);
                this.f56619d &= -17;
            }
            tVar.f56614i = this.f56624i;
            if ((this.f56619d & 32) == 32) {
                this.f56625j = Collections.unmodifiableList(this.f56625j);
                this.f56619d &= -33;
            }
            tVar.f56615j = this.f56625j;
            tVar.f56609d = i12;
            return tVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b d() {
            return s().i(q());
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.t.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.t> r1 = o50.t.f56607o     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.t r3 = (o50.t) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.t r4 = (o50.t) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.t.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.t$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public b i(t tVar) {
            if (tVar == t.G()) {
                return this;
            }
            if (tVar.Q()) {
                y(tVar.I());
            }
            if (tVar.R()) {
                z(tVar.J());
            }
            if (tVar.S()) {
                B(tVar.K());
            }
            if (tVar.T()) {
                C(tVar.P());
            }
            if (!tVar.f56614i.isEmpty()) {
                if (this.f56624i.isEmpty()) {
                    this.f56624i = tVar.f56614i;
                    this.f56619d &= -17;
                } else {
                    u();
                    this.f56624i.addAll(tVar.f56614i);
                }
            }
            if (!tVar.f56615j.isEmpty()) {
                if (this.f56625j.isEmpty()) {
                    this.f56625j = tVar.f56615j;
                    this.f56619d &= -33;
                } else {
                    t();
                    this.f56625j.addAll(tVar.f56615j);
                }
            }
            n(tVar);
            j(e().b(tVar.f56608c));
            return this;
        }

        public b y(int i11) {
            this.f56619d |= 1;
            this.f56620e = i11;
            return this;
        }

        public b z(int i11) {
            this.f56619d |= 2;
            this.f56621f = i11;
            return this;
        }

        private void v() {
        }
    }
}
