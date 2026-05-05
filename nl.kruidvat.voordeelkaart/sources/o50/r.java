package o50;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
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
public final class r extends h.d<r> implements kotlin.reflect.jvm.internal.impl.protobuf.p {
    private static final r A;
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<r> B = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<b> f56535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f56536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f56538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f56539i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f56540j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f56541k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f56542l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f56543m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r f56544n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f56545o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private r f56546p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f56547q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f56548r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte f56549x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f56550y;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<r> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public r c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new r(eVar, fVar);
        }
    }

    static {
        r rVar = new r(true);
        A = rVar;
        rVar.s0();
    }

    public static r T() {
        return A;
    }

    private void s0() {
        this.f56535e = Collections.EMPTY_LIST;
        this.f56536f = false;
        this.f56537g = 0;
        this.f56538h = T();
        this.f56539i = 0;
        this.f56540j = 0;
        this.f56541k = 0;
        this.f56542l = 0;
        this.f56543m = 0;
        this.f56544n = T();
        this.f56545o = 0;
        this.f56546p = T();
        this.f56547q = 0;
        this.f56548r = 0;
    }

    public static c t0() {
        return c.s();
    }

    public static c u0(r rVar) {
        return t0().i(rVar);
    }

    public r N() {
        return this.f56546p;
    }

    public int O() {
        return this.f56547q;
    }

    public b P(int i11) {
        return this.f56535e.get(i11);
    }

    public int Q() {
        return this.f56535e.size();
    }

    public List<b> R() {
        return this.f56535e;
    }

    public int S() {
        return this.f56540j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public r getDefaultInstanceForType() {
        return A;
    }

    public int V() {
        return this.f56548r;
    }

    public int W() {
        return this.f56537g;
    }

    public r X() {
        return this.f56538h;
    }

    public int Y() {
        return this.f56539i;
    }

    public boolean Z() {
        return this.f56536f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        h.d<MessageType>.a aVarS = s();
        if ((this.f56534d & 4096) == 4096) {
            codedOutputStream.a0(1, this.f56548r);
        }
        for (int i11 = 0; i11 < this.f56535e.size(); i11++) {
            codedOutputStream.d0(2, this.f56535e.get(i11));
        }
        if ((this.f56534d & 1) == 1) {
            codedOutputStream.L(3, this.f56536f);
        }
        if ((this.f56534d & 2) == 2) {
            codedOutputStream.a0(4, this.f56537g);
        }
        if ((this.f56534d & 4) == 4) {
            codedOutputStream.d0(5, this.f56538h);
        }
        if ((this.f56534d & 16) == 16) {
            codedOutputStream.a0(6, this.f56540j);
        }
        if ((this.f56534d & 32) == 32) {
            codedOutputStream.a0(7, this.f56541k);
        }
        if ((this.f56534d & 8) == 8) {
            codedOutputStream.a0(8, this.f56539i);
        }
        if ((this.f56534d & 64) == 64) {
            codedOutputStream.a0(9, this.f56542l);
        }
        if ((this.f56534d & 256) == 256) {
            codedOutputStream.d0(10, this.f56544n);
        }
        if ((this.f56534d & 512) == 512) {
            codedOutputStream.a0(11, this.f56545o);
        }
        if ((this.f56534d & 128) == 128) {
            codedOutputStream.a0(12, this.f56543m);
        }
        if ((this.f56534d & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) == 1024) {
            codedOutputStream.d0(13, this.f56546p);
        }
        if ((this.f56534d & 2048) == 2048) {
            codedOutputStream.a0(14, this.f56547q);
        }
        aVarS.a(200, codedOutputStream);
        codedOutputStream.i0(this.f56533c);
    }

    public r a0() {
        return this.f56544n;
    }

    public int b0() {
        return this.f56545o;
    }

    public int c0() {
        return this.f56543m;
    }

    public int d0() {
        return this.f56541k;
    }

    public int e0() {
        return this.f56542l;
    }

    public boolean f0() {
        return (this.f56534d & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) == 1024;
    }

    public boolean g0() {
        return (this.f56534d & 2048) == 2048;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<r> getParserForType() {
        return B;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56550y;
        if (i11 != -1) {
            return i11;
        }
        int iO = (this.f56534d & 4096) == 4096 ? CodedOutputStream.o(1, this.f56548r) : 0;
        for (int i12 = 0; i12 < this.f56535e.size(); i12++) {
            iO += CodedOutputStream.s(2, this.f56535e.get(i12));
        }
        if ((this.f56534d & 1) == 1) {
            iO += CodedOutputStream.a(3, this.f56536f);
        }
        if ((this.f56534d & 2) == 2) {
            iO += CodedOutputStream.o(4, this.f56537g);
        }
        if ((this.f56534d & 4) == 4) {
            iO += CodedOutputStream.s(5, this.f56538h);
        }
        if ((this.f56534d & 16) == 16) {
            iO += CodedOutputStream.o(6, this.f56540j);
        }
        if ((this.f56534d & 32) == 32) {
            iO += CodedOutputStream.o(7, this.f56541k);
        }
        if ((this.f56534d & 8) == 8) {
            iO += CodedOutputStream.o(8, this.f56539i);
        }
        if ((this.f56534d & 64) == 64) {
            iO += CodedOutputStream.o(9, this.f56542l);
        }
        if ((this.f56534d & 256) == 256) {
            iO += CodedOutputStream.s(10, this.f56544n);
        }
        if ((this.f56534d & 512) == 512) {
            iO += CodedOutputStream.o(11, this.f56545o);
        }
        if ((this.f56534d & 128) == 128) {
            iO += CodedOutputStream.o(12, this.f56543m);
        }
        if ((this.f56534d & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) == 1024) {
            iO += CodedOutputStream.s(13, this.f56546p);
        }
        if ((this.f56534d & 2048) == 2048) {
            iO += CodedOutputStream.o(14, this.f56547q);
        }
        int iN = iO + n() + this.f56533c.size();
        this.f56550y = iN;
        return iN;
    }

    public boolean h0() {
        return (this.f56534d & 16) == 16;
    }

    public boolean i0() {
        return (this.f56534d & 4096) == 4096;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56549x;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < Q(); i11++) {
            if (!P(i11).isInitialized()) {
                this.f56549x = (byte) 0;
                return false;
            }
        }
        if (k0() && !X().isInitialized()) {
            this.f56549x = (byte) 0;
            return false;
        }
        if (n0() && !a0().isInitialized()) {
            this.f56549x = (byte) 0;
            return false;
        }
        if (f0() && !N().isInitialized()) {
            this.f56549x = (byte) 0;
            return false;
        }
        if (m()) {
            this.f56549x = (byte) 1;
            return true;
        }
        this.f56549x = (byte) 0;
        return false;
    }

    public boolean j0() {
        return (this.f56534d & 2) == 2;
    }

    public boolean k0() {
        return (this.f56534d & 4) == 4;
    }

    public boolean l0() {
        return (this.f56534d & 8) == 8;
    }

    public boolean m0() {
        return (this.f56534d & 1) == 1;
    }

    public boolean n0() {
        return (this.f56534d & 256) == 256;
    }

    public boolean o0() {
        return (this.f56534d & 512) == 512;
    }

    public boolean p0() {
        return (this.f56534d & 128) == 128;
    }

    public boolean q0() {
        return (this.f56534d & 32) == 32;
    }

    public boolean r0() {
        return (this.f56534d & 64) == 64;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public c newBuilderForType() {
        return t0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public c toBuilder() {
        return u0(this);
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends kotlin.reflect.jvm.internal.impl.protobuf.h implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final b f56551i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static kotlin.reflect.jvm.internal.impl.protobuf.q<b> f56552j = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kotlin.reflect.jvm.internal.impl.protobuf.d f56553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f56554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f56555d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private r f56556e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f56557f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte f56558g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f56559h;

        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<b> {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
                return new b(eVar, fVar);
            }
        }

        /* JADX INFO: compiled from: ProtoBuf.java */
        public enum c implements i.a {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2),
            STAR(3, 3);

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
                if (i11 == 2) {
                    return INV;
                }
                if (i11 != 3) {
                    return null;
                }
                return STAR;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            b bVar = new b(true);
            f56551i = bVar;
            bVar.y();
        }

        public static C0879b B(b bVar) {
            return z().i(bVar);
        }

        public static b q() {
            return f56551i;
        }

        private void y() {
            this.f56555d = c.INV;
            this.f56556e = r.T();
            this.f56557f = 0;
        }

        public static C0879b z() {
            return C0879b.o();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public C0879b newBuilderForType() {
            return z();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public C0879b toBuilder() {
            return B(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public void a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.f56554c & 1) == 1) {
                codedOutputStream.S(1, this.f56555d.getNumber());
            }
            if ((this.f56554c & 2) == 2) {
                codedOutputStream.d0(2, this.f56556e);
            }
            if ((this.f56554c & 4) == 4) {
                codedOutputStream.a0(3, this.f56557f);
            }
            codedOutputStream.i0(this.f56553b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
        public kotlin.reflect.jvm.internal.impl.protobuf.q<b> getParserForType() {
            return f56552j;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public int getSerializedSize() {
            int i11 = this.f56559h;
            if (i11 != -1) {
                return i11;
            }
            int iH = (this.f56554c & 1) == 1 ? CodedOutputStream.h(1, this.f56555d.getNumber()) : 0;
            if ((this.f56554c & 2) == 2) {
                iH += CodedOutputStream.s(2, this.f56556e);
            }
            if ((this.f56554c & 4) == 4) {
                iH += CodedOutputStream.o(3, this.f56557f);
            }
            int size = iH + this.f56553b.size();
            this.f56559h = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
        public final boolean isInitialized() {
            byte b11 = this.f56558g;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            if (!v() || s().isInitialized()) {
                this.f56558g = (byte) 1;
                return true;
            }
            this.f56558g = (byte) 0;
            return false;
        }

        public c r() {
            return this.f56555d;
        }

        public r s() {
            return this.f56556e;
        }

        public int t() {
            return this.f56557f;
        }

        public boolean u() {
            return (this.f56554c & 1) == 1;
        }

        public boolean v() {
            return (this.f56554c & 2) == 2;
        }

        public boolean x() {
            return (this.f56554c & 4) == 4;
        }

        private b(h.b bVar) {
            super(bVar);
            this.f56558g = (byte) -1;
            this.f56559h = -1;
            this.f56553b = bVar.e();
        }

        private b(boolean z11) {
            this.f56558g = (byte) -1;
            this.f56559h = -1;
            this.f56553b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
        }

        private b(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            this.f56558g = (byte) -1;
            this.f56559h = -1;
            y();
            d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
            boolean z11 = false;
            while (!z11) {
                try {
                    try {
                        try {
                            int iK = eVar.K();
                            if (iK != 0) {
                                if (iK == 8) {
                                    int iN = eVar.n();
                                    c cVarA = c.a(iN);
                                    if (cVarA == null) {
                                        codedOutputStreamJ.o0(iK);
                                        codedOutputStreamJ.o0(iN);
                                    } else {
                                        this.f56554c |= 1;
                                        this.f56555d = cVarA;
                                    }
                                } else if (iK == 18) {
                                    c builder = (this.f56554c & 2) == 2 ? this.f56556e.toBuilder() : null;
                                    r rVar = (r) eVar.u(r.B, fVar);
                                    this.f56556e = rVar;
                                    if (builder != null) {
                                        builder.i(rVar);
                                        this.f56556e = builder.q();
                                    }
                                    this.f56554c |= 2;
                                } else if (iK != 24) {
                                    if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                                    }
                                } else {
                                    this.f56554c |= 4;
                                    this.f56557f = eVar.s();
                                }
                            }
                            z11 = true;
                        } catch (InvalidProtocolBufferException e11) {
                            throw e11.i(this);
                        }
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
                    }
                } catch (Throwable th2) {
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56553b = bVarP.s();
                        throw th3;
                    }
                    this.f56553b = bVarP.s();
                    g();
                    throw th2;
                }
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f56553b = bVarP.s();
                throw th4;
            }
            this.f56553b = bVarP.s();
            g();
        }

        /* JADX INFO: renamed from: o50.r$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class C0879b extends h.b<b, C0879b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f56560b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private c f56561c = c.INV;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private r f56562d = r.T();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f56563e;

            private C0879b() {
                p();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static C0879b o() {
                return new C0879b();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarM = m();
                if (bVarM.isInitialized()) {
                    return bVarM;
                }
                throw a.AbstractC0646a.c(bVarM);
            }

            public b m() {
                b bVar = new b(this);
                int i11 = this.f56560b;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                bVar.f56555d = this.f56561c;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                bVar.f56556e = this.f56562d;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                bVar.f56557f = this.f56563e;
                bVar.f56554c = i12;
                return bVar;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public C0879b d() {
                return o().i(m());
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public o50.r.b.C0879b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.q<o50.r$b> r1 = o50.r.b.f56552j     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    o50.r$b r3 = (o50.r.b) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                    o50.r$b r4 = (o50.r.b) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: o50.r.b.C0879b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.r$b$b");
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public C0879b i(b bVar) {
                if (bVar == b.q()) {
                    return this;
                }
                if (bVar.u()) {
                    t(bVar.r());
                }
                if (bVar.v()) {
                    s(bVar.s());
                }
                if (bVar.x()) {
                    u(bVar.t());
                }
                j(e().b(bVar.f56553b));
                return this;
            }

            public C0879b s(r rVar) {
                if ((this.f56560b & 2) != 2 || this.f56562d == r.T()) {
                    this.f56562d = rVar;
                } else {
                    this.f56562d = r.u0(this.f56562d).i(rVar).q();
                }
                this.f56560b |= 2;
                return this;
            }

            public C0879b t(c cVar) {
                cVar.getClass();
                this.f56560b |= 1;
                this.f56561c = cVar;
                return this;
            }

            public C0879b u(int i11) {
                this.f56560b |= 4;
                this.f56563e = i11;
                return this;
            }

            private void p() {
            }
        }
    }

    private r(h.c<r, ?> cVar) {
        super(cVar);
        this.f56549x = (byte) -1;
        this.f56550y = -1;
        this.f56533c = cVar.e();
    }

    private r(boolean z11) {
        this.f56549x = (byte) -1;
        this.f56550y = -1;
        this.f56533c = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private r(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        c builder;
        this.f56549x = (byte) -1;
        this.f56550y = -1;
        s0();
        d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
        CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
        boolean z11 = false;
        boolean z12 = false;
        while (!z11) {
            try {
                try {
                    try {
                        int iK = eVar.K();
                        switch (iK) {
                            case 0:
                                z11 = true;
                                break;
                            case 8:
                                this.f56534d |= 4096;
                                this.f56548r = eVar.s();
                                break;
                            case 18:
                                if (!z12) {
                                    this.f56535e = new ArrayList();
                                    z12 = true;
                                }
                                this.f56535e.add((b) eVar.u(b.f56552j, fVar));
                                break;
                            case 24:
                                this.f56534d |= 1;
                                this.f56536f = eVar.k();
                                break;
                            case 32:
                                this.f56534d |= 2;
                                this.f56537g = eVar.s();
                                break;
                            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 42 */:
                                builder = (this.f56534d & 4) == 4 ? this.f56538h.toBuilder() : null;
                                r rVar = (r) eVar.u(B, fVar);
                                this.f56538h = rVar;
                                if (builder != null) {
                                    builder.i(rVar);
                                    this.f56538h = builder.q();
                                }
                                this.f56534d |= 4;
                                break;
                            case R.styleable.AppCompatTheme_checkboxStyle /* 48 */:
                                this.f56534d |= 16;
                                this.f56540j = eVar.s();
                                break;
                            case R.styleable.AppCompatTheme_colorError /* 56 */:
                                this.f56534d |= 32;
                                this.f56541k = eVar.s();
                                break;
                            case 64:
                                this.f56534d |= 8;
                                this.f56539i = eVar.s();
                                break;
                            case R.styleable.AppCompatTheme_imageButtonStyle /* 72 */:
                                this.f56534d |= 64;
                                this.f56542l = eVar.s();
                                break;
                            case R.styleable.AppCompatTheme_listPreferredItemPaddingEnd /* 82 */:
                                builder = (this.f56534d & 256) == 256 ? this.f56544n.toBuilder() : null;
                                r rVar2 = (r) eVar.u(B, fVar);
                                this.f56544n = rVar2;
                                if (builder != null) {
                                    builder.i(rVar2);
                                    this.f56544n = builder.q();
                                }
                                this.f56534d |= 256;
                                break;
                            case R.styleable.AppCompatTheme_panelMenuListWidth /* 88 */:
                                this.f56534d |= 512;
                                this.f56545o = eVar.s();
                                break;
                            case R.styleable.AppCompatTheme_seekBarStyle /* 96 */:
                                this.f56534d |= 128;
                                this.f56543m = eVar.s();
                                break;
                            case 106:
                                builder = (this.f56534d & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) == 1024 ? this.f56546p.toBuilder() : null;
                                r rVar3 = (r) eVar.u(B, fVar);
                                this.f56546p = rVar3;
                                if (builder != null) {
                                    builder.i(rVar3);
                                    this.f56546p = builder.q();
                                }
                                this.f56534d |= WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
                                break;
                            case R.styleable.AppCompatTheme_toolbarNavigationButtonStyle /* 112 */:
                                this.f56534d |= 2048;
                                this.f56547q = eVar.s();
                                break;
                            default:
                                if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                                    z11 = true;
                                }
                                break;
                        }
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.i(this);
                    }
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
                }
            } catch (Throwable th2) {
                if (z12) {
                    this.f56535e = Collections.unmodifiableList(this.f56535e);
                }
                try {
                    codedOutputStreamJ.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56533c = bVarP.s();
                    throw th3;
                }
                this.f56533c = bVarP.s();
                g();
                throw th2;
            }
        }
        if (z12) {
            this.f56535e = Collections.unmodifiableList(this.f56535e);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56533c = bVarP.s();
            throw th4;
        }
        this.f56533c = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class c extends h.c<r, c> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56564d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f56566f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f56567g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f56569i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f56570j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f56571k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f56572l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f56573m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f56575o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f56577q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f56578r;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<b> f56565e = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private r f56568h = r.T();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private r f56574n = r.T();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private r f56576p = r.T();

        private c() {
            u();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c s() {
            return new c();
        }

        private void t() {
            if ((this.f56564d & 1) != 1) {
                this.f56565e = new ArrayList(this.f56565e);
                this.f56564d |= 1;
            }
        }

        public c B(int i11) {
            this.f56564d |= 4096;
            this.f56577q = i11;
            return this;
        }

        public c C(int i11) {
            this.f56564d |= 32;
            this.f56570j = i11;
            return this;
        }

        public c D(int i11) {
            this.f56564d |= 8192;
            this.f56578r = i11;
            return this;
        }

        public c E(int i11) {
            this.f56564d |= 4;
            this.f56567g = i11;
            return this;
        }

        public c F(int i11) {
            this.f56564d |= 16;
            this.f56569i = i11;
            return this;
        }

        public c G(boolean z11) {
            this.f56564d |= 2;
            this.f56566f = z11;
            return this;
        }

        public c H(int i11) {
            this.f56564d |= WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
            this.f56575o = i11;
            return this;
        }

        public c J(int i11) {
            this.f56564d |= 256;
            this.f56573m = i11;
            return this;
        }

        public c K(int i11) {
            this.f56564d |= 64;
            this.f56571k = i11;
            return this;
        }

        public c L(int i11) {
            this.f56564d |= 128;
            this.f56572l = i11;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public r build() {
            r rVarQ = q();
            if (rVarQ.isInitialized()) {
                return rVarQ;
            }
            throw a.AbstractC0646a.c(rVarQ);
        }

        public r q() {
            r rVar = new r(this);
            int i11 = this.f56564d;
            if ((i11 & 1) == 1) {
                this.f56565e = Collections.unmodifiableList(this.f56565e);
                this.f56564d &= -2;
            }
            rVar.f56535e = this.f56565e;
            int i12 = (i11 & 2) != 2 ? 0 : 1;
            rVar.f56536f = this.f56566f;
            if ((i11 & 4) == 4) {
                i12 |= 2;
            }
            rVar.f56537g = this.f56567g;
            if ((i11 & 8) == 8) {
                i12 |= 4;
            }
            rVar.f56538h = this.f56568h;
            if ((i11 & 16) == 16) {
                i12 |= 8;
            }
            rVar.f56539i = this.f56569i;
            if ((i11 & 32) == 32) {
                i12 |= 16;
            }
            rVar.f56540j = this.f56570j;
            if ((i11 & 64) == 64) {
                i12 |= 32;
            }
            rVar.f56541k = this.f56571k;
            if ((i11 & 128) == 128) {
                i12 |= 64;
            }
            rVar.f56542l = this.f56572l;
            if ((i11 & 256) == 256) {
                i12 |= 128;
            }
            rVar.f56543m = this.f56573m;
            if ((i11 & 512) == 512) {
                i12 |= 256;
            }
            rVar.f56544n = this.f56574n;
            if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) == 1024) {
                i12 |= 512;
            }
            rVar.f56545o = this.f56575o;
            if ((i11 & 2048) == 2048) {
                i12 |= WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
            }
            rVar.f56546p = this.f56576p;
            if ((i11 & 4096) == 4096) {
                i12 |= 2048;
            }
            rVar.f56547q = this.f56577q;
            if ((i11 & 8192) == 8192) {
                i12 |= 4096;
            }
            rVar.f56548r = this.f56578r;
            rVar.f56534d = i12;
            return rVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public c d() {
            return s().i(q());
        }

        public c v(r rVar) {
            if ((this.f56564d & 2048) != 2048 || this.f56576p == r.T()) {
                this.f56576p = rVar;
            } else {
                this.f56576p = r.u0(this.f56576p).i(rVar).q();
            }
            this.f56564d |= 2048;
            return this;
        }

        public c w(r rVar) {
            if ((this.f56564d & 8) != 8 || this.f56568h == r.T()) {
                this.f56568h = rVar;
            } else {
                this.f56568h = r.u0(this.f56568h).i(rVar).q();
            }
            this.f56564d |= 8;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.r.c b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.r> r1 = o50.r.B     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.r r3 = (o50.r) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.r r4 = (o50.r) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.r.c.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.r$c");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public c i(r rVar) {
            if (rVar == r.T()) {
                return this;
            }
            if (!rVar.f56535e.isEmpty()) {
                if (this.f56565e.isEmpty()) {
                    this.f56565e = rVar.f56535e;
                    this.f56564d &= -2;
                } else {
                    t();
                    this.f56565e.addAll(rVar.f56535e);
                }
            }
            if (rVar.m0()) {
                G(rVar.Z());
            }
            if (rVar.j0()) {
                E(rVar.W());
            }
            if (rVar.k0()) {
                w(rVar.X());
            }
            if (rVar.l0()) {
                F(rVar.Y());
            }
            if (rVar.h0()) {
                C(rVar.S());
            }
            if (rVar.q0()) {
                K(rVar.d0());
            }
            if (rVar.r0()) {
                L(rVar.e0());
            }
            if (rVar.p0()) {
                J(rVar.c0());
            }
            if (rVar.n0()) {
                z(rVar.a0());
            }
            if (rVar.o0()) {
                H(rVar.b0());
            }
            if (rVar.f0()) {
                v(rVar.N());
            }
            if (rVar.g0()) {
                B(rVar.O());
            }
            if (rVar.i0()) {
                D(rVar.V());
            }
            n(rVar);
            j(e().b(rVar.f56533c));
            return this;
        }

        public c z(r rVar) {
            if ((this.f56564d & 512) != 512 || this.f56574n == r.T()) {
                this.f56574n = rVar;
            } else {
                this.f56574n = r.u0(this.f56574n).i(rVar).q();
            }
            this.f56564d |= 512;
            return this;
        }

        private void u() {
        }
    }
}
