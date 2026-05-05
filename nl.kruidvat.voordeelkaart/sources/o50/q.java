package o50;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.h;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends kotlin.reflect.jvm.internal.impl.protobuf.h implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final q f56525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<q> f56526g = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private kotlin.reflect.jvm.internal.impl.protobuf.m f56528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f56529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56530e;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<q> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public q c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new q(eVar, fVar);
        }
    }

    static {
        q qVar = new q(true);
        f56525f = qVar;
        qVar.r();
    }

    public static q o() {
        return f56525f;
    }

    private void r() {
        this.f56528c = kotlin.reflect.jvm.internal.impl.protobuf.l.f45215b;
    }

    public static b s() {
        return b.o();
    }

    public static b t(q qVar) {
        return s().i(qVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        for (int i11 = 0; i11 < this.f56528c.size(); i11++) {
            codedOutputStream.O(1, this.f56528c.getByteString(i11));
        }
        codedOutputStream.i0(this.f56527b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<q> getParserForType() {
        return f56526g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56530e;
        if (i11 != -1) {
            return i11;
        }
        int iE = 0;
        for (int i12 = 0; i12 < this.f56528c.size(); i12++) {
            iE += CodedOutputStream.e(this.f56528c.getByteString(i12));
        }
        int size = iE + q().size() + this.f56527b.size();
        this.f56530e = size;
        return size;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56529d;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        this.f56529d = (byte) 1;
        return true;
    }

    public String p(int i11) {
        return this.f56528c.get(i11);
    }

    public kotlin.reflect.jvm.internal.impl.protobuf.r q() {
        return this.f56528c;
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

    private q(h.b bVar) {
        super(bVar);
        this.f56529d = (byte) -1;
        this.f56530e = -1;
        this.f56527b = bVar.e();
    }

    private q(boolean z11) {
        this.f56529d = (byte) -1;
        this.f56530e = -1;
        this.f56527b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private q(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56529d = (byte) -1;
        this.f56530e = -1;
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
                                kotlin.reflect.jvm.internal.impl.protobuf.d dVarL = eVar.l();
                                if (!z12) {
                                    this.f56528c = new kotlin.reflect.jvm.internal.impl.protobuf.l();
                                    z12 = true;
                                }
                                this.f56528c.n0(dVarL);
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
                    this.f56528c = this.f56528c.getUnmodifiableView();
                }
                try {
                    codedOutputStreamJ.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56527b = bVarP.s();
                    throw th3;
                }
                this.f56527b = bVarP.s();
                g();
                throw th2;
            }
        }
        if (z12) {
            this.f56528c = this.f56528c.getUnmodifiableView();
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56527b = bVarP.s();
            throw th4;
        }
        this.f56527b = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.b<q, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private kotlin.reflect.jvm.internal.impl.protobuf.m f56532c = kotlin.reflect.jvm.internal.impl.protobuf.l.f45215b;

        private b() {
            q();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b o() {
            return new b();
        }

        private void p() {
            if ((this.f56531b & 1) != 1) {
                this.f56532c = new kotlin.reflect.jvm.internal.impl.protobuf.l(this.f56532c);
                this.f56531b |= 1;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public q build() {
            q qVarM = m();
            if (qVarM.isInitialized()) {
                return qVarM;
            }
            throw a.AbstractC0646a.c(qVarM);
        }

        public q m() {
            q qVar = new q(this);
            if ((this.f56531b & 1) == 1) {
                this.f56532c = this.f56532c.getUnmodifiableView();
                this.f56531b &= -2;
            }
            qVar.f56528c = this.f56532c;
            return qVar;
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
        public o50.q.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.q> r1 = o50.q.f56526g     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.q r3 = (o50.q) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.q r4 = (o50.q) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.q.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.q$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public b i(q qVar) {
            if (qVar == q.o()) {
                return this;
            }
            if (!qVar.f56528c.isEmpty()) {
                if (this.f56532c.isEmpty()) {
                    this.f56532c = qVar.f56528c;
                    this.f56531b &= -2;
                } else {
                    p();
                    this.f56532c.addAll(qVar.f56528c);
                }
            }
            j(e().b(qVar.f56527b));
            return this;
        }

        private void q() {
        }
    }
}
