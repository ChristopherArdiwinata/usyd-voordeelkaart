package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import x5.e;

/* JADX INFO: compiled from: InlineTextContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lx5/e$b;", "", "id", "alternateText", "Ll30/j0;", "a", "(Lx5/e$b;Ljava/lang/String;Ljava/lang/String;)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z2 {
    public static final void a(e.b bVar, String str, String str2) {
        if (!(str2.length() > 0)) {
            s2.e.a("alternateText can't be an empty string.");
        }
        bVar.p("androidx.compose.foundation.text.inlineContent", str);
        bVar.h(str2);
        bVar.m();
    }
}
