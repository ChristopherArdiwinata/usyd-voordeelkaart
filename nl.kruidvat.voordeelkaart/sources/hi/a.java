package hi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.adyen.checkout.giftcard.internal.ui.view.GiftCardNumberInput;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.checkout.ui.core.internal.ui.view.ExpiryDateInput;
import com.google.android.material.textfield.TextInputLayout;
import gi.d;
import gi.e;
import na.b;

/* JADX INFO: compiled from: MealVoucherFrViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f35286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final GiftCardNumberInput f35287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ExpiryDateInput f35288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f35289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f35290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f35291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f35292g;

    private a(@NonNull View view, @NonNull GiftCardNumberInput giftCardNumberInput, @NonNull ExpiryDateInput expiryDateInput, @NonNull AdyenTextInputEditText adyenTextInputEditText, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull TextInputLayout textInputLayout3) {
        this.f35286a = view;
        this.f35287b = giftCardNumberInput;
        this.f35288c = expiryDateInput;
        this.f35289d = adyenTextInputEditText;
        this.f35290e = textInputLayout;
        this.f35291f = textInputLayout2;
        this.f35292g = textInputLayout3;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = d.f32491a;
        GiftCardNumberInput giftCardNumberInput = (GiftCardNumberInput) b.a(view, i11);
        if (giftCardNumberInput != null) {
            i11 = d.f32492b;
            ExpiryDateInput expiryDateInput = (ExpiryDateInput) b.a(view, i11);
            if (expiryDateInput != null) {
                i11 = d.f32493c;
                AdyenTextInputEditText adyenTextInputEditText = (AdyenTextInputEditText) b.a(view, i11);
                if (adyenTextInputEditText != null) {
                    i11 = d.f32494d;
                    TextInputLayout textInputLayout = (TextInputLayout) b.a(view, i11);
                    if (textInputLayout != null) {
                        i11 = d.f32495e;
                        TextInputLayout textInputLayout2 = (TextInputLayout) b.a(view, i11);
                        if (textInputLayout2 != null) {
                            i11 = d.f32496f;
                            TextInputLayout textInputLayout3 = (TextInputLayout) b.a(view, i11);
                            if (textInputLayout3 != null) {
                                return new a(view, giftCardNumberInput, expiryDateInput, adyenTextInputEditText, textInputLayout, textInputLayout2, textInputLayout3);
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
        layoutInflater.inflate(e.f32497a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f35286a;
    }
}
