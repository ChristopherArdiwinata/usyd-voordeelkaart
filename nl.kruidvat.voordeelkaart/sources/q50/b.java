package q50;

import kotlin.reflect.jvm.internal.impl.protobuf.i;
import o50.c;
import o50.l;
import o50.y;

/* JADX INFO: compiled from: Flags.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static final C0970b A;
    public static final C0970b B;
    public static final C0970b C;
    public static final C0970b D;
    public static final C0970b E;
    public static final C0970b F;
    public static final C0970b G;
    public static final C0970b H;
    public static final C0970b I;
    public static final C0970b J;
    public static final C0970b K;
    public static final C0970b L;
    public static final C0970b M;
    public static final C0970b N;
    public static final C0970b O;
    public static final C0970b P;
    public static final C0970b Q;
    public static final C0970b R;
    public static final C0970b S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0970b f62472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0970b f62473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0970b f62474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d<y> f62475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d<l> f62476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d<c.EnumC0877c> f62477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0970b f62478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0970b f62479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0970b f62480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0970b f62481j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0970b f62482k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0970b f62483l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0970b f62484m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0970b f62485n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0970b f62486o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0970b f62487p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d<o50.k> f62488q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0970b f62489r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C0970b f62490s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C0970b f62491t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C0970b f62492u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C0970b f62493v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final C0970b f62494w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final C0970b f62495x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final C0970b f62496y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final C0970b f62497z;

    /* JADX INFO: renamed from: q50.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Flags.java */
    public static class C0970b extends d<Boolean> {
        public C0970b(int i11) {
            super(i11, 1);
        }

        @Override // q50.b.d
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Boolean d(int i11) {
            return Boolean.valueOf((i11 & (1 << this.f62499a)) != 0);
        }

        @Override // q50.b.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int e(Boolean bool) {
            if (bool.booleanValue()) {
                return 1 << this.f62499a;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: Flags.java */
    private static class c<E extends i.a> extends d<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final E[] f62498c;

        public c(int i11, E[] eArr) {
            super(i11, g(eArr));
            this.f62498c = eArr;
        }

        private static /* synthetic */ void f(int i11) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }

        private static <E> int g(E[] eArr) {
            if (eArr == null) {
                f(0);
            }
            int length = eArr.length - 1;
            if (length == 0) {
                return 1;
            }
            for (int i11 = 31; i11 >= 0; i11--) {
                if (((1 << i11) & length) != 0) {
                    return i11 + 1;
                }
            }
            throw new IllegalStateException("Empty enum: " + eArr.getClass());
        }

        @Override // q50.b.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public E d(int i11) {
            int i12 = (1 << this.f62500b) - 1;
            int i13 = this.f62499a;
            int i14 = (i11 & (i12 << i13)) >> i13;
            for (E e11 : this.f62498c) {
                if (e11.getNumber() == i14) {
                    return e11;
                }
            }
            return null;
        }

        @Override // q50.b.d
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int e(E e11) {
            return e11.getNumber() << this.f62499a;
        }
    }

    /* JADX INFO: compiled from: Flags.java */
    public static abstract class d<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f62499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f62500b;

        /* JADX WARN: Incorrect types in method signature: <E::Lkotlin/reflect/jvm/internal/impl/protobuf/i$a;>(Lq50/b$d<*>;[TE;)Lq50/b$d<TE;>; */
        public static d a(d dVar, i.a[] aVarArr) {
            return new c(dVar.f62499a + dVar.f62500b, aVarArr);
        }

        public static C0970b b(d<?> dVar) {
            return new C0970b(dVar.f62499a + dVar.f62500b);
        }

        public static C0970b c() {
            return new C0970b(0);
        }

        public abstract E d(int i11);

        public abstract int e(E e11);

        private d(int i11, int i12) {
            this.f62499a = i11;
            this.f62500b = i12;
        }
    }

    static {
        C0970b c0970bC = d.c();
        f62472a = c0970bC;
        f62473b = d.b(c0970bC);
        C0970b c0970bC2 = d.c();
        f62474c = c0970bC2;
        d<y> dVarA = d.a(c0970bC2, y.values());
        f62475d = dVarA;
        d<l> dVarA2 = d.a(dVarA, l.values());
        f62476e = dVarA2;
        d<c.EnumC0877c> dVarA3 = d.a(dVarA2, c.EnumC0877c.values());
        f62477f = dVarA3;
        C0970b c0970bB = d.b(dVarA3);
        f62478g = c0970bB;
        C0970b c0970bB2 = d.b(c0970bB);
        f62479h = c0970bB2;
        C0970b c0970bB3 = d.b(c0970bB2);
        f62480i = c0970bB3;
        C0970b c0970bB4 = d.b(c0970bB3);
        f62481j = c0970bB4;
        C0970b c0970bB5 = d.b(c0970bB4);
        f62482k = c0970bB5;
        C0970b c0970bB6 = d.b(c0970bB5);
        f62483l = c0970bB6;
        f62484m = d.b(c0970bB6);
        C0970b c0970bB7 = d.b(dVarA);
        f62485n = c0970bB7;
        C0970b c0970bB8 = d.b(c0970bB7);
        f62486o = c0970bB8;
        f62487p = d.b(c0970bB8);
        d<o50.k> dVarA4 = d.a(dVarA2, o50.k.values());
        f62488q = dVarA4;
        C0970b c0970bB9 = d.b(dVarA4);
        f62489r = c0970bB9;
        C0970b c0970bB10 = d.b(c0970bB9);
        f62490s = c0970bB10;
        C0970b c0970bB11 = d.b(c0970bB10);
        f62491t = c0970bB11;
        C0970b c0970bB12 = d.b(c0970bB11);
        f62492u = c0970bB12;
        C0970b c0970bB13 = d.b(c0970bB12);
        f62493v = c0970bB13;
        C0970b c0970bB14 = d.b(c0970bB13);
        f62494w = c0970bB14;
        C0970b c0970bB15 = d.b(c0970bB14);
        f62495x = c0970bB15;
        C0970b c0970bB16 = d.b(c0970bB15);
        f62496y = c0970bB16;
        f62497z = d.b(c0970bB16);
        C0970b c0970bB17 = d.b(dVarA4);
        A = c0970bB17;
        C0970b c0970bB18 = d.b(c0970bB17);
        B = c0970bB18;
        C0970b c0970bB19 = d.b(c0970bB18);
        C = c0970bB19;
        C0970b c0970bB20 = d.b(c0970bB19);
        D = c0970bB20;
        C0970b c0970bB21 = d.b(c0970bB20);
        E = c0970bB21;
        C0970b c0970bB22 = d.b(c0970bB21);
        F = c0970bB22;
        C0970b c0970bB23 = d.b(c0970bB22);
        G = c0970bB23;
        C0970b c0970bB24 = d.b(c0970bB23);
        H = c0970bB24;
        C0970b c0970bB25 = d.b(c0970bB24);
        I = c0970bB25;
        J = d.b(c0970bB25);
        C0970b c0970bB26 = d.b(c0970bC2);
        K = c0970bB26;
        C0970b c0970bB27 = d.b(c0970bB26);
        L = c0970bB27;
        M = d.b(c0970bB27);
        C0970b c0970bB28 = d.b(dVarA2);
        N = c0970bB28;
        C0970b c0970bB29 = d.b(c0970bB28);
        O = c0970bB29;
        P = d.b(c0970bB29);
        C0970b c0970bC3 = d.c();
        Q = c0970bC3;
        R = d.b(c0970bC3);
        S = d.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void a(int r5) {
        /*
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r2 = 2
            r3 = 1
            if (r5 == r3) goto L2b
            if (r5 == r2) goto L26
            r4 = 5
            if (r5 == r4) goto L2b
            r4 = 6
            if (r5 == r4) goto L21
            r4 = 8
            if (r5 == r4) goto L2b
            r4 = 9
            if (r5 == r4) goto L21
            r4 = 11
            if (r5 == r4) goto L2b
            java.lang.String r4 = "visibility"
            r0[r1] = r4
            goto L2f
        L21:
            java.lang.String r4 = "memberKind"
            r0[r1] = r4
            goto L2f
        L26:
            java.lang.String r4 = "kind"
            r0[r1] = r4
            goto L2f
        L2b:
            java.lang.String r4 = "modality"
            r0[r1] = r4
        L2f:
            java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags"
            r0[r3] = r1
            switch(r5) {
                case 3: goto L4a;
                case 4: goto L45;
                case 5: goto L45;
                case 6: goto L45;
                case 7: goto L40;
                case 8: goto L40;
                case 9: goto L40;
                case 10: goto L3b;
                case 11: goto L3b;
                default: goto L36;
            }
        L36:
            java.lang.String r5 = "getClassFlags"
            r0[r2] = r5
            goto L4e
        L3b:
            java.lang.String r5 = "getAccessorFlags"
            r0[r2] = r5
            goto L4e
        L40:
            java.lang.String r5 = "getPropertyFlags"
            r0[r2] = r5
            goto L4e
        L45:
            java.lang.String r5 = "getFunctionFlags"
            r0[r2] = r5
            goto L4e
        L4a:
            java.lang.String r5 = "getConstructorFlags"
            r0[r2] = r5
        L4e:
            java.lang.String r5 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r5 = java.lang.String.format(r5, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q50.b.a(int):void");
    }

    public static int b(boolean z11, y yVar, l lVar, boolean z12, boolean z13, boolean z14) {
        if (yVar == null) {
            a(10);
        }
        if (lVar == null) {
            a(11);
        }
        return f62474c.e(Boolean.valueOf(z11)) | f62476e.e(lVar) | f62475d.e(yVar) | N.e(Boolean.valueOf(z12)) | O.e(Boolean.valueOf(z13)) | P.e(Boolean.valueOf(z14));
    }
}
