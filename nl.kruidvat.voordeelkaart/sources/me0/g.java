package me0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: ItemListQuickLinksBoxedBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class g implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f49747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f49748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f49749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f49750d;

    private g(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull RecyclerView recyclerView) {
        this.f49747a = linearLayout;
        this.f49748b = textView;
        this.f49749c = linearLayout2;
        this.f49750d = recyclerView;
    }

    @NonNull
    public static g a(@NonNull View view) {
        int i11 = R.id.messageTv;
        TextView textView = (TextView) na.b.a(view, R.id.messageTv);
        if (textView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            RecyclerView recyclerView = (RecyclerView) na.b.a(view, R.id.rvQuickLinks);
            if (recyclerView != null) {
                return new g(linearLayout, textView, linearLayout, recyclerView);
            }
            i11 = R.id.rvQuickLinks;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(R.layout.item_list_quick_links_boxed, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f49747a;
    }
}
