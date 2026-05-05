package fg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.widget.ContentLoadingProgressBar;
import com.adyen.checkout.dropin.internal.ui.DropInBottomSheetToolbar;
import com.adyen.checkout.ui.core.AdyenComponentView;

/* JADX INFO: compiled from: FragmentCardComponentBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DropInBottomSheetToolbar f30366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AdyenComponentView f30367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ContentLoadingProgressBar f30368d;

    private d(@NonNull LinearLayout linearLayout, @NonNull DropInBottomSheetToolbar dropInBottomSheetToolbar, @NonNull AdyenComponentView adyenComponentView, @NonNull ContentLoadingProgressBar contentLoadingProgressBar) {
        this.f30365a = linearLayout;
        this.f30366b = dropInBottomSheetToolbar;
        this.f30367c = adyenComponentView;
        this.f30368d = contentLoadingProgressBar;
    }

    @NonNull
    public static d a(@NonNull View view) {
        int i11 = eg.j.f26406b;
        DropInBottomSheetToolbar dropInBottomSheetToolbar = (DropInBottomSheetToolbar) na.b.a(view, i11);
        if (dropInBottomSheetToolbar != null) {
            i11 = eg.j.f26408d;
            AdyenComponentView adyenComponentView = (AdyenComponentView) na.b.a(view, i11);
            if (adyenComponentView != null) {
                i11 = eg.j.f26419o;
                ContentLoadingProgressBar contentLoadingProgressBar = (ContentLoadingProgressBar) na.b.a(view, i11);
                if (contentLoadingProgressBar != null) {
                    return new d((LinearLayout) view, dropInBottomSheetToolbar, adyenComponentView, contentLoadingProgressBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(eg.k.f26431d, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f30365a;
    }
}
