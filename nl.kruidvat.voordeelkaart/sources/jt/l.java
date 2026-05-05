package jt;

import wt.a0;
import wt.i0;

/* JADX INFO: compiled from: KeyTemplate.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f42690a;

    /* JADX INFO: compiled from: KeyTemplate.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f42691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f42692b;

        static {
            int[] iArr = new int[b.values().length];
            f42692b = iArr;
            try {
                iArr[b.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42692b[b.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42692b[b.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42692b[b.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[i0.values().length];
            f42691a = iArr2;
            try {
                iArr2[i0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f42691a[i0.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f42691a[i0.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f42691a[i0.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: compiled from: KeyTemplate.java */
    public enum b {
        TINK,
        LEGACY,
        RAW,
        CRUNCHY
    }

    private l(a0 a0Var) {
        this.f42690a = a0Var;
    }

    public static l a(String str, byte[] bArr, b bVar) {
        return new l(a0.V().t(str).u(com.google.crypto.tink.shaded.protobuf.h.f(bArr)).s(c(bVar)).build());
    }

    static i0 c(b bVar) {
        int i11 = a.f42692b[bVar.ordinal()];
        if (i11 == 1) {
            return i0.TINK;
        }
        if (i11 == 2) {
            return i0.LEGACY;
        }
        if (i11 == 3) {
            return i0.RAW;
        }
        if (i11 == 4) {
            return i0.CRUNCHY;
        }
        throw new IllegalArgumentException("Unknown output prefix type");
    }

    a0 b() {
        return this.f42690a;
    }
}
