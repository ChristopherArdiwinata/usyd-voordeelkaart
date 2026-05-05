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
import o50.u;
import o50.x;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends h.d<m> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final m f56437l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<m> f56438m = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<j> f56441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<o> f56442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<s> f56443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private u f56444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private x f56445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f56446j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f56447k;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<m> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public m c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new m(eVar, fVar);
        }
    }

    static {
        m mVar = new m(true);
        f56437l = mVar;
        mVar.V();
    }

    public static m G() {
        return f56437l;
    }

    private void V() {
        List list = Collections.EMPTY_LIST;
        this.f56441e = list;
        this.f56442f = list;
        this.f56443g = list;
        this.f56444h = u.q();
        this.f56445i = x.o();
    }

    public static b W() {
        return b.s();
    }

    public static b X(m mVar) {
        return W().i(mVar);
    }

    public static m Z(InputStream inputStream, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws IOException {
        return f56438m.a(inputStream, fVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public m getDefaultInstanceForType() {
        return f56437l;
    }

    public j I(int i11) {
        return this.f56441e.get(i11);
    }

    public int J() {
        return this.f56441e.size();
    }

    public List<j> K() {
        return this.f56441e;
    }

    public o L(int i11) {
        return this.f56442f.get(i11);
    }

    public int M() {
        return this.f56442f.size();
    }

    public List<o> N() {
        return this.f56442f;
    }

    public s O(int i11) {
        return this.f56443g.get(i11);
    }

    public int P() {
        return this.f56443g.size();
    }

    public List<s> Q() {
        return this.f56443g;
    }

    public u R() {
        return this.f56444h;
    }

    public x S() {
        return this.f56445i;
    }

    public boolean T() {
        return (this.f56440d & 1) == 1;
    }

    public boolean U() {
        return (this.f56440d & 2) == 2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return W();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        h.d<MessageType>.a aVarS = s();
        for (int i11 = 0; i11 < this.f56441e.size(); i11++) {
            codedOutputStream.d0(3, this.f56441e.get(i11));
        }
        for (int i12 = 0; i12 < this.f56442f.size(); i12++) {
            codedOutputStream.d0(4, this.f56442f.get(i12));
        }
        for (int i13 = 0; i13 < this.f56443g.size(); i13++) {
            codedOutputStream.d0(5, this.f56443g.get(i13));
        }
        if ((this.f56440d & 1) == 1) {
            codedOutputStream.d0(30, this.f56444h);
        }
        if ((this.f56440d & 2) == 2) {
            codedOutputStream.d0(32, this.f56445i);
        }
        aVarS.a(200, codedOutputStream);
        codedOutputStream.i0(this.f56439c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return X(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<m> getParserForType() {
        return f56438m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56447k;
        if (i11 != -1) {
            return i11;
        }
        int iS = 0;
        for (int i12 = 0; i12 < this.f56441e.size(); i12++) {
            iS += CodedOutputStream.s(3, this.f56441e.get(i12));
        }
        for (int i13 = 0; i13 < this.f56442f.size(); i13++) {
            iS += CodedOutputStream.s(4, this.f56442f.get(i13));
        }
        for (int i14 = 0; i14 < this.f56443g.size(); i14++) {
            iS += CodedOutputStream.s(5, this.f56443g.get(i14));
        }
        if ((this.f56440d & 1) == 1) {
            iS += CodedOutputStream.s(30, this.f56444h);
        }
        if ((this.f56440d & 2) == 2) {
            iS += CodedOutputStream.s(32, this.f56445i);
        }
        int iN = iS + n() + this.f56439c.size();
        this.f56447k = iN;
        return iN;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56446j;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < J(); i11++) {
            if (!I(i11).isInitialized()) {
                this.f56446j = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < M(); i12++) {
            if (!L(i12).isInitialized()) {
                this.f56446j = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < P(); i13++) {
            if (!O(i13).isInitialized()) {
                this.f56446j = (byte) 0;
                return false;
            }
        }
        if (T() && !R().isInitialized()) {
            this.f56446j = (byte) 0;
            return false;
        }
        if (m()) {
            this.f56446j = (byte) 1;
            return true;
        }
        this.f56446j = (byte) 0;
        return false;
    }

    private m(h.c<m, ?> cVar) {
        super(cVar);
        this.f56446j = (byte) -1;
        this.f56447k = -1;
        this.f56439c = cVar.e();
    }

    private m(boolean z11) {
        this.f56446j = (byte) -1;
        this.f56447k = -1;
        this.f56439c = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private m(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56446j = (byte) -1;
        this.f56447k = -1;
        V();
        d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
        CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 26) {
                            int i12 = (i11 == true ? 1 : 0) & 1;
                            i11 = i11;
                            if (i12 != 1) {
                                this.f56441e = new ArrayList();
                                i11 = (i11 == true ? 1 : 0) | 1;
                            }
                            this.f56441e.add((j) eVar.u(j.H, fVar));
                        } else if (iK == 34) {
                            int i13 = (i11 == true ? 1 : 0) & 2;
                            i11 = i11;
                            if (i13 != 2) {
                                this.f56442f = new ArrayList();
                                i11 = (i11 == true ? 1 : 0) | 2;
                            }
                            this.f56442f.add((o) eVar.u(o.Q, fVar));
                        } else if (iK != 42) {
                            if (iK == 242) {
                                u.b bVarC = (this.f56440d & 1) == 1 ? this.f56444h.toBuilder() : null;
                                u uVar = (u) eVar.u(u.f56627i, fVar);
                                this.f56444h = uVar;
                                if (bVarC != null) {
                                    bVarC.i(uVar);
                                    this.f56444h = bVarC.m();
                                }
                                this.f56440d |= 1;
                            } else if (iK != 258) {
                                if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                                }
                            } else {
                                x.b bVarV = (this.f56440d & 2) == 2 ? this.f56445i.toBuilder() : null;
                                x xVar = (x) eVar.u(x.f56680g, fVar);
                                this.f56445i = xVar;
                                if (bVarV != null) {
                                    bVarV.i(xVar);
                                    this.f56445i = bVarV.m();
                                }
                                this.f56440d |= 2;
                            }
                        } else {
                            int i14 = (i11 == true ? 1 : 0) & 4;
                            i11 = i11;
                            if (i14 != 4) {
                                this.f56443g = new ArrayList();
                                i11 = (i11 == true ? 1 : 0) | 4;
                            }
                            this.f56443g.add((s) eVar.u(s.f56580r, fVar));
                        }
                    }
                    z11 = true;
                } catch (Throwable th2) {
                    if (((i11 == true ? 1 : 0) & 1) == 1) {
                        this.f56441e = Collections.unmodifiableList(this.f56441e);
                    }
                    if (((i11 == true ? 1 : 0) & 2) == 2) {
                        this.f56442f = Collections.unmodifiableList(this.f56442f);
                    }
                    if (((i11 == true ? 1 : 0) & 4) == 4) {
                        this.f56443g = Collections.unmodifiableList(this.f56443g);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56439c = bVarP.s();
                        throw th3;
                    }
                    this.f56439c = bVarP.s();
                    g();
                    throw th2;
                }
            } catch (InvalidProtocolBufferException e11) {
                throw e11.i(this);
            } catch (IOException e12) {
                throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
            }
        }
        if (((i11 == true ? 1 : 0) & 1) == 1) {
            this.f56441e = Collections.unmodifiableList(this.f56441e);
        }
        if (((i11 == true ? 1 : 0) & 2) == 2) {
            this.f56442f = Collections.unmodifiableList(this.f56442f);
        }
        if (((i11 == true ? 1 : 0) & 4) == 4) {
            this.f56443g = Collections.unmodifiableList(this.f56443g);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56439c = bVarP.s();
            throw th4;
        }
        this.f56439c = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<m, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56448d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<j> f56449e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<o> f56450f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List<s> f56451g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private u f56452h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private x f56453i;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f56449e = list;
            this.f56450f = list;
            this.f56451g = list;
            this.f56452h = u.q();
            this.f56453i = x.o();
            w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b s() {
            return new b();
        }

        private void t() {
            if ((this.f56448d & 1) != 1) {
                this.f56449e = new ArrayList(this.f56449e);
                this.f56448d |= 1;
            }
        }

        private void u() {
            if ((this.f56448d & 2) != 2) {
                this.f56450f = new ArrayList(this.f56450f);
                this.f56448d |= 2;
            }
        }

        private void v() {
            if ((this.f56448d & 4) != 4) {
                this.f56451g = new ArrayList(this.f56451g);
                this.f56448d |= 4;
            }
        }

        public b B(x xVar) {
            if ((this.f56448d & 16) != 16 || this.f56453i == x.o()) {
                this.f56453i = xVar;
            } else {
                this.f56453i = x.t(this.f56453i).i(xVar).m();
            }
            this.f56448d |= 16;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public m build() {
            m mVarQ = q();
            if (mVarQ.isInitialized()) {
                return mVarQ;
            }
            throw a.AbstractC0646a.c(mVarQ);
        }

        public m q() {
            m mVar = new m(this);
            int i11 = this.f56448d;
            if ((i11 & 1) == 1) {
                this.f56449e = Collections.unmodifiableList(this.f56449e);
                this.f56448d &= -2;
            }
            mVar.f56441e = this.f56449e;
            if ((this.f56448d & 2) == 2) {
                this.f56450f = Collections.unmodifiableList(this.f56450f);
                this.f56448d &= -3;
            }
            mVar.f56442f = this.f56450f;
            if ((this.f56448d & 4) == 4) {
                this.f56451g = Collections.unmodifiableList(this.f56451g);
                this.f56448d &= -5;
            }
            mVar.f56443g = this.f56451g;
            int i12 = (i11 & 8) != 8 ? 0 : 1;
            mVar.f56444h = this.f56452h;
            if ((i11 & 16) == 16) {
                i12 |= 2;
            }
            mVar.f56445i = this.f56453i;
            mVar.f56440d = i12;
            return mVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b d() {
            return s().i(q());
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.m.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.m> r1 = o50.m.f56438m     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.m r3 = (o50.m) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.m r4 = (o50.m) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.m.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.m$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b i(m mVar) {
            if (mVar == m.G()) {
                return this;
            }
            if (!mVar.f56441e.isEmpty()) {
                if (this.f56449e.isEmpty()) {
                    this.f56449e = mVar.f56441e;
                    this.f56448d &= -2;
                } else {
                    t();
                    this.f56449e.addAll(mVar.f56441e);
                }
            }
            if (!mVar.f56442f.isEmpty()) {
                if (this.f56450f.isEmpty()) {
                    this.f56450f = mVar.f56442f;
                    this.f56448d &= -3;
                } else {
                    u();
                    this.f56450f.addAll(mVar.f56442f);
                }
            }
            if (!mVar.f56443g.isEmpty()) {
                if (this.f56451g.isEmpty()) {
                    this.f56451g = mVar.f56443g;
                    this.f56448d &= -5;
                } else {
                    v();
                    this.f56451g.addAll(mVar.f56443g);
                }
            }
            if (mVar.T()) {
                z(mVar.R());
            }
            if (mVar.U()) {
                B(mVar.S());
            }
            n(mVar);
            j(e().b(mVar.f56439c));
            return this;
        }

        public b z(u uVar) {
            if ((this.f56448d & 8) != 8 || this.f56452h == u.q()) {
                this.f56452h = uVar;
            } else {
                this.f56452h = u.z(this.f56452h).i(uVar).m();
            }
            this.f56448d |= 8;
            return this;
        }

        private void w() {
        }
    }
}
