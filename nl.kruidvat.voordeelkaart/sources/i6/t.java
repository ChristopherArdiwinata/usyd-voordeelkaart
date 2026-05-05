package i6;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import x5.i3;

/* JADX INFO: compiled from: TextIndent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Li6/s;", "start", "stop", "", "fraction", "a", "(Li6/s;Li6/s;F)Li6/s;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {
    public static final TextIndent a(TextIndent textIndent, TextIndent textIndent2, float f11) {
        return new TextIndent(i3.f(textIndent.getFirstLine(), textIndent2.getFirstLine(), f11), i3.f(textIndent.getRestLine(), textIndent2.getRestLine(), f11), null);
    }
}
