package a;

import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static String f408c;

    static {
        f(false);
    }

    static String a(String str) {
        try {
            byte[] bytes = str.getBytes(f408c);
            StringBuffer stringBuffer = new StringBuffer(bytes.length);
            for (byte b11 : bytes) {
                if (b11 < 33 || b11 > 126 || b11 == 34 || b11 == 37 || b11 == 39 || b11 == 44 || b11 == 92) {
                    stringBuffer.append('%');
                    char cForDigit = Character.forDigit((b11 >> 4) & 15, 16);
                    if (Character.isLetter(cForDigit)) {
                        cForDigit = (char) (cForDigit - ' ');
                    }
                    stringBuffer.append(cForDigit);
                    char cForDigit2 = Character.forDigit(b11 & 15, 16);
                    if (Character.isLetter(cForDigit2)) {
                        cForDigit2 = (char) (cForDigit2 - ' ');
                    }
                    stringBuffer.append(cForDigit2);
                } else {
                    stringBuffer.append((char) b11);
                }
            }
            return stringBuffer.toString();
        } catch (UnsupportedEncodingException unused) {
            return f407b;
        } catch (Exception unused2) {
            return "";
        }
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance(f406a).digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                String hexString = Integer.toHexString(b11 & 255);
                if (hexString.length() == 1) {
                    sb2.append('0');
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    static int c(int i11) {
        return d(String.valueOf(i11));
    }

    public static int d(String str) {
        if (str == null || str.trim().equalsIgnoreCase("")) {
            return -1;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            try {
                char cCharAt = str.charAt(i12);
                if (cCharAt < 128) {
                    i11 += cCharAt;
                }
            } catch (Exception unused) {
                return -2;
            }
        }
        return i11;
    }

    public static long e(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public static /* synthetic */ void f(boolean z11) {
        if (z11) {
            f(false);
        }
        f406a = CircleProgressBar.h("JM^\"\u001f\u001c\u001a");
        f407b = CircleProgressBar.h("lqy7\u0000LBHMEE2cVP");
        f408c = CircleProgressBar.h("LQY\"\u0015");
    }
}
