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
public final class u extends kotlin.reflect.jvm.internal.impl.protobuf.h implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final u f56626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<u> f56627i = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<r> f56630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f56632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f56633g;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<u> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public u c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new u(eVar, fVar);
        }
    }

    static {
        u uVar = new u(true);
        f56626h = uVar;
        uVar.x();
    }

    public static u q() {
        return f56626h;
    }

    private void x() {
        this.f56630d = Collections.EMPTY_LIST;
        this.f56631e = -1;
    }

    public static b y() {
        return b.o();
    }

    public static b z(u uVar) {
        return y().i(uVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return y();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return z(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        for (int i11 = 0; i11 < this.f56630d.size(); i11++) {
            codedOutputStream.d0(1, this.f56630d.get(i11));
        }
        if ((this.f56629c & 1) == 1) {
            codedOutputStream.a0(2, this.f56631e);
        }
        codedOutputStream.i0(this.f56628b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<u> getParserForType() {
        return f56627i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56633g;
        if (i11 != -1) {
            return i11;
        }
        int iO = 0;
        for (int i12 = 0; i12 < this.f56630d.size(); i12++) {
            iO += CodedOutputStream.s(1, this.f56630d.get(i12));
        }
        if ((this.f56629c & 1) == 1) {
            iO += CodedOutputStream.o(2, this.f56631e);
        }
        int size = iO + this.f56628b.size();
        this.f56633g = size;
        return size;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56632f;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < t(); i11++) {
            if (!s(i11).isInitialized()) {
                this.f56632f = (byte) 0;
                return false;
            }
        }
        this.f56632f = (byte) 1;
        return true;
    }

    public int r() {
        return this.f56631e;
    }

    public r s(int i11) {
        return this.f56630d.get(i11);
    }

    public int t() {
        return this.f56630d.size();
    }

    public List<r> u() {
        return this.f56630d;
    }

    public boolean v() {
        return (this.f56629c & 1) == 1;
    }

    private u(h.b bVar) {
        super(bVar);
        this.f56632f = (byte) -1;
        this.f56633g = -1;
        this.f56628b = bVar.e();
    }

    private u(boolean z11) {
        this.f56632f = (byte) -1;
        this.f56633g = -1;
        this.f56628b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private u(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56632f = (byte) -1;
        this.f56633g = -1;
        x();
        d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
        CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
        boolean z11 = false;
        boolean z12 = false;
        while (!z11) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 10) {
                            if (!z12) {
                                this.f56630d = new ArrayList();
                                z12 = true;
                            }
                            this.f56630d.add((r) eVar.u(r.B, fVar));
                        } else if (iK != 16) {
                            if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                            }
                        } else {
                            this.f56629c |= 1;
                            this.f56631e = eVar.s();
                        }
                    }
                    z11 = true;
                } catch (Throwable th2) {
                    if (z12) {
                        this.f56630d = Collections.unmodifiableList(this.f56630d);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56628b = bVarP.s();
                        throw th3;
                    }
                    this.f56628b = bVarP.s();
                    g();
                    throw th2;
                }
            } catch (InvalidProtocolBufferException e11) {
                throw e11.i(this);
            } catch (IOException e12) {
                throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
            }
        }
        if (z12) {
            this.f56630d = Collections.unmodifiableList(this.f56630d);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56628b = bVarP.s();
            throw th4;
        }
        this.f56628b = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.b<u, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<r> f56635c = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56636d = -1;

        private b() {
            q();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b o() {
            return new b();
        }

        private void p() {
            if ((this.f56634b & 1) != 1) {
                this.f56635c = new ArrayList(this.f56635c);
                this.f56634b |= 1;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public u build() {
            u uVarM = m();
            if (uVarM.isInitialized()) {
                return uVarM;
            }
            throw a.AbstractC0646a.c(uVarM);
        }

        public u m() {
            u uVar = new u(this);
            int i11 = this.f56634b;
            if ((i11 & 1) == 1) {
                this.f56635c = Collections.unmodifiableList(this.f56635c);
                this.f56634b &= -2;
            }
            uVar.f56630d = this.f56635c;
            int i12 = (i11 & 2) != 2 ? 0 : 1;
            uVar.f56631e = this.f56636d;
            uVar.f56629c = i12;
            return uVar;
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
        public o50.u.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.u> r1 = o50.u.f56627i     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.u r3 = (o50.u) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.u r4 = (o50.u) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.u.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.u$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public b i(u uVar) {
            if (uVar == u.q()) {
                return this;
            }
            if (!uVar.f56630d.isEmpty()) {
                if (this.f56635c.isEmpty()) {
                    this.f56635c = uVar.f56630d;
                    this.f56634b &= -2;
                } else {
                    p();
                    this.f56635c.addAll(uVar.f56630d);
                }
            }
            if (uVar.v()) {
                t(uVar.r());
            }
            j(e().b(uVar.f56628b));
            return this;
        }

        public b t(int i11) {
            this.f56634b |= 2;
            this.f56636d = i11;
            return this;
        }

        private void q() {
        }
    }
}
