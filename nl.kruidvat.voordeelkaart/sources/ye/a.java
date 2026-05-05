package ye;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import app.cash.paykit.core.ui.CashAppPayButton;
import xe.f;
import xe.g;

/* JADX INFO: compiled from: CashAppPayButtonViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final View f90744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CashAppPayButton f90745b;

    private a(@NonNull View view, @NonNull CashAppPayButton cashAppPayButton) {
        this.f90744a = view;
        this.f90745b = cashAppPayButton;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = f.f87339a;
        CashAppPayButton cashAppPayButton = (CashAppPayButton) na.b.a(view, i11);
        if (cashAppPayButton != null) {
            return new a(view, cashAppPayButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(g.f87341a, viewGroup);
        return a(viewGroup);
    }

    @Override // na.a
    @NonNull
    public View getRoot() {
        return this.f90744a;
    }
}
