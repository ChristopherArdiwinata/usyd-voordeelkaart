package x5;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import com.adyen.threeds2.R;
import i6.e;
import i6.f;
import i6.j;
import kotlin.Metadata;
import x5.l3;

/* JADX INFO: compiled from: AndroidParagraph.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004\u001a\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u0004\u001a\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0004\u001a\u001b\u0010\u0013\u001a\u00020\u0002*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\u00020\u0002*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010\u0004¨\u0006 "}, d2 = {"Li6/j;", "align", "", "m", "(I)I", "Li6/e;", "hyphens", "o", "Li6/f$b;", "breakStrategy", "n", "Li6/f$c;", "lineBreakStrictness", "p", "Li6/f$d;", "lineBreakWordStyle", "q", "Ly5/j0;", "maxHeight", "k", "(Ly5/j0;I)I", "Lx5/b4;", "textStyle", "", "ellipsis", "l", "(Lx5/b4;Z)Z", "", "j", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "Lx5/l3;", "r", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence j(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return charSequence;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : null;
        if (spannableString == null) {
            spannableString = new SpannableString(charSequence);
        }
        if (!y5.x.a(spannableString, a6.c.class)) {
            g6.d.y(spannableString, new a6.c(), spannableString.length() - 1, spannableString.length() - 1);
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int k(y5.j0 j0Var, int i11) {
        int lineCount = j0Var.getLineCount();
        for (int i12 = 0; i12 < lineCount; i12++) {
            if (j0Var.l(i12) > i11) {
                return i12;
            }
        }
        return j0Var.getLineCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(TextStyle textStyle, boolean z11) {
        if (z11 && !l6.w.e(textStyle.q(), l6.x.g(0)) && !l6.w.e(textStyle.q(), l6.w.INSTANCE.a())) {
            int iZ = textStyle.z();
            j.Companion companion = i6.j.INSTANCE;
            if (!i6.j.k(iZ, companion.g()) && !i6.j.k(textStyle.z(), companion.f()) && !i6.j.k(textStyle.z(), companion.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(int i11) {
        j.Companion companion = i6.j.INSTANCE;
        if (i6.j.k(i11, companion.d())) {
            return 3;
        }
        if (i6.j.k(i11, companion.e())) {
            return 4;
        }
        if (i6.j.k(i11, companion.a())) {
            return 2;
        }
        return (!i6.j.k(i11, companion.f()) && i6.j.k(i11, companion.b())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(int i11) {
        f.b.Companion companion = f.b.INSTANCE;
        if (f.b.e(i11, companion.c())) {
            return 0;
        }
        if (f.b.e(i11, companion.b())) {
            return 1;
        }
        return f.b.e(i11, companion.a()) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(int i11) {
        e.Companion companion = i6.e.INSTANCE;
        if (i6.e.g(i11, companion.a())) {
            return Build.VERSION.SDK_INT <= 32 ? 2 : 4;
        }
        i6.e.g(i11, companion.b());
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(int i11) {
        f.c.Companion companion = f.c.INSTANCE;
        if (f.c.f(i11, companion.a())) {
            return 0;
        }
        if (f.c.f(i11, companion.b())) {
            return 1;
        }
        if (f.c.f(i11, companion.c())) {
            return 2;
        }
        return f.c.f(i11, companion.d()) ? 3 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(int i11) {
        f.d.Companion companion = f.d.INSTANCE;
        return (!f.d.d(i11, companion.a()) && f.d.d(i11, companion.b())) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(int i11) {
        l3.Companion companion = l3.INSTANCE;
        return (!l3.d(i11, companion.a()) && l3.d(i11, companion.b())) ? 1 : 0;
    }
}
