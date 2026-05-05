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
public final class p extends kotlin.reflect.jvm.internal.impl.protobuf.h implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final p f56504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<p> f56505g = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<c> f56507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f56508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56509e;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<p> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public p c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new p(eVar, fVar);
        }
    }

    static {
        p pVar = new p(true);
        f56504f = pVar;
        pVar.r();
    }

    public static p o() {
        return f56504f;
    }

    private void r() {
        this.f56507c = Collections.EMPTY_LIST;
    }

    public static b s() {
        return b.o();
    }

    public static b t(p pVar) {
        return s().i(pVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        for (int i11 = 0; i11 < this.f56507c.size(); i11++) {
            codedOutputStream.d0(1, this.f56507c.get(i11));
        }
        codedOutputStream.i0(this.f56506b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<p> getParserForType() {
        return f56505g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56509e;
        if (i11 != -1) {
            return i11;
        }
        int iS = 0;
        for (int i12 = 0; i12 < this.f56507c.size(); i12++) {
            iS += CodedOutputStream.s(1, this.f56507c.get(i12));
        }
        int size = iS + this.f56506b.size();
        this.f56509e = size;
        return size;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56508d;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < q(); i11++) {
            if (!p(i11).isInitialized()) {
                this.f56508d = (byte) 0;
                return false;
            }
        }
        this.f56508d = (byte) 1;
        return true;
    }

    public c p(int i11) {
        return this.f56507c.get(i11);
    }

    public int q() {
        return this.f56507c.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return s();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return t(this);
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class c extends kotlin.reflect.jvm.internal.impl.protobuf.h implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final c f56512i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static kotlin.reflect.jvm.internal.impl.protobuf.q<c> f56513j = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kotlin.reflect.jvm.internal.impl.protobuf.d f56514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f56515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56517e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private EnumC0878c f56518f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte f56519g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f56520h;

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

        /* JADX INFO: renamed from: o50.p$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoBuf.java */
        public enum EnumC0878c implements i.a {
            CLASS(0, 0),
            PACKAGE(1, 1),
            LOCAL(2, 2);

            private static i.b<EnumC0878c> internalValueMap = new a();
            private final int value;

            /* JADX INFO: renamed from: o50.p$c$c$a */
            /* JADX INFO: compiled from: ProtoBuf.java */
            static class a implements i.b<EnumC0878c> {
                a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public EnumC0878c findValueByNumber(int i11) {
                    return EnumC0878c.a(i11);
                }
            }

            EnumC0878c(int i11, int i12) {
                this.value = i12;
            }

            public static EnumC0878c a(int i11) {
                if (i11 == 0) {
                    return CLASS;
                }
                if (i11 == 1) {
                    return PACKAGE;
                }
                if (i11 != 2) {
                    return null;
                }
                return LOCAL;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
            public final int getNumber() {
                return this.value;
            }
        }

        static {
            c cVar = new c(true);
            f56512i = cVar;
            cVar.y();
        }

        public static b B(c cVar) {
            return z().i(cVar);
        }

        public static c q() {
            return f56512i;
        }

        private void y() {
            this.f56516d = -1;
            this.f56517e = 0;
            this.f56518f = EnumC0878c.PACKAGE;
        }

        public static b z() {
            return b.o();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return z();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return B(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public void a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.f56515c & 1) == 1) {
                codedOutputStream.a0(1, this.f56516d);
            }
            if ((this.f56515c & 2) == 2) {
                codedOutputStream.a0(2, this.f56517e);
            }
            if ((this.f56515c & 4) == 4) {
                codedOutputStream.S(3, this.f56518f.getNumber());
            }
            codedOutputStream.i0(this.f56514b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
        public kotlin.reflect.jvm.internal.impl.protobuf.q<c> getParserForType() {
            return f56513j;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public int getSerializedSize() {
            int i11 = this.f56520h;
            if (i11 != -1) {
                return i11;
            }
            int iO = (this.f56515c & 1) == 1 ? CodedOutputStream.o(1, this.f56516d) : 0;
            if ((this.f56515c & 2) == 2) {
                iO += CodedOutputStream.o(2, this.f56517e);
            }
            if ((this.f56515c & 4) == 4) {
                iO += CodedOutputStream.h(3, this.f56518f.getNumber());
            }
            int size = iO + this.f56514b.size();
            this.f56520h = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
        public final boolean isInitialized() {
            byte b11 = this.f56519g;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            if (x()) {
                this.f56519g = (byte) 1;
                return true;
            }
            this.f56519g = (byte) 0;
            return false;
        }

        public EnumC0878c r() {
            return this.f56518f;
        }

        public int s() {
            return this.f56516d;
        }

        public int t() {
            return this.f56517e;
        }

        public boolean u() {
            return (this.f56515c & 4) == 4;
        }

        public boolean v() {
            return (this.f56515c & 1) == 1;
        }

        public boolean x() {
            return (this.f56515c & 2) == 2;
        }

        private c(h.b bVar) {
            super(bVar);
            this.f56519g = (byte) -1;
            this.f56520h = -1;
            this.f56514b = bVar.e();
        }

        private c(boolean z11) {
            this.f56519g = (byte) -1;
            this.f56520h = -1;
            this.f56514b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
        }

        private c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            this.f56519g = (byte) -1;
            this.f56520h = -1;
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
                                    this.f56515c |= 1;
                                    this.f56516d = eVar.s();
                                } else if (iK == 16) {
                                    this.f56515c |= 2;
                                    this.f56517e = eVar.s();
                                } else if (iK != 24) {
                                    if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                                    }
                                } else {
                                    int iN = eVar.n();
                                    EnumC0878c enumC0878cA = EnumC0878c.a(iN);
                                    if (enumC0878cA == null) {
                                        codedOutputStreamJ.o0(iK);
                                        codedOutputStreamJ.o0(iN);
                                    } else {
                                        this.f56515c |= 4;
                                        this.f56518f = enumC0878cA;
                                    }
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
                        this.f56514b = bVarP.s();
                        throw th3;
                    }
                    this.f56514b = bVarP.s();
                    g();
                    throw th2;
                }
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f56514b = bVarP.s();
                throw th4;
            }
            this.f56514b = bVarP.s();
            g();
        }

        /* JADX INFO: compiled from: ProtoBuf.java */
        public static final class b extends h.b<c, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f56521b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f56523d;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f56522c = -1;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private EnumC0878c f56524e = EnumC0878c.PACKAGE;

            private b() {
                p();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b o() {
                return new b();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public c build() {
                c cVarM = m();
                if (cVarM.isInitialized()) {
                    return cVarM;
                }
                throw a.AbstractC0646a.c(cVarM);
            }

            public c m() {
                c cVar = new c(this);
                int i11 = this.f56521b;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                cVar.f56516d = this.f56522c;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                cVar.f56517e = this.f56523d;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                cVar.f56518f = this.f56524e;
                cVar.f56515c = i12;
                return cVar;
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
            public o50.p.c.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.q<o50.p$c> r1 = o50.p.c.f56513j     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    o50.p$c r3 = (o50.p.c) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                    o50.p$c r4 = (o50.p.c) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: o50.p.c.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.p$c$b");
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public b i(c cVar) {
                if (cVar == c.q()) {
                    return this;
                }
                if (cVar.v()) {
                    t(cVar.s());
                }
                if (cVar.x()) {
                    u(cVar.t());
                }
                if (cVar.u()) {
                    s(cVar.r());
                }
                j(e().b(cVar.f56514b));
                return this;
            }

            public b s(EnumC0878c enumC0878c) {
                enumC0878c.getClass();
                this.f56521b |= 4;
                this.f56524e = enumC0878c;
                return this;
            }

            public b t(int i11) {
                this.f56521b |= 1;
                this.f56522c = i11;
                return this;
            }

            public b u(int i11) {
                this.f56521b |= 2;
                this.f56523d = i11;
                return this;
            }

            private void p() {
            }
        }
    }

    private p(h.b bVar) {
        super(bVar);
        this.f56508d = (byte) -1;
        this.f56509e = -1;
        this.f56506b = bVar.e();
    }

    private p(boolean z11) {
        this.f56508d = (byte) -1;
        this.f56509e = -1;
        this.f56506b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private p(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56508d = (byte) -1;
        this.f56509e = -1;
        r();
        d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
        CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
        boolean z11 = false;
        boolean z12 = false;
        while (!z11) {
            try {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK != 10) {
                                if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                                }
                            } else {
                                if (!z12) {
                                    this.f56507c = new ArrayList();
                                    z12 = true;
                                }
                                this.f56507c.add((c) eVar.u(c.f56513j, fVar));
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
                if (z12) {
                    this.f56507c = Collections.unmodifiableList(this.f56507c);
                }
                try {
                    codedOutputStreamJ.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56506b = bVarP.s();
                    throw th3;
                }
                this.f56506b = bVarP.s();
                g();
                throw th2;
            }
        }
        if (z12) {
            this.f56507c = Collections.unmodifiableList(this.f56507c);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56506b = bVarP.s();
            throw th4;
        }
        this.f56506b = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.b<p, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<c> f56511c = Collections.EMPTY_LIST;

        private b() {
            q();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b o() {
            return new b();
        }

        private void p() {
            if ((this.f56510b & 1) != 1) {
                this.f56511c = new ArrayList(this.f56511c);
                this.f56510b |= 1;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public p build() {
            p pVarM = m();
            if (pVarM.isInitialized()) {
                return pVarM;
            }
            throw a.AbstractC0646a.c(pVarM);
        }

        public p m() {
            p pVar = new p(this);
            if ((this.f56510b & 1) == 1) {
                this.f56511c = Collections.unmodifiableList(this.f56511c);
                this.f56510b &= -2;
            }
            pVar.f56507c = this.f56511c;
            return pVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b d() {
            return o().i(m());
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.p.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.p> r1 = o50.p.f56505g     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.p r3 = (o50.p) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.p r4 = (o50.p) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.p.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.p$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public b i(p pVar) {
            if (pVar == p.o()) {
                return this;
            }
            if (!pVar.f56507c.isEmpty()) {
                if (this.f56511c.isEmpty()) {
                    this.f56511c = pVar.f56507c;
                    this.f56510b &= -2;
                } else {
                    p();
                    this.f56511c.addAll(pVar.f56507c);
                }
            }
            j(e().b(pVar.f56506b));
            return this;
        }

        private void q() {
        }
    }
}
