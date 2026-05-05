package g20;

import java.io.IOException;

/* JADX INFO: compiled from: COSNumber.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final h f31168b = h.f30875g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final h f31169c = h.f30876h;

    public static k A0(String str) throws IOException {
        if (str.length() != 1) {
            if (P0(str)) {
                return new f(str);
            }
            try {
                return str.charAt(0) == '+' ? h.X0(Long.parseLong(str.substring(1))) : h.X0(Long.parseLong(str));
            } catch (NumberFormatException unused) {
                if (((str.startsWith("+") || str.startsWith("-")) ? str.substring(1) : str).matches("[0-9]*")) {
                    return str.startsWith("-") ? h.f30880l : h.f30879k;
                }
                throw new IOException("Not a number: " + str);
            }
        }
        char cCharAt = str.charAt(0);
        if ('0' <= cCharAt && cCharAt <= '9') {
            return h.X0(((long) cCharAt) - 48);
        }
        if (cCharAt == '-' || cCharAt == '.') {
            return h.f30875g;
        }
        throw new IOException("Not a number: " + str);
    }

    private static boolean P0(String str) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '.' || cCharAt == 'e') {
                return true;
            }
        }
        return false;
    }

    public abstract int D0();

    public abstract long W0();

    public abstract float r0();
}
