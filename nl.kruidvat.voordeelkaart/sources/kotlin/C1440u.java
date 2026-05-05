package kotlin;

import android.graphics.Color;
import android.text.Html;
import android.text.Spanned;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.VideoMedia;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import v4.t1;
import x60.r;

/* JADX INFO: renamed from: ca0.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: StringExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\t\"\u0015\u0010\r\u001a\u00020\n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"", "", "d", "(Ljava/lang/String;)I", "Landroid/text/Spanned;", "c", "(Ljava/lang/String;)Landroid/text/Spanned;", "Lcom/ovolab/asw/consumer2/network/model/product/VideoMedia;", "a", "(Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/product/VideoMedia;", "Lv4/r1;", "b", "(Ljava/lang/String;)J", "color", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1440u {
    public static final VideoMedia a(String str) {
        String str2;
        int iO0;
        String str3;
        String str4;
        if (str != null) {
            try {
                str2 = str;
                iO0 = r.o0(str2, "https://player.vimeo.com/video/", 0, false, 6, null);
            } catch (Exception unused) {
            }
        } else {
            str2 = str;
            iO0 = -1;
        }
        if (iO0 > 0) {
            if (str2 != null) {
                String strSubstring = str2.substring(iO0);
                s.h(strSubstring, "substring(...)");
                str3 = strSubstring;
            } else {
                str3 = null;
            }
            int iO02 = str3 != null ? r.o0(str3, "\"", 0, false, 6, null) : -1;
            if (iO02 > 0) {
                if (str3 != null) {
                    String strSubstring2 = str3.substring(31, iO02);
                    s.h(strSubstring2, "substring(...)");
                    str4 = strSubstring2;
                } else {
                    str4 = null;
                }
                return new VideoMedia(str4, "VIMEO", str4, null, null, null, null, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
            }
        }
        return null;
    }

    public static final long b(String str) {
        s.i(str, "<this>");
        return t1.b(Color.parseColor(str));
    }

    public static final Spanned c(String str) {
        s.i(str, "<this>");
        return Html.fromHtml(str, 0);
    }

    public static final int d(String str) {
        s.i(str, "<this>");
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }
}
