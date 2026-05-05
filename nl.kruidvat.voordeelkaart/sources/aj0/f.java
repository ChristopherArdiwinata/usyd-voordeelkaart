package aj0;

import java.util.Locale;
import org.jsoup.nodes.f;

/* JADX INFO: compiled from: Normalizer.java */
/* JADX INFO: loaded from: classes6.dex */
public final class f {
    public static String a(String str) {
        return str != null ? str.toLowerCase(Locale.ROOT) : "";
    }

    public static String b(String str) {
        return a(str).trim();
    }

    public static String c(String str) {
        return org.jsoup.nodes.a.c(str, f.a.EnumC0907a.xml);
    }
}
