package oe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import ne.k;
import ne.l;

/* JADX INFO: compiled from: FragmentCardScanningBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f57925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f57926b;

    private d(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView) {
        this.f57925a = linearLayout;
        this.f57926b = imageView;
    }

    @NonNull
    public static d a(@NonNull View view) {
        int i11 = k.f52561w;
        ImageView imageView = (ImageView) na.b.a(view, i11);
        if (imageView != null) {
            return new d((LinearLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(l.f52568d, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f57925a;
    }
}
