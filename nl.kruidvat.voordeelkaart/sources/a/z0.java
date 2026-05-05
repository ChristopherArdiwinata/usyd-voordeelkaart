package a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f456a = 2901;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f457b = 3931;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static String f458c;

    static {
        a(false);
    }

    public static /* synthetic */ void a(boolean z11) {
        if (z11) {
            a(false);
        }
        f458c = s.a("mxvhAj\u0001N_Z\\\u0007LH\f[lGKz _T\u0013\b");
    }

    public static void b(float[] fArr) {
        Objects.requireNonNull(fArr);
        int length = fArr.length;
        if (Integer.bitCount(length) != 1) {
            throw new IllegalArgumentException(f458c);
        }
        c(fArr, 0, length, new float[length]);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void c(float[] r12, int r13, int r14, float[] r15) {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.z0.c(float[], int, int, float[]):void");
    }
}
