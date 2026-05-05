package m7;

import android.text.Html;
import android.text.Spanned;

/* JADX INFO: compiled from: HtmlCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: compiled from: HtmlCompat.java */
    static class a {
        static Spanned a(String str, int i11) {
            return Html.fromHtml(str, i11);
        }
    }

    public static Spanned a(String str, int i11) {
        return a.a(str, i11);
    }
}
