package u00;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import x60.r;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0015\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "a", "(Ljava/lang/String;)Ljava/lang/String;", "criteo_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final String a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (!r.V(str, "//", false, 2, null)) {
            return str;
        }
        return "https:" + str;
    }
}
