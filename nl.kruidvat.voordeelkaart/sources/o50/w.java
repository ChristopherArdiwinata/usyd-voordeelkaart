package o50;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends kotlin.reflect.jvm.internal.impl.protobuf.h implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final w f56660l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<w> f56661m = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f56666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f56668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f56669i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f56670j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f56671k;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<w> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public w c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new w(eVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements i.a {
        WARNING(0, 0),
        ERROR(1, 1),
        HIDDEN(2, 2);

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
                return WARNING;
            }
            if (i11 == 1) {
                return ERROR;
            }
            if (i11 != 2) {
                return null;
            }
            return HIDDEN;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum d implements i.a {
        LANGUAGE_VERSION(0, 0),
        COMPILER_VERSION(1, 1),
        API_VERSION(2, 2);

        private static i.b<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a implements i.b<d> {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d findValueByNumber(int i11) {
                return d.a(i11);
            }
        }

        d(int i11, int i12) {
            this.value = i12;
        }

        public static d a(int i11) {
            if (i11 == 0) {
                return LANGUAGE_VERSION;
            }
            if (i11 == 1) {
                return COMPILER_VERSION;
            }
            if (i11 != 2) {
                return null;
            }
            return API_VERSION;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    static {
        w wVar = new w(true);
        f56660l = wVar;
        wVar.I();
    }

    private void I() {
        this.f56664d = 0;
        this.f56665e = 0;
        this.f56666f = c.ERROR;
        this.f56667g = 0;
        this.f56668h = 0;
        this.f56669i = d.LANGUAGE_VERSION;
    }

    public static b J() {
        return b.o();
    }

    public static b K(w wVar) {
        return J().i(wVar);
    }

    public static w t() {
        return f56660l;
    }

    public d B() {
        return this.f56669i;
    }

    public boolean C() {
        return (this.f56663c & 8) == 8;
    }

    public boolean D() {
        return (this.f56663c & 4) == 4;
    }

    public boolean E() {
        return (this.f56663c & 16) == 16;
    }

    public boolean F() {
        return (this.f56663c & 1) == 1;
    }

    public boolean G() {
        return (this.f56663c & 2) == 2;
    }

    public boolean H() {
        return (this.f56663c & 32) == 32;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return K(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        if ((this.f56663c & 1) == 1) {
            codedOutputStream.a0(1, this.f56664d);
        }
        if ((this.f56663c & 2) == 2) {
            codedOutputStream.a0(2, this.f56665e);
        }
        if ((this.f56663c & 4) == 4) {
            codedOutputStream.S(3, this.f56666f.getNumber());
        }
        if ((this.f56663c & 8) == 8) {
            codedOutputStream.a0(4, this.f56667g);
        }
        if ((this.f56663c & 16) == 16) {
            codedOutputStream.a0(5, this.f56668h);
        }
        if ((this.f56663c & 32) == 32) {
            codedOutputStream.S(6, this.f56669i.getNumber());
        }
        codedOutputStream.i0(this.f56662b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<w> getParserForType() {
        return f56661m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56671k;
        if (i11 != -1) {
            return i11;
        }
        int iO = (this.f56663c & 1) == 1 ? CodedOutputStream.o(1, this.f56664d) : 0;
        if ((this.f56663c & 2) == 2) {
            iO += CodedOutputStream.o(2, this.f56665e);
        }
        if ((this.f56663c & 4) == 4) {
            iO += CodedOutputStream.h(3, this.f56666f.getNumber());
        }
        if ((this.f56663c & 8) == 8) {
            iO += CodedOutputStream.o(4, this.f56667g);
        }
        if ((this.f56663c & 16) == 16) {
            iO += CodedOutputStream.o(5, this.f56668h);
        }
        if ((this.f56663c & 32) == 32) {
            iO += CodedOutputStream.h(6, this.f56669i.getNumber());
        }
        int size = iO + this.f56662b.size();
        this.f56671k = size;
        return size;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56670j;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        this.f56670j = (byte) 1;
        return true;
    }

    public int u() {
        return this.f56667g;
    }

    public c v() {
        return this.f56666f;
    }

    public int x() {
        return this.f56668h;
    }

    public int y() {
        return this.f56664d;
    }

    public int z() {
        return this.f56665e;
    }

    private w(h.b bVar) {
        super(bVar);
        this.f56670j = (byte) -1;
        this.f56671k = -1;
        this.f56662b = bVar.e();
    }

    private w(boolean z11) {
        this.f56670j = (byte) -1;
        this.f56671k = -1;
        this.f56662b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private w(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56670j = (byte) -1;
        this.f56671k = -1;
        I();
        d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
        CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
        boolean z11 = false;
        while (!z11) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 8) {
                            this.f56663c |= 1;
                            this.f56664d = eVar.s();
                        } else if (iK == 16) {
                            this.f56663c |= 2;
                            this.f56665e = eVar.s();
                        } else if (iK == 24) {
                            int iN = eVar.n();
                            c cVarA = c.a(iN);
                            if (cVarA == null) {
                                codedOutputStreamJ.o0(iK);
                                codedOutputStreamJ.o0(iN);
                            } else {
                                this.f56663c |= 4;
                                this.f56666f = cVarA;
                            }
                        } else if (iK == 32) {
                            this.f56663c |= 8;
                            this.f56667g = eVar.s();
                        } else if (iK == 40) {
                            this.f56663c |= 16;
                            this.f56668h = eVar.s();
                        } else if (iK != 48) {
                            if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                            }
                        } else {
                            int iN2 = eVar.n();
                            d dVarA = d.a(iN2);
                            if (dVarA == null) {
                                codedOutputStreamJ.o0(iK);
                                codedOutputStreamJ.o0(iN2);
                            } else {
                                this.f56663c |= 32;
                                this.f56669i = dVarA;
                            }
                        }
                    }
                    z11 = true;
                } catch (Throwable th2) {
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56662b = bVarP.s();
                        throw th3;
                    }
                    this.f56662b = bVarP.s();
                    g();
                    throw th2;
                }
            } catch (InvalidProtocolBufferException e11) {
                throw e11.i(this);
            } catch (IOException e12) {
                throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
            }
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56662b = bVarP.s();
            throw th4;
        }
        this.f56662b = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.b<w, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f56673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56674d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f56676f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f56677g;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f56675e = c.ERROR;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private d f56678h = d.LANGUAGE_VERSION;

        private b() {
            p();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b o() {
            return new b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public w build() {
            w wVarM = m();
            if (wVarM.isInitialized()) {
                return wVarM;
            }
            throw a.AbstractC0646a.c(wVarM);
        }

        public w m() {
            w wVar = new w(this);
            int i11 = this.f56672b;
            int i12 = (i11 & 1) != 1 ? 0 : 1;
            wVar.f56664d = this.f56673c;
            if ((i11 & 2) == 2) {
                i12 |= 2;
            }
            wVar.f56665e = this.f56674d;
            if ((i11 & 4) == 4) {
                i12 |= 4;
            }
            wVar.f56666f = this.f56675e;
            if ((i11 & 8) == 8) {
                i12 |= 8;
            }
            wVar.f56667g = this.f56676f;
            if ((i11 & 16) == 16) {
                i12 |= 16;
            }
            wVar.f56668h = this.f56677g;
            if ((i11 & 32) == 32) {
                i12 |= 32;
            }
            wVar.f56669i = this.f56678h;
            wVar.f56663c = i12;
            return wVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b d() {
            return o().i(m());
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.w.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.w> r1 = o50.w.f56661m     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.w r3 = (o50.w) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.w r4 = (o50.w) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.w.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.w$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b i(w wVar) {
            if (wVar == w.t()) {
                return this;
            }
            if (wVar.F()) {
                v(wVar.y());
            }
            if (wVar.G()) {
                w(wVar.z());
            }
            if (wVar.D()) {
                t(wVar.v());
            }
            if (wVar.C()) {
                s(wVar.u());
            }
            if (wVar.E()) {
                u(wVar.x());
            }
            if (wVar.H()) {
                x(wVar.B());
            }
            j(e().b(wVar.f56662b));
            return this;
        }

        public b s(int i11) {
            this.f56672b |= 8;
            this.f56676f = i11;
            return this;
        }

        public b t(c cVar) {
            cVar.getClass();
            this.f56672b |= 4;
            this.f56675e = cVar;
            return this;
        }

        public b u(int i11) {
            this.f56672b |= 16;
            this.f56677g = i11;
            return this;
        }

        public b v(int i11) {
            this.f56672b |= 1;
            this.f56673c = i11;
            return this;
        }

        public b w(int i11) {
            this.f56672b |= 2;
            this.f56674d = i11;
            return this;
        }

        public b x(d dVar) {
            dVar.getClass();
            this.f56672b |= 32;
            this.f56678h = dVar;
            return this;
        }

        private void p() {
        }
    }
}
