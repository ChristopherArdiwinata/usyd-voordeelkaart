package yq;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SimpleDateFormat f91125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SimpleDateFormat f91126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final StringBuilder f91127c;

    static {
        Locale locale = Locale.ROOT;
        f91125a = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", locale);
        f91126b = new SimpleDateFormat("MM-dd HH:mm:ss", locale);
        f91127c = new StringBuilder(33);
    }

    public static String a(long j11) {
        String string;
        StringBuilder sb2 = f91127c;
        synchronized (sb2) {
            sb2.setLength(0);
            b(j11, sb2);
            string = sb2.toString();
        }
        return string;
    }

    public static StringBuilder b(long j11, StringBuilder sb2) {
        if (j11 == 0) {
            sb2.append("0s");
            return sb2;
        }
        sb2.ensureCapacity(sb2.length() + 27);
        boolean z11 = false;
        if (j11 < 0) {
            sb2.append("-");
            if (j11 != Long.MIN_VALUE) {
                j11 = -j11;
            } else {
                j11 = Long.MAX_VALUE;
                z11 = true;
            }
        }
        if (j11 >= 86400000) {
            sb2.append(j11 / 86400000);
            sb2.append("d");
            j11 %= 86400000;
        }
        if (true == z11) {
            j11 = 25975808;
        }
        if (j11 >= 3600000) {
            sb2.append(j11 / 3600000);
            sb2.append("h");
            j11 %= 3600000;
        }
        if (j11 >= 60000) {
            sb2.append(j11 / 60000);
            sb2.append("m");
            j11 %= 60000;
        }
        if (j11 >= 1000) {
            sb2.append(j11 / 1000);
            sb2.append("s");
            j11 %= 1000;
        }
        if (j11 > 0) {
            sb2.append(j11);
            sb2.append("ms");
        }
        return sb2;
    }
}
