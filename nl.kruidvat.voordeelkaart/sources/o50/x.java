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
public final class x extends kotlin.reflect.jvm.internal.impl.protobuf.h implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final x f56679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<x> f56680g = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<w> f56682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f56683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56684e;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<x> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public x c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new x(eVar, fVar);
        }
    }

    static {
        x xVar = new x(true);
        f56679f = xVar;
        xVar.r();
    }

    public static x o() {
        return f56679f;
    }

    private void r() {
        this.f56682c = Collections.EMPTY_LIST;
    }

    public static b s() {
        return b.o();
    }

    public static b t(x xVar) {
        return s().i(xVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        for (int i11 = 0; i11 < this.f56682c.size(); i11++) {
            codedOutputStream.d0(1, this.f56682c.get(i11));
        }
        codedOutputStream.i0(this.f56681b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<x> getParserForType() {
        return f56680g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56684e;
        if (i11 != -1) {
            return i11;
        }
        int iS = 0;
        for (int i12 = 0; i12 < this.f56682c.size(); i12++) {
            iS += CodedOutputStream.s(1, this.f56682c.get(i12));
        }
        int size = iS + this.f56681b.size();
        this.f56684e = size;
        return size;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56683d;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        this.f56683d = (byte) 1;
        return true;
    }

    public int p() {
        return this.f56682c.size();
    }

    public List<w> q() {
        return this.f56682c;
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

    private x(h.b bVar) {
        super(bVar);
        this.f56683d = (byte) -1;
        this.f56684e = -1;
        this.f56681b = bVar.e();
    }

    private x(boolean z11) {
        this.f56683d = (byte) -1;
        this.f56684e = -1;
        this.f56681b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private x(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56683d = (byte) -1;
        this.f56684e = -1;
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
                                    this.f56682c = new ArrayList();
                                    z12 = true;
                                }
                                this.f56682c.add((w) eVar.u(w.f56661m, fVar));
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
                    this.f56682c = Collections.unmodifiableList(this.f56682c);
                }
                try {
                    codedOutputStreamJ.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56681b = bVarP.s();
                    throw th3;
                }
                this.f56681b = bVarP.s();
                g();
                throw th2;
            }
        }
        if (z12) {
            this.f56682c = Collections.unmodifiableList(this.f56682c);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56681b = bVarP.s();
            throw th4;
        }
        this.f56681b = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.b<x, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<w> f56686c = Collections.EMPTY_LIST;

        private b() {
            q();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b o() {
            return new b();
        }

        private void p() {
            if ((this.f56685b & 1) != 1) {
                this.f56686c = new ArrayList(this.f56686c);
                this.f56685b |= 1;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public x build() {
            x xVarM = m();
            if (xVarM.isInitialized()) {
                return xVarM;
            }
            throw a.AbstractC0646a.c(xVarM);
        }

        public x m() {
            x xVar = new x(this);
            if ((this.f56685b & 1) == 1) {
                this.f56686c = Collections.unmodifiableList(this.f56686c);
                this.f56685b &= -2;
            }
            xVar.f56682c = this.f56686c;
            return xVar;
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
        public o50.x.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.x> r1 = o50.x.f56680g     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.x r3 = (o50.x) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.x r4 = (o50.x) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.x.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.x$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public b i(x xVar) {
            if (xVar == x.o()) {
                return this;
            }
            if (!xVar.f56682c.isEmpty()) {
                if (this.f56686c.isEmpty()) {
                    this.f56686c = xVar.f56682c;
                    this.f56685b &= -2;
                } else {
                    p();
                    this.f56686c.addAll(xVar.f56682c);
                }
            }
            j(e().b(xVar.f56681b));
            return this;
        }

        private void q() {
        }
    }
}
