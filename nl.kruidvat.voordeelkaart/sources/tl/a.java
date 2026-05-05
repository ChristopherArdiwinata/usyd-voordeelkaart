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

/* JADX INFO: compiled from: UpiAppBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f73870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Barrier f73871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f73872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RoundCornerImageView f73873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f73874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final MaterialRadioButton f73875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f73876g;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull View view, @NonNull RoundCornerImageView roundCornerImageView, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialRadioButton materialRadioButton, @NonNull AppCompatTextView appCompatTextView) {
        this.f73870a = constraintLayout;
        this.f73871b = barrier;
        this.f73872c = view;
        this.f73873d = roundCornerImageView;
        this.f73874e = constraintLayout2;
        this.f73875f = materialRadioButton;
        this.f73876g = appCompatTextView;
    }

    @NonNull
    public static a a(@NonNull View view) {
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
                        return new a(constraintLayout, barrier, viewA, roundCornerImageView, constraintLayout, materialRadioButton, appCompatTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(sl.b.f69229a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f73870a;
    }
}
