package ng;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import na.b;

/* JADX INFO: compiled from: EcontextViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f52690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatAutoCompleteTextView f52691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f52692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f52693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f52694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f52695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f52696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f52697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f52698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f52699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f52700k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f52701l;

    private a(@NonNull View view, @NonNull AppCompatAutoCompleteTextView appCompatAutoCompleteTextView, @NonNull AdyenTextInputEditText adyenTextInputEditText, @NonNull AdyenTextInputEditText adyenTextInputEditText2, @NonNull AdyenTextInputEditText adyenTextInputEditText3, @NonNull AdyenTextInputEditText adyenTextInputEditText4, @NonNull LinearLayout linearLayout, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull TextInputLayout textInputLayout3, @NonNull TextInputLayout textInputLayout4, @NonNull TextInputLayout textInputLayout5) {
        this.f52690a = view;
        this.f52691b = appCompatAutoCompleteTextView;
        this.f52692c = adyenTextInputEditText;
        this.f52693d = adyenTextInputEditText2;
        this.f52694e = adyenTextInputEditText3;
        this.f52695f = adyenTextInputEditText4;
        this.f52696g = linearLayout;
        this.f52697h = textInputLayout;
        this.f52698i = textInputLayout2;
        this.f52699j = textInputLayout3;
        this.f52700k = textInputLayout4;
        this.f52701l = textInputLayout5;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = mg.a.f49828a;
        AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = (AppCompatAutoCompleteTextView) b.a(view, i11);
        if (appCompatAutoCompleteTextView != null) {
            i11 = mg.a.f49829b;
            AdyenTextInputEditText adyenTextInputEditText = (AdyenTextInputEditText) b.a(view, i11);
            if (adyenTextInputEditText != null) {
                i11 = mg.a.f49830c;
                AdyenTextInputEditText adyenTextInputEditText2 = (AdyenTextInputEditText) b.a(view, i11);
                if (adyenTextInputEditText2 != null) {
                    i11 = mg.a.f49831d;
                    AdyenTextInputEditText adyenTextInputEditText3 = (AdyenTextInputEditText) b.a(view, i11);
                    if (adyenTextInputEditText3 != null) {
                        i11 = mg.a.f49832e;
                        AdyenTextInputEditText adyenTextInputEditText4 = (AdyenTextInputEditText) b.a(view, i11);
                        if (adyenTextInputEditText4 != null) {
                            i11 = mg.a.f49833f;
                            LinearLayout linearLayout = (LinearLayout) b.a(view, i11);
                            if (linearLayout != null) {
                                i11 = mg.a.f49834g;
                                TextInputLayout textInputLayout = (TextInputLayout) b.a(view, i11);
                                if (textInputLayout != null) {
                                    i11 = mg.a.f49835h;
                                    TextInputLayout textInputLayout2 = (TextInputLayout) b.a(view, i11);
                                    if (textInputLayout2 != null) {
                                        i11 = mg.a.f49836i;
                                        TextInputLayout textInputLayout3 = (TextInputLayout) b.a(view, i11);
                                        if (textInputLayout3 != null) {
                                            i11 = mg.a.f49837j;
                                            TextInputLayout textInputLayout4 = (TextInputLayout) b.a(view, i11);
                                            if (textInputLayout4 != null) {
                                                i11 = mg.a.f49838k;
                                                TextInputLayout textInputLayout5 = (TextInputLayout) b.a(view, i11);
                                                if (textInputLayout5 != null) {
                                                    return new a(view, appCompatAutoCompleteTextView, adyenTextInputEditText, adyenTextInputEditText2, adyenTextInputEditText3, adyenTextInputEditText4, linearLayout, textInputLayout, textInputLayout2, textInputLayout3, textInputLayout4, textInputLayout5);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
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
        layoutInflater.inflate(mg.b.f49839a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f52690a;
    }
}
