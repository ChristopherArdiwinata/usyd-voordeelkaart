package oe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.card.internal.ui.view.CardNumberInput;
import com.adyen.checkout.ui.core.internal.ui.view.AddressFormInput;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.adyen.checkout.ui.core.internal.ui.view.ExpiryDateInput;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.adyen.checkout.ui.core.internal.ui.view.SecurityCodeInput;
import com.adyen.checkout.ui.core.internal.ui.view.SocialSecurityNumberInput;
import com.google.android.material.textfield.TextInputLayout;
import ne.k;
import ne.l;

/* JADX INFO: compiled from: CardViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements na.a {

    @NonNull
    public final TextInputLayout A;

    @NonNull
    public final TextInputLayout B;

    @NonNull
    public final TextInputLayout C;

    @NonNull
    public final TextInputLayout D;

    @NonNull
    public final TextInputLayout E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f57899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AddressFormInput f57900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatAutoCompleteTextView f57901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatAutoCompleteTextView f57902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f57903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f57904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f57905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final RoundCornerImageView f57906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RoundCornerImageView f57907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f57908j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final CardNumberInput f57909k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final ExpiryDateInput f57910l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f57911m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f57912n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f57913o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final SecurityCodeInput f57914p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final SocialSecurityNumberInput f57915q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final FragmentContainerView f57916r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final RecyclerView f57917s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NonNull
    public final RecyclerView f57918t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f57919u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f57920v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f57921w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f57922x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f57923y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f57924z;

    private c(@NonNull View view, @NonNull AddressFormInput addressFormInput, @NonNull AppCompatAutoCompleteTextView appCompatAutoCompleteTextView, @NonNull AppCompatAutoCompleteTextView appCompatAutoCompleteTextView2, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull RoundCornerImageView roundCornerImageView, @NonNull RoundCornerImageView roundCornerImageView2, @NonNull AdyenTextInputEditText adyenTextInputEditText, @NonNull CardNumberInput cardNumberInput, @NonNull ExpiryDateInput expiryDateInput, @NonNull AdyenTextInputEditText adyenTextInputEditText2, @NonNull AdyenTextInputEditText adyenTextInputEditText3, @NonNull AdyenTextInputEditText adyenTextInputEditText4, @NonNull SecurityCodeInput securityCodeInput, @NonNull SocialSecurityNumberInput socialSecurityNumberInput, @NonNull FragmentContainerView fragmentContainerView, @NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2, @NonNull SwitchCompat switchCompat, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull TextInputLayout textInputLayout3, @NonNull TextInputLayout textInputLayout4, @NonNull TextInputLayout textInputLayout5, @NonNull TextInputLayout textInputLayout6, @NonNull TextInputLayout textInputLayout7, @NonNull TextInputLayout textInputLayout8, @NonNull TextInputLayout textInputLayout9, @NonNull TextInputLayout textInputLayout10, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f57899a = view;
        this.f57900b = addressFormInput;
        this.f57901c = appCompatAutoCompleteTextView;
        this.f57902d = appCompatAutoCompleteTextView2;
        this.f57903e = linearLayout;
        this.f57904f = frameLayout;
        this.f57905g = frameLayout2;
        this.f57906h = roundCornerImageView;
        this.f57907i = roundCornerImageView2;
        this.f57908j = adyenTextInputEditText;
        this.f57909k = cardNumberInput;
        this.f57910l = expiryDateInput;
        this.f57911m = adyenTextInputEditText2;
        this.f57912n = adyenTextInputEditText3;
        this.f57913o = adyenTextInputEditText4;
        this.f57914p = securityCodeInput;
        this.f57915q = socialSecurityNumberInput;
        this.f57916r = fragmentContainerView;
        this.f57917s = recyclerView;
        this.f57918t = recyclerView2;
        this.f57919u = switchCompat;
        this.f57920v = textInputLayout;
        this.f57921w = textInputLayout2;
        this.f57922x = textInputLayout3;
        this.f57923y = textInputLayout4;
        this.f57924z = textInputLayout5;
        this.A = textInputLayout6;
        this.B = textInputLayout7;
        this.C = textInputLayout8;
        this.D = textInputLayout9;
        this.E = textInputLayout10;
        this.F = textView;
        this.G = textView2;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i11 = k.f52539a;
        AddressFormInput addressFormInput = (AddressFormInput) na.b.a(view, i11);
        if (addressFormInput != null) {
            i11 = k.f52540b;
            AppCompatAutoCompleteTextView appCompatAutoCompleteTextView = (AppCompatAutoCompleteTextView) na.b.a(view, i11);
            if (appCompatAutoCompleteTextView != null) {
                i11 = k.f52541c;
                AppCompatAutoCompleteTextView appCompatAutoCompleteTextView2 = (AppCompatAutoCompleteTextView) na.b.a(view, i11);
                if (appCompatAutoCompleteTextView2 != null) {
                    i11 = k.f52542d;
                    LinearLayout linearLayout = (LinearLayout) na.b.a(view, i11);
                    if (linearLayout != null) {
                        i11 = k.f52543e;
                        FrameLayout frameLayout = (FrameLayout) na.b.a(view, i11);
                        if (frameLayout != null) {
                            i11 = k.f52544f;
                            FrameLayout frameLayout2 = (FrameLayout) na.b.a(view, i11);
                            if (frameLayout2 != null) {
                                i11 = k.f52545g;
                                RoundCornerImageView roundCornerImageView = (RoundCornerImageView) na.b.a(view, i11);
                                if (roundCornerImageView != null) {
                                    i11 = k.f52546h;
                                    RoundCornerImageView roundCornerImageView2 = (RoundCornerImageView) na.b.a(view, i11);
                                    if (roundCornerImageView2 != null) {
                                        i11 = k.f52547i;
                                        AdyenTextInputEditText adyenTextInputEditText = (AdyenTextInputEditText) na.b.a(view, i11);
                                        if (adyenTextInputEditText != null) {
                                            i11 = k.f52548j;
                                            CardNumberInput cardNumberInput = (CardNumberInput) na.b.a(view, i11);
                                            if (cardNumberInput != null) {
                                                i11 = k.f52549k;
                                                ExpiryDateInput expiryDateInput = (ExpiryDateInput) na.b.a(view, i11);
                                                if (expiryDateInput != null) {
                                                    i11 = k.f52550l;
                                                    AdyenTextInputEditText adyenTextInputEditText2 = (AdyenTextInputEditText) na.b.a(view, i11);
                                                    if (adyenTextInputEditText2 != null) {
                                                        i11 = k.f52551m;
                                                        AdyenTextInputEditText adyenTextInputEditText3 = (AdyenTextInputEditText) na.b.a(view, i11);
                                                        if (adyenTextInputEditText3 != null) {
                                                            i11 = k.f52552n;
                                                            AdyenTextInputEditText adyenTextInputEditText4 = (AdyenTextInputEditText) na.b.a(view, i11);
                                                            if (adyenTextInputEditText4 != null) {
                                                                i11 = k.f52553o;
                                                                SecurityCodeInput securityCodeInput = (SecurityCodeInput) na.b.a(view, i11);
                                                                if (securityCodeInput != null) {
                                                                    i11 = k.f52554p;
                                                                    SocialSecurityNumberInput socialSecurityNumberInput = (SocialSecurityNumberInput) na.b.a(view, i11);
                                                                    if (socialSecurityNumberInput != null) {
                                                                        i11 = k.f52555q;
                                                                        FragmentContainerView fragmentContainerView = (FragmentContainerView) na.b.a(view, i11);
                                                                        if (fragmentContainerView != null) {
                                                                            i11 = k.f52559u;
                                                                            RecyclerView recyclerView = (RecyclerView) na.b.a(view, i11);
                                                                            if (recyclerView != null) {
                                                                                i11 = k.f52560v;
                                                                                RecyclerView recyclerView2 = (RecyclerView) na.b.a(view, i11);
                                                                                if (recyclerView2 != null) {
                                                                                    i11 = k.f52562x;
                                                                                    SwitchCompat switchCompat = (SwitchCompat) na.b.a(view, i11);
                                                                                    if (switchCompat != null) {
                                                                                        i11 = k.f52563y;
                                                                                        TextInputLayout textInputLayout = (TextInputLayout) na.b.a(view, i11);
                                                                                        if (textInputLayout != null) {
                                                                                            i11 = k.f52564z;
                                                                                            TextInputLayout textInputLayout2 = (TextInputLayout) na.b.a(view, i11);
                                                                                            if (textInputLayout2 != null) {
                                                                                                i11 = k.A;
                                                                                                TextInputLayout textInputLayout3 = (TextInputLayout) na.b.a(view, i11);
                                                                                                if (textInputLayout3 != null) {
                                                                                                    i11 = k.B;
                                                                                                    TextInputLayout textInputLayout4 = (TextInputLayout) na.b.a(view, i11);
                                                                                                    if (textInputLayout4 != null) {
                                                                                                        i11 = k.C;
                                                                                                        TextInputLayout textInputLayout5 = (TextInputLayout) na.b.a(view, i11);
                                                                                                        if (textInputLayout5 != null) {
                                                                                                            i11 = k.D;
                                                                                                            TextInputLayout textInputLayout6 = (TextInputLayout) na.b.a(view, i11);
                                                                                                            if (textInputLayout6 != null) {
                                                                                                                i11 = k.E;
                                                                                                                TextInputLayout textInputLayout7 = (TextInputLayout) na.b.a(view, i11);
                                                                                                                if (textInputLayout7 != null) {
                                                                                                                    i11 = k.F;
                                                                                                                    TextInputLayout textInputLayout8 = (TextInputLayout) na.b.a(view, i11);
                                                                                                                    if (textInputLayout8 != null) {
                                                                                                                        i11 = k.G;
                                                                                                                        TextInputLayout textInputLayout9 = (TextInputLayout) na.b.a(view, i11);
                                                                                                                        if (textInputLayout9 != null) {
                                                                                                                            i11 = k.H;
                                                                                                                            TextInputLayout textInputLayout10 = (TextInputLayout) na.b.a(view, i11);
                                                                                                                            if (textInputLayout10 != null) {
                                                                                                                                i11 = k.J;
                                                                                                                                TextView textView = (TextView) na.b.a(view, i11);
                                                                                                                                if (textView != null) {
                                                                                                                                    i11 = k.K;
                                                                                                                                    TextView textView2 = (TextView) na.b.a(view, i11);
                                                                                                                                    if (textView2 != null) {
                                                                                                                                        return new c(view, addressFormInput, appCompatAutoCompleteTextView, appCompatAutoCompleteTextView2, linearLayout, frameLayout, frameLayout2, roundCornerImageView, roundCornerImageView2, adyenTextInputEditText, cardNumberInput, expiryDateInput, adyenTextInputEditText2, adyenTextInputEditText3, adyenTextInputEditText4, securityCodeInput, socialSecurityNumberInput, fragmentContainerView, recyclerView, recyclerView2, switchCompat, textInputLayout, textInputLayout2, textInputLayout3, textInputLayout4, textInputLayout5, textInputLayout6, textInputLayout7, textInputLayout8, textInputLayout9, textInputLayout10, textView, textView2);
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
    public static c b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(l.f52567c, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f57899a;
    }
}
