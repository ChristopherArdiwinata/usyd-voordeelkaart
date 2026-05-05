package ll;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;

/* JADX INFO: compiled from: RecyclerListWithImageBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f48514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RoundCornerImageView f48515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f48516c;

    private h(@NonNull LinearLayout linearLayout, @NonNull RoundCornerImageView roundCornerImageView, @NonNull AppCompatTextView appCompatTextView) {
        this.f48514a = linearLayout;
        this.f48515b = roundCornerImageView;
        this.f48516c = appCompatTextView;
    }

    @NonNull
    public static h a(@NonNull View view) {
        int i11 = kl.f.f44819q;
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) na.b.a(view, i11);
        if (roundCornerImageView != null) {
            i11 = kl.f.Q;
            AppCompatTextView appCompatTextView = (AppCompatTextView) na.b.a(view, i11);
            if (appCompatTextView != null) {
                return new h((LinearLayout) view, roundCornerImageView, appCompatTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(kl.g.f44842n, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f48514a;
    }
}
