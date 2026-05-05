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
import o50.r;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends kotlin.reflect.jvm.internal.impl.protobuf.h implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final i f56381m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<i> f56382n = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f56387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r f56388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f56389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<i> f56390i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<i> f56391j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte f56392k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f56393l;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<i> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public i c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new i(eVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements i.a {
        TRUE(0, 0),
        FALSE(1, 1),
        NULL(2, 2);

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
                return TRUE;
            }
            if (i11 == 1) {
                return FALSE;
            }
            if (i11 != 2) {
                return null;
            }
            return NULL;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    static {
        i iVar = new i(true);
        f56381m = iVar;
        iVar.P();
    }

    public static i C() {
        return f56381m;
    }

    private void P() {
        this.f56385d = 0;
        this.f56386e = 0;
        this.f56387f = c.TRUE;
        this.f56388g = r.T();
        this.f56389h = 0;
        List<i> list = Collections.EMPTY_LIST;
        this.f56390i = list;
        this.f56391j = list;
    }

    public static b Q() {
        return b.o();
    }

    public static b R(i iVar) {
        return Q().i(iVar);
    }

    public c B() {
        return this.f56387f;
    }

    public int D() {
        return this.f56385d;
    }

    public r E() {
        return this.f56388g;
    }

    public int F() {
        return this.f56389h;
    }

    public i G(int i11) {
        return this.f56391j.get(i11);
    }

    public int H() {
        return this.f56391j.size();
    }

    public List<i> I() {
        return this.f56391j;
    }

    public int J() {
        return this.f56386e;
    }

    public boolean K() {
        return (this.f56384c & 4) == 4;
    }

    public boolean L() {
        return (this.f56384c & 1) == 1;
    }

    public boolean M() {
        return (this.f56384c & 8) == 8;
    }

    public boolean N() {
        return (this.f56384c & 16) == 16;
    }

    public boolean O() {
        return (this.f56384c & 2) == 2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return Q();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return R(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        if ((this.f56384c & 1) == 1) {
            codedOutputStream.a0(1, this.f56385d);
        }
        if ((this.f56384c & 2) == 2) {
            codedOutputStream.a0(2, this.f56386e);
        }
        if ((this.f56384c & 4) == 4) {
            codedOutputStream.S(3, this.f56387f.getNumber());
        }
        if ((this.f56384c & 8) == 8) {
            codedOutputStream.d0(4, this.f56388g);
        }
        if ((this.f56384c & 16) == 16) {
            codedOutputStream.a0(5, this.f56389h);
        }
        for (int i11 = 0; i11 < this.f56390i.size(); i11++) {
            codedOutputStream.d0(6, this.f56390i.get(i11));
        }
        for (int i12 = 0; i12 < this.f56391j.size(); i12++) {
            codedOutputStream.d0(7, this.f56391j.get(i12));
        }
        codedOutputStream.i0(this.f56383b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<i> getParserForType() {
        return f56382n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56393l;
        if (i11 != -1) {
            return i11;
        }
        int iO = (this.f56384c & 1) == 1 ? CodedOutputStream.o(1, this.f56385d) : 0;
        if ((this.f56384c & 2) == 2) {
            iO += CodedOutputStream.o(2, this.f56386e);
        }
        if ((this.f56384c & 4) == 4) {
            iO += CodedOutputStream.h(3, this.f56387f.getNumber());
        }
        if ((this.f56384c & 8) == 8) {
            iO += CodedOutputStream.s(4, this.f56388g);
        }
        if ((this.f56384c & 16) == 16) {
            iO += CodedOutputStream.o(5, this.f56389h);
        }
        for (int i12 = 0; i12 < this.f56390i.size(); i12++) {
            iO += CodedOutputStream.s(6, this.f56390i.get(i12));
        }
        for (int i13 = 0; i13 < this.f56391j.size(); i13++) {
            iO += CodedOutputStream.s(7, this.f56391j.get(i13));
        }
        int size = iO + this.f56383b.size();
        this.f56393l = size;
        return size;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56392k;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        if (M() && !E().isInitialized()) {
            this.f56392k = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < y(); i11++) {
            if (!x(i11).isInitialized()) {
                this.f56392k = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < H(); i12++) {
            if (!G(i12).isInitialized()) {
                this.f56392k = (byte) 0;
                return false;
            }
        }
        this.f56392k = (byte) 1;
        return true;
    }

    public i x(int i11) {
        return this.f56390i.get(i11);
    }

    public int y() {
        return this.f56390i.size();
    }

    public List<i> z() {
        return this.f56390i;
    }

    private i(h.b bVar) {
        super(bVar);
        this.f56392k = (byte) -1;
        this.f56393l = -1;
        this.f56383b = bVar.e();
    }

    private i(boolean z11) {
        this.f56392k = (byte) -1;
        this.f56393l = -1;
        this.f56383b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private i(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56392k = (byte) -1;
        this.f56393l = -1;
        P();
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
                            this.f56384c |= 1;
                            this.f56385d = eVar.s();
                        } else if (iK == 16) {
                            this.f56384c |= 2;
                            this.f56386e = eVar.s();
                        } else if (iK == 24) {
                            int iN = eVar.n();
                            c cVarA = c.a(iN);
                            if (cVarA == null) {
                                codedOutputStreamJ.o0(iK);
                                codedOutputStreamJ.o0(iN);
                            } else {
                                this.f56384c |= 4;
                                this.f56387f = cVarA;
                            }
                        } else if (iK == 34) {
                            r.c builder = (this.f56384c & 8) == 8 ? this.f56388g.toBuilder() : null;
                            r rVar = (r) eVar.u(r.B, fVar);
                            this.f56388g = rVar;
                            if (builder != null) {
                                builder.i(rVar);
                                this.f56388g = builder.q();
                            }
                            this.f56384c |= 8;
                        } else if (iK == 40) {
                            this.f56384c |= 16;
                            this.f56389h = eVar.s();
                        } else if (iK == 50) {
                            if ((i11 & 32) != 32) {
                                this.f56390i = new ArrayList();
                                i11 |= 32;
                            }
                            this.f56390i.add((i) eVar.u(f56382n, fVar));
                        } else if (iK != 58) {
                            if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                            }
                        } else {
                            if ((i11 & 64) != 64) {
                                this.f56391j = new ArrayList();
                                i11 |= 64;
                            }
                            this.f56391j.add((i) eVar.u(f56382n, fVar));
                        }
                    }
                    z11 = true;
                } catch (Throwable th2) {
                    if ((i11 & 32) == 32) {
                        this.f56390i = Collections.unmodifiableList(this.f56390i);
                    }
                    if ((i11 & 64) == 64) {
                        this.f56391j = Collections.unmodifiableList(this.f56391j);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56383b = bVarP.s();
                        throw th3;
                    }
                    this.f56383b = bVarP.s();
                    g();
                    throw th2;
                }
            } catch (InvalidProtocolBufferException e11) {
                throw e11.i(this);
            } catch (IOException e12) {
                throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
            }
        }
        if ((i11 & 32) == 32) {
            this.f56390i = Collections.unmodifiableList(this.f56390i);
        }
        if ((i11 & 64) == 64) {
            this.f56391j = Collections.unmodifiableList(this.f56391j);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56383b = bVarP.s();
            throw th4;
        }
        this.f56383b = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.b<i, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f56395c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56396d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f56397e = c.TRUE;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private r f56398f = r.T();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f56399g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List<i> f56400h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List<i> f56401i;

        private b() {
            List<i> list = Collections.EMPTY_LIST;
            this.f56400h = list;
            this.f56401i = list;
            r();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b o() {
            return new b();
        }

        private void p() {
            if ((this.f56394b & 32) != 32) {
                this.f56400h = new ArrayList(this.f56400h);
                this.f56394b |= 32;
            }
        }

        private void q() {
            if ((this.f56394b & 64) != 64) {
                this.f56401i = new ArrayList(this.f56401i);
                this.f56394b |= 64;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public i build() {
            i iVarM = m();
            if (iVarM.isInitialized()) {
                return iVarM;
            }
            throw a.AbstractC0646a.c(iVarM);
        }

        public i m() {
            i iVar = new i(this);
            int i11 = this.f56394b;
            int i12 = (i11 & 1) != 1 ? 0 : 1;
            iVar.f56385d = this.f56395c;
            if ((i11 & 2) == 2) {
                i12 |= 2;
            }
            iVar.f56386e = this.f56396d;
            if ((i11 & 4) == 4) {
                i12 |= 4;
            }
            iVar.f56387f = this.f56397e;
            if ((i11 & 8) == 8) {
                i12 |= 8;
            }
            iVar.f56388g = this.f56398f;
            if ((i11 & 16) == 16) {
                i12 |= 16;
            }
            iVar.f56389h = this.f56399g;
            if ((this.f56394b & 32) == 32) {
                this.f56400h = Collections.unmodifiableList(this.f56400h);
                this.f56394b &= -33;
            }
            iVar.f56390i = this.f56400h;
            if ((this.f56394b & 64) == 64) {
                this.f56401i = Collections.unmodifiableList(this.f56401i);
                this.f56394b &= -65;
            }
            iVar.f56391j = this.f56401i;
            iVar.f56384c = i12;
            return iVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b d() {
            return o().i(m());
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.i.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.i> r1 = o50.i.f56382n     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.i r3 = (o50.i) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.i r4 = (o50.i) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.i.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.i$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b i(i iVar) {
            if (iVar == i.C()) {
                return this;
            }
            if (iVar.L()) {
                w(iVar.D());
            }
            if (iVar.O()) {
                y(iVar.J());
            }
            if (iVar.K()) {
                v(iVar.B());
            }
            if (iVar.M()) {
                u(iVar.E());
            }
            if (iVar.N()) {
                x(iVar.F());
            }
            if (!iVar.f56390i.isEmpty()) {
                if (this.f56400h.isEmpty()) {
                    this.f56400h = iVar.f56390i;
                    this.f56394b &= -33;
                } else {
                    p();
                    this.f56400h.addAll(iVar.f56390i);
                }
            }
            if (!iVar.f56391j.isEmpty()) {
                if (this.f56401i.isEmpty()) {
                    this.f56401i = iVar.f56391j;
                    this.f56394b &= -65;
                } else {
                    q();
                    this.f56401i.addAll(iVar.f56391j);
                }
            }
            j(e().b(iVar.f56383b));
            return this;
        }

        public b u(r rVar) {
            if ((this.f56394b & 8) != 8 || this.f56398f == r.T()) {
                this.f56398f = rVar;
            } else {
                this.f56398f = r.u0(this.f56398f).i(rVar).q();
            }
            this.f56394b |= 8;
            return this;
        }

        public b v(c cVar) {
            cVar.getClass();
            this.f56394b |= 4;
            this.f56397e = cVar;
            return this;
        }

        public b w(int i11) {
            this.f56394b |= 1;
            this.f56395c = i11;
            return this;
        }

        public b x(int i11) {
            this.f56394b |= 16;
            this.f56399g = i11;
            return this;
        }

        public b y(int i11) {
            this.f56394b |= 2;
            this.f56396d = i11;
            return this;
        }

        private void r() {
        }
    }
}
