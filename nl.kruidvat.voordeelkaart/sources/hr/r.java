package hr;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static int a(int i11) {
        boolean z11 = true;
        if (i11 != 0 && i11 != 1) {
            if (i11 == 2) {
                i11 = 2;
            } else {
                z11 = false;
            }
        }
        kq.q.c(z11, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i11));
        return i11;
    }

    public static String b(int i11) {
        if (i11 == 0) {
            return "THROTTLE_BACKGROUND";
        }
        if (i11 == 1) {
            return "THROTTLE_ALWAYS";
        }
        if (i11 == 2) {
            return "THROTTLE_NEVER";
        }
        throw new IllegalArgumentException();
    }
}
