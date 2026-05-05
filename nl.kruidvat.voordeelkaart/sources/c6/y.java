package c6;

import android.view.inputmethod.ExtractedText;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import x5.z3;

/* JADX INFO: compiled from: InputState.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lc6/t0;", "Landroid/view/inputmethod/ExtractedText;", "a", "(Lc6/t0;)Landroid/view/inputmethod/ExtractedText;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y {
    public static final ExtractedText a(TextFieldValue textFieldValue) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = textFieldValue.l();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = textFieldValue.l().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = z3.l(textFieldValue.getSelection());
        extractedText.selectionEnd = z3.k(textFieldValue.getSelection());
        extractedText.flags = !x60.r.a0(textFieldValue.l(), '\n', false, 2, null) ? 1 : 0;
        return extractedText;
    }
}
