package fg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.widget.ContentLoadingProgressBar;
import com.adyen.checkout.dropin.internal.ui.DropInBottomSheetToolbar;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: FragmentStoredPaymentMethodBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DropInBottomSheetToolbar f30394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final MaterialButton f30395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final MaterialButton f30396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ContentLoadingProgressBar f30397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final o f30398f;

    private k(@NonNull LinearLayout linearLayout, @NonNull DropInBottomSheetToolbar dropInBottomSheetToolbar, @NonNull MaterialButton materialButton, @NonNull MaterialButton materialButton2, @NonNull ContentLoadingProgressBar contentLoadingProgressBar, @NonNull o oVar) {
        this.f30393a = linearLayout;
        this.f30394b = dropInBottomSheetToolbar;
        this.f30395c = materialButton;
        this.f30396d = materialButton2;
        this.f30397e = contentLoadingProgressBar;
        this.f30398f = oVar;
    }

    @NonNull
    public static k a(@NonNull View view) {
        View viewA;
        int i11 = eg.j.f26406b;
        DropInBottomSheetToolbar dropInBottomSheetToolbar = (DropInBottomSheetToolbar) na.b.a(view, i11);
        if (dropInBottomSheetToolbar != null) {
            i11 = eg.j.f26409e;
            MaterialButton materialButton = (MaterialButton) na.b.a(view, i11);
            if (materialButton != null) {
                i11 = eg.j.f26415k;
                MaterialButton materialButton2 = (MaterialButton) na.b.a(view, i11);
                if (materialButton2 != null) {
                    i11 = eg.j.f26419o;
                    ContentLoadingProgressBar contentLoadingProgressBar = (ContentLoadingProgressBar) na.b.a(view, i11);
                    if (contentLoadingProgressBar != null && (viewA = na.b.a(view, (i11 = eg.j.f26423s))) != null) {
                        return new k((LinearLayout) view, dropInBottomSheetToolbar, materialButton, materialButton2, contentLoadingProgressBar, o.a(viewA));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(eg.k.f26438k, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f30393a;
    }
}
