package m3;

import android.view.inputmethod.EditorInfo;
import c6.ImeOptions;
import c6.a0;
import c6.t;
import c6.z;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import kotlin.Metadata;
import x5.z3;

/* JADX INFO: compiled from: EditorInfo.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a=\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroid/view/inputmethod/EditorInfo;", "", "text", "Lx5/z3;", "selection", "Lc6/u;", "imeOptions", "", "", "contentMimeTypes", "Ll30/j0;", "b", "(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLc6/u;[Ljava/lang/String;)V", "", "bits", "flag", "", "a", "(II)Z", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i0 {
    private static final boolean a(int i11, int i12) {
        return (i11 & i12) == i12;
    }

    public static final void b(EditorInfo editorInfo, CharSequence charSequence, long j11, ImeOptions imeOptions, String[] strArr) {
        int imeAction = imeOptions.getImeAction();
        t.Companion companion = c6.t.INSTANCE;
        int i11 = 3;
        int i12 = 6;
        if (c6.t.m(imeAction, companion.a())) {
            if (!imeOptions.getSingleLine()) {
                i12 = 0;
            }
        } else if (c6.t.m(imeAction, companion.e())) {
            i12 = 1;
        } else if (c6.t.m(imeAction, companion.c())) {
            i12 = 2;
        } else if (c6.t.m(imeAction, companion.d())) {
            i12 = 5;
        } else if (c6.t.m(imeAction, companion.f())) {
            i12 = 7;
        } else if (c6.t.m(imeAction, companion.g())) {
            i12 = 3;
        } else if (c6.t.m(imeAction, companion.h())) {
            i12 = 4;
        } else if (!c6.t.m(imeAction, companion.b())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i12;
        imeOptions.g();
        q1.f49106a.a(editorInfo, imeOptions.getHintLocales());
        int keyboardType = imeOptions.getKeyboardType();
        a0.Companion companion2 = c6.a0.INSTANCE;
        if (c6.a0.n(keyboardType, companion2.h())) {
            i11 = 1;
        } else if (c6.a0.n(keyboardType, companion2.a())) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i11 = 1;
        } else if (c6.a0.n(keyboardType, companion2.d())) {
            i11 = 2;
        } else if (!c6.a0.n(keyboardType, companion2.g())) {
            if (c6.a0.n(keyboardType, companion2.j())) {
                i11 = 17;
            } else if (c6.a0.n(keyboardType, companion2.c())) {
                i11 = 33;
            } else if (c6.a0.n(keyboardType, companion2.f())) {
                i11 = 129;
            } else if (c6.a0.n(keyboardType, companion2.e())) {
                i11 = 18;
            } else {
                if (!c6.a0.n(keyboardType, companion2.b())) {
                    throw new IllegalStateException("Invalid Keyboard Type");
                }
                i11 = 8194;
            }
        }
        editorInfo.inputType = i11;
        if (!imeOptions.getSingleLine() && a(editorInfo.inputType, 1)) {
            editorInfo.inputType |= WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
            if (c6.t.m(imeOptions.getImeAction(), companion.a())) {
                editorInfo.imeOptions |= WXVideoFileObject.FILE_SIZE_LIMIT;
            }
        }
        if (a(editorInfo.inputType, 1)) {
            int capitalization = imeOptions.getCapitalization();
            z.Companion companion3 = c6.z.INSTANCE;
            if (c6.z.i(capitalization, companion3.a())) {
                editorInfo.inputType |= 4096;
            } else if (c6.z.i(capitalization, companion3.e())) {
                editorInfo.inputType |= 8192;
            } else if (c6.z.i(capitalization, companion3.c())) {
                editorInfo.inputType |= 16384;
            }
            if (imeOptions.getAutoCorrect()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = z3.n(j11);
        editorInfo.initialSelEnd = z3.i(j11);
        q7.c.f(editorInfo, charSequence);
        if (strArr != null) {
            q7.c.d(editorInfo, strArr);
        }
        editorInfo.imeOptions |= 33554432;
        if (!k3.d.a() || c6.a0.n(imeOptions.getKeyboardType(), companion2.f()) || c6.a0.n(imeOptions.getKeyboardType(), companion2.e())) {
            q7.c.g(editorInfo, false);
        } else {
            q7.c.g(editorInfo, true);
            h0.f49061a.a(editorInfo);
        }
    }

    public static /* synthetic */ void c(EditorInfo editorInfo, CharSequence charSequence, long j11, ImeOptions imeOptions, String[] strArr, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            strArr = null;
        }
        b(editorInfo, charSequence, j11, imeOptions, strArr);
    }
}
