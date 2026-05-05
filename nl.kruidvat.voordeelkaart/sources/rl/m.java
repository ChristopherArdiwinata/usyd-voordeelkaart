package rl;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.text.style.URLSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.SearchView;
import android.widget.TextView;
import com.adyen.threeds2.R;
import com.google.android.material.textfield.TextInputLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: ViewExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\u000b\u001a\u00020\u0005*\u00020\b2\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u000e\u001a\u00020\u0005*\u00020\r2\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0013\u001a\u00020\u0012*\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0015\u001a\u00020\u0012*\u00020\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0005*\u00020\u0000H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001d\u001a\u00020\u0005*\u00020\u001cH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010\u001f\u001a\u00020\u0005*\u00020\u001cH\u0007¢\u0006\u0004\b\u001f\u0010\u001e\u001a\u0013\u0010 \u001a\u00020\u0005*\u00020\u001cH\u0000¢\u0006\u0004\b \u0010\u001e\u001a\u0013\u0010!\u001a\u00020\u0005*\u00020\u001cH\u0007¢\u0006\u0004\b!\u0010\u001e\u001a\u001b\u0010$\u001a\u00020\u0005*\u00020\"2\u0006\u0010#\u001a\u00020\u0010H\u0007¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/google/android/material/textfield/TextInputLayout;", "", "styleResId", "Landroid/content/Context;", "localizedContext", "Ll30/j0;", "i", "(Lcom/google/android/material/textfield/TextInputLayout;ILandroid/content/Context;)V", "Landroid/widget/TextView;", "", "formatHyperLink", "k", "(Landroid/widget/TextView;ILandroid/content/Context;Z)V", "Landroid/widget/SearchView;", "j", "(Landroid/widget/SearchView;ILandroid/content/Context;)V", "", "replacementToken", "", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/CharSequence;", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;", "error", "m", "(Lcom/google/android/material/textfield/TextInputLayout;Ljava/lang/String;)V", "d", "(Lcom/google/android/material/textfield/TextInputLayout;)V", "Landroid/view/View;", "n", "(Landroid/view/View;)V", "e", "g", "f", "Landroid/widget/EditText;", "contentDescription", "h", "(Landroid/widget/EditText;Ljava/lang/String;)V", "ui-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"rl/m$a", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", "left", "top", "right", "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "Ll30/j0;", "onLayoutChange", "(Landroid/view/View;IIIIIIII)V", "core-ktx_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements View.OnLayoutChangeListener {
        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            view.removeOnLayoutChangeListener(this);
            view.requestFocus();
        }
    }

    /* JADX INFO: compiled from: ViewExtensions.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"rl/m$b", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "Ll30/j0;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f66009a;

        b(String str) {
            this.f66009a = str;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            s.i(host, "host");
            s.i(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.setContentDescription(this.f66009a);
        }
    }

    public static final CharSequence a(String str) {
        s.i(str, "<this>");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new URLSpan(""), 0, spannableString.length(), 33);
        return spannableString;
    }

    public static final CharSequence b(String str, String replacementToken) {
        s.i(str, "<this>");
        s.i(replacementToken, "replacementToken");
        if (r.P0(str, new String[]{replacementToken}, false, 0, 6, null).size() - 1 != 2) {
            return str;
        }
        int iK0 = r.k0(str, replacementToken, 0, true);
        int iU0 = r.u0(str, replacementToken, 0, false, 6, null) - replacementToken.length();
        SpannableString spannableString = new SpannableString(r.N(str, replacementToken, "", true));
        spannableString.setSpan(new URLSpan(""), iK0, iU0, 33);
        return spannableString;
    }

    public static /* synthetic */ CharSequence c(String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str2 = "%#";
        }
        return b(str, str2);
    }

    public static final void d(TextInputLayout textInputLayout) {
        s.i(textInputLayout, "<this>");
        textInputLayout.setError(null);
        textInputLayout.setErrorEnabled(false);
    }

    public static final void e(View view) {
        s.i(view, "<this>");
        Object systemService = view.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static final void f(View view) {
        s.i(view, "<this>");
        view.addOnLayoutChangeListener(new a());
    }

    public static final void g(View view) {
        s.i(view, "<this>");
        view.requestFocus();
        view.clearFocus();
    }

    public static final void h(EditText editText, String contentDescription) {
        s.i(editText, "<this>");
        s.i(contentDescription, "contentDescription");
        editText.setAccessibilityDelegate(new b(contentDescription));
    }

    public static final void i(TextInputLayout textInputLayout, int i11, Context localizedContext) {
        s.i(textInputLayout, "<this>");
        s.i(localizedContext, "localizedContext");
        TypedArray typedArrayObtainStyledAttributes = localizedContext.obtainStyledAttributes(i11, new int[]{android.R.attr.hint});
        s.h(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        textInputLayout.setHint(typedArrayObtainStyledAttributes.getString(0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static final void j(SearchView searchView, int i11, Context localizedContext) {
        s.i(searchView, "<this>");
        s.i(localizedContext, "localizedContext");
        TypedArray typedArrayObtainStyledAttributes = localizedContext.obtainStyledAttributes(i11, new int[]{android.R.attr.queryHint});
        s.h(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        searchView.setQueryHint(typedArrayObtainStyledAttributes.getString(0));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.widget.TextView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static final void k(TextView textView, int i11, Context localizedContext, boolean z11) {
        s.i(textView, "<this>");
        s.i(localizedContext, "localizedContext");
        TypedArray typedArrayObtainStyledAttributes = localizedContext.obtainStyledAttributes(i11, new int[]{android.R.attr.text});
        s.h(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(0);
        ?? C = string;
        if (string == null) {
            C = "";
        }
        if (z11) {
            C = c(C, null, 1, null);
        }
        textView.setText(C);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void l(TextView textView, int i11, Context context, boolean z11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z11 = false;
        }
        k(textView, i11, context, z11);
    }

    public static final void m(TextInputLayout textInputLayout, String error) {
        s.i(textInputLayout, "<this>");
        s.i(error, "error");
        textInputLayout.setErrorEnabled(true);
        textInputLayout.setError(error);
    }

    public static final void n(View view) {
        s.i(view, "<this>");
        Object systemService = view.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 1);
        }
    }
}
