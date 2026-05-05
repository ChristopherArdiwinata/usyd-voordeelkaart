package sd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import rd.f;
import rd.g;

/* JADX INFO: compiled from: BacsDirectDebitInputViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f68878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f68879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f68880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f68881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f68882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f68883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f68884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f68885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f68886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f68887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f68888k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final TextView f68889l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public final TextView f68890m;

    private b(@NonNull View view, @NonNull AdyenTextInputEditText adyenTextInputEditText, @NonNull AdyenTextInputEditText adyenTextInputEditText2, @NonNull AdyenTextInputEditText adyenTextInputEditText3, @NonNull AdyenTextInputEditText adyenTextInputEditText4, @NonNull SwitchCompat switchCompat, @NonNull SwitchCompat switchCompat2, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull TextInputLayout textInputLayout3, @NonNull TextInputLayout textInputLayout4, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f68878a = view;
        this.f68879b = adyenTextInputEditText;
        this.f68880c = adyenTextInputEditText2;
        this.f68881d = adyenTextInputEditText3;
        this.f68882e = adyenTextInputEditText4;
        this.f68883f = switchCompat;
        this.f68884g = switchCompat2;
        this.f68885h = textInputLayout;
        this.f68886i = textInputLayout2;
        this.f68887j = textInputLayout3;
        this.f68888k = textInputLayout4;
        this.f68889l = textView;
        this.f68890m = textView2;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i11 = f.f65623a;
        AdyenTextInputEditText adyenTextInputEditText = (AdyenTextInputEditText) na.b.a(view, i11);
        if (adyenTextInputEditText != null) {
            i11 = f.f65624b;
            AdyenTextInputEditText adyenTextInputEditText2 = (AdyenTextInputEditText) na.b.a(view, i11);
            if (adyenTextInputEditText2 != null) {
                i11 = f.f65625c;
                AdyenTextInputEditText adyenTextInputEditText3 = (AdyenTextInputEditText) na.b.a(view, i11);
                if (adyenTextInputEditText3 != null) {
                    i11 = f.f65626d;
                    AdyenTextInputEditText adyenTextInputEditText4 = (AdyenTextInputEditText) na.b.a(view, i11);
                    if (adyenTextInputEditText4 != null) {
                        i11 = f.f65627e;
                        SwitchCompat switchCompat = (SwitchCompat) na.b.a(view, i11);
                        if (switchCompat != null) {
                            i11 = f.f65628f;
                            SwitchCompat switchCompat2 = (SwitchCompat) na.b.a(view, i11);
                            if (switchCompat2 != null) {
                                i11 = f.f65629g;
                                TextInputLayout textInputLayout = (TextInputLayout) na.b.a(view, i11);
                                if (textInputLayout != null) {
                                    i11 = f.f65630h;
                                    TextInputLayout textInputLayout2 = (TextInputLayout) na.b.a(view, i11);
                                    if (textInputLayout2 != null) {
                                        i11 = f.f65631i;
                                        TextInputLayout textInputLayout3 = (TextInputLayout) na.b.a(view, i11);
                                        if (textInputLayout3 != null) {
                                            i11 = f.f65632j;
                                            TextInputLayout textInputLayout4 = (TextInputLayout) na.b.a(view, i11);
                                            if (textInputLayout4 != null) {
                                                i11 = f.f65633k;
                                                TextView textView = (TextView) na.b.a(view, i11);
                                                if (textView != null) {
                                                    i11 = f.f65634l;
                                                    TextView textView2 = (TextView) na.b.a(view, i11);
                                                    if (textView2 != null) {
                                                        return new b(view, adyenTextInputEditText, adyenTextInputEditText2, adyenTextInputEditText3, adyenTextInputEditText4, switchCompat, switchCompat2, textInputLayout, textInputLayout2, textInputLayout3, textInputLayout4, textView, textView2);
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
    public static b b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(g.f65636b, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f68878a;
    }
}
