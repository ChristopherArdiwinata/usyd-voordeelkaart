package androidx.compose.ui.platform;

import android.text.Annotation;
import android.text.SpannableString;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import x5.SpanStyle;
import x5.e;

/* JADX INFO: compiled from: AndroidClipboardManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003*\n\u0010\u0005\"\u00020\u00042\u00020\u0004¨\u0006\u0006"}, d2 = {"Lx5/e;", "", "a", "(Lx5/e;)Ljava/lang/CharSequence;", "Landroid/content/ClipboardManager;", "NativeClipboard", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {
    public static final CharSequence a(x5.e eVar) {
        if (eVar.g().isEmpty()) {
            return eVar.getText();
        }
        SpannableString spannableString = new SpannableString(eVar.getText());
        k1 k1Var = new k1();
        List<e.Range<SpanStyle>> listG = eVar.g();
        int size = listG.size();
        for (int i11 = 0; i11 < size; i11++) {
            e.Range<SpanStyle> range = listG.get(i11);
            SpanStyle g3VarA = range.a();
            int start = range.getStart();
            int end = range.getEnd();
            k1Var.q();
            k1Var.i(g3VarA);
            spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", k1Var.p()), start, end, 33);
        }
        return spannableString;
    }
}
