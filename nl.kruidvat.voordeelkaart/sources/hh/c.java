package hh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.gms.wallet.button.PayButton;
import gh.k;
import gh.l;

/* JADX INFO: compiled from: ViewGooglePayButtonBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f35235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PayButton f35236b;

    private c(@NonNull View view, @NonNull PayButton payButton) {
        this.f35235a = view;
        this.f35236b = payButton;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i11 = k.f32427b;
        PayButton payButton = (PayButton) na.b.a(view, i11);
        if (payButton != null) {
            return new c(view, payButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(l.f32431c, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f35235a;
    }
}
