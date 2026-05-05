package a;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import com.adyen.threeds2.R;
import java.util.Observable;

/* JADX INFO: loaded from: classes.dex */
public class y extends Observable implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f446a = 7891;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f447b = 6343;

    private boolean a(View view) {
        int i11;
        if (!(view instanceof EditText)) {
            return false;
        }
        EditText editText = (EditText) view;
        if ((editText.getInputType() & 129) == 129) {
            return false;
        }
        int inputType = editText.getInputType() & 18;
        if (f447b > 6342) {
            return (inputType == 18 || (editText.getInputType() & 145) == 145 || (editText.getInputType() & 225) == 225) ? false : true;
        }
        if ((f446a ^ 7891) == 0) {
            while (true) {
                int i12 = f447b;
                int i13 = i12 + 26;
                if (i13 != 47) {
                    if (i13 != 231) {
                        if (i13 != 281) {
                            continue;
                        } else {
                            f447b = ((i12 % 18) ^ 3345) * 87;
                            if (f446a <= 7890) {
                                while (true) {
                                    int i14 = f446a;
                                    int i15 = i14 + 65;
                                    if (i15 == 38) {
                                        f446a = (i14 * 49) % 86;
                                        break;
                                    }
                                    if (i15 == 70) {
                                        while (true) {
                                            f446a = ((f446a + i14) % 20) ^ 1478;
                                        }
                                    } else if (i15 == 123) {
                                        break;
                                    }
                                }
                                f446a = (f446a >> 90) % 45;
                            }
                        }
                    }
                    f447b = (f447b >> 2) + i12;
                    if ((f446a ^ 7891) != 0) {
                        break;
                    }
                } else {
                    while (true) {
                        f447b *= 4816;
                    }
                }
            }
        }
        while (true) {
            i11 = f446a;
            int i16 = i11 + 39;
            if (i16 != 30) {
                if (i16 == 96) {
                    f446a = (i11 % 86) * 77;
                } else if (i16 != 137) {
                    if (i16 == 191) {
                        break;
                    }
                }
                f446a = (f446a >> 92) >> R.styleable.AppCompatTheme_windowFixedHeightMajor;
            } else {
                f446a = ((i11 >> 78) + i11) * 79;
            }
        }
        while (true) {
            f446a = ((f446a * 12) >> 98) + i11;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        if (a(view)) {
            EditText editText = (EditText) view;
            String strTrim = editText.getText().toString().trim();
            if (!strTrim.isEmpty()) {
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                for (char c11 : strTrim.toCharArray()) {
                    if (Character.isLetter(c11)) {
                        i12++;
                    } else if (Character.isDigit(c11)) {
                        i13++;
                    } else if (!Character.isWhitespace(c11)) {
                        i11++;
                    }
                }
                setChanged();
                notifyObservers(new i0(u.c(editText.getId()), strTrim.length(), i11, i12, i13));
            }
        }
        if (view2 instanceof EditText) {
            setChanged();
            notifyObservers(new a(SystemClock.uptimeMillis(), "1", u.c(view2.getId()), -1));
        }
        if (view instanceof EditText) {
            setChanged();
            notifyObservers(new a(SystemClock.uptimeMillis(), "3", u.c(view.getId()), -1));
        }
    }
}
