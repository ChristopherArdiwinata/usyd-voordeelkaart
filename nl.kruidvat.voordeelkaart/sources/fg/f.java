package fg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.widget.ContentLoadingProgressBar;
import com.adyen.checkout.dropin.internal.ui.DropInBottomSheetToolbar;
import com.adyen.checkout.ui.core.AdyenComponentView;

/* JADX INFO: compiled from: FragmentGenericComponentBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DropInBottomSheetToolbar f30374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AdyenComponentView f30375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ContentLoadingProgressBar f30376d;

    private f(@NonNull LinearLayout linearLayout, @NonNull DropInBottomSheetToolbar dropInBottomSheetToolbar, @NonNull AdyenComponentView adyenComponentView, @NonNull ContentLoadingProgressBar contentLoadingProgressBar) {
        this.f30373a = linearLayout;
        this.f30374b = dropInBottomSheetToolbar;
        this.f30375c = adyenComponentView;
        this.f30376d = contentLoadingProgressBar;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i11 = eg.j.f26406b;
        DropInBottomSheetToolbar dropInBottomSheetToolbar = (DropInBottomSheetToolbar) na.b.a(view, i11);
        if (dropInBottomSheetToolbar != null) {
            i11 = eg.j.f26410f;
            AdyenComponentView adyenComponentView = (AdyenComponentView) na.b.a(view, i11);
            if (adyenComponentView != null) {
                i11 = eg.j.f26419o;
                ContentLoadingProgressBar contentLoadingProgressBar = (ContentLoadingProgressBar) na.b.a(view, i11);
                if (contentLoadingProgressBar != null) {
                    return new f((LinearLayout) view, dropInBottomSheetToolbar, adyenComponentView, contentLoadingProgressBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(eg.k.f26433f, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f30373a;
    }
}
