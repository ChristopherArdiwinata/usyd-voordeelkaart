package a;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.Observable;

/* JADX INFO: loaded from: classes.dex */
class o extends Observable implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f280d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f281e = false;

    /* JADX INFO: Incorrect field signature: Llong; */
    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f282f = false;

    o(Context context, int i11, boolean z11) {
        this.f278b = context;
        this.f277a = i11;
        this.f279c = z11;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        int i14;
        ClipData primaryClip;
        try {
            this.f281e = false;
            this.f282f = false;
            String string = "";
            if (i13 > 0 && i11 >= 0) {
                try {
                    if (i11 < charSequence.length()) {
                        string = charSequence.subSequence(i11, Math.min(i11 + i13, charSequence.length())).toString();
                    }
                } catch (Exception unused) {
                }
            }
            int i15 = 1;
            if (i13 > 1) {
                ClipboardManager clipboardManager = (ClipboardManager) this.f278b.getSystemService(CircleProgressBar.h("ziv\u007fOFMYF"));
                CharSequence text = (clipboardManager == null || !clipboardManager.hasPrimaryClip() || (primaryClip = clipboardManager.getPrimaryClip()) == null || primaryClip.getItemCount() <= 0) ? null : primaryClip.getItemAt(0).getText();
                if (text == null || !string.equals(text.toString())) {
                    this.f282f = true;
                } else {
                    this.f281e = true;
                }
                i14 = -1;
            } else {
                i14 = (i13 == 1 && " ".equals(string)) ? 3 : i12 >= 1 ? 4 : (i13 == 1 && string.length() > 0 && Character.isUpperCase(string.charAt(0))) ? 5 : 0;
            }
            if (!this.f281e) {
                i15 = i14;
            }
            if (this.f282f) {
                i15 = 2;
            }
            int i16 = this.f279c ? 0 : i15;
            setChanged();
            notifyObservers(new a(SystemClock.uptimeMillis(), "2", this.f277a, i16));
            this.f280d = charSequence.length();
        } catch (Exception unused2) {
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
