package fg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.adyen.checkout.ui.core.internal.ui.view.AdyenSwipeToRevealLayout;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;

/* JADX INFO: compiled from: RemovablePaymentMethodsListItemBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final AdyenSwipeToRevealLayout f30410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RoundCornerImageView f30411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f30412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AdyenSwipeToRevealLayout f30413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f30414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f30415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f30416g;

    private o(@NonNull AdyenSwipeToRevealLayout adyenSwipeToRevealLayout, @NonNull RoundCornerImageView roundCornerImageView, @NonNull FrameLayout frameLayout, @NonNull AdyenSwipeToRevealLayout adyenSwipeToRevealLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3) {
        this.f30410a = adyenSwipeToRevealLayout;
        this.f30411b = roundCornerImageView;
        this.f30412c = frameLayout;
        this.f30413d = adyenSwipeToRevealLayout2;
        this.f30414e = appCompatTextView;
        this.f30415f = appCompatTextView2;
        this.f30416g = appCompatTextView3;
    }

    @NonNull
    public static o a(@NonNull View view) {
        int i11 = eg.j.f26414j;
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) na.b.a(view, i11);
        if (roundCornerImageView != null) {
            i11 = eg.j.f26418n;
            FrameLayout frameLayout = (FrameLayout) na.b.a(view, i11);
            if (frameLayout != null) {
                AdyenSwipeToRevealLayout adyenSwipeToRevealLayout = (AdyenSwipeToRevealLayout) view;
                i11 = eg.j.f26424t;
                AppCompatTextView appCompatTextView = (AppCompatTextView) na.b.a(view, i11);
                if (appCompatTextView != null) {
                    i11 = eg.j.f26425u;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) na.b.a(view, i11);
                    if (appCompatTextView2 != null) {
                        i11 = eg.j.f26427w;
                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) na.b.a(view, i11);
                        if (appCompatTextView3 != null) {
                            return new o(adyenSwipeToRevealLayout, roundCornerImageView, frameLayout, adyenSwipeToRevealLayout, appCompatTextView, appCompatTextView2, appCompatTextView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(eg.k.f26443p, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AdyenSwipeToRevealLayout getRoot() {
        return this.f30410a;
    }
}
