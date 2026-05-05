package oe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import com.google.android.material.radiobutton.MaterialRadioButton;
import ne.k;
import ne.l;

/* JADX INFO: compiled from: CardBrandItemBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f57895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RoundCornerImageView f57896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final MaterialRadioButton f57897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f57898d;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull RoundCornerImageView roundCornerImageView, @NonNull MaterialRadioButton materialRadioButton, @NonNull AppCompatTextView appCompatTextView) {
        this.f57895a = constraintLayout;
        this.f57896b = roundCornerImageView;
        this.f57897c = materialRadioButton;
        this.f57898d = appCompatTextView;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i11 = k.f52557s;
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) na.b.a(view, i11);
        if (roundCornerImageView != null) {
            i11 = k.f52558t;
            MaterialRadioButton materialRadioButton = (MaterialRadioButton) na.b.a(view, i11);
            if (materialRadioButton != null) {
                i11 = k.I;
                AppCompatTextView appCompatTextView = (AppCompatTextView) na.b.a(view, i11);
                if (appCompatTextView != null) {
                    return new b((ConstraintLayout) view, roundCornerImageView, materialRadioButton, appCompatTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(l.f52566b, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f57895a;
    }
}
