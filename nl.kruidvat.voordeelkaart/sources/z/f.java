package z;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f91302a = Pattern.compile("^[0-1]*$", 2);

    public static String a(int i11, int i12) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String str = com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2;
            if (i11 <= 0) {
                break;
            }
            if ((i11 & 1) == 1) {
                str = "1";
            }
            sb2.insert(0, str);
            i11 >>= 1;
        }
        while (sb2.length() < i12) {
            sb2.insert(0, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2);
        }
        return sb2.toString();
    }
}
