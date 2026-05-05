package z;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f91288a = Pattern.compile("^[0-1]*$", 2);

    public static String a(String str) {
        if (!f91288a.matcher(str).matches()) {
            OTLogger.a(6, "GPPBase64UrlEncoder", "Base64Url encoding failed");
        }
        while (str.length() % 6 > 0) {
            str = str + 0;
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 <= str.length() - 6) {
            int i12 = i11 + 6;
            String strSubstring = str.substring(i11, i12);
            try {
                if (!f.f91302a.matcher(strSubstring).matches()) {
                    OTLogger.a(6, "GPPIntegerEncoder", "Integer decode failed");
                }
                int i13 = 0;
                int i14 = 0;
                while (i13 < strSubstring.length()) {
                    int i15 = i13 + 1;
                    if (strSubstring.charAt(strSubstring.length() - i15) == '1') {
                        i14 += 1 << i13;
                    }
                    i13 = i15;
                }
                sb2.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".charAt(i14));
                i11 = i12;
            } catch (Exception unused) {
                OTLogger.a(6, "GPPBase64UrlEncoder", "Base64Url encoding failed");
            }
        }
        return sb2.toString();
    }
}
