package p4;

import android.os.Build;
import android.view.autofill.AutofillValue;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import p4.z;

/* JADX INFO: compiled from: FillableData.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lp4/z$a;", "", "textValue", "Lp4/z;", "b", "(Lp4/z$a;Ljava/lang/CharSequence;)Lp4/z;", "", "booleanValue", "a", "(Lp4/z$a;Z)Lp4/z;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 {
    public static final z a(z.Companion companion, boolean z11) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new k(AutofillValue.forToggle(z11));
        }
        return null;
    }

    public static final z b(z.Companion companion, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new k(AutofillValue.forText(charSequence));
        }
        return null;
    }
}
