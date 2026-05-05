package he;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import com.adyen.checkout.ui.core.internal.ui.view.AddressFormInput;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.checkout.ui.core.internal.ui.view.SocialSecurityNumberInput;
import com.google.android.material.textfield.TextInputLayout;
import ge.e;
import ge.f;
import na.b;

/* JADX INFO: compiled from: BoletoViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f34927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AddressFormInput f34928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f34929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f34930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f34931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final SocialSecurityNumberInput f34932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f34933g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f34934h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f34935i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f34936j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f34937k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final TextView f34938l;

    private a(@NonNull View view, @NonNull AddressFormInput addressFormInput, @NonNull AdyenTextInputEditText adyenTextInputEditText, @NonNull AdyenTextInputEditText adyenTextInputEditText2, @NonNull AdyenTextInputEditText adyenTextInputEditText3, @NonNull SocialSecurityNumberInput socialSecurityNumberInput, @NonNull SwitchCompat switchCompat, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull TextInputLayout textInputLayout3, @NonNull TextInputLayout textInputLayout4, @NonNull TextView textView) {
        this.f34927a = view;
        this.f34928b = addressFormInput;
        this.f34929c = adyenTextInputEditText;
        this.f34930d = adyenTextInputEditText2;
        this.f34931e = adyenTextInputEditText3;
        this.f34932f = socialSecurityNumberInput;
        this.f34933g = switchCompat;
        this.f34934h = textInputLayout;
        this.f34935i = textInputLayout2;
        this.f34936j = textInputLayout3;
        this.f34937k = textInputLayout4;
        this.f34938l = textView;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = e.f32168a;
        AddressFormInput addressFormInput = (AddressFormInput) b.a(view, i11);
        if (addressFormInput != null) {
            i11 = e.f32169b;
            AdyenTextInputEditText adyenTextInputEditText = (AdyenTextInputEditText) b.a(view, i11);
            if (adyenTextInputEditText != null) {
                i11 = e.f32170c;
                AdyenTextInputEditText adyenTextInputEditText2 = (AdyenTextInputEditText) b.a(view, i11);
                if (adyenTextInputEditText2 != null) {
                    i11 = e.f32171d;
                    AdyenTextInputEditText adyenTextInputEditText3 = (AdyenTextInputEditText) b.a(view, i11);
                    if (adyenTextInputEditText3 != null) {
                        i11 = e.f32172e;
                        SocialSecurityNumberInput socialSecurityNumberInput = (SocialSecurityNumberInput) b.a(view, i11);
                        if (socialSecurityNumberInput != null) {
                            i11 = e.f32173f;
                            SwitchCompat switchCompat = (SwitchCompat) b.a(view, i11);
                            if (switchCompat != null) {
                                i11 = e.f32174g;
                                TextInputLayout textInputLayout = (TextInputLayout) b.a(view, i11);
                                if (textInputLayout != null) {
                                    i11 = e.f32175h;
                                    TextInputLayout textInputLayout2 = (TextInputLayout) b.a(view, i11);
                                    if (textInputLayout2 != null) {
                                        i11 = e.f32176i;
                                        TextInputLayout textInputLayout3 = (TextInputLayout) b.a(view, i11);
                                        if (textInputLayout3 != null) {
                                            i11 = e.f32177j;
                                            TextInputLayout textInputLayout4 = (TextInputLayout) b.a(view, i11);
                                            if (textInputLayout4 != null) {
                                                i11 = e.f32178k;
                                                TextView textView = (TextView) b.a(view, i11);
                                                if (textView != null) {
                                                    return new a(view, addressFormInput, adyenTextInputEditText, adyenTextInputEditText2, adyenTextInputEditText3, socialSecurityNumberInput, switchCompat, textInputLayout, textInputLayout2, textInputLayout3, textInputLayout4, textView);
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
        layoutInflater.inflate(f.f32179a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f34927a;
    }
}
