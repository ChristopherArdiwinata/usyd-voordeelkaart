package fg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.ContentLoadingProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.dropin.internal.ui.DropInBottomSheetToolbar;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: FragmentGiftCardPaymentConfirmationBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DropInBottomSheetToolbar f30378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final MaterialButton f30379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final MaterialButton f30380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ContentLoadingProgressBar f30381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RecyclerView f30382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f30383g;

    private g(@NonNull LinearLayout linearLayout, @NonNull DropInBottomSheetToolbar dropInBottomSheetToolbar, @NonNull MaterialButton materialButton, @NonNull MaterialButton materialButton2, @NonNull ContentLoadingProgressBar contentLoadingProgressBar, @NonNull RecyclerView recyclerView, @NonNull AppCompatTextView appCompatTextView) {
        this.f30377a = linearLayout;
        this.f30378b = dropInBottomSheetToolbar;
        this.f30379c = materialButton;
        this.f30380d = materialButton2;
        this.f30381e = contentLoadingProgressBar;
        this.f30382f = recyclerView;
        this.f30383g = appCompatTextView;
    }

    @NonNull
    public static g a(@NonNull View view) {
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
                    if (contentLoadingProgressBar != null) {
                        i11 = eg.j.f26421q;
                        RecyclerView recyclerView = (RecyclerView) na.b.a(view, i11);
                        if (recyclerView != null) {
                            i11 = eg.j.f26426v;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) na.b.a(view, i11);
                            if (appCompatTextView != null) {
                                return new g((LinearLayout) view, dropInBottomSheetToolbar, materialButton, materialButton2, contentLoadingProgressBar, recyclerView, appCompatTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(eg.k.f26434g, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f30377a;
    }
}
