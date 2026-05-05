package me0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: ItemFeaturedBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class e implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f49741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ShapeableImageView f49742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f49743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f49744d;

    private e(@NonNull ConstraintLayout constraintLayout, @NonNull ShapeableImageView shapeableImageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView) {
        this.f49741a = constraintLayout;
        this.f49742b = shapeableImageView;
        this.f49743c = constraintLayout2;
        this.f49744d = textView;
    }

    @NonNull
    public static e a(@NonNull View view) {
        int i11 = R.id.icon;
        ShapeableImageView shapeableImageView = (ShapeableImageView) na.b.a(view, R.id.icon);
        if (shapeableImageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            TextView textView = (TextView) na.b.a(view, R.id.text);
            if (textView != null) {
                return new e(constraintLayout, shapeableImageView, constraintLayout, textView);
            }
            i11 = R.id.text;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(R.layout.item_featured, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f49741a;
    }
}
