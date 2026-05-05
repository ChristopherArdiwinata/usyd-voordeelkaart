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
public final class f extends kotlin.reflect.jvm.internal.impl.protobuf.h implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f56345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<f> f56346g = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<g> f56348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f56349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56350e;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<f> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public f c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new f(eVar, fVar);
        }
    }

    static {
        f fVar = new f(true);
        f56345f = fVar;
        fVar.s();
    }

    public static f o() {
        return f56345f;
    }

    private void s() {
        this.f56348c = Collections.EMPTY_LIST;
    }

    public static b t() {
        return b.o();
    }

    public static b u(f fVar) {
        return t().i(fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        for (int i11 = 0; i11 < this.f56348c.size(); i11++) {
            codedOutputStream.d0(1, this.f56348c.get(i11));
        }
        codedOutputStream.i0(this.f56347b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<f> getParserForType() {
        return f56346g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56350e;
        if (i11 != -1) {
            return i11;
        }
        int iS = 0;
        for (int i12 = 0; i12 < this.f56348c.size(); i12++) {
            iS += CodedOutputStream.s(1, this.f56348c.get(i12));
        }
        int size = iS + this.f56347b.size();
        this.f56350e = size;
        return size;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56349d;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < q(); i11++) {
            if (!p(i11).isInitialized()) {
                this.f56349d = (byte) 0;
                return false;
            }
        }
        this.f56349d = (byte) 1;
        return true;
    }

    public g p(int i11) {
        return this.f56348c.get(i11);
    }

    public int q() {
        return this.f56348c.size();
    }

    public List<g> r() {
        return this.f56348c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return t();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return u(this);
    }

    private f(h.b bVar) {
        super(bVar);
        this.f56349d = (byte) -1;
        this.f56350e = -1;
        this.f56347b = bVar.e();
    }

    private f(boolean z11) {
        this.f56349d = (byte) -1;
        this.f56350e = -1;
        this.f56347b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private f(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56349d = (byte) -1;
        this.f56350e = -1;
        s();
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
                                    this.f56348c = new ArrayList();
                                    z12 = true;
                                }
                                this.f56348c.add((g) eVar.u(g.f56354l, fVar));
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
                    this.f56348c = Collections.unmodifiableList(this.f56348c);
                }
                try {
                    codedOutputStreamJ.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56347b = bVarP.s();
                    throw th3;
                }
                this.f56347b = bVarP.s();
                g();
                throw th2;
            }
        }
        if (z12) {
            this.f56348c = Collections.unmodifiableList(this.f56348c);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56347b = bVarP.s();
            throw th4;
        }
        this.f56347b = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.b<f, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<g> f56352c = Collections.EMPTY_LIST;

        private b() {
            q();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b o() {
            return new b();
        }

        private void p() {
            if ((this.f56351b & 1) != 1) {
                this.f56352c = new ArrayList(this.f56352c);
                this.f56351b |= 1;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public f build() {
            f fVarM = m();
            if (fVarM.isInitialized()) {
                return fVarM;
            }
            throw a.AbstractC0646a.c(fVarM);
        }

        public f m() {
            f fVar = new f(this);
            if ((this.f56351b & 1) == 1) {
                this.f56352c = Collections.unmodifiableList(this.f56352c);
                this.f56351b &= -2;
            }
            fVar.f56348c = this.f56352c;
            return fVar;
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
        public o50.f.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.f> r1 = o50.f.f56346g     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.f r3 = (o50.f) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.f r4 = (o50.f) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.f.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.f$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public b i(f fVar) {
            if (fVar == f.o()) {
                return this;
            }
            if (!fVar.f56348c.isEmpty()) {
                if (this.f56352c.isEmpty()) {
                    this.f56352c = fVar.f56348c;
                    this.f56351b &= -2;
                } else {
                    p();
                    this.f56352c.addAll(fVar.f56348c);
                }
            }
            j(e().b(fVar.f56347b));
            return this;
        }

        private void q() {
        }
    }
}
