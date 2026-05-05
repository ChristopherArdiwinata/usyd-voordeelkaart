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
public final class e extends h.d<e> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final e f56328l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<e> f56329m = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<v> f56333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<Integer> f56334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<d> f56335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<o50.b> f56336i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f56337j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f56338k;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<e> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public e c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new e(eVar, fVar);
        }
    }

    static {
        e eVar = new e(true);
        f56328l = eVar;
        eVar.U();
    }

    public static e M() {
        return f56328l;
    }

    private void U() {
        this.f56332e = 6;
        List list = Collections.EMPTY_LIST;
        this.f56333f = list;
        this.f56334g = list;
        this.f56335h = list;
        this.f56336i = list;
    }

    public static b V() {
        return b.s();
    }

    public static b W(e eVar) {
        return V().i(eVar);
    }

    public o50.b H(int i11) {
        return this.f56336i.get(i11);
    }

    public int I() {
        return this.f56336i.size();
    }

    public List<o50.b> J() {
        return this.f56336i;
    }

    public d K(int i11) {
        return this.f56335h.get(i11);
    }

    public int L() {
        return this.f56335h.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public e getDefaultInstanceForType() {
        return f56328l;
    }

    public int O() {
        return this.f56332e;
    }

    public v P(int i11) {
        return this.f56333f.get(i11);
    }

    public int Q() {
        return this.f56333f.size();
    }

    public List<v> R() {
        return this.f56333f;
    }

    public List<Integer> S() {
        return this.f56334g;
    }

    public boolean T() {
        return (this.f56331d & 1) == 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return V();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return W(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        h.d<MessageType>.a aVarS = s();
        if ((this.f56331d & 1) == 1) {
            codedOutputStream.a0(1, this.f56332e);
        }
        for (int i11 = 0; i11 < this.f56333f.size(); i11++) {
            codedOutputStream.d0(2, this.f56333f.get(i11));
        }
        for (int i12 = 0; i12 < this.f56336i.size(); i12++) {
            codedOutputStream.d0(3, this.f56336i.get(i12));
        }
        for (int i13 = 0; i13 < this.f56334g.size(); i13++) {
            codedOutputStream.a0(31, this.f56334g.get(i13).intValue());
        }
        for (int i14 = 0; i14 < this.f56335h.size(); i14++) {
            codedOutputStream.d0(32, this.f56335h.get(i14));
        }
        aVarS.a(19000, codedOutputStream);
        codedOutputStream.i0(this.f56330c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<e> getParserForType() {
        return f56329m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56338k;
        if (i11 != -1) {
            return i11;
        }
        int iO = (this.f56331d & 1) == 1 ? CodedOutputStream.o(1, this.f56332e) : 0;
        for (int i12 = 0; i12 < this.f56333f.size(); i12++) {
            iO += CodedOutputStream.s(2, this.f56333f.get(i12));
        }
        for (int i13 = 0; i13 < this.f56336i.size(); i13++) {
            iO += CodedOutputStream.s(3, this.f56336i.get(i13));
        }
        int iP = 0;
        for (int i14 = 0; i14 < this.f56334g.size(); i14++) {
            iP += CodedOutputStream.p(this.f56334g.get(i14).intValue());
        }
        int size = iO + iP + (S().size() * 2);
        for (int i15 = 0; i15 < this.f56335h.size(); i15++) {
            size += CodedOutputStream.s(32, this.f56335h.get(i15));
        }
        int iN = size + n() + this.f56330c.size();
        this.f56338k = iN;
        return iN;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56337j;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < Q(); i11++) {
            if (!P(i11).isInitialized()) {
                this.f56337j = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < L(); i12++) {
            if (!K(i12).isInitialized()) {
                this.f56337j = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < I(); i13++) {
            if (!H(i13).isInitialized()) {
                this.f56337j = (byte) 0;
                return false;
            }
        }
        if (m()) {
            this.f56337j = (byte) 1;
            return true;
        }
        this.f56337j = (byte) 0;
        return false;
    }

    private e(h.c<e, ?> cVar) {
        super(cVar);
        this.f56337j = (byte) -1;
        this.f56338k = -1;
        this.f56330c = cVar.e();
    }

    private e(boolean z11) {
        this.f56337j = (byte) -1;
        this.f56338k = -1;
        this.f56330c = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private e(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56337j = (byte) -1;
        this.f56338k = -1;
        U();
        d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
        CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            try {
                try {
                    int iK = eVar.K();
                    if (iK != 0) {
                        if (iK == 8) {
                            this.f56331d |= 1;
                            this.f56332e = eVar.s();
                        } else if (iK == 18) {
                            if ((i11 & 2) != 2) {
                                this.f56333f = new ArrayList();
                                i11 |= 2;
                            }
                            this.f56333f.add((v) eVar.u(v.f56638p, fVar));
                        } else if (iK == 26) {
                            if ((i11 & 16) != 16) {
                                this.f56336i = new ArrayList();
                                i11 |= 16;
                            }
                            this.f56336i.add((o50.b) eVar.u(o50.b.f56231i, fVar));
                        } else if (iK == 248) {
                            if ((i11 & 4) != 4) {
                                this.f56334g = new ArrayList();
                                i11 |= 4;
                            }
                            this.f56334g.add(Integer.valueOf(eVar.s()));
                        } else if (iK == 250) {
                            int iJ = eVar.j(eVar.A());
                            if ((i11 & 4) != 4 && eVar.e() > 0) {
                                this.f56334g = new ArrayList();
                                i11 |= 4;
                            }
                            while (eVar.e() > 0) {
                                this.f56334g.add(Integer.valueOf(eVar.s()));
                            }
                            eVar.i(iJ);
                        } else if (iK != 258) {
                            if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                            }
                        } else {
                            if ((i11 & 8) != 8) {
                                this.f56335h = new ArrayList();
                                i11 |= 8;
                            }
                            this.f56335h.add((d) eVar.u(d.f56318i, fVar));
                        }
                    }
                    z11 = true;
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.i(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
                }
            } catch (Throwable th2) {
                if ((i11 & 2) == 2) {
                    this.f56333f = Collections.unmodifiableList(this.f56333f);
                }
                if ((i11 & 16) == 16) {
                    this.f56336i = Collections.unmodifiableList(this.f56336i);
                }
                if ((i11 & 4) == 4) {
                    this.f56334g = Collections.unmodifiableList(this.f56334g);
                }
                if ((i11 & 8) == 8) {
                    this.f56335h = Collections.unmodifiableList(this.f56335h);
                }
                try {
                    codedOutputStreamJ.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56330c = bVarP.s();
                    throw th3;
                }
                this.f56330c = bVarP.s();
                g();
                throw th2;
            }
        }
        if ((i11 & 2) == 2) {
            this.f56333f = Collections.unmodifiableList(this.f56333f);
        }
        if ((i11 & 16) == 16) {
            this.f56336i = Collections.unmodifiableList(this.f56336i);
        }
        if ((i11 & 4) == 4) {
            this.f56334g = Collections.unmodifiableList(this.f56334g);
        }
        if ((i11 & 8) == 8) {
            this.f56335h = Collections.unmodifiableList(this.f56335h);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56330c = bVarP.s();
            throw th4;
        }
        this.f56330c = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<e, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56339d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56340e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<v> f56341f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List<Integer> f56342g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private List<d> f56343h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List<o50.b> f56344i;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f56341f = list;
            this.f56342g = list;
            this.f56343h = list;
            this.f56344i = list;
            x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b s() {
            return new b();
        }

        private void t() {
            if ((this.f56339d & 16) != 16) {
                this.f56344i = new ArrayList(this.f56344i);
                this.f56339d |= 16;
            }
        }

        private void u() {
            if ((this.f56339d & 8) != 8) {
                this.f56343h = new ArrayList(this.f56343h);
                this.f56339d |= 8;
            }
        }

        private void v() {
            if ((this.f56339d & 2) != 2) {
                this.f56341f = new ArrayList(this.f56341f);
                this.f56339d |= 2;
            }
        }

        private void w() {
            if ((this.f56339d & 4) != 4) {
                this.f56342g = new ArrayList(this.f56342g);
                this.f56339d |= 4;
            }
        }

        public b B(int i11) {
            this.f56339d |= 1;
            this.f56340e = i11;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public e build() {
            e eVarQ = q();
            if (eVarQ.isInitialized()) {
                return eVarQ;
            }
            throw a.AbstractC0646a.c(eVarQ);
        }

        public e q() {
            e eVar = new e(this);
            int i11 = (this.f56339d & 1) != 1 ? 0 : 1;
            eVar.f56332e = this.f56340e;
            if ((this.f56339d & 2) == 2) {
                this.f56341f = Collections.unmodifiableList(this.f56341f);
                this.f56339d &= -3;
            }
            eVar.f56333f = this.f56341f;
            if ((this.f56339d & 4) == 4) {
                this.f56342g = Collections.unmodifiableList(this.f56342g);
                this.f56339d &= -5;
            }
            eVar.f56334g = this.f56342g;
            if ((this.f56339d & 8) == 8) {
                this.f56343h = Collections.unmodifiableList(this.f56343h);
                this.f56339d &= -9;
            }
            eVar.f56335h = this.f56343h;
            if ((this.f56339d & 16) == 16) {
                this.f56344i = Collections.unmodifiableList(this.f56344i);
                this.f56339d &= -17;
            }
            eVar.f56336i = this.f56344i;
            eVar.f56331d = i11;
            return eVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b d() {
            return s().i(q());
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.e.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.e> r1 = o50.e.f56329m     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.e r3 = (o50.e) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.e r4 = (o50.e) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.e.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.e$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b i(e eVar) {
            if (eVar == e.M()) {
                return this;
            }
            if (eVar.T()) {
                B(eVar.O());
            }
            if (!eVar.f56333f.isEmpty()) {
                if (this.f56341f.isEmpty()) {
                    this.f56341f = eVar.f56333f;
                    this.f56339d &= -3;
                } else {
                    v();
                    this.f56341f.addAll(eVar.f56333f);
                }
            }
            if (!eVar.f56334g.isEmpty()) {
                if (this.f56342g.isEmpty()) {
                    this.f56342g = eVar.f56334g;
                    this.f56339d &= -5;
                } else {
                    w();
                    this.f56342g.addAll(eVar.f56334g);
                }
            }
            if (!eVar.f56335h.isEmpty()) {
                if (this.f56343h.isEmpty()) {
                    this.f56343h = eVar.f56335h;
                    this.f56339d &= -9;
                } else {
                    u();
                    this.f56343h.addAll(eVar.f56335h);
                }
            }
            if (!eVar.f56336i.isEmpty()) {
                if (this.f56344i.isEmpty()) {
                    this.f56344i = eVar.f56336i;
                    this.f56339d &= -17;
                } else {
                    t();
                    this.f56344i.addAll(eVar.f56336i);
                }
            }
            n(eVar);
            j(e().b(eVar.f56330c));
            return this;
        }

        private void x() {
        }
    }
}
