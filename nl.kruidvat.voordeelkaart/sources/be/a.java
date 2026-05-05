package be;

import ae.e;
import ae.f;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenTextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import na.b;

/* JADX INFO: compiled from: BlikViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f10292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AdyenTextInputEditText f10293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextInputLayout f10294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f10295d;

    private a(@NonNull View view, @NonNull AdyenTextInputEditText adyenTextInputEditText, @NonNull TextInputLayout textInputLayout, @NonNull TextView textView) {
        this.f10292a = view;
        this.f10293b = adyenTextInputEditText;
        this.f10294c = textInputLayout;
        this.f10295d = textView;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = e.f1681a;
        AdyenTextInputEditText adyenTextInputEditText = (AdyenTextInputEditText) b.a(view, i11);
        if (adyenTextInputEditText != null) {
            i11 = e.f1682b;
            TextInputLayout textInputLayout = (TextInputLayout) b.a(view, i11);
            if (textInputLayout != null) {
                i11 = e.f1683c;
                TextView textView = (TextView) b.a(view, i11);
                if (textView != null) {
                    return new a(view, adyenTextInputEditText, textInputLayout, textView);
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
        layoutInflater.inflate(f.f1684a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f10292a;
    }
}
