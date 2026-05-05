package fg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.adyen.checkout.dropin.internal.ui.DropInBottomSheetToolbar;
import com.adyen.checkout.ui.core.AdyenComponentView;

/* JADX INFO: compiled from: FragmentGiftcardComponentBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DropInBottomSheetToolbar f30385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AdyenComponentView f30386c;

    private h(@NonNull LinearLayout linearLayout, @NonNull DropInBottomSheetToolbar dropInBottomSheetToolbar, @NonNull AdyenComponentView adyenComponentView) {
        this.f30384a = linearLayout;
        this.f30385b = dropInBottomSheetToolbar;
        this.f30386c = adyenComponentView;
    }

    @NonNull
    public static h a(@NonNull View view) {
        int i11 = eg.j.f26406b;
        DropInBottomSheetToolbar dropInBottomSheetToolbar = (DropInBottomSheetToolbar) na.b.a(view, i11);
        if (dropInBottomSheetToolbar != null) {
            i11 = eg.j.f26411g;
            AdyenComponentView adyenComponentView = (AdyenComponentView) na.b.a(view, i11);
            if (adyenComponentView != null) {
                return new h((LinearLayout) view, dropInBottomSheetToolbar, adyenComponentView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(eg.k.f26435h, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f30384a;
    }
}
