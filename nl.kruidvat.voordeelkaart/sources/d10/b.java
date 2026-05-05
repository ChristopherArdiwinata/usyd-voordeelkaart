package d10;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MaskWatcher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, d2 = {"Ld10/b;", "Landroid/text/TextWatcher;", "", "mask", "<init>", "(Ljava/lang/String;)V", "", "charSequence", "", "start", "count", "after", "Ll30/j0;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "editable", "afterTextChanged", "(Landroid/text/Editable;)V", "a", "Ljava/lang/String;", "", "b", "Z", "isRunning", "c", "isDeleting", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mask;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isRunning;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isDeleting;

    public b(String mask) {
        s.i(mask, "mask");
        this.mask = mask;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        s.i(editable, "editable");
        if (this.isRunning || this.isDeleting) {
            return;
        }
        this.isRunning = true;
        try {
            int length = editable.length();
            if (length < this.mask.length()) {
                if (this.mask.charAt(length) != '#') {
                    editable.append(this.mask.charAt(length));
                } else {
                    int i11 = length - 1;
                    if (this.mask.charAt(i11) != '#') {
                        editable.insert(i11, this.mask, i11, length);
                    }
                }
            }
        } catch (Exception unused) {
            Log.d("TextWatcher", "Catched afterTextChanged ex");
        }
        this.isRunning = false;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {
        s.i(charSequence, "charSequence");
        this.isDeleting = count > after;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int start, int before, int count) {
        s.i(charSequence, "charSequence");
    }
}
