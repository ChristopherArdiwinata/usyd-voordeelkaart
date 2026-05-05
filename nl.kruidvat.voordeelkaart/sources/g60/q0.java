package g60;

import p40.b;

/* JADX INFO: compiled from: ProtoEnumFlagsUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 {

    /* JADX INFO: compiled from: ProtoEnumFlagsUtils.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f31429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f31430c;

        static {
            int[] iArr = new int[o50.k.values().length];
            try {
                iArr[o50.k.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o50.k.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o50.k.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o50.k.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f31428a = iArr;
            int[] iArr2 = new int[b.a.values().length];
            try {
                iArr2[b.a.DECLARATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[b.a.FAKE_OVERRIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[b.a.DELEGATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[b.a.SYNTHESIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f31429b = iArr2;
            int[] iArr3 = new int[o50.y.values().length];
            try {
                iArr3[o50.y.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[o50.y.PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[o50.y.PRIVATE_TO_THIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[o50.y.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[o50.y.PUBLIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[o50.y.LOCAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f31430c = iArr3;
        }
    }

    public static final p40.u a(p0 p0Var, o50.y yVar) {
        kotlin.jvm.internal.s.i(p0Var, "<this>");
        switch (yVar == null ? -1 : a.f31430c[yVar.ordinal()]) {
            case 1:
                p40.u INTERNAL = p40.t.f60942d;
                kotlin.jvm.internal.s.h(INTERNAL, "INTERNAL");
                return INTERNAL;
            case 2:
                p40.u PRIVATE = p40.t.f60939a;
                kotlin.jvm.internal.s.h(PRIVATE, "PRIVATE");
                return PRIVATE;
            case 3:
                p40.u PRIVATE_TO_THIS = p40.t.f60940b;
                kotlin.jvm.internal.s.h(PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                return PRIVATE_TO_THIS;
            case 4:
                p40.u PROTECTED = p40.t.f60941c;
                kotlin.jvm.internal.s.h(PROTECTED, "PROTECTED");
                return PROTECTED;
            case 5:
                p40.u PUBLIC = p40.t.f60943e;
                kotlin.jvm.internal.s.h(PUBLIC, "PUBLIC");
                return PUBLIC;
            case 6:
                p40.u LOCAL = p40.t.f60944f;
                kotlin.jvm.internal.s.h(LOCAL, "LOCAL");
                return LOCAL;
            default:
                p40.u PRIVATE2 = p40.t.f60939a;
                kotlin.jvm.internal.s.h(PRIVATE2, "PRIVATE");
                return PRIVATE2;
        }
    }

    public static final b.a b(p0 p0Var, o50.k kVar) {
        kotlin.jvm.internal.s.i(p0Var, "<this>");
        int i11 = kVar == null ? -1 : a.f31428a[kVar.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? b.a.DECLARATION : b.a.SYNTHESIZED : b.a.DELEGATION : b.a.FAKE_OVERRIDE : b.a.DECLARATION;
    }
}
