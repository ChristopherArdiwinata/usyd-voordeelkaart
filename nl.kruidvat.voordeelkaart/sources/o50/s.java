package o50;

import com.adyen.threeds2.R;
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
import o50.r;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends h.d<s> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final s f56579q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<s> f56580r = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f56583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f56584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<t> f56585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f56586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f56587i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private r f56588j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f56589k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<o50.b> f56590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<Integer> f56591m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<d> f56592n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte f56593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f56594p;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<s> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public s c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new s(eVar, fVar);
        }
    }

    static {
        s sVar = new s(true);
        f56579q = sVar;
        sVar.j0();
    }

    public static s R() {
        return f56579q;
    }

    private void j0() {
        this.f56583e = 6;
        this.f56584f = 0;
        List list = Collections.EMPTY_LIST;
        this.f56585g = list;
        this.f56586h = r.T();
        this.f56587i = 0;
        this.f56588j = r.T();
        this.f56589k = 0;
        this.f56590l = list;
        this.f56591m = list;
        this.f56592n = list;
    }

    public static b k0() {
        return b.s();
    }

    public static b l0(s sVar) {
        return k0().i(sVar);
    }

    public static s n0(InputStream inputStream, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws IOException {
        return f56580r.d(inputStream, fVar);
    }

    public o50.b M(int i11) {
        return this.f56590l.get(i11);
    }

    public int N() {
        return this.f56590l.size();
    }

    public List<o50.b> O() {
        return this.f56590l;
    }

    public d P(int i11) {
        return this.f56592n.get(i11);
    }

    public int Q() {
        return this.f56592n.size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public s getDefaultInstanceForType() {
        return f56579q;
    }

    public r T() {
        return this.f56588j;
    }

    public int U() {
        return this.f56589k;
    }

    public int V() {
        return this.f56583e;
    }

    public int W() {
        return this.f56584f;
    }

    public t X(int i11) {
        return this.f56585g.get(i11);
    }

    public int Y() {
        return this.f56585g.size();
    }

    public List<t> Z() {
        return this.f56585g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        h.d<MessageType>.a aVarS = s();
        if ((this.f56582d & 1) == 1) {
            codedOutputStream.a0(1, this.f56583e);
        }
        if ((this.f56582d & 2) == 2) {
            codedOutputStream.a0(2, this.f56584f);
        }
        for (int i11 = 0; i11 < this.f56585g.size(); i11++) {
            codedOutputStream.d0(3, this.f56585g.get(i11));
        }
        if ((this.f56582d & 4) == 4) {
            codedOutputStream.d0(4, this.f56586h);
        }
        if ((this.f56582d & 8) == 8) {
            codedOutputStream.a0(5, this.f56587i);
        }
        if ((this.f56582d & 16) == 16) {
            codedOutputStream.d0(6, this.f56588j);
        }
        if ((this.f56582d & 32) == 32) {
            codedOutputStream.a0(7, this.f56589k);
        }
        for (int i12 = 0; i12 < this.f56590l.size(); i12++) {
            codedOutputStream.d0(8, this.f56590l.get(i12));
        }
        for (int i13 = 0; i13 < this.f56591m.size(); i13++) {
            codedOutputStream.a0(31, this.f56591m.get(i13).intValue());
        }
        for (int i14 = 0; i14 < this.f56592n.size(); i14++) {
            codedOutputStream.d0(32, this.f56592n.get(i14));
        }
        aVarS.a(200, codedOutputStream);
        codedOutputStream.i0(this.f56581c);
    }

    public r a0() {
        return this.f56586h;
    }

    public int b0() {
        return this.f56587i;
    }

    public List<Integer> c0() {
        return this.f56591m;
    }

    public boolean d0() {
        return (this.f56582d & 16) == 16;
    }

    public boolean e0() {
        return (this.f56582d & 32) == 32;
    }

    public boolean f0() {
        return (this.f56582d & 1) == 1;
    }

    public boolean g0() {
        return (this.f56582d & 2) == 2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<s> getParserForType() {
        return f56580r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56594p;
        if (i11 != -1) {
            return i11;
        }
        int iO = (this.f56582d & 1) == 1 ? CodedOutputStream.o(1, this.f56583e) : 0;
        if ((this.f56582d & 2) == 2) {
            iO += CodedOutputStream.o(2, this.f56584f);
        }
        for (int i12 = 0; i12 < this.f56585g.size(); i12++) {
            iO += CodedOutputStream.s(3, this.f56585g.get(i12));
        }
        if ((this.f56582d & 4) == 4) {
            iO += CodedOutputStream.s(4, this.f56586h);
        }
        if ((this.f56582d & 8) == 8) {
            iO += CodedOutputStream.o(5, this.f56587i);
        }
        if ((this.f56582d & 16) == 16) {
            iO += CodedOutputStream.s(6, this.f56588j);
        }
        if ((this.f56582d & 32) == 32) {
            iO += CodedOutputStream.o(7, this.f56589k);
        }
        for (int i13 = 0; i13 < this.f56590l.size(); i13++) {
            iO += CodedOutputStream.s(8, this.f56590l.get(i13));
        }
        int iP = 0;
        for (int i14 = 0; i14 < this.f56591m.size(); i14++) {
            iP += CodedOutputStream.p(this.f56591m.get(i14).intValue());
        }
        int size = iO + iP + (c0().size() * 2);
        for (int i15 = 0; i15 < this.f56592n.size(); i15++) {
            size += CodedOutputStream.s(32, this.f56592n.get(i15));
        }
        int iN = size + n() + this.f56581c.size();
        this.f56594p = iN;
        return iN;
    }

    public boolean h0() {
        return (this.f56582d & 4) == 4;
    }

    public boolean i0() {
        return (this.f56582d & 8) == 8;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56593o;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        if (!g0()) {
            this.f56593o = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < Y(); i11++) {
            if (!X(i11).isInitialized()) {
                this.f56593o = (byte) 0;
                return false;
            }
        }
        if (h0() && !a0().isInitialized()) {
            this.f56593o = (byte) 0;
            return false;
        }
        if (d0() && !T().isInitialized()) {
            this.f56593o = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < N(); i12++) {
            if (!M(i12).isInitialized()) {
                this.f56593o = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < Q(); i13++) {
            if (!P(i13).isInitialized()) {
                this.f56593o = (byte) 0;
                return false;
            }
        }
        if (m()) {
            this.f56593o = (byte) 1;
            return true;
        }
        this.f56593o = (byte) 0;
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return k0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return l0(this);
    }

    private s(h.c<s, ?> cVar) {
        super(cVar);
        this.f56593o = (byte) -1;
        this.f56594p = -1;
        this.f56581c = cVar.e();
    }

    private s(boolean z11) {
        this.f56593o = (byte) -1;
        this.f56594p = -1;
        this.f56581c = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    private s(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        r.c builder;
        this.f56593o = (byte) -1;
        this.f56594p = -1;
        j0();
        d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
        CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            ?? J = 128;
            if (!z11) {
                try {
                    try {
                        int iK = eVar.K();
                        switch (iK) {
                            case 0:
                                z11 = true;
                                break;
                            case 8:
                                this.f56582d |= 1;
                                this.f56583e = eVar.s();
                                break;
                            case 16:
                                this.f56582d |= 2;
                                this.f56584f = eVar.s();
                                break;
                            case 26:
                                if ((i11 & 4) != 4) {
                                    this.f56585g = new ArrayList();
                                    i11 |= 4;
                                }
                                this.f56585g.add((t) eVar.u(t.f56607o, fVar));
                                break;
                            case 34:
                                builder = (this.f56582d & 4) == 4 ? this.f56586h.toBuilder() : null;
                                r rVar = (r) eVar.u(r.B, fVar);
                                this.f56586h = rVar;
                                if (builder != null) {
                                    builder.i(rVar);
                                    this.f56586h = builder.q();
                                }
                                this.f56582d |= 4;
                                break;
                            case 40:
                                this.f56582d |= 8;
                                this.f56587i = eVar.s();
                                break;
                            case 50:
                                builder = (this.f56582d & 16) == 16 ? this.f56588j.toBuilder() : null;
                                r rVar2 = (r) eVar.u(r.B, fVar);
                                this.f56588j = rVar2;
                                if (builder != null) {
                                    builder.i(rVar2);
                                    this.f56588j = builder.q();
                                }
                                this.f56582d |= 16;
                                break;
                            case R.styleable.AppCompatTheme_colorError /* 56 */:
                                this.f56582d |= 32;
                                this.f56589k = eVar.s();
                                break;
                            case R.styleable.AppCompatTheme_dropDownListViewStyle /* 66 */:
                                if ((i11 & 128) != 128) {
                                    this.f56590l = new ArrayList();
                                    i11 |= 128;
                                }
                                this.f56590l.add((o50.b) eVar.u(o50.b.f56231i, fVar));
                                break;
                            case 248:
                                if ((i11 & 256) != 256) {
                                    this.f56591m = new ArrayList();
                                    i11 |= 256;
                                }
                                this.f56591m.add(Integer.valueOf(eVar.s()));
                                break;
                            case 250:
                                int iJ = eVar.j(eVar.A());
                                if ((i11 & 256) != 256 && eVar.e() > 0) {
                                    this.f56591m = new ArrayList();
                                    i11 |= 256;
                                }
                                while (eVar.e() > 0) {
                                    this.f56591m.add(Integer.valueOf(eVar.s()));
                                }
                                eVar.i(iJ);
                                break;
                            case 258:
                                if ((i11 & 512) != 512) {
                                    this.f56592n = new ArrayList();
                                    i11 |= 512;
                                }
                                this.f56592n.add((d) eVar.u(d.f56318i, fVar));
                                break;
                            default:
                                J = j(eVar, codedOutputStreamJ, fVar, iK);
                                if (J == 0) {
                                    z11 = true;
                                }
                                break;
                        }
                    } catch (Throwable th2) {
                        if ((i11 & 4) == 4) {
                            this.f56585g = Collections.unmodifiableList(this.f56585g);
                        }
                        if ((i11 & 128) == J) {
                            this.f56590l = Collections.unmodifiableList(this.f56590l);
                        }
                        if ((i11 & 256) == 256) {
                            this.f56591m = Collections.unmodifiableList(this.f56591m);
                        }
                        if ((i11 & 512) == 512) {
                            this.f56592n = Collections.unmodifiableList(this.f56592n);
                        }
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.f56581c = bVarP.s();
                            throw th3;
                        }
                        this.f56581c = bVarP.s();
                        g();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.i(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
                }
            } else {
                if ((i11 & 4) == 4) {
                    this.f56585g = Collections.unmodifiableList(this.f56585g);
                }
                if ((i11 & 128) == 128) {
                    this.f56590l = Collections.unmodifiableList(this.f56590l);
                }
                if ((i11 & 256) == 256) {
                    this.f56591m = Collections.unmodifiableList(this.f56591m);
                }
                if ((i11 & 512) == 512) {
                    this.f56592n = Collections.unmodifiableList(this.f56592n);
                }
                try {
                    codedOutputStreamJ.I();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.f56581c = bVarP.s();
                    throw th4;
                }
                this.f56581c = bVarP.s();
                g();
                return;
            }
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.c<s, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f56595d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f56596e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f56597f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private List<t> f56598g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private r f56599h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f56600i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private r f56601j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f56602k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private List<o50.b> f56603l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List<Integer> f56604m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private List<d> f56605n;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f56598g = list;
            this.f56599h = r.T();
            this.f56601j = r.T();
            this.f56603l = list;
            this.f56604m = list;
            this.f56605n = list;
            x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b s() {
            return new b();
        }

        private void t() {
            if ((this.f56595d & 128) != 128) {
                this.f56603l = new ArrayList(this.f56603l);
                this.f56595d |= 128;
            }
        }

        private void u() {
            if ((this.f56595d & 512) != 512) {
                this.f56605n = new ArrayList(this.f56605n);
                this.f56595d |= 512;
            }
        }

        private void v() {
            if ((this.f56595d & 4) != 4) {
                this.f56598g = new ArrayList(this.f56598g);
                this.f56595d |= 4;
            }
        }

        private void w() {
            if ((this.f56595d & 256) != 256) {
                this.f56604m = new ArrayList(this.f56604m);
                this.f56595d |= 256;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b i(s sVar) {
            if (sVar == s.R()) {
                return this;
            }
            if (sVar.f0()) {
                E(sVar.V());
            }
            if (sVar.g0()) {
                F(sVar.W());
            }
            if (!sVar.f56585g.isEmpty()) {
                if (this.f56598g.isEmpty()) {
                    this.f56598g = sVar.f56585g;
                    this.f56595d &= -5;
                } else {
                    v();
                    this.f56598g.addAll(sVar.f56585g);
                }
            }
            if (sVar.h0()) {
                C(sVar.a0());
            }
            if (sVar.i0()) {
                G(sVar.b0());
            }
            if (sVar.d0()) {
                y(sVar.T());
            }
            if (sVar.e0()) {
                D(sVar.U());
            }
            if (!sVar.f56590l.isEmpty()) {
                if (this.f56603l.isEmpty()) {
                    this.f56603l = sVar.f56590l;
                    this.f56595d &= -129;
                } else {
                    t();
                    this.f56603l.addAll(sVar.f56590l);
                }
            }
            if (!sVar.f56591m.isEmpty()) {
                if (this.f56604m.isEmpty()) {
                    this.f56604m = sVar.f56591m;
                    this.f56595d &= -257;
                } else {
                    w();
                    this.f56604m.addAll(sVar.f56591m);
                }
            }
            if (!sVar.f56592n.isEmpty()) {
                if (this.f56605n.isEmpty()) {
                    this.f56605n = sVar.f56592n;
                    this.f56595d &= -513;
                } else {
                    u();
                    this.f56605n.addAll(sVar.f56592n);
                }
            }
            n(sVar);
            j(e().b(sVar.f56581c));
            return this;
        }

        public b C(r rVar) {
            if ((this.f56595d & 8) != 8 || this.f56599h == r.T()) {
                this.f56599h = rVar;
            } else {
                this.f56599h = r.u0(this.f56599h).i(rVar).q();
            }
            this.f56595d |= 8;
            return this;
        }

        public b D(int i11) {
            this.f56595d |= 64;
            this.f56602k = i11;
            return this;
        }

        public b E(int i11) {
            this.f56595d |= 1;
            this.f56596e = i11;
            return this;
        }

        public b F(int i11) {
            this.f56595d |= 2;
            this.f56597f = i11;
            return this;
        }

        public b G(int i11) {
            this.f56595d |= 16;
            this.f56600i = i11;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public s build() {
            s sVarQ = q();
            if (sVarQ.isInitialized()) {
                return sVarQ;
            }
            throw a.AbstractC0646a.c(sVarQ);
        }

        public s q() {
            s sVar = new s(this);
            int i11 = this.f56595d;
            int i12 = (i11 & 1) != 1 ? 0 : 1;
            sVar.f56583e = this.f56596e;
            if ((i11 & 2) == 2) {
                i12 |= 2;
            }
            sVar.f56584f = this.f56597f;
            if ((this.f56595d & 4) == 4) {
                this.f56598g = Collections.unmodifiableList(this.f56598g);
                this.f56595d &= -5;
            }
            sVar.f56585g = this.f56598g;
            if ((i11 & 8) == 8) {
                i12 |= 4;
            }
            sVar.f56586h = this.f56599h;
            if ((i11 & 16) == 16) {
                i12 |= 8;
            }
            sVar.f56587i = this.f56600i;
            if ((i11 & 32) == 32) {
                i12 |= 16;
            }
            sVar.f56588j = this.f56601j;
            if ((i11 & 64) == 64) {
                i12 |= 32;
            }
            sVar.f56589k = this.f56602k;
            if ((this.f56595d & 128) == 128) {
                this.f56603l = Collections.unmodifiableList(this.f56603l);
                this.f56595d &= -129;
            }
            sVar.f56590l = this.f56603l;
            if ((this.f56595d & 256) == 256) {
                this.f56604m = Collections.unmodifiableList(this.f56604m);
                this.f56595d &= -257;
            }
            sVar.f56591m = this.f56604m;
            if ((this.f56595d & 512) == 512) {
                this.f56605n = Collections.unmodifiableList(this.f56605n);
                this.f56595d &= -513;
            }
            sVar.f56592n = this.f56605n;
            sVar.f56582d = i12;
            return sVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b d() {
            return s().i(q());
        }

        public b y(r rVar) {
            if ((this.f56595d & 32) != 32 || this.f56601j == r.T()) {
                this.f56601j = rVar;
            } else {
                this.f56601j = r.u0(this.f56601j).i(rVar).q();
            }
            this.f56595d |= 32;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.s.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.s> r1 = o50.s.f56580r     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.s r3 = (o50.s) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.s r4 = (o50.s) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.s.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.s$b");
        }

        private void x() {
        }
    }
}
