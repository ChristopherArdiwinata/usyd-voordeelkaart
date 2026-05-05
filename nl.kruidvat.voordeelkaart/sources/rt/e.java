package rt;

import java.security.GeneralSecurityException;
import wt.i0;
import wt.y;

/* JADX INFO: compiled from: LegacyProtoKey.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends jt.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f66255a;

    /* JADX INFO: compiled from: LegacyProtoKey.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f66256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f66257b;

        static {
            int[] iArr = new int[y.c.values().length];
            f66257b = iArr;
            try {
                iArr[y.c.SYMMETRIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66257b[y.c.ASYMMETRIC_PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[i0.values().length];
            f66256a = iArr2;
            try {
                iArr2[i0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f66256a[i0.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f66256a[i0.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f66256a[i0.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public e(o oVar, jt.y yVar) throws GeneralSecurityException {
        a(oVar, yVar);
        this.f66255a = oVar;
    }

    private static void a(o oVar, jt.y yVar) throws GeneralSecurityException {
        int i11 = a.f66257b[oVar.d().ordinal()];
        if (i11 == 1 || i11 == 2) {
            jt.y.b(yVar);
        }
    }
}
