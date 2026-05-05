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
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import o50.i;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends kotlin.reflect.jvm.internal.impl.protobuf.h implements kotlin.reflect.jvm.internal.impl.protobuf.p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final g f56353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.q<g> f56354l = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.protobuf.d f56355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f56357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<i> f56358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f56359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f56360g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f56361h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f56362i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f56363j;

    /* JADX INFO: compiled from: ProtoBuf.java */
    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<g> {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public g c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
            return new g(eVar, fVar);
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum c implements i.a {
        CONCLUSION_CONDITION(0, 0),
        RETURNS_CONDITION(1, 1),
        HOLDSIN_CONDITION(2, 2);

        private static i.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a implements i.b<c> {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c findValueByNumber(int i11) {
                return c.a(i11);
            }
        }

        c(int i11, int i12) {
            this.value = i12;
        }

        public static c a(int i11) {
            if (i11 == 0) {
                return CONCLUSION_CONDITION;
            }
            if (i11 == 1) {
                return RETURNS_CONDITION;
            }
            if (i11 != 2) {
                return null;
            }
            return HOLDSIN_CONDITION;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum d implements i.a {
        RETURNS_CONSTANT(0, 0),
        CALLS(1, 1),
        RETURNS_NOT_NULL(2, 2);

        private static i.b<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a implements i.b<d> {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d findValueByNumber(int i11) {
                return d.a(i11);
            }
        }

        d(int i11, int i12) {
            this.value = i12;
        }

        public static d a(int i11) {
            if (i11 == 0) {
                return RETURNS_CONSTANT;
            }
            if (i11 == 1) {
                return CALLS;
            }
            if (i11 != 2) {
                return null;
            }
            return RETURNS_NOT_NULL;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public enum e implements i.a {
        AT_MOST_ONCE(0, 0),
        EXACTLY_ONCE(1, 1),
        AT_LEAST_ONCE(2, 2);

        private static i.b<e> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: ProtoBuf.java */
        static class a implements i.b<e> {
            a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e findValueByNumber(int i11) {
                return e.a(i11);
            }
        }

        e(int i11, int i12) {
            this.value = i12;
        }

        public static e a(int i11) {
            if (i11 == 0) {
                return AT_MOST_ONCE;
            }
            if (i11 == 1) {
                return EXACTLY_ONCE;
            }
            if (i11 != 2) {
                return null;
            }
            return AT_LEAST_ONCE;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    static {
        g gVar = new g(true);
        f56353k = gVar;
        gVar.H();
    }

    private void H() {
        this.f56357d = d.RETURNS_CONSTANT;
        this.f56358e = Collections.EMPTY_LIST;
        this.f56359f = i.C();
        this.f56360g = e.AT_MOST_ONCE;
        this.f56361h = c.CONCLUSION_CONDITION;
    }

    public static b I() {
        return b.o();
    }

    public static b J(g gVar) {
        return I().i(gVar);
    }

    public static g v() {
        return f56353k;
    }

    public d B() {
        return this.f56357d;
    }

    public e C() {
        return this.f56360g;
    }

    public boolean D() {
        return (this.f56356c & 2) == 2;
    }

    public boolean E() {
        return (this.f56356c & 8) == 8;
    }

    public boolean F() {
        return (this.f56356c & 1) == 1;
    }

    public boolean G() {
        return (this.f56356c & 4) == 4;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return I();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return J(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public void a(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        if ((this.f56356c & 1) == 1) {
            codedOutputStream.S(1, this.f56357d.getNumber());
        }
        for (int i11 = 0; i11 < this.f56358e.size(); i11++) {
            codedOutputStream.d0(2, this.f56358e.get(i11));
        }
        if ((this.f56356c & 2) == 2) {
            codedOutputStream.d0(3, this.f56359f);
        }
        if ((this.f56356c & 4) == 4) {
            codedOutputStream.S(4, this.f56360g.getNumber());
        }
        if ((this.f56356c & 8) == 8) {
            codedOutputStream.S(5, this.f56361h.getNumber());
        }
        codedOutputStream.i0(this.f56355b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
    public kotlin.reflect.jvm.internal.impl.protobuf.q<g> getParserForType() {
        return f56354l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
    public int getSerializedSize() {
        int i11 = this.f56363j;
        if (i11 != -1) {
            return i11;
        }
        int iH = (this.f56356c & 1) == 1 ? CodedOutputStream.h(1, this.f56357d.getNumber()) : 0;
        for (int i12 = 0; i12 < this.f56358e.size(); i12++) {
            iH += CodedOutputStream.s(2, this.f56358e.get(i12));
        }
        if ((this.f56356c & 2) == 2) {
            iH += CodedOutputStream.s(3, this.f56359f);
        }
        if ((this.f56356c & 4) == 4) {
            iH += CodedOutputStream.h(4, this.f56360g.getNumber());
        }
        if ((this.f56356c & 8) == 8) {
            iH += CodedOutputStream.h(5, this.f56361h.getNumber());
        }
        int size = iH + this.f56355b.size();
        this.f56363j = size;
        return size;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
    public final boolean isInitialized() {
        byte b11 = this.f56362i;
        if (b11 == 1) {
            return true;
        }
        if (b11 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < y(); i11++) {
            if (!x(i11).isInitialized()) {
                this.f56362i = (byte) 0;
                return false;
            }
        }
        if (!D() || t().isInitialized()) {
            this.f56362i = (byte) 1;
            return true;
        }
        this.f56362i = (byte) 0;
        return false;
    }

    public i t() {
        return this.f56359f;
    }

    public c u() {
        return this.f56361h;
    }

    public i x(int i11) {
        return this.f56358e.get(i11);
    }

    public int y() {
        return this.f56358e.size();
    }

    public List<i> z() {
        return this.f56358e;
    }

    private g(h.b bVar) {
        super(bVar);
        this.f56362i = (byte) -1;
        this.f56363j = -1;
        this.f56355b = bVar.e();
    }

    private g(boolean z11) {
        this.f56362i = (byte) -1;
        this.f56363j = -1;
        this.f56355b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
    }

    private g(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws InvalidProtocolBufferException {
        this.f56362i = (byte) -1;
        this.f56363j = -1;
        H();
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
                            int iN = eVar.n();
                            d dVarA = d.a(iN);
                            if (dVarA == null) {
                                codedOutputStreamJ.o0(iK);
                                codedOutputStreamJ.o0(iN);
                            } else {
                                this.f56356c |= 1;
                                this.f56357d = dVarA;
                            }
                        } else if (iK == 18) {
                            if ((c11 & 2) != 2) {
                                this.f56358e = new ArrayList();
                                c11 = 2;
                            }
                            this.f56358e.add((i) eVar.u(i.f56382n, fVar));
                        } else if (iK == 26) {
                            i.b builder = (this.f56356c & 2) == 2 ? this.f56359f.toBuilder() : null;
                            i iVar = (i) eVar.u(i.f56382n, fVar);
                            this.f56359f = iVar;
                            if (builder != null) {
                                builder.i(iVar);
                                this.f56359f = builder.m();
                            }
                            this.f56356c |= 2;
                        } else if (iK == 32) {
                            int iN2 = eVar.n();
                            e eVarA = e.a(iN2);
                            if (eVarA == null) {
                                codedOutputStreamJ.o0(iK);
                                codedOutputStreamJ.o0(iN2);
                            } else {
                                this.f56356c |= 4;
                                this.f56360g = eVarA;
                            }
                        } else if (iK != 40) {
                            if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                            }
                        } else {
                            int iN3 = eVar.n();
                            c cVarA = c.a(iN3);
                            if (cVarA == null) {
                                codedOutputStreamJ.o0(iK);
                                codedOutputStreamJ.o0(iN3);
                            } else {
                                this.f56356c |= 8;
                                this.f56361h = cVarA;
                            }
                        }
                    }
                    z11 = true;
                } catch (Throwable th2) {
                    if ((c11 & 2) == 2) {
                        this.f56358e = Collections.unmodifiableList(this.f56358e);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56355b = bVarP.s();
                        throw th3;
                    }
                    this.f56355b = bVarP.s();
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
            this.f56358e = Collections.unmodifiableList(this.f56358e);
        }
        try {
            codedOutputStreamJ.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56355b = bVarP.s();
            throw th4;
        }
        this.f56355b = bVarP.s();
        g();
    }

    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends h.b<g, b> implements kotlin.reflect.jvm.internal.impl.protobuf.p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f56364b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f56365c = d.RETURNS_CONSTANT;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<i> f56366d = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private i f56367e = i.C();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private e f56368f = e.AT_MOST_ONCE;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c f56369g = c.CONCLUSION_CONDITION;

        private b() {
            q();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b o() {
            return new b();
        }

        private void p() {
            if ((this.f56364b & 2) != 2) {
                this.f56366d = new ArrayList(this.f56366d);
                this.f56364b |= 2;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public g build() {
            g gVarM = m();
            if (gVarM.isInitialized()) {
                return gVarM;
            }
            throw a.AbstractC0646a.c(gVarM);
        }

        public g m() {
            g gVar = new g(this);
            int i11 = this.f56364b;
            int i12 = (i11 & 1) != 1 ? 0 : 1;
            gVar.f56357d = this.f56365c;
            if ((this.f56364b & 2) == 2) {
                this.f56366d = Collections.unmodifiableList(this.f56366d);
                this.f56364b &= -3;
            }
            gVar.f56358e = this.f56366d;
            if ((i11 & 4) == 4) {
                i12 |= 2;
            }
            gVar.f56359f = this.f56367e;
            if ((i11 & 8) == 8) {
                i12 |= 4;
            }
            gVar.f56360g = this.f56368f;
            if ((i11 & 16) == 16) {
                i12 |= 8;
            }
            gVar.f56361h = this.f56369g;
            gVar.f56356c = i12;
            return gVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b d() {
            return o().i(m());
        }

        public b r(i iVar) {
            if ((this.f56364b & 4) != 4 || this.f56367e == i.C()) {
                this.f56367e = iVar;
            } else {
                this.f56367e = i.R(this.f56367e).i(iVar).m();
            }
            this.f56364b |= 4;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o50.g.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
            /*
                r2 = this;
                r0 = 0
                kotlin.reflect.jvm.internal.impl.protobuf.q<o50.g> r1 = o50.g.f56354l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                o50.g r3 = (o50.g) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                o50.g r4 = (o50.g) r4     // Catch: java.lang.Throwable -> Lf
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
            throw new UnsupportedOperationException("Method not decompiled: o50.g.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):o50.g$b");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b i(g gVar) {
            if (gVar == g.v()) {
                return this;
            }
            if (gVar.F()) {
                v(gVar.B());
            }
            if (!gVar.f56358e.isEmpty()) {
                if (this.f56366d.isEmpty()) {
                    this.f56366d = gVar.f56358e;
                    this.f56364b &= -3;
                } else {
                    p();
                    this.f56366d.addAll(gVar.f56358e);
                }
            }
            if (gVar.D()) {
                r(gVar.t());
            }
            if (gVar.G()) {
                w(gVar.C());
            }
            if (gVar.E()) {
                u(gVar.u());
            }
            j(e().b(gVar.f56355b));
            return this;
        }

        public b u(c cVar) {
            cVar.getClass();
            this.f56364b |= 16;
            this.f56369g = cVar;
            return this;
        }

        public b v(d dVar) {
            dVar.getClass();
            this.f56364b |= 1;
            this.f56365c = dVar;
            return this;
        }

        public b w(e eVar) {
            eVar.getClass();
            this.f56364b |= 8;
            this.f56368f = eVar;
            return this;
        }

        private void q() {
        }
    }
}
