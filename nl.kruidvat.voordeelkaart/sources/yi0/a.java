package yi0;

import bj0.b;
import org.jsoup.nodes.f;
import org.jsoup.parser.r;

/* JADX INFO: compiled from: Jsoup.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static String a(String str, b bVar) {
        return b(str, "", bVar);
    }

    public static String b(String str, String str2, b bVar) {
        if (str2.isEmpty() && bVar.f()) {
            str2 = "https://dummy.example/";
        }
        return new bj0.a(bVar).c(d(str, str2)).C1().b1();
    }

    public static f c(String str) {
        return r.k(str, "");
    }

    public static f d(String str, String str2) {
        return r.l(str, str2);
    }
}
