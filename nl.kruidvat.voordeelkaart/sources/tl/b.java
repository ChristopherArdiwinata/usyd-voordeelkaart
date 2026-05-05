package tl;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.google.android.material.radiobutton.MaterialRadioButton;

/* JADX INFO: compiled from: UpiAppGenericBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f73877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Barrier f73878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f73879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RoundCornerImageView f73880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f73881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final MaterialRadioButton f73882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f73883g;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull View view, @NonNull RoundCornerImageView roundCornerImageView, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialRadioButton materialRadioButton, @NonNull AppCompatTextView appCompatTextView) {
        this.f73877a = constraintLayout;
        this.f73878b = barrier;
        this.f73879c = view;
        this.f73880d = roundCornerImageView;
        this.f73881e = constraintLayout2;
        this.f73882f = materialRadioButton;
        this.f73883g = appCompatTextView;
    }

    @NonNull
    public static b a(@NonNull View view) {
        View viewA;
        int i11 = sl.a.f69214a;
        Barrier barrier = (Barrier) na.b.a(view, i11);
        if (barrier != null && (viewA = na.b.a(view, (i11 = sl.a.f69217d))) != null) {
            i11 = sl.a.f69219f;
            RoundCornerImageView roundCornerImageView = (RoundCornerImageView) na.b.a(view, i11);
            if (roundCornerImageView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i11 = sl.a.f69220g;
                MaterialRadioButton materialRadioButton = (MaterialRadioButton) na.b.a(view, i11);
                if (materialRadioButton != null) {
                    i11 = sl.a.f69226m;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) na.b.a(view, i11);
                    if (appCompatTextView != null) {
                        return new b(constraintLayout, barrier, viewA, roundCornerImageView, constraintLayout, materialRadioButton, appCompatTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(sl.b.f69230b, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f73877a;
    }
}
