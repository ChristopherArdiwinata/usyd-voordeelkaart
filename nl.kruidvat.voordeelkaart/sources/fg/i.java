package fg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.adyen.checkout.dropin.internal.ui.DropInBottomSheetToolbar;
import com.adyen.checkout.ui.core.AdyenComponentView;

/* JADX INFO: compiled from: FragmentGooglePayComponentBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DropInBottomSheetToolbar f30388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AdyenComponentView f30389c;

    private i(@NonNull LinearLayout linearLayout, @NonNull DropInBottomSheetToolbar dropInBottomSheetToolbar, @NonNull AdyenComponentView adyenComponentView) {
        this.f30387a = linearLayout;
        this.f30388b = dropInBottomSheetToolbar;
        this.f30389c = adyenComponentView;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i11 = eg.j.f26406b;
        DropInBottomSheetToolbar dropInBottomSheetToolbar = (DropInBottomSheetToolbar) na.b.a(view, i11);
        if (dropInBottomSheetToolbar != null) {
            i11 = eg.j.f26410f;
            AdyenComponentView adyenComponentView = (AdyenComponentView) na.b.a(view, i11);
            if (adyenComponentView != null) {
                return new i((LinearLayout) view, dropInBottomSheetToolbar, adyenComponentView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(eg.k.f26436i, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f30387a;
    }
}
