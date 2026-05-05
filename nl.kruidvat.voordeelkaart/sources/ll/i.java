package ll;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: compiled from: SpinnerListWithImageBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f48517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f48518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f48519c;

    private i(@NonNull LinearLayout linearLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView) {
        this.f48517a = linearLayout;
        this.f48518b = appCompatImageView;
        this.f48519c = appCompatTextView;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i11 = kl.f.f44819q;
        AppCompatImageView appCompatImageView = (AppCompatImageView) na.b.a(view, i11);
        if (appCompatImageView != null) {
            i11 = kl.f.Q;
            AppCompatTextView appCompatTextView = (AppCompatTextView) na.b.a(view, i11);
            if (appCompatTextView != null) {
                return new i((LinearLayout) view, appCompatImageView, appCompatTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(kl.g.f44843o, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f48517a;
    }
}
