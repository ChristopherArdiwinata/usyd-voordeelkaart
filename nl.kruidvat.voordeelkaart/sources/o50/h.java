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

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends h.d<h> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final h f56370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<h> f56371j = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<o50.b> f56375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f56376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f56377h;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<h> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public h c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new h(eVar, fVar);
        }
    }

    static {
        h hVar = new h(true);
        f56370i = hVar;
        hVar.I();
    }

    public static h E() {
        return f56370i;
    }

    private void I() {
        this.f56374e = 0;
        this.f56375f = Collections.EMPTY_LIST;
    }

    public static b J() {
        return b.s();
    }

    public static b K(h hVar) {
        return J().i(hVar);
    }

    public o50.b B(int i11) {
        return this.f56375f.get(i11);
    }

    public int C() {
        return this.f56375f.size();
    }

    public List<o50.b> D() {
        return this.f56375f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public h getDefaultInstanceForType() {
        return f56370i;
    }

    public int G() {
        return this.f56374e;
    }

    public boolean H() {
        return (this.f56373d & 1) == 1;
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
        h.d<MessageType>.a aVarS = s();
        if ((this.f56373d & 1) == 1) {
            codedOutputStream.a0(1, this.f56374e);
        }
        for (int i11 = 0; i11 < this.f56375f.size(); i11++) {
            codedOutputStream.d0(2, this.f56375f.get(i11));
        }
        aVarS.a(200, codedOutputStream);
        codedOutputStream.i0(this.f56372c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<h> getParserForType() {
        return f56371j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56377h;
        if (i11 != -1) {
            return i11;
        }
        int iO = (this.f56373d & 1) == 1 ? CodedOutputStream.o(1, this.f56374e) : 0;
        for (int i12 = 0; i12 < this.f56375f.size(); i12++) {
            iO += CodedOutputStream.s(2, this.f56375f.get(i12));
        }
        int iN = iO + n() + this.f56372c.size();
        this.f56377h = iN;
        return iN;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56376g;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < C(); i11++) {
            if (!B(i11).isInitialized()) {
                this.f56376g = (byte) 0;
                return false;
            }
        }
        if (m()) {
            this.f56376g = (byte) 1;
            return true;
        }
        this.f56376g = (byte) 0;
        return false;
    }

    private h(h.c<h, ?> cVar) {
        super(cVar);
        this.f56376g = (byte) -1;
        this.f56377h = -1;
        this.f56372c = cVar.e();
    }

    private h(boolean z11) {
        this.f56376g = (byte) -1;
        this.f56377h = -1;
        this.f56372c = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private h(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56376g = (byte) -1;
        this.f56377h = -1;
        I();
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
                            this.f56373d |= 1;
                            this.f56374e = eVar.s();
                        } else if (iK != 18) {
                            if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                            }
                        } else {
                            if ((c11 & 2) != 2) {
                                this.f56375f = new ArrayList();
                                c11 = 2;
                            }
                            this.f56375f.add((o50.b) eVar.u(o50.b.f56231i, fVar));
                        }
                    }
                    z11 = true;
                } catch (Throwable th2) {
                    if ((c11 & 2) == 2) {
                        this.f56375f = Collections.unmodifiableList(this.f56375f);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56372c = bVarP.s();
                        throw th3;
                    }
                    this.f56372c = bVarP.s();
                    g();
                    throw th2;
                }
            } catch (InvalidProtocolBufferException e11) {
                throw e11.i(this);
            } catch (IOException e12) {
                throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
            }
        }
        if ((c11 & 2) == 2) {
            this.f56375f = Collections.unmodifiableList(this.f56375f);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56372c = bVarP.s();
            throw th4;
        }
        this.f56372c = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<h, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56378d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56379e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<o50.b> f56380f = Collections.EMPTY_LIST;

        private b() {
            u();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b s() {
            return new b();
        }

        private void t() {
            if ((this.f56378d & 2) != 2) {
                this.f56380f = new ArrayList(this.f56380f);
                this.f56378d |= 2;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public h build() {
            h hVarQ = q();
            if (hVarQ.isInitialized()) {
                return hVarQ;
            }
            throw a.AbstractC0646a.c(hVarQ);
        }

        public h q() {
            h hVar = new h(this);
            int i11 = (this.f56378d & 1) != 1 ? 0 : 1;
            hVar.f56374e = this.f56379e;
            if ((this.f56378d & 2) == 2) {
                this.f56380f = Collections.unmodifiableList(this.f56380f);
                this.f56378d &= -3;
            }
            hVar.f56375f = this.f56380f;
            hVar.f56373d = i11;
            return hVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b d() {
            return s().i(q());
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.h.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.h> r1 = o50.h.f56371j     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.h r3 = (o50.h) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.h r4 = (o50.h) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.h.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.h$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public b i(h hVar) {
            if (hVar == h.E()) {
                return this;
            }
            if (hVar.H()) {
                x(hVar.G());
            }
            if (!hVar.f56375f.isEmpty()) {
                if (this.f56380f.isEmpty()) {
                    this.f56380f = hVar.f56375f;
                    this.f56378d &= -3;
                } else {
                    t();
                    this.f56380f.addAll(hVar.f56375f);
                }
            }
            n(hVar);
            j(e().b(hVar.f56372c));
            return this;
        }

        public b x(int i11) {
            this.f56378d |= 1;
            this.f56379e = i11;
            return this;
        }

        private void u() {
        }
    }
}
