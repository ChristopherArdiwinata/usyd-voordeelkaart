package oe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.adyen.checkout.card.internal.ui.view.CardNumberInput;
import com.adyen.checkout.ui.core.internal.ui.view.ExpiryDateInput;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.adyen.checkout.ui.core.internal.ui.view.SecurityCodeInput;
import com.google.android.material.textfield.TextInputLayout;
import ne.k;
import ne.l;

/* JADX INFO: compiled from: StoredCardViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f57929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f57930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f57931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RoundCornerImageView f57932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CardNumberInput f57933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ExpiryDateInput f57934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final SecurityCodeInput f57935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f57936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f57937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f57938j;

    private f(@NonNull View view, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull RoundCornerImageView roundCornerImageView, @NonNull CardNumberInput cardNumberInput, @NonNull ExpiryDateInput expiryDateInput, @NonNull SecurityCodeInput securityCodeInput, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull TextInputLayout textInputLayout3) {
        this.f57929a = view;
        this.f57930b = linearLayout;
        this.f57931c = frameLayout;
        this.f57932d = roundCornerImageView;
        this.f57933e = cardNumberInput;
        this.f57934f = expiryDateInput;
        this.f57935g = securityCodeInput;
        this.f57936h = textInputLayout;
        this.f57937i = textInputLayout2;
        this.f57938j = textInputLayout3;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i11 = k.f52542d;
        LinearLayout linearLayout = (LinearLayout) na.b.a(view, i11);
        if (linearLayout != null) {
            i11 = k.f52543e;
            FrameLayout frameLayout = (FrameLayout) na.b.a(view, i11);
            if (frameLayout != null) {
                i11 = k.f52545g;
                RoundCornerImageView roundCornerImageView = (RoundCornerImageView) na.b.a(view, i11);
                if (roundCornerImageView != null) {
                    i11 = k.f52548j;
                    CardNumberInput cardNumberInput = (CardNumberInput) na.b.a(view, i11);
                    if (cardNumberInput != null) {
                        i11 = k.f52549k;
                        ExpiryDateInput expiryDateInput = (ExpiryDateInput) na.b.a(view, i11);
                        if (expiryDateInput != null) {
                            i11 = k.f52553o;
                            SecurityCodeInput securityCodeInput = (SecurityCodeInput) na.b.a(view, i11);
                            if (securityCodeInput != null) {
                                i11 = k.A;
                                TextInputLayout textInputLayout = (TextInputLayout) na.b.a(view, i11);
                                if (textInputLayout != null) {
                                    i11 = k.B;
                                    TextInputLayout textInputLayout2 = (TextInputLayout) na.b.a(view, i11);
                                    if (textInputLayout2 != null) {
                                        i11 = k.G;
                                        TextInputLayout textInputLayout3 = (TextInputLayout) na.b.a(view, i11);
                                        if (textInputLayout3 != null) {
                                            return new f(view, linearLayout, frameLayout, roundCornerImageView, cardNumberInput, expiryDateInput, securityCodeInput, textInputLayout, textInputLayout2, textInputLayout3);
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
    public static f b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(l.f52570f, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f57929a;
    }
}
