package o50;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.h;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends kotlin.reflect.jvm.internal.impl.protobuf.h implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final d f56317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<d> f56318i = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private kotlin.reflect.jvm.internal.impl.protobuf.d f56322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f56323f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56324g;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<d> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public d c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new d(eVar, fVar);
        }
    }

    static {
        d dVar = new d(true);
        f56317h = dVar;
        dVar.u();
    }

    public static d q() {
        return f56317h;
    }

    private void u() {
        this.f56321d = 0;
        this.f56322e = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    public static b v() {
        return b.o();
    }

    public static b x(d dVar) {
        return v().i(dVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        if ((this.f56320c & 1) == 1) {
            codedOutputStream.a0(1, this.f56321d);
        }
        if ((this.f56320c & 2) == 2) {
            codedOutputStream.O(2, this.f56322e);
        }
        codedOutputStream.i0(this.f56319b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<d> getParserForType() {
        return f56318i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56324g;
        if (i11 != -1) {
            return i11;
        }
        int iO = (this.f56320c & 1) == 1 ? CodedOutputStream.o(1, this.f56321d) : 0;
        if ((this.f56320c & 2) == 2) {
            iO += CodedOutputStream.d(2, this.f56322e);
        }
        int size = iO + this.f56319b.size();
        this.f56324g = size;
        return size;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56323f;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        if (!t()) {
            this.f56323f = (byte) 0;
            return false;
        }
        if (s()) {
            this.f56323f = (byte) 1;
            return true;
        }
        this.f56323f = (byte) 0;
        return false;
    }

    public kotlin.reflect.jvm.internal.impl.protobuf.d p() {
        return this.f56322e;
    }

    public int r() {
        return this.f56321d;
    }

    public boolean s() {
        return (this.f56320c & 2) == 2;
    }

    public boolean t() {
        return (this.f56320c & 1) == 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return v();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return x(this);
    }

    private d(h.b bVar) {
        super(bVar);
        this.f56323f = (byte) -1;
        this.f56324g = -1;
        this.f56319b = bVar.e();
    }

    private d(boolean z11) {
        this.f56323f = (byte) -1;
        this.f56324g = -1;
        this.f56319b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private d(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56323f = (byte) -1;
        this.f56324g = -1;
        u();
        d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
        CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
        boolean z11 = false;
        while (!z11) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 8) {
                            this.f56320c |= 1;
                            this.f56321d = eVar.s();
                        } else if (iK != 18) {
                            if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                            }
                        } else {
                            this.f56320c |= 2;
                            this.f56322e = eVar.l();
                        }
                    }
                    z11 = true;
                } catch (Throwable th2) {
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56319b = bVarP.s();
                        throw th3;
                    }
                    this.f56319b = bVarP.s();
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
            this.f56319b = bVarP.s();
            throw th4;
        }
        this.f56319b = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.b<d, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f56326c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private kotlin.reflect.jvm.internal.impl.protobuf.d f56327d = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;

        private b() {
            p();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b o() {
            return new b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public d build() {
            d dVarM = m();
            if (dVarM.isInitialized()) {
                return dVarM;
            }
            throw a.AbstractC0646a.c(dVarM);
        }

        public d m() {
            d dVar = new d(this);
            int i11 = this.f56325b;
            int i12 = (i11 & 1) != 1 ? 0 : 1;
            dVar.f56321d = this.f56326c;
            if ((i11 & 2) == 2) {
                i12 |= 2;
            }
            dVar.f56322e = this.f56327d;
            dVar.f56320c = i12;
            return dVar;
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
        public o50.d.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.d> r1 = o50.d.f56318i     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.d r3 = (o50.d) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.d r4 = (o50.d) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.d.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.d$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b i(d dVar) {
            if (dVar == d.q()) {
                return this;
            }
            if (dVar.t()) {
                t(dVar.r());
            }
            if (dVar.s()) {
                s(dVar.p());
            }
            j(e().b(dVar.f56319b));
            return this;
        }

        public b s(kotlin.reflect.jvm.internal.impl.protobuf.d dVar) {
            dVar.getClass();
            this.f56325b |= 2;
            this.f56327d = dVar;
            return this;
        }

        public b t(int i11) {
            this.f56325b |= 1;
            this.f56326c = i11;
            return this;
        }

        private void p() {
        }
    }
}
