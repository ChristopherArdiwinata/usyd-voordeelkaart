package o50;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import o50.m;
import o50.p;
import o50.q;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends h.d<n> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final n f56454k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<n> f56455l = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q f56458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p f56459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private m f56460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<c> f56461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f56462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f56463j;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<n> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public n c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new n(eVar, fVar);
        }
    }

    static {
        n nVar = new n(true);
        f56454k = nVar;
        nVar.O();
    }

    public static n G() {
        return f56454k;
    }

    private void O() {
        this.f56458e = q.o();
        this.f56459f = p.o();
        this.f56460g = m.G();
        this.f56461h = Collections.EMPTY_LIST;
    }

    public static b P() {
        return b.s();
    }

    public static b Q(n nVar) {
        return P().i(nVar);
    }

    public static n S(InputStream inputStream, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws IOException {
        return f56455l.a(inputStream, fVar);
    }

    public c D(int i11) {
        return this.f56461h.get(i11);
    }

    public int E() {
        return this.f56461h.size();
    }

    public List<c> F() {
        return this.f56461h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public n getDefaultInstanceForType() {
        return f56454k;
    }

    public m I() {
        return this.f56460g;
    }

    public p J() {
        return this.f56459f;
    }

    public q K() {
        return this.f56458e;
    }

    public boolean L() {
        return (this.f56457d & 4) == 4;
    }

    public boolean M() {
        return (this.f56457d & 2) == 2;
    }

    public boolean N() {
        return (this.f56457d & 1) == 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return P();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return Q(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        h.d<MessageType>.a aVarS = s();
        if ((this.f56457d & 1) == 1) {
            codedOutputStream.d0(1, this.f56458e);
        }
        if ((this.f56457d & 2) == 2) {
            codedOutputStream.d0(2, this.f56459f);
        }
        if ((this.f56457d & 4) == 4) {
            codedOutputStream.d0(3, this.f56460g);
        }
        for (int i11 = 0; i11 < this.f56461h.size(); i11++) {
            codedOutputStream.d0(4, this.f56461h.get(i11));
        }
        aVarS.a(200, codedOutputStream);
        codedOutputStream.i0(this.f56456c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<n> getParserForType() {
        return f56455l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56463j;
        if (i11 != -1) {
            return i11;
        }
        int iS = (this.f56457d & 1) == 1 ? CodedOutputStream.s(1, this.f56458e) : 0;
        if ((this.f56457d & 2) == 2) {
            iS += CodedOutputStream.s(2, this.f56459f);
        }
        if ((this.f56457d & 4) == 4) {
            iS += CodedOutputStream.s(3, this.f56460g);
        }
        for (int i12 = 0; i12 < this.f56461h.size(); i12++) {
            iS += CodedOutputStream.s(4, this.f56461h.get(i12));
        }
        int iN = iS + n() + this.f56456c.size();
        this.f56463j = iN;
        return iN;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56462i;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        if (M() && !J().isInitialized()) {
            this.f56462i = (byte) 0;
            return false;
        }
        if (L() && !I().isInitialized()) {
            this.f56462i = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < E(); i11++) {
            if (!D(i11).isInitialized()) {
                this.f56462i = (byte) 0;
                return false;
            }
        }
        if (m()) {
            this.f56462i = (byte) 1;
            return true;
        }
        this.f56462i = (byte) 0;
        return false;
    }

    private n(h.c<n, ?> cVar) {
        super(cVar);
        this.f56462i = (byte) -1;
        this.f56463j = -1;
        this.f56456c = cVar.e();
    }

    private n(boolean z11) {
        this.f56462i = (byte) -1;
        this.f56463j = -1;
        this.f56456c = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private n(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56462i = (byte) -1;
        this.f56463j = -1;
        O();
        d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
        CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
        boolean z11 = false;
        char c11 = 0;
        while (!z11) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 10) {
                            q.b bVarV = (this.f56457d & 1) == 1 ? this.f56458e.toBuilder() : null;
                            q qVar = (q) eVar.u(q.f56526g, fVar);
                            this.f56458e = qVar;
                            if (bVarV != null) {
                                bVarV.i(qVar);
                                this.f56458e = bVarV.m();
                            }
                            this.f56457d |= 1;
                        } else if (iK == 18) {
                            p.b bVarV2 = (this.f56457d & 2) == 2 ? this.f56459f.toBuilder() : null;
                            p pVar = (p) eVar.u(p.f56505g, fVar);
                            this.f56459f = pVar;
                            if (bVarV2 != null) {
                                bVarV2.i(pVar);
                                this.f56459f = bVarV2.m();
                            }
                            this.f56457d |= 2;
                        } else if (iK == 26) {
                            m.b builder = (this.f56457d & 4) == 4 ? this.f56460g.toBuilder() : null;
                            m mVar = (m) eVar.u(m.f56438m, fVar);
                            this.f56460g = mVar;
                            if (builder != null) {
                                builder.i(mVar);
                                this.f56460g = builder.q();
                            }
                            this.f56457d |= 4;
                        } else if (iK != 34) {
                            if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                            }
                        } else {
                            int i11 = (c11 == true ? 1 : 0) & '\b';
                            c11 = c11;
                            if (i11 != 8) {
                                this.f56461h = new ArrayList();
                                c11 = '\b';
                            }
                            this.f56461h.add((c) eVar.u(c.f56281d1, fVar));
                        }
                    }
                    z11 = true;
                } catch (Throwable th2) {
                    if (((c11 == true ? 1 : 0) & '\b') == 8) {
                        this.f56461h = Collections.unmodifiableList(this.f56461h);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56456c = bVarP.s();
                        throw th3;
                    }
                    this.f56456c = bVarP.s();
                    g();
                    throw th2;
                }
            } catch (InvalidProtocolBufferException e11) {
                throw e11.i(this);
            } catch (IOException e12) {
                throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
            }
        }
        if (((c11 == true ? 1 : 0) & '\b') == 8) {
            this.f56461h = Collections.unmodifiableList(this.f56461h);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56456c = bVarP.s();
            throw th4;
        }
        this.f56456c = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<n, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56464d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private q f56465e = q.o();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private p f56466f = p.o();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private m f56467g = m.G();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List<c> f56468h = Collections.EMPTY_LIST;

        private b() {
            u();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b s() {
            return new b();
        }

        private void t() {
            if ((this.f56464d & 8) != 8) {
                this.f56468h = new ArrayList(this.f56468h);
                this.f56464d |= 8;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public n build() {
            n nVarQ = q();
            if (nVarQ.isInitialized()) {
                return nVarQ;
            }
            throw a.AbstractC0646a.c(nVarQ);
        }

        public n q() {
            n nVar = new n(this);
            int i11 = this.f56464d;
            int i12 = (i11 & 1) != 1 ? 0 : 1;
            nVar.f56458e = this.f56465e;
            if ((i11 & 2) == 2) {
                i12 |= 2;
            }
            nVar.f56459f = this.f56466f;
            if ((i11 & 4) == 4) {
                i12 |= 4;
            }
            nVar.f56460g = this.f56467g;
            if ((this.f56464d & 8) == 8) {
                this.f56468h = Collections.unmodifiableList(this.f56468h);
                this.f56464d &= -9;
            }
            nVar.f56461h = this.f56468h;
            nVar.f56457d = i12;
            return nVar;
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
        public o50.n.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.n> r1 = o50.n.f56455l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.n r3 = (o50.n) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.n r4 = (o50.n) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.n.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.n$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public b i(n nVar) {
            if (nVar == n.G()) {
                return this;
            }
            if (nVar.N()) {
                z(nVar.K());
            }
            if (nVar.M()) {
                y(nVar.J());
            }
            if (nVar.L()) {
                x(nVar.I());
            }
            if (!nVar.f56461h.isEmpty()) {
                if (this.f56468h.isEmpty()) {
                    this.f56468h = nVar.f56461h;
                    this.f56464d &= -9;
                } else {
                    t();
                    this.f56468h.addAll(nVar.f56461h);
                }
            }
            n(nVar);
            j(e().b(nVar.f56456c));
            return this;
        }

        public b x(m mVar) {
            if ((this.f56464d & 4) != 4 || this.f56467g == m.G()) {
                this.f56467g = mVar;
            } else {
                this.f56467g = m.X(this.f56467g).i(mVar).q();
            }
            this.f56464d |= 4;
            return this;
        }

        public b y(p pVar) {
            if ((this.f56464d & 2) != 2 || this.f56466f == p.o()) {
                this.f56466f = pVar;
            } else {
                this.f56466f = p.t(this.f56466f).i(pVar).m();
            }
            this.f56464d |= 2;
            return this;
        }

        public b z(q qVar) {
            if ((this.f56464d & 1) != 1 || this.f56465e == q.o()) {
                this.f56465e = qVar;
            } else {
                this.f56465e = q.t(this.f56465e).i(qVar).m();
            }
            this.f56464d |= 1;
            return this;
        }

        private void u() {
        }
    }
}
