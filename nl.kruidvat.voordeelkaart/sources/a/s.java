package a;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static char[] f369a;

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String a(String str) {
        if (f369a == null) {
            f369a = new char[32767];
            int i11 = 3;
            for (int i12 = 0; i12 < 32767; i12++) {
                i11 = ((i11 + (i11 ^ i12)) + 90) % 63;
                f369a[i12] = (char) i11;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i13 = 0; i13 < str.length(); i13++) {
            cArr[i13] = (char) (cArr[i13] + ((char) (charArray[i13] ^ f369a[i13])));
        }
        return new String(cArr);
    }

    public static String b(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 + 1;
            char cCharAt = str.charAt(i11);
            int i13 = 1;
            while (i12 < length && cCharAt == str.charAt(i12)) {
                i13++;
                i12++;
            }
            if (i13 > 1) {
                sb2.append(String.valueOf(i13));
            }
            sb2.append(cCharAt);
            i11 = i12;
        }
        return sb2.toString();
    }
}
