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
import o50.b;
import o50.r;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends h.d<v> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final v f56637o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<v> f56638p = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f56642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r f56643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f56644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r f56645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f56646j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<o50.b> f56647k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b.C0873b.c f56648l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte f56649m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f56650n;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<v> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public v c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new v(eVar, fVar);
        }
    }

    static {
        v vVar = new v(true);
        f56637o = vVar;
        vVar.a0();
    }

    public static v L() {
        return f56637o;
    }

    private void a0() {
        this.f56641e = 0;
        this.f56642f = 0;
        this.f56643g = r.T();
        this.f56644h = 0;
        this.f56645i = r.T();
        this.f56646j = 0;
        this.f56647k = Collections.EMPTY_LIST;
        this.f56648l = b.C0873b.c.H();
    }

    public static b b0() {
        return b.s();
    }

    public static b c0(v vVar) {
        return b0().i(vVar);
    }

    public o50.b H(int i11) {
        return this.f56647k.get(i11);
    }

    public int I() {
        return this.f56647k.size();
    }

    public List<o50.b> J() {
        return this.f56647k;
    }

    public b.C0873b.c K() {
        return this.f56648l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public v getDefaultInstanceForType() {
        return f56637o;
    }

    public int N() {
        return this.f56641e;
    }

    public int O() {
        return this.f56642f;
    }

    public r P() {
        return this.f56643g;
    }

    public int Q() {
        return this.f56644h;
    }

    public r R() {
        return this.f56645i;
    }

    public int S() {
        return this.f56646j;
    }

    public boolean T() {
        return (this.f56640d & 64) == 64;
    }

    public boolean U() {
        return (this.f56640d & 1) == 1;
    }

    public boolean V() {
        return (this.f56640d & 2) == 2;
    }

    public boolean W() {
        return (this.f56640d & 4) == 4;
    }

    public boolean X() {
        return (this.f56640d & 8) == 8;
    }

    public boolean Y() {
        return (this.f56640d & 16) == 16;
    }

    public boolean Z() {
        return (this.f56640d & 32) == 32;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        h.d<MessageType>.a aVarS = s();
        if ((this.f56640d & 1) == 1) {
            codedOutputStream.a0(1, this.f56641e);
        }
        if ((this.f56640d & 2) == 2) {
            codedOutputStream.a0(2, this.f56642f);
        }
        if ((this.f56640d & 4) == 4) {
            codedOutputStream.d0(3, this.f56643g);
        }
        if ((this.f56640d & 16) == 16) {
            codedOutputStream.d0(4, this.f56645i);
        }
        if ((this.f56640d & 8) == 8) {
            codedOutputStream.a0(5, this.f56644h);
        }
        if ((this.f56640d & 32) == 32) {
            codedOutputStream.a0(6, this.f56646j);
        }
        for (int i11 = 0; i11 < this.f56647k.size(); i11++) {
            codedOutputStream.d0(7, this.f56647k.get(i11));
        }
        if ((this.f56640d & 64) == 64) {
            codedOutputStream.d0(8, this.f56648l);
        }
        aVarS.a(200, codedOutputStream);
        codedOutputStream.i0(this.f56639c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return b0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return c0(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<v> getParserForType() {
        return f56638p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56650n;
        if (i11 != -1) {
            return i11;
        }
        int iO = (this.f56640d & 1) == 1 ? CodedOutputStream.o(1, this.f56641e) : 0;
        if ((this.f56640d & 2) == 2) {
            iO += CodedOutputStream.o(2, this.f56642f);
        }
        if ((this.f56640d & 4) == 4) {
            iO += CodedOutputStream.s(3, this.f56643g);
        }
        if ((this.f56640d & 16) == 16) {
            iO += CodedOutputStream.s(4, this.f56645i);
        }
        if ((this.f56640d & 8) == 8) {
            iO += CodedOutputStream.o(5, this.f56644h);
        }
        if ((this.f56640d & 32) == 32) {
            iO += CodedOutputStream.o(6, this.f56646j);
        }
        for (int i12 = 0; i12 < this.f56647k.size(); i12++) {
            iO += CodedOutputStream.s(7, this.f56647k.get(i12));
        }
        if ((this.f56640d & 64) == 64) {
            iO += CodedOutputStream.s(8, this.f56648l);
        }
        int iN = iO + n() + this.f56639c.size();
        this.f56650n = iN;
        return iN;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56649m;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        if (!V()) {
            this.f56649m = (byte) 0;
            return false;
        }
        if (W() && !P().isInitialized()) {
            this.f56649m = (byte) 0;
            return false;
        }
        if (Y() && !R().isInitialized()) {
            this.f56649m = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < I(); i11++) {
            if (!H(i11).isInitialized()) {
                this.f56649m = (byte) 0;
                return false;
            }
        }
        if (T() && !K().isInitialized()) {
            this.f56649m = (byte) 0;
            return false;
        }
        if (m()) {
            this.f56649m = (byte) 1;
            return true;
        }
        this.f56649m = (byte) 0;
        return false;
    }

    private v(h.c<v, ?> cVar) {
        super(cVar);
        this.f56649m = (byte) -1;
        this.f56650n = -1;
        this.f56639c = cVar.e();
    }

    private v(boolean z11) {
        this.f56649m = (byte) -1;
        this.f56650n = -1;
        this.f56639c = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private v(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56649m = (byte) -1;
        this.f56650n = -1;
        a0();
        d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
        CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
        boolean z11 = false;
        char c11 = 0;
        while (!z11) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 8) {
                            this.f56640d |= 1;
                            this.f56641e = eVar.s();
                        } else if (iK != 16) {
                            if (iK == 26) {
                                r.c builder = (this.f56640d & 4) == 4 ? this.f56643g.toBuilder() : null;
                                r rVar = (r) eVar.u(r.B, fVar);
                                this.f56643g = rVar;
                                if (builder != null) {
                                    builder.i(rVar);
                                    this.f56643g = builder.q();
                                }
                                this.f56640d |= 4;
                            } else if (iK == 34) {
                                r.c builder2 = (this.f56640d & 16) == 16 ? this.f56645i.toBuilder() : null;
                                r rVar2 = (r) eVar.u(r.B, fVar);
                                this.f56645i = rVar2;
                                if (builder2 != null) {
                                    builder2.i(rVar2);
                                    this.f56645i = builder2.q();
                                }
                                this.f56640d |= 16;
                            } else if (iK == 40) {
                                this.f56640d |= 8;
                                this.f56644h = eVar.s();
                            } else if (iK == 48) {
                                this.f56640d |= 32;
                                this.f56646j = eVar.s();
                            } else if (iK == 58) {
                                int i11 = (c11 == true ? 1 : 0) & '@';
                                c11 = c11;
                                if (i11 != 64) {
                                    this.f56647k = new ArrayList();
                                    c11 = '@';
                                }
                                this.f56647k.add((o50.b) eVar.u(o50.b.f56231i, fVar));
                            } else if (iK != 66) {
                                if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                                }
                            } else {
                                b.C0873b.c.C0875b builder3 = (this.f56640d & 64) == 64 ? this.f56648l.toBuilder() : null;
                                b.C0873b.c cVar = (b.C0873b.c) eVar.u(b.C0873b.c.f56250r, fVar);
                                this.f56648l = cVar;
                                if (builder3 != null) {
                                    builder3.i(cVar);
                                    this.f56648l = builder3.m();
                                }
                                this.f56640d |= 64;
                            }
                        } else {
                            this.f56640d |= 2;
                            this.f56642f = eVar.s();
                        }
                    }
                    z11 = true;
                } catch (Throwable th2) {
                    if (((c11 == true ? 1 : 0) & '@') == 64) {
                        this.f56647k = Collections.unmodifiableList(this.f56647k);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56639c = bVarP.s();
                        throw th3;
                    }
                    this.f56639c = bVarP.s();
                    g();
                    throw th2;
                }
            } catch (InvalidProtocolBufferException e11) {
                throw e11.i(this);
            } catch (IOException e12) {
                throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
            }
        }
        if (((c11 == true ? 1 : 0) & '@') == 64) {
            this.f56647k = Collections.unmodifiableList(this.f56647k);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56639c = bVarP.s();
            throw th4;
        }
        this.f56639c = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<v, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56651d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56652e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f56653f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f56655h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f56657j;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private r f56654g = r.T();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private r f56656i = r.T();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private List<o50.b> f56658k = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private b.C0873b.c f56659l = b.C0873b.c.H();

        private b() {
            u();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b s() {
            return new b();
        }

        private void t() {
            if ((this.f56651d & 64) != 64) {
                this.f56658k = new ArrayList(this.f56658k);
                this.f56651d |= 64;
            }
        }

        public b B(int i11) {
            this.f56651d |= 1;
            this.f56652e = i11;
            return this;
        }

        public b C(int i11) {
            this.f56651d |= 2;
            this.f56653f = i11;
            return this;
        }

        public b D(int i11) {
            this.f56651d |= 8;
            this.f56655h = i11;
            return this;
        }

        public b E(int i11) {
            this.f56651d |= 32;
            this.f56657j = i11;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public v build() {
            v vVarQ = q();
            if (vVarQ.isInitialized()) {
                return vVarQ;
            }
            throw a.AbstractC0646a.c(vVarQ);
        }

        public v q() {
            v vVar = new v(this);
            int i11 = this.f56651d;
            int i12 = (i11 & 1) != 1 ? 0 : 1;
            vVar.f56641e = this.f56652e;
            if ((i11 & 2) == 2) {
                i12 |= 2;
            }
            vVar.f56642f = this.f56653f;
            if ((i11 & 4) == 4) {
                i12 |= 4;
            }
            vVar.f56643g = this.f56654g;
            if ((i11 & 8) == 8) {
                i12 |= 8;
            }
            vVar.f56644h = this.f56655h;
            if ((i11 & 16) == 16) {
                i12 |= 16;
            }
            vVar.f56645i = this.f56656i;
            if ((i11 & 32) == 32) {
                i12 |= 32;
            }
            vVar.f56646j = this.f56657j;
            if ((this.f56651d & 64) == 64) {
                this.f56658k = Collections.unmodifiableList(this.f56658k);
                this.f56651d &= -65;
            }
            vVar.f56647k = this.f56658k;
            if ((i11 & 128) == 128) {
                i12 |= 64;
            }
            vVar.f56648l = this.f56659l;
            vVar.f56640d = i12;
            return vVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b d() {
            return s().i(q());
        }

        public b v(b.C0873b.c cVar) {
            if ((this.f56651d & 128) != 128 || this.f56659l == b.C0873b.c.H()) {
                this.f56659l = cVar;
            } else {
                this.f56659l = b.C0873b.c.b0(this.f56659l).i(cVar).m();
            }
            this.f56651d |= 128;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.v.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.v> r1 = o50.v.f56638p     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.v r3 = (o50.v) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.v r4 = (o50.v) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.v.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.v$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public b i(v vVar) {
            if (vVar == v.L()) {
                return this;
            }
            if (vVar.U()) {
                B(vVar.N());
            }
            if (vVar.V()) {
                C(vVar.O());
            }
            if (vVar.W()) {
                y(vVar.P());
            }
            if (vVar.X()) {
                D(vVar.Q());
            }
            if (vVar.Y()) {
                z(vVar.R());
            }
            if (vVar.Z()) {
                E(vVar.S());
            }
            if (!vVar.f56647k.isEmpty()) {
                if (this.f56658k.isEmpty()) {
                    this.f56658k = vVar.f56647k;
                    this.f56651d &= -65;
                } else {
                    t();
                    this.f56658k.addAll(vVar.f56647k);
                }
            }
            if (vVar.T()) {
                v(vVar.K());
            }
            n(vVar);
            j(e().b(vVar.f56639c));
            return this;
        }

        public b y(r rVar) {
            if ((this.f56651d & 4) != 4 || this.f56654g == r.T()) {
                this.f56654g = rVar;
            } else {
                this.f56654g = r.u0(this.f56654g).i(rVar).q();
            }
            this.f56651d |= 4;
            return this;
        }

        public b z(r rVar) {
            if ((this.f56651d & 16) != 16 || this.f56656i == r.T()) {
                this.f56656i = rVar;
            } else {
                this.f56656i = r.u0(this.f56656i).i(rVar).q();
            }
            this.f56651d |= 16;
            return this;
        }

        private void u() {
        }
    }
}
