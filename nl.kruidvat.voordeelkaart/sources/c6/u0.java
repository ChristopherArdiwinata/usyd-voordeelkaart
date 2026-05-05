package c6;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import x5.z3;

/* JADX INFO: compiled from: TextFieldValue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lc6/t0;", "", "maxChars", "Lx5/e;", "c", "(Lc6/t0;I)Lx5/e;", "b", "a", "(Lc6/t0;)Lx5/e;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u0 {
    public static final x5.e a(TextFieldValue textFieldValue) {
        return textFieldValue.getText().s(textFieldValue.getSelection());
    }

    public static final x5.e b(TextFieldValue textFieldValue, int i11) {
        x5.e text = textFieldValue.getText();
        int iK = z3.k(textFieldValue.getSelection());
        int iK2 = z3.k(textFieldValue.getSelection());
        int length = iK2 + i11;
        if (((i11 ^ length) & (iK2 ^ length)) < 0) {
            length = textFieldValue.l().length();
        }
        return text.subSequence(iK, Math.min(length, textFieldValue.l().length()));
    }

    public static final x5.e c(TextFieldValue textFieldValue, int i11) {
        x5.e text = textFieldValue.getText();
        int iL = z3.l(textFieldValue.getSelection());
        int i12 = iL - i11;
        if (((i11 ^ iL) & (iL ^ i12)) < 0) {
            i12 = 0;
        }
        return text.subSequence(Math.max(0, i12), z3.l(textFieldValue.getSelection()));
    }
}
