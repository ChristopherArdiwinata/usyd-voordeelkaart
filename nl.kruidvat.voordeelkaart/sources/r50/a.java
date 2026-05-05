package r50;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.h;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.p;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import kotlin.reflect.jvm.internal.impl.protobuf.w;
import o50.j;
import o50.m;
import o50.o;
import o50.r;
import o50.t;

/* JADX INFO: compiled from: JvmProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h.f<o50.e, c> f64502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h.f<j, c> f64503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h.f<j, Integer> f64504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h.f<o, d> f64505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h.f<o, Integer> f64506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h.f<r, List<o50.b>> f64507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h.f<r, Boolean> f64508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h.f<t, List<o50.b>> f64509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h.f<o50.c, Integer> f64510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h.f<o50.c, List<o>> f64511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final h.f<o50.c, Integer> f64512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final h.f<o50.c, Integer> f64513l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h.f<m, Integer> f64514m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final h.f<m, List<o>> f64515n;

    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class e extends h implements p {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final e f64555h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static q<e> f64556i = new C1010a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kotlin.reflect.jvm.internal.impl.protobuf.d f64557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<c> f64558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<Integer> f64559d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f64560e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f64561f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f64562g;

        /* JADX INFO: renamed from: r50.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        static class C1010a extends kotlin.reflect.jvm.internal.impl.protobuf.b<e> {
            C1010a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public e c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, f fVar) throws InvalidProtocolBufferException {
                return new e(eVar, fVar);
            }
        }

        static {
            e eVar = new e(true);
            f64555h = eVar;
            eVar.t();
        }

        public static e q() {
            return f64555h;
        }

        private void t() {
            List list = Collections.EMPTY_LIST;
            this.f64558c = list;
            this.f64559d = list;
        }

        public static b u() {
            return b.o();
        }

        public static b v(e eVar) {
            return u().i(eVar);
        }

        public static e y(InputStream inputStream, f fVar) throws IOException {
            return f64556i.d(inputStream, fVar);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public void a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i11 = 0; i11 < this.f64558c.size(); i11++) {
                codedOutputStream.d0(1, this.f64558c.get(i11));
            }
            if (r().size() > 0) {
                codedOutputStream.o0(42);
                codedOutputStream.o0(this.f64560e);
            }
            for (int i12 = 0; i12 < this.f64559d.size(); i12++) {
                codedOutputStream.b0(this.f64559d.get(i12).intValue());
            }
            codedOutputStream.i0(this.f64557b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
        public q<e> getParserForType() {
            return f64556i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public int getSerializedSize() {
            int i11 = this.f64562g;
            if (i11 != -1) {
                return i11;
            }
            int iS = 0;
            for (int i12 = 0; i12 < this.f64558c.size(); i12++) {
                iS += CodedOutputStream.s(1, this.f64558c.get(i12));
            }
            int iP = 0;
            for (int i13 = 0; i13 < this.f64559d.size(); i13++) {
                iP += CodedOutputStream.p(this.f64559d.get(i13).intValue());
            }
            int iP2 = iS + iP;
            if (!r().isEmpty()) {
                iP2 = iP2 + 1 + CodedOutputStream.p(iP);
            }
            this.f64560e = iP;
            int size = iP2 + this.f64557b.size();
            this.f64562g = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
        public final boolean isInitialized() {
            byte b11 = this.f64561f;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            this.f64561f = (byte) 1;
            return true;
        }

        public List<Integer> r() {
            return this.f64559d;
        }

        public List<c> s() {
            return this.f64558c;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return u();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return v(this);
        }

        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class c extends h implements p {

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private static final c f64566n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public static q<c> f64567o = new C1011a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final kotlin.reflect.jvm.internal.impl.protobuf.d f64568b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f64569c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f64570d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f64571e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Object f64572f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private EnumC1012c f64573g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private List<Integer> f64574h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private int f64575i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private List<Integer> f64576j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private int f64577k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private byte f64578l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f64579m;

            /* JADX INFO: renamed from: r50.a$e$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: JvmProtoBuf.java */
            static class C1011a extends kotlin.reflect.jvm.internal.impl.protobuf.b<c> {
                C1011a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public c c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, f fVar) throws InvalidProtocolBufferException {
                    return new c(eVar, fVar);
                }
            }

            /* JADX INFO: renamed from: r50.a$e$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: JvmProtoBuf.java */
            public enum EnumC1012c implements i.a {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);

                private static i.b<EnumC1012c> internalValueMap = new C1013a();
                private final int value;

                /* JADX INFO: renamed from: r50.a$e$c$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: JvmProtoBuf.java */
                static class C1013a implements i.b<EnumC1012c> {
                    C1013a() {
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public EnumC1012c findValueByNumber(int i11) {
                        return EnumC1012c.a(i11);
                    }
                }

                EnumC1012c(int i11, int i12) {
                    this.value = i12;
                }

                public static EnumC1012c a(int i11) {
                    if (i11 == 0) {
                        return NONE;
                    }
                    if (i11 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i11 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
                public final int getNumber() {
                    return this.value;
                }
            }

            static {
                c cVar = new c(true);
                f64566n = cVar;
                cVar.M();
            }

            private void M() {
                this.f64570d = 1;
                this.f64571e = 0;
                this.f64572f = "";
                this.f64573g = EnumC1012c.NONE;
                List<Integer> list = Collections.EMPTY_LIST;
                this.f64574h = list;
                this.f64576j = list;
            }

            public static b N() {
                return b.o();
            }

            public static b O(c cVar) {
                return N().i(cVar);
            }

            public static c x() {
                return f64566n;
            }

            public int B() {
                return this.f64570d;
            }

            public int C() {
                return this.f64576j.size();
            }

            public List<Integer> D() {
                return this.f64576j;
            }

            public String E() {
                Object obj = this.f64572f;
                if (obj instanceof String) {
                    return (String) obj;
                }
                kotlin.reflect.jvm.internal.impl.protobuf.d dVar = (kotlin.reflect.jvm.internal.impl.protobuf.d) obj;
                String strX = dVar.x();
                if (dVar.m()) {
                    this.f64572f = strX;
                }
                return strX;
            }

            public kotlin.reflect.jvm.internal.impl.protobuf.d F() {
                Object obj = this.f64572f;
                if (!(obj instanceof String)) {
                    return (kotlin.reflect.jvm.internal.impl.protobuf.d) obj;
                }
                kotlin.reflect.jvm.internal.impl.protobuf.d dVarG = kotlin.reflect.jvm.internal.impl.protobuf.d.g((String) obj);
                this.f64572f = dVarG;
                return dVarG;
            }

            public int G() {
                return this.f64574h.size();
            }

            public List<Integer> H() {
                return this.f64574h;
            }

            public boolean I() {
                return (this.f64569c & 8) == 8;
            }

            public boolean J() {
                return (this.f64569c & 2) == 2;
            }

            public boolean K() {
                return (this.f64569c & 1) == 1;
            }

            public boolean L() {
                return (this.f64569c & 4) == 4;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public b newBuilderForType() {
                return N();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public b toBuilder() {
                return O(this);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
            public void a(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if ((this.f64569c & 1) == 1) {
                    codedOutputStream.a0(1, this.f64570d);
                }
                if ((this.f64569c & 2) == 2) {
                    codedOutputStream.a0(2, this.f64571e);
                }
                if ((this.f64569c & 8) == 8) {
                    codedOutputStream.S(3, this.f64573g.getNumber());
                }
                if (H().size() > 0) {
                    codedOutputStream.o0(34);
                    codedOutputStream.o0(this.f64575i);
                }
                for (int i11 = 0; i11 < this.f64574h.size(); i11++) {
                    codedOutputStream.b0(this.f64574h.get(i11).intValue());
                }
                if (D().size() > 0) {
                    codedOutputStream.o0(42);
                    codedOutputStream.o0(this.f64577k);
                }
                for (int i12 = 0; i12 < this.f64576j.size(); i12++) {
                    codedOutputStream.b0(this.f64576j.get(i12).intValue());
                }
                if ((this.f64569c & 4) == 4) {
                    codedOutputStream.O(6, F());
                }
                codedOutputStream.i0(this.f64568b);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
            public q<c> getParserForType() {
                return f64567o;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
            public int getSerializedSize() {
                int i11 = this.f64579m;
                if (i11 != -1) {
                    return i11;
                }
                int iO = (this.f64569c & 1) == 1 ? CodedOutputStream.o(1, this.f64570d) : 0;
                if ((this.f64569c & 2) == 2) {
                    iO += CodedOutputStream.o(2, this.f64571e);
                }
                if ((this.f64569c & 8) == 8) {
                    iO += CodedOutputStream.h(3, this.f64573g.getNumber());
                }
                int iP = 0;
                for (int i12 = 0; i12 < this.f64574h.size(); i12++) {
                    iP += CodedOutputStream.p(this.f64574h.get(i12).intValue());
                }
                int iP2 = iO + iP;
                if (!H().isEmpty()) {
                    iP2 = iP2 + 1 + CodedOutputStream.p(iP);
                }
                this.f64575i = iP;
                int iP3 = 0;
                for (int i13 = 0; i13 < this.f64576j.size(); i13++) {
                    iP3 += CodedOutputStream.p(this.f64576j.get(i13).intValue());
                }
                int iD = iP2 + iP3;
                if (!D().isEmpty()) {
                    iD = iD + 1 + CodedOutputStream.p(iP3);
                }
                this.f64577k = iP3;
                if ((this.f64569c & 4) == 4) {
                    iD += CodedOutputStream.d(6, F());
                }
                int size = iD + this.f64568b.size();
                this.f64579m = size;
                return size;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
            public final boolean isInitialized() {
                byte b11 = this.f64578l;
                if (b11 == 1) {
                    return true;
                }
                if (b11 == 0) {
                    return false;
                }
                this.f64578l = (byte) 1;
                return true;
            }

            public EnumC1012c y() {
                return this.f64573g;
            }

            public int z() {
                return this.f64571e;
            }

            private c(h.b bVar) {
                super(bVar);
                this.f64575i = -1;
                this.f64577k = -1;
                this.f64578l = (byte) -1;
                this.f64579m = -1;
                this.f64568b = bVar.e();
            }

            private c(boolean z11) {
                this.f64575i = -1;
                this.f64577k = -1;
                this.f64578l = (byte) -1;
                this.f64579m = -1;
                this.f64568b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
            }

            /* JADX INFO: compiled from: JvmProtoBuf.java */
            public static final class b extends h.b<c, b> implements p {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private int f64580b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private int f64582d;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private List<Integer> f64585g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                private List<Integer> f64586h;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private int f64581c = 1;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private Object f64583e = "";

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private EnumC1012c f64584f = EnumC1012c.NONE;

                private b() {
                    List<Integer> list = Collections.EMPTY_LIST;
                    this.f64585g = list;
                    this.f64586h = list;
                    r();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static b o() {
                    return new b();
                }

                private void p() {
                    if ((this.f64580b & 32) != 32) {
                        this.f64586h = new ArrayList(this.f64586h);
                        this.f64580b |= 32;
                    }
                }

                private void q() {
                    if ((this.f64580b & 16) != 16) {
                        this.f64585g = new ArrayList(this.f64585g);
                        this.f64580b |= 16;
                    }
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
                /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarM = m();
                    if (cVarM.isInitialized()) {
                        return cVarM;
                    }
                    throw a.AbstractC0646a.c(cVarM);
                }

                public c m() {
                    c cVar = new c(this);
                    int i11 = this.f64580b;
                    int i12 = (i11 & 1) != 1 ? 0 : 1;
                    cVar.f64570d = this.f64581c;
                    if ((i11 & 2) == 2) {
                        i12 |= 2;
                    }
                    cVar.f64571e = this.f64582d;
                    if ((i11 & 4) == 4) {
                        i12 |= 4;
                    }
                    cVar.f64572f = this.f64583e;
                    if ((i11 & 8) == 8) {
                        i12 |= 8;
                    }
                    cVar.f64573g = this.f64584f;
                    if ((this.f64580b & 16) == 16) {
                        this.f64585g = Collections.unmodifiableList(this.f64585g);
                        this.f64580b &= -17;
                    }
                    cVar.f64574h = this.f64585g;
                    if ((this.f64580b & 32) == 32) {
                        this.f64586h = Collections.unmodifiableList(this.f64586h);
                        this.f64580b &= -33;
                    }
                    cVar.f64576j = this.f64586h;
                    cVar.f64569c = i12;
                    return cVar;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
                /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
                public b d() {
                    return o().i(m());
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
                /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public r50.a.e.c.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
                    /*
                        r2 = this;
                        r0 = 0
                        kotlin.reflect.jvm.internal.impl.protobuf.q<r50.a$e$c> r1 = r50.a.e.c.f64567o     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                        r50.a$e$c r3 = (r50.a.e.c) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                        r50.a$e$c r4 = (r50.a.e.c) r4     // Catch: java.lang.Throwable -> Lf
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
                    throw new UnsupportedOperationException("Method not decompiled: r50.a.e.c.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):r50.a$e$c$b");
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
                /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
                public b i(c cVar) {
                    if (cVar == c.x()) {
                        return this;
                    }
                    if (cVar.K()) {
                        w(cVar.B());
                    }
                    if (cVar.J()) {
                        v(cVar.z());
                    }
                    if (cVar.L()) {
                        this.f64580b |= 4;
                        this.f64583e = cVar.f64572f;
                    }
                    if (cVar.I()) {
                        u(cVar.y());
                    }
                    if (!cVar.f64574h.isEmpty()) {
                        if (this.f64585g.isEmpty()) {
                            this.f64585g = cVar.f64574h;
                            this.f64580b &= -17;
                        } else {
                            q();
                            this.f64585g.addAll(cVar.f64574h);
                        }
                    }
                    if (!cVar.f64576j.isEmpty()) {
                        if (this.f64586h.isEmpty()) {
                            this.f64586h = cVar.f64576j;
                            this.f64580b &= -33;
                        } else {
                            p();
                            this.f64586h.addAll(cVar.f64576j);
                        }
                    }
                    j(e().b(cVar.f64568b));
                    return this;
                }

                public b u(EnumC1012c enumC1012c) {
                    enumC1012c.getClass();
                    this.f64580b |= 8;
                    this.f64584f = enumC1012c;
                    return this;
                }

                public b v(int i11) {
                    this.f64580b |= 2;
                    this.f64582d = i11;
                    return this;
                }

                public b w(int i11) {
                    this.f64580b |= 1;
                    this.f64581c = i11;
                    return this;
                }

                private void r() {
                }
            }

            private c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, f fVar) throws InvalidProtocolBufferException {
                this.f64575i = -1;
                this.f64577k = -1;
                this.f64578l = (byte) -1;
                this.f64579m = -1;
                M();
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
                                    this.f64569c |= 1;
                                    this.f64570d = eVar.s();
                                } else if (iK == 16) {
                                    this.f64569c |= 2;
                                    this.f64571e = eVar.s();
                                } else if (iK == 24) {
                                    int iN = eVar.n();
                                    EnumC1012c enumC1012cA = EnumC1012c.a(iN);
                                    if (enumC1012cA == null) {
                                        codedOutputStreamJ.o0(iK);
                                        codedOutputStreamJ.o0(iN);
                                    } else {
                                        this.f64569c |= 8;
                                        this.f64573g = enumC1012cA;
                                    }
                                } else if (iK == 32) {
                                    if ((i11 & 16) != 16) {
                                        this.f64574h = new ArrayList();
                                        i11 |= 16;
                                    }
                                    this.f64574h.add(Integer.valueOf(eVar.s()));
                                } else if (iK == 34) {
                                    int iJ = eVar.j(eVar.A());
                                    if ((i11 & 16) != 16 && eVar.e() > 0) {
                                        this.f64574h = new ArrayList();
                                        i11 |= 16;
                                    }
                                    while (eVar.e() > 0) {
                                        this.f64574h.add(Integer.valueOf(eVar.s()));
                                    }
                                    eVar.i(iJ);
                                } else if (iK == 40) {
                                    if ((i11 & 32) != 32) {
                                        this.f64576j = new ArrayList();
                                        i11 |= 32;
                                    }
                                    this.f64576j.add(Integer.valueOf(eVar.s()));
                                } else if (iK == 42) {
                                    int iJ2 = eVar.j(eVar.A());
                                    if ((i11 & 32) != 32 && eVar.e() > 0) {
                                        this.f64576j = new ArrayList();
                                        i11 |= 32;
                                    }
                                    while (eVar.e() > 0) {
                                        this.f64576j.add(Integer.valueOf(eVar.s()));
                                    }
                                    eVar.i(iJ2);
                                } else if (iK != 50) {
                                    if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                                    }
                                } else {
                                    kotlin.reflect.jvm.internal.impl.protobuf.d dVarL = eVar.l();
                                    this.f64569c |= 4;
                                    this.f64572f = dVarL;
                                }
                            }
                            z11 = true;
                        } catch (Throwable th2) {
                            if ((i11 & 16) == 16) {
                                this.f64574h = Collections.unmodifiableList(this.f64574h);
                            }
                            if ((i11 & 32) == 32) {
                                this.f64576j = Collections.unmodifiableList(this.f64576j);
                            }
                            try {
                                codedOutputStreamJ.I();
                            } catch (IOException unused) {
                            } catch (Throwable th3) {
                                this.f64568b = bVarP.s();
                                throw th3;
                            }
                            this.f64568b = bVarP.s();
                            g();
                            throw th2;
                        }
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.i(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
                    }
                }
                if ((i11 & 16) == 16) {
                    this.f64574h = Collections.unmodifiableList(this.f64574h);
                }
                if ((i11 & 32) == 32) {
                    this.f64576j = Collections.unmodifiableList(this.f64576j);
                }
                try {
                    codedOutputStreamJ.I();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.f64568b = bVarP.s();
                    throw th4;
                }
                this.f64568b = bVarP.s();
                g();
            }
        }

        private e(h.b bVar) {
            super(bVar);
            this.f64560e = -1;
            this.f64561f = (byte) -1;
            this.f64562g = -1;
            this.f64557b = bVar.e();
        }

        private e(boolean z11) {
            this.f64560e = -1;
            this.f64561f = (byte) -1;
            this.f64562g = -1;
            this.f64557b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
        }

        private e(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, f fVar) throws InvalidProtocolBufferException {
            this.f64560e = -1;
            this.f64561f = (byte) -1;
            this.f64562g = -1;
            t();
            d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
            boolean z11 = false;
            int i11 = 0;
            while (!z11) {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK == 10) {
                                if ((i11 & 1) != 1) {
                                    this.f64558c = new ArrayList();
                                    i11 |= 1;
                                }
                                this.f64558c.add((c) eVar.u(c.f64567o, fVar));
                            } else if (iK == 40) {
                                if ((i11 & 2) != 2) {
                                    this.f64559d = new ArrayList();
                                    i11 |= 2;
                                }
                                this.f64559d.add(Integer.valueOf(eVar.s()));
                            } else if (iK != 42) {
                                if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                                }
                            } else {
                                int iJ = eVar.j(eVar.A());
                                if ((i11 & 2) != 2 && eVar.e() > 0) {
                                    this.f64559d = new ArrayList();
                                    i11 |= 2;
                                }
                                while (eVar.e() > 0) {
                                    this.f64559d.add(Integer.valueOf(eVar.s()));
                                }
                                eVar.i(iJ);
                            }
                        }
                        z11 = true;
                    } catch (InvalidProtocolBufferException e11) {
                        throw e11.i(this);
                    } catch (IOException e12) {
                        throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
                    }
                } catch (Throwable th2) {
                    if ((i11 & 1) == 1) {
                        this.f64558c = Collections.unmodifiableList(this.f64558c);
                    }
                    if ((i11 & 2) == 2) {
                        this.f64559d = Collections.unmodifiableList(this.f64559d);
                    }
                    try {
                        codedOutputStreamJ.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f64557b = bVarP.s();
                        throw th3;
                    }
                    this.f64557b = bVarP.s();
                    g();
                    throw th2;
                }
            }
            if ((i11 & 1) == 1) {
                this.f64558c = Collections.unmodifiableList(this.f64558c);
            }
            if ((i11 & 2) == 2) {
                this.f64559d = Collections.unmodifiableList(this.f64559d);
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f64557b = bVarP.s();
                throw th4;
            }
            this.f64557b = bVarP.s();
            g();
        }

        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class b extends h.b<e, b> implements p {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f64563b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private List<c> f64564c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private List<Integer> f64565d;

            private b() {
                List list = Collections.EMPTY_LIST;
                this.f64564c = list;
                this.f64565d = list;
                r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b o() {
                return new b();
            }

            private void p() {
                if ((this.f64563b & 2) != 2) {
                    this.f64565d = new ArrayList(this.f64565d);
                    this.f64563b |= 2;
                }
            }

            private void q() {
                if ((this.f64563b & 1) != 1) {
                    this.f64564c = new ArrayList(this.f64564c);
                    this.f64563b |= 1;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public e build() {
                e eVarM = m();
                if (eVarM.isInitialized()) {
                    return eVarM;
                }
                throw a.AbstractC0646a.c(eVarM);
            }

            public e m() {
                e eVar = new e(this);
                if ((this.f64563b & 1) == 1) {
                    this.f64564c = Collections.unmodifiableList(this.f64564c);
                    this.f64563b &= -2;
                }
                eVar.f64558c = this.f64564c;
                if ((this.f64563b & 2) == 2) {
                    this.f64565d = Collections.unmodifiableList(this.f64565d);
                    this.f64563b &= -3;
                }
                eVar.f64559d = this.f64565d;
                return eVar;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public b d() {
                return o().i(m());
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public r50.a.e.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.q<r50.a$e> r1 = r50.a.e.f64556i     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    r50.a$e r3 = (r50.a.e) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                    r50.a$e r4 = (r50.a.e) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: r50.a.e.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):r50.a$e$b");
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public b i(e eVar) {
                if (eVar == e.q()) {
                    return this;
                }
                if (!eVar.f64558c.isEmpty()) {
                    if (this.f64564c.isEmpty()) {
                        this.f64564c = eVar.f64558c;
                        this.f64563b &= -2;
                    } else {
                        q();
                        this.f64564c.addAll(eVar.f64558c);
                    }
                }
                if (!eVar.f64559d.isEmpty()) {
                    if (this.f64565d.isEmpty()) {
                        this.f64565d = eVar.f64559d;
                        this.f64563b &= -3;
                    } else {
                        p();
                        this.f64565d.addAll(eVar.f64559d);
                    }
                }
                j(e().b(eVar.f64557b));
                return this;
            }

            private void r() {
            }
        }
    }

    static {
        o50.e eVarM = o50.e.M();
        c cVarP = c.p();
        c cVarP2 = c.p();
        w.b bVar = w.b.MESSAGE;
        f64502a = h.i(eVarM, cVarP, cVarP2, null, 100, bVar, c.class);
        f64503b = h.i(j.m0(), c.p(), c.p(), null, 100, bVar, c.class);
        j jVarM0 = j.m0();
        w.b bVar2 = w.b.INT32;
        f64504c = h.i(jVarM0, 0, null, null, 101, bVar2, Integer.class);
        f64505d = h.i(o.v0(), d.s(), d.s(), null, 100, bVar, d.class);
        f64506e = h.i(o.v0(), 0, null, null, 101, bVar2, Integer.class);
        f64507f = h.h(r.T(), o50.b.t(), null, 100, bVar, false, o50.b.class);
        f64508g = h.i(r.T(), Boolean.FALSE, null, null, 101, w.b.BOOL, Boolean.class);
        f64509h = h.h(t.G(), o50.b.t(), null, 100, bVar, false, o50.b.class);
        f64510i = h.i(o50.c.x0(), 0, null, null, 101, bVar2, Integer.class);
        f64511j = h.h(o50.c.x0(), o.v0(), null, 102, bVar, false, o.class);
        f64512k = h.i(o50.c.x0(), 0, null, null, 103, bVar2, Integer.class);
        f64513l = h.i(o50.c.x0(), 0, null, null, 104, bVar2, Integer.class);
        f64514m = h.i(m.G(), 0, null, null, 101, bVar2, Integer.class);
        f64515n = h.h(m.G(), o.v0(), null, 102, bVar, false, o.class);
    }

    public static void a(f fVar) {
        fVar.a(f64502a);
        fVar.a(f64503b);
        fVar.a(f64504c);
        fVar.a(f64505d);
        fVar.a(f64506e);
        fVar.a(f64507f);
        fVar.a(f64508g);
        fVar.a(f64509h);
        fVar.a(f64510i);
        fVar.a(f64511j);
        fVar.a(f64512k);
        fVar.a(f64513l);
        fVar.a(f64514m);
        fVar.a(f64515n);
    }

    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class b extends h implements p {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final b f64516h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static q<b> f64517i = new C1006a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kotlin.reflect.jvm.internal.impl.protobuf.d f64518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f64519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f64520d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f64521e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f64522f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f64523g;

        /* JADX INFO: renamed from: r50.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        static class C1006a extends kotlin.reflect.jvm.internal.impl.protobuf.b<b> {
            C1006a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public b c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, f fVar) throws InvalidProtocolBufferException {
                return new b(eVar, fVar);
            }
        }

        static {
            b bVar = new b(true);
            f64516h = bVar;
            bVar.u();
        }

        public static b p() {
            return f64516h;
        }

        private void u() {
            this.f64520d = 0;
            this.f64521e = 0;
        }

        public static C1007b v() {
            return C1007b.o();
        }

        public static C1007b x(b bVar) {
            return v().i(bVar);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public void a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.f64519c & 1) == 1) {
                codedOutputStream.a0(1, this.f64520d);
            }
            if ((this.f64519c & 2) == 2) {
                codedOutputStream.a0(2, this.f64521e);
            }
            codedOutputStream.i0(this.f64518b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
        public q<b> getParserForType() {
            return f64517i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public int getSerializedSize() {
            int i11 = this.f64523g;
            if (i11 != -1) {
                return i11;
            }
            int iO = (this.f64519c & 1) == 1 ? CodedOutputStream.o(1, this.f64520d) : 0;
            if ((this.f64519c & 2) == 2) {
                iO += CodedOutputStream.o(2, this.f64521e);
            }
            int size = iO + this.f64518b.size();
            this.f64523g = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
        public final boolean isInitialized() {
            byte b11 = this.f64522f;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            this.f64522f = (byte) 1;
            return true;
        }

        public int q() {
            return this.f64521e;
        }

        public int r() {
            return this.f64520d;
        }

        public boolean s() {
            return (this.f64519c & 2) == 2;
        }

        public boolean t() {
            return (this.f64519c & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public C1007b newBuilderForType() {
            return v();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public C1007b toBuilder() {
            return x(this);
        }

        private b(h.b bVar) {
            super(bVar);
            this.f64522f = (byte) -1;
            this.f64523g = -1;
            this.f64518b = bVar.e();
        }

        private b(boolean z11) {
            this.f64522f = (byte) -1;
            this.f64523g = -1;
            this.f64518b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
        }

        private b(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, f fVar) throws InvalidProtocolBufferException {
            this.f64522f = (byte) -1;
            this.f64523g = -1;
            u();
            d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
            boolean z11 = false;
            while (!z11) {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK == 8) {
                                this.f64519c |= 1;
                                this.f64520d = eVar.s();
                            } else if (iK != 16) {
                                if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                                }
                            } else {
                                this.f64519c |= 2;
                                this.f64521e = eVar.s();
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.f64518b = bVarP.s();
                            throw th3;
                        }
                        this.f64518b = bVarP.s();
                        g();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.i(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
                }
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f64518b = bVarP.s();
                throw th4;
            }
            this.f64518b = bVarP.s();
            g();
        }

        /* JADX INFO: renamed from: r50.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class C1007b extends h.b<b, C1007b> implements p {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f64524b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f64525c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f64526d;

            private C1007b() {
                p();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static C1007b o() {
                return new C1007b();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarM = m();
                if (bVarM.isInitialized()) {
                    return bVarM;
                }
                throw a.AbstractC0646a.c(bVarM);
            }

            public b m() {
                b bVar = new b(this);
                int i11 = this.f64524b;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                bVar.f64520d = this.f64525c;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                bVar.f64521e = this.f64526d;
                bVar.f64519c = i12;
                return bVar;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public C1007b d() {
                return o().i(m());
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public r50.a.b.C1007b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.q<r50.a$b> r1 = r50.a.b.f64517i     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    r50.a$b r3 = (r50.a.b) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                    r50.a$b r4 = (r50.a.b) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: r50.a.b.C1007b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):r50.a$b$b");
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public C1007b i(b bVar) {
                if (bVar == b.p()) {
                    return this;
                }
                if (bVar.t()) {
                    t(bVar.r());
                }
                if (bVar.s()) {
                    s(bVar.q());
                }
                j(e().b(bVar.f64518b));
                return this;
            }

            public C1007b s(int i11) {
                this.f64524b |= 2;
                this.f64526d = i11;
                return this;
            }

            public C1007b t(int i11) {
                this.f64524b |= 1;
                this.f64525c = i11;
                return this;
            }

            private void p() {
            }
        }
    }

    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class c extends h implements p {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final c f64527h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static q<c> f64528i = new C1008a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kotlin.reflect.jvm.internal.impl.protobuf.d f64529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f64530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f64531d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f64532e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f64533f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f64534g;

        /* JADX INFO: renamed from: r50.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        static class C1008a extends kotlin.reflect.jvm.internal.impl.protobuf.b<c> {
            C1008a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public c c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, f fVar) throws InvalidProtocolBufferException {
                return new c(eVar, fVar);
            }
        }

        static {
            c cVar = new c(true);
            f64527h = cVar;
            cVar.u();
        }

        public static c p() {
            return f64527h;
        }

        private void u() {
            this.f64531d = 0;
            this.f64532e = 0;
        }

        public static b v() {
            return b.o();
        }

        public static b x(c cVar) {
            return v().i(cVar);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public void a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.f64530c & 1) == 1) {
                codedOutputStream.a0(1, this.f64531d);
            }
            if ((this.f64530c & 2) == 2) {
                codedOutputStream.a0(2, this.f64532e);
            }
            codedOutputStream.i0(this.f64529b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
        public q<c> getParserForType() {
            return f64528i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public int getSerializedSize() {
            int i11 = this.f64534g;
            if (i11 != -1) {
                return i11;
            }
            int iO = (this.f64530c & 1) == 1 ? CodedOutputStream.o(1, this.f64531d) : 0;
            if ((this.f64530c & 2) == 2) {
                iO += CodedOutputStream.o(2, this.f64532e);
            }
            int size = iO + this.f64529b.size();
            this.f64534g = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
        public final boolean isInitialized() {
            byte b11 = this.f64533f;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            this.f64533f = (byte) 1;
            return true;
        }

        public int q() {
            return this.f64532e;
        }

        public int r() {
            return this.f64531d;
        }

        public boolean s() {
            return (this.f64530c & 2) == 2;
        }

        public boolean t() {
            return (this.f64530c & 1) == 1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return v();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return x(this);
        }

        private c(h.b bVar) {
            super(bVar);
            this.f64533f = (byte) -1;
            this.f64534g = -1;
            this.f64529b = bVar.e();
        }

        private c(boolean z11) {
            this.f64533f = (byte) -1;
            this.f64534g = -1;
            this.f64529b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
        }

        private c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, f fVar) throws InvalidProtocolBufferException {
            this.f64533f = (byte) -1;
            this.f64534g = -1;
            u();
            d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
            boolean z11 = false;
            while (!z11) {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK == 8) {
                                this.f64530c |= 1;
                                this.f64531d = eVar.s();
                            } else if (iK != 16) {
                                if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                                }
                            } else {
                                this.f64530c |= 2;
                                this.f64532e = eVar.s();
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.f64529b = bVarP.s();
                            throw th3;
                        }
                        this.f64529b = bVarP.s();
                        g();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.i(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
                }
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f64529b = bVarP.s();
                throw th4;
            }
            this.f64529b = bVarP.s();
            g();
        }

        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class b extends h.b<c, b> implements p {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f64535b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f64536c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f64537d;

            private b() {
                p();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b o() {
                return new b();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public c build() {
                c cVarM = m();
                if (cVarM.isInitialized()) {
                    return cVarM;
                }
                throw a.AbstractC0646a.c(cVarM);
            }

            public c m() {
                c cVar = new c(this);
                int i11 = this.f64535b;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                cVar.f64531d = this.f64536c;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                cVar.f64532e = this.f64537d;
                cVar.f64530c = i12;
                return cVar;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public b d() {
                return o().i(m());
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public r50.a.c.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.q<r50.a$c> r1 = r50.a.c.f64528i     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    r50.a$c r3 = (r50.a.c) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                    r50.a$c r4 = (r50.a.c) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: r50.a.c.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):r50.a$c$b");
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
            public b i(c cVar) {
                if (cVar == c.p()) {
                    return this;
                }
                if (cVar.t()) {
                    t(cVar.r());
                }
                if (cVar.s()) {
                    s(cVar.q());
                }
                j(e().b(cVar.f64529b));
                return this;
            }

            public b s(int i11) {
                this.f64535b |= 2;
                this.f64537d = i11;
                return this;
            }

            public b t(int i11) {
                this.f64535b |= 1;
                this.f64536c = i11;
                return this;
            }

            private void p() {
            }
        }
    }

    /* JADX INFO: compiled from: JvmProtoBuf.java */
    public static final class d extends h implements p {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final d f64538k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static q<d> f64539l = new C1009a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kotlin.reflect.jvm.internal.impl.protobuf.d f64540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f64541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b f64542d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f64543e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f64544f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c f64545g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private c f64546h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte f64547i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f64548j;

        /* JADX INFO: renamed from: r50.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: JvmProtoBuf.java */
        static class C1009a extends kotlin.reflect.jvm.internal.impl.protobuf.b<d> {
            C1009a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public d c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, f fVar) throws InvalidProtocolBufferException {
                return new d(eVar, fVar);
            }
        }

        static {
            d dVar = new d(true);
            f64538k = dVar;
            dVar.F();
        }

        private void F() {
            this.f64542d = b.p();
            this.f64543e = c.p();
            this.f64544f = c.p();
            this.f64545g = c.p();
            this.f64546h = c.p();
        }

        public static b G() {
            return b.o();
        }

        public static b H(d dVar) {
            return G().i(dVar);
        }

        public static d s() {
            return f64538k;
        }

        public boolean B() {
            return (this.f64541c & 1) == 1;
        }

        public boolean C() {
            return (this.f64541c & 4) == 4;
        }

        public boolean D() {
            return (this.f64541c & 8) == 8;
        }

        public boolean E() {
            return (this.f64541c & 2) == 2;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return G();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return H(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public void a(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.f64541c & 1) == 1) {
                codedOutputStream.d0(1, this.f64542d);
            }
            if ((this.f64541c & 2) == 2) {
                codedOutputStream.d0(2, this.f64543e);
            }
            if ((this.f64541c & 4) == 4) {
                codedOutputStream.d0(3, this.f64544f);
            }
            if ((this.f64541c & 8) == 8) {
                codedOutputStream.d0(4, this.f64545g);
            }
            if ((this.f64541c & 16) == 16) {
                codedOutputStream.d0(5, this.f64546h);
            }
            codedOutputStream.i0(this.f64540b);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h, kotlin.reflect.jvm.internal.impl.protobuf.o
        public q<d> getParserForType() {
            return f64539l;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.o
        public int getSerializedSize() {
            int i11 = this.f64548j;
            if (i11 != -1) {
                return i11;
            }
            int iS = (this.f64541c & 1) == 1 ? CodedOutputStream.s(1, this.f64542d) : 0;
            if ((this.f64541c & 2) == 2) {
                iS += CodedOutputStream.s(2, this.f64543e);
            }
            if ((this.f64541c & 4) == 4) {
                iS += CodedOutputStream.s(3, this.f64544f);
            }
            if ((this.f64541c & 8) == 8) {
                iS += CodedOutputStream.s(4, this.f64545g);
            }
            if ((this.f64541c & 16) == 16) {
                iS += CodedOutputStream.s(5, this.f64546h);
            }
            int size = iS + this.f64540b.size();
            this.f64548j = size;
            return size;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p
        public final boolean isInitialized() {
            byte b11 = this.f64547i;
            if (b11 == 1) {
                return true;
            }
            if (b11 == 0) {
                return false;
            }
            this.f64547i = (byte) 1;
            return true;
        }

        public c t() {
            return this.f64546h;
        }

        public b u() {
            return this.f64542d;
        }

        public c v() {
            return this.f64544f;
        }

        public c x() {
            return this.f64545g;
        }

        public c y() {
            return this.f64543e;
        }

        public boolean z() {
            return (this.f64541c & 16) == 16;
        }

        private d(h.b bVar) {
            super(bVar);
            this.f64547i = (byte) -1;
            this.f64548j = -1;
            this.f64540b = bVar.e();
        }

        private d(boolean z11) {
            this.f64547i = (byte) -1;
            this.f64548j = -1;
            this.f64540b = kotlin.reflect.jvm.internal.impl.protobuf.d.f45156a;
        }

        private d(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, f fVar) throws InvalidProtocolBufferException {
            this.f64547i = (byte) -1;
            this.f64548j = -1;
            F();
            d.b bVarP = kotlin.reflect.jvm.internal.impl.protobuf.d.p();
            CodedOutputStream codedOutputStreamJ = CodedOutputStream.J(bVarP, 1);
            boolean z11 = false;
            while (!z11) {
                try {
                    try {
                        int iK = eVar.K();
                        if (iK != 0) {
                            if (iK == 10) {
                                b.C1007b builder = (this.f64541c & 1) == 1 ? this.f64542d.toBuilder() : null;
                                b bVar = (b) eVar.u(b.f64517i, fVar);
                                this.f64542d = bVar;
                                if (builder != null) {
                                    builder.i(bVar);
                                    this.f64542d = builder.m();
                                }
                                this.f64541c |= 1;
                            } else if (iK == 18) {
                                c.b builder2 = (this.f64541c & 2) == 2 ? this.f64543e.toBuilder() : null;
                                c cVar = (c) eVar.u(c.f64528i, fVar);
                                this.f64543e = cVar;
                                if (builder2 != null) {
                                    builder2.i(cVar);
                                    this.f64543e = builder2.m();
                                }
                                this.f64541c |= 2;
                            } else if (iK == 26) {
                                c.b builder3 = (this.f64541c & 4) == 4 ? this.f64544f.toBuilder() : null;
                                c cVar2 = (c) eVar.u(c.f64528i, fVar);
                                this.f64544f = cVar2;
                                if (builder3 != null) {
                                    builder3.i(cVar2);
                                    this.f64544f = builder3.m();
                                }
                                this.f64541c |= 4;
                            } else if (iK == 34) {
                                c.b builder4 = (this.f64541c & 8) == 8 ? this.f64545g.toBuilder() : null;
                                c cVar3 = (c) eVar.u(c.f64528i, fVar);
                                this.f64545g = cVar3;
                                if (builder4 != null) {
                                    builder4.i(cVar3);
                                    this.f64545g = builder4.m();
                                }
                                this.f64541c |= 8;
                            } else if (iK != 42) {
                                if (!j(eVar, codedOutputStreamJ, fVar, iK)) {
                                }
                            } else {
                                c.b builder5 = (this.f64541c & 16) == 16 ? this.f64546h.toBuilder() : null;
                                c cVar4 = (c) eVar.u(c.f64528i, fVar);
                                this.f64546h = cVar4;
                                if (builder5 != null) {
                                    builder5.i(cVar4);
                                    this.f64546h = builder5.m();
                                }
                                this.f64541c |= 16;
                            }
                        }
                        z11 = true;
                    } catch (Throwable th2) {
                        try {
                            codedOutputStreamJ.I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.f64540b = bVarP.s();
                            throw th3;
                        }
                        this.f64540b = bVarP.s();
                        g();
                        throw th2;
                    }
                } catch (InvalidProtocolBufferException e11) {
                    throw e11.i(this);
                } catch (IOException e12) {
                    throw new InvalidProtocolBufferException(e12.getMessage()).i(this);
                }
            }
            try {
                codedOutputStreamJ.I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f64540b = bVarP.s();
                throw th4;
            }
            this.f64540b = bVarP.s();
            g();
        }

        /* JADX INFO: compiled from: JvmProtoBuf.java */
        public static final class b extends h.b<d, b> implements p {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f64549b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private b f64550c = b.p();

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private c f64551d = c.p();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private c f64552e = c.p();

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private c f64553f = c.p();

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private c f64554g = c.p();

            private b() {
                p();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static b o() {
                return new b();
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.o.a
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public d build() {
                d dVarM = m();
                if (dVarM.isInitialized()) {
                    return dVarM;
                }
                throw a.AbstractC0646a.c(dVarM);
            }

            public d m() {
                d dVar = new d(this);
                int i11 = this.f64549b;
                int i12 = (i11 & 1) != 1 ? 0 : 1;
                dVar.f64542d = this.f64550c;
                if ((i11 & 2) == 2) {
                    i12 |= 2;
                }
                dVar.f64543e = this.f64551d;
                if ((i11 & 4) == 4) {
                    i12 |= 4;
                }
                dVar.f64544f = this.f64552e;
                if ((i11 & 8) == 8) {
                    i12 |= 8;
                }
                dVar.f64545g = this.f64553f;
                if ((i11 & 16) == 16) {
                    i12 |= 16;
                }
                dVar.f64546h = this.f64554g;
                dVar.f64541c = i12;
                return dVar;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public b d() {
                return o().i(m());
            }

            public b q(c cVar) {
                if ((this.f64549b & 16) != 16 || this.f64554g == c.p()) {
                    this.f64554g = cVar;
                } else {
                    this.f64554g = c.x(this.f64554g).i(cVar).m();
                }
                this.f64549b |= 16;
                return this;
            }

            public b r(b bVar) {
                if ((this.f64549b & 1) != 1 || this.f64550c == b.p()) {
                    this.f64550c = bVar;
                } else {
                    this.f64550c = b.x(this.f64550c).i(bVar).m();
                }
                this.f64549b |= 1;
                return this;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0646a
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public r50.a.d.b b(kotlin.reflect.jvm.internal.impl.protobuf.e r3, kotlin.reflect.jvm.internal.impl.protobuf.f r4) throws java.lang.Throwable {
                /*
                    r2 = this;
                    r0 = 0
                    kotlin.reflect.jvm.internal.impl.protobuf.q<r50.a$d> r1 = r50.a.d.f64539l     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    java.lang.Object r3 = r1.c(r3, r4)     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
                    r50.a$d r3 = (r50.a.d) r3     // Catch: java.lang.Throwable -> Lf kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L11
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
                    r50.a$d r4 = (r50.a.d) r4     // Catch: java.lang.Throwable -> Lf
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
                throw new UnsupportedOperationException("Method not decompiled: r50.a.d.b.b(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.f):r50.a$d$b");
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public b i(d dVar) {
                if (dVar == d.s()) {
                    return this;
                }
                if (dVar.B()) {
                    r(dVar.u());
                }
                if (dVar.E()) {
                    w(dVar.y());
                }
                if (dVar.C()) {
                    u(dVar.v());
                }
                if (dVar.D()) {
                    v(dVar.x());
                }
                if (dVar.z()) {
                    q(dVar.t());
                }
                j(e().b(dVar.f64540b));
                return this;
            }

            public b u(c cVar) {
                if ((this.f64549b & 4) != 4 || this.f64552e == c.p()) {
                    this.f64552e = cVar;
                } else {
                    this.f64552e = c.x(this.f64552e).i(cVar).m();
                }
                this.f64549b |= 4;
                return this;
            }

            public b v(c cVar) {
                if ((this.f64549b & 8) != 8 || this.f64553f == c.p()) {
                    this.f64553f = cVar;
                } else {
                    this.f64553f = c.x(this.f64553f).i(cVar).m();
                }
                this.f64549b |= 8;
                return this;
            }

            public b w(c cVar) {
                if ((this.f64549b & 2) != 2 || this.f64551d == c.p()) {
                    this.f64551d = cVar;
                } else {
                    this.f64551d = c.x(this.f64551d).i(cVar).m();
                }
                this.f64549b |= 2;
                return this;
            }

            private void p() {
            }
        }
    }
}
