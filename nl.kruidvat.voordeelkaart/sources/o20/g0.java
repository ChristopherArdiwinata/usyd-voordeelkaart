package o20;

import java.util.Locale;

/* JADX INFO: compiled from: UniUtil.java */
/* JADX INFO: loaded from: classes5.dex */
final class g0 {
    static String a(int i11) {
        String upperCase = Integer.toString(i11, 16).toUpperCase(Locale.US);
        int length = upperCase.length();
        if (length == 1) {
            return "uni000" + upperCase;
        }
        if (length == 2) {
            return "uni00" + upperCase;
        }
        if (length != 3) {
            return "uni" + upperCase;
        }
        return "uni0" + upperCase;
    }
}
