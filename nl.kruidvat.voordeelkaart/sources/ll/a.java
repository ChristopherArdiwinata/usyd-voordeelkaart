package ll;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: AddressLookupOptionItemViewBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f48484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f48485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ProgressBar f48486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f48487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f48488e;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull ProgressBar progressBar, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.f48484a = constraintLayout;
        this.f48485b = view;
        this.f48486c = progressBar;
        this.f48487d = appCompatTextView;
        this.f48488e = appCompatTextView2;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = kl.f.f44809g;
        View viewA = na.b.a(view, i11);
        if (viewA != null) {
            i11 = kl.f.f44822t;
            ProgressBar progressBar = (ProgressBar) na.b.a(view, i11);
            if (progressBar != null) {
                i11 = kl.f.F;
                AppCompatTextView appCompatTextView = (AppCompatTextView) na.b.a(view, i11);
                if (appCompatTextView != null) {
                    i11 = kl.f.G;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) na.b.a(view, i11);
                    if (appCompatTextView2 != null) {
                        return new a((ConstraintLayout) view, viewA, progressBar, appCompatTextView, appCompatTextView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(kl.g.f44835g, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f48484a;
    }
}
