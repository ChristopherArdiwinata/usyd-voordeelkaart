package uc;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import com.adyen.checkout.ui.core.internal.ui.view.AddressFormInput;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import na.b;
import tc.f;
import tc.g;

/* JADX INFO: compiled from: AchDirectDebitViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f75647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AddressFormInput f75648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f75649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f75650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f75651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f75652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f75653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f75654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f75655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final TextView f75656j;

    private a(@NonNull View view, @NonNull AddressFormInput addressFormInput, @NonNull AdyenTextInputEditText adyenTextInputEditText, @NonNull AdyenTextInputEditText adyenTextInputEditText2, @NonNull AdyenTextInputEditText adyenTextInputEditText3, @NonNull SwitchCompat switchCompat, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull TextInputLayout textInputLayout3, @NonNull TextView textView) {
        this.f75647a = view;
        this.f75648b = addressFormInput;
        this.f75649c = adyenTextInputEditText;
        this.f75650d = adyenTextInputEditText2;
        this.f75651e = adyenTextInputEditText3;
        this.f75652f = switchCompat;
        this.f75653g = textInputLayout;
        this.f75654h = textInputLayout2;
        this.f75655i = textInputLayout3;
        this.f75656j = textView;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = f.f73482a;
        AddressFormInput addressFormInput = (AddressFormInput) b.a(view, i11);
        if (addressFormInput != null) {
            i11 = f.f73483b;
            AdyenTextInputEditText adyenTextInputEditText = (AdyenTextInputEditText) b.a(view, i11);
            if (adyenTextInputEditText != null) {
                i11 = f.f73484c;
                AdyenTextInputEditText adyenTextInputEditText2 = (AdyenTextInputEditText) b.a(view, i11);
                if (adyenTextInputEditText2 != null) {
                    i11 = f.f73485d;
                    AdyenTextInputEditText adyenTextInputEditText3 = (AdyenTextInputEditText) b.a(view, i11);
                    if (adyenTextInputEditText3 != null) {
                        i11 = f.f73486e;
                        SwitchCompat switchCompat = (SwitchCompat) b.a(view, i11);
                        if (switchCompat != null) {
                            i11 = f.f73487f;
                            TextInputLayout textInputLayout = (TextInputLayout) b.a(view, i11);
                            if (textInputLayout != null) {
                                i11 = f.f73488g;
                                TextInputLayout textInputLayout2 = (TextInputLayout) b.a(view, i11);
                                if (textInputLayout2 != null) {
                                    i11 = f.f73489h;
                                    TextInputLayout textInputLayout3 = (TextInputLayout) b.a(view, i11);
                                    if (textInputLayout3 != null) {
                                        i11 = f.f73490i;
                                        TextView textView = (TextView) b.a(view, i11);
                                        if (textView != null) {
                                            return new a(view, addressFormInput, adyenTextInputEditText, adyenTextInputEditText2, adyenTextInputEditText3, switchCompat, textInputLayout, textInputLayout2, textInputLayout3, textView);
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
        layoutInflater.inflate(g.f73491a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f75647a;
    }
}
