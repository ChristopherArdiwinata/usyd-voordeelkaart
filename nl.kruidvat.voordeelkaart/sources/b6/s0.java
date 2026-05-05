package b6;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformTypefaces.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a'\u0010\b\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lb6/p0;", "a", "()Lb6/p0;", "Landroid/graphics/Typeface;", "Lb6/d0;", "variationSettings", "Landroid/content/Context;", "context", "c", "(Landroid/graphics/Typeface;Lb6/d0;Landroid/content/Context;)Landroid/graphics/Typeface;", "", "name", "Lb6/e0;", "fontWeight", "b", "(Ljava/lang/String;Lb6/e0;)Ljava/lang/String;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s0 {
    public static final p0 a() {
        return Build.VERSION.SDK_INT >= 28 ? new q0() : new r0();
    }

    public static final String b(String str, FontWeight fontWeight) {
        int iQ = fontWeight.q() / 100;
        if (iQ >= 0 && iQ < 2) {
            return str + "-thin";
        }
        if (2 <= iQ && iQ < 4) {
            return str + "-light";
        }
        if (iQ == 4) {
            return str;
        }
        if (iQ == 5) {
            return str + "-medium";
        }
        if ((6 <= iQ && iQ < 8) || 8 > iQ || iQ >= 11) {
            return str;
        }
        return str + "-black";
    }

    public static final Typeface c(Typeface typeface, d0 d0Var, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? w0.f9797a.a(typeface, d0Var, context) : typeface;
    }
}
