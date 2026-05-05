package ok;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.adyen.checkout.sepa.internal.ui.view.IbanInput;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import na.b;

/* JADX INFO: compiled from: SepaViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f58151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f58152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final IbanInput f58153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f58154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f58155e;

    private a(@NonNull View view, @NonNull AdyenTextInputEditText adyenTextInputEditText, @NonNull IbanInput ibanInput, @NonNull TextInputLayout textInputLayout, @NonNull TextInputLayout textInputLayout2) {
        this.f58151a = view;
        this.f58152b = adyenTextInputEditText;
        this.f58153c = ibanInput;
        this.f58154d = textInputLayout;
        this.f58155e = textInputLayout2;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = nk.a.f52781a;
        AdyenTextInputEditText adyenTextInputEditText = (AdyenTextInputEditText) b.a(view, i11);
        if (adyenTextInputEditText != null) {
            i11 = nk.a.f52782b;
            IbanInput ibanInput = (IbanInput) b.a(view, i11);
            if (ibanInput != null) {
                i11 = nk.a.f52783c;
                TextInputLayout textInputLayout = (TextInputLayout) b.a(view, i11);
                if (textInputLayout != null) {
                    i11 = nk.a.f52784d;
                    TextInputLayout textInputLayout2 = (TextInputLayout) b.a(view, i11);
                    if (textInputLayout2 != null) {
                        return new a(view, adyenTextInputEditText, ibanInput, textInputLayout, textInputLayout2);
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
        layoutInflater.inflate(nk.b.f52785a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f58151a;
    }
}
