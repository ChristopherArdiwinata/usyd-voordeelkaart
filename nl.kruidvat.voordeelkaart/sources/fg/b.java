package fg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: BottomSheetToolbarBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f30357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f30358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f30359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f30360d;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatTextView appCompatTextView) {
        this.f30357a = constraintLayout;
        this.f30358b = appCompatImageView;
        this.f30359c = appCompatImageView2;
        this.f30360d = appCompatTextView;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i11 = eg.j.f26412h;
        AppCompatImageView appCompatImageView = (AppCompatImageView) na.b.a(view, i11);
        if (appCompatImageView != null) {
            i11 = eg.j.f26413i;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) na.b.a(view, i11);
            if (appCompatImageView2 != null) {
                i11 = eg.j.f26427w;
                AppCompatTextView appCompatTextView = (AppCompatTextView) na.b.a(view, i11);
                if (appCompatTextView != null) {
                    return new b((ConstraintLayout) view, appCompatImageView, appCompatImageView2, appCompatTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(eg.k.f26429b, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f30357a;
    }
}
