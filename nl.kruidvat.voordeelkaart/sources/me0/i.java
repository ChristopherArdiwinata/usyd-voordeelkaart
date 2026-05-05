package me0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import nl.kruidvat.customer.ui.view.MarqueeLongTextView;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: ItemLongTextComponentBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class i implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f49753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f49754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f49755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final View f49756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final MarqueeLongTextView f49757e;

    private i(@NonNull RelativeLayout relativeLayout, @NonNull CardView cardView, @NonNull ImageView imageView, @NonNull View view, @NonNull MarqueeLongTextView marqueeLongTextView) {
        this.f49753a = relativeLayout;
        this.f49754b = cardView;
        this.f49755c = imageView;
        this.f49756d = view;
        this.f49757e = marqueeLongTextView;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i11 = R.id.container;
        CardView cardView = (CardView) na.b.a(view, R.id.container);
        if (cardView != null) {
            i11 = R.id.imgIcon;
            ImageView imageView = (ImageView) na.b.a(view, R.id.imgIcon);
            if (imageView != null) {
                i11 = R.id.tapActionB;
                View viewA = na.b.a(view, R.id.tapActionB);
                if (viewA != null) {
                    i11 = R.id.text;
                    MarqueeLongTextView marqueeLongTextView = (MarqueeLongTextView) na.b.a(view, R.id.text);
                    if (marqueeLongTextView != null) {
                        return new i((RelativeLayout) view, cardView, imageView, viewA, marqueeLongTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(R.layout.item_long_text_component, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f49753a;
    }
}
