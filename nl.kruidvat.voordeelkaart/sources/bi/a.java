package bi;

import ai.e;
import ai.f;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import na.b;

/* JADX INFO: compiled from: MbwayViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f10513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatAutoCompleteTextView f10514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f10515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f10516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f10517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f10518f;

    private a(@NonNull View view, @NonNull AppCompatAutoCompleteTextView appCompatAutoCompleteTextView, @NonNull AdyenTextInputEditText adyenTextInputEditText, @NonNull LinearLayout linearLayout, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        this.f10513a = view;
        this.f10514b = appCompatAutoCompleteTextView;
        this.f10515c = adyenTextInputEditText;
        this.f10516d = linearLayout;
        this.f10517e = textInputLayout;
        this.f10518f = textInputLayout2;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = e.f2352a;
        AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = (AppCompatAutoCompleteTextView) b.a(view, i11);
        if (appCompatAutoCompleteTextView != null) {
            i11 = e.f2353b;
            AdyenTextInputEditText adyenTextInputEditText = (AdyenTextInputEditText) b.a(view, i11);
            if (adyenTextInputEditText != null) {
                i11 = e.f2354c;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i11);
                if (linearLayout != null) {
                    i11 = e.f2355d;
                    TextInputLayout textInputLayout = (TextInputLayout) b.a(view, i11);
                    if (textInputLayout != null) {
                        i11 = e.f2356e;
                        TextInputLayout textInputLayout2 = (TextInputLayout) b.a(view, i11);
                        if (textInputLayout2 != null) {
                            return new a(view, appCompatAutoCompleteTextView, adyenTextInputEditText, linearLayout, textInputLayout, textInputLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(f.f2357a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f10513a;
    }
}
