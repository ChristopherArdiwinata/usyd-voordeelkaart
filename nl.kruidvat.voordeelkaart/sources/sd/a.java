package sd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import rd.f;
import rd.g;

/* JADX INFO: compiled from: BacsDirectDebitConfirmationViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f68869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f68870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f68871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f68872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f68873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f68874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f68875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f68876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f68877i;

    private a(@NonNull View view, @NonNull AdyenTextInputEditText adyenTextInputEditText, @NonNull AdyenTextInputEditText adyenTextInputEditText2, @NonNull AdyenTextInputEditText adyenTextInputEditText3, @NonNull AdyenTextInputEditText adyenTextInputEditText4, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2, @NonNull TextInputLayout textInputLayout3, @NonNull TextInputLayout textInputLayout4) {
        this.f68869a = view;
        this.f68870b = adyenTextInputEditText;
        this.f68871c = adyenTextInputEditText2;
        this.f68872d = adyenTextInputEditText3;
        this.f68873e = adyenTextInputEditText4;
        this.f68874f = textInputLayout;
        this.f68875g = textInputLayout2;
        this.f68876h = textInputLayout3;
        this.f68877i = textInputLayout4;
    }

    @NonNull
    public static a a(@NonNull View view) {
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
                                        return new a(view, adyenTextInputEditText, adyenTextInputEditText2, adyenTextInputEditText3, adyenTextInputEditText4, textInputLayout, textInputLayout2, textInputLayout3, textInputLayout4);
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
        layoutInflater.inflate(g.f65635a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f68869a;
    }
}
