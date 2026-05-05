package me0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.flexbox.FlexboxLayout;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: ItemBlocksGridBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class d implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f49737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FlexboxLayout f49738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f49739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f49740d;

    private d(@NonNull LinearLayout linearLayout, @NonNull FlexboxLayout flexboxLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView) {
        this.f49737a = linearLayout;
        this.f49738b = flexboxLayout;
        this.f49739c = linearLayout2;
        this.f49740d = textView;
    }

    @NonNull
    public static d a(@NonNull View view) {
        int i11 = R.id.flowLayout;
        FlexboxLayout flexboxLayout = (FlexboxLayout) na.b.a(view, R.id.flowLayout);
        if (flexboxLayout != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            TextView textView = (TextView) na.b.a(view, R.id.title);
            if (textView != null) {
                return new d(linearLayout, flexboxLayout, linearLayout, textView);
            }
            i11 = R.id.title;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(R.layout.item_blocks_grid, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f49737a;
    }
}
