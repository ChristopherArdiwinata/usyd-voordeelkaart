package oe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.adyen.checkout.ui.core.internal.ui.view.RoundCornerImageView;
import ne.k;
import ne.l;

/* JADX INFO: compiled from: BrandLogoBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final FrameLayout f57893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RoundCornerImageView f57894b;

    private a(@NonNull FrameLayout frameLayout, @NonNull RoundCornerImageView roundCornerImageView) {
        this.f57893a = frameLayout;
        this.f57894b = roundCornerImageView;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i11 = k.f52556r;
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) na.b.a(view, i11);
        if (roundCornerImageView != null) {
            return new a((FrameLayout) view, roundCornerImageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(l.f52565a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f57893a;
    }
}
