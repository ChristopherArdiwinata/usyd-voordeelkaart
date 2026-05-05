package fg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.adyen.checkout.dropin.internal.ui.DropInBottomSheetToolbar;
import com.adyen.checkout.ui.core.AdyenComponentView;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: FragmentGenericActionComponentBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DropInBottomSheetToolbar f30370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final MaterialButton f30371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AdyenComponentView f30372d;

    private e(@NonNull LinearLayout linearLayout, @NonNull DropInBottomSheetToolbar dropInBottomSheetToolbar, @NonNull MaterialButton materialButton, @NonNull AdyenComponentView adyenComponentView) {
        this.f30369a = linearLayout;
        this.f30370b = dropInBottomSheetToolbar;
        this.f30371c = materialButton;
        this.f30372d = adyenComponentView;
    }

    @NonNull
    public static e a(@NonNull View view) {
        int i11 = eg.j.f26406b;
        DropInBottomSheetToolbar dropInBottomSheetToolbar = (DropInBottomSheetToolbar) na.b.a(view, i11);
        if (dropInBottomSheetToolbar != null) {
            i11 = eg.j.f26407c;
            MaterialButton materialButton = (MaterialButton) na.b.a(view, i11);
            if (materialButton != null) {
                i11 = eg.j.f26410f;
                AdyenComponentView adyenComponentView = (AdyenComponentView) na.b.a(view, i11);
                if (adyenComponentView != null) {
                    return new e((LinearLayout) view, dropInBottomSheetToolbar, materialButton, adyenComponentView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(eg.k.f26432e, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f30369a;
    }
}
