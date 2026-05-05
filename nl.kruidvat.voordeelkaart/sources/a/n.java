package a;

import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public class n {
    public static String a(String str) {
        return new String(Base64.decode(str, 0));
    }

    public static String b(String str) {
        return Base64.encodeToString(str.getBytes(), 0);
    }
}
