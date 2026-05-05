package me0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: ItemListQuickLinksBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class f implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f49745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f49746b;

    private f(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView) {
        this.f49745a = linearLayout;
        this.f49746b = recyclerView;
    }

    @NonNull
    public static f a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) na.b.a(view, R.id.rvQuickLinks);
        if (recyclerView != null) {
            return new f((LinearLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.rvQuickLinks)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(R.layout.item_list_quick_links, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f49745a;
    }
}
