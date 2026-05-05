package me0;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.LinearLayoutCompat;
import nl.kruidvat.customer.ui.view.NormalTextView;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: LayoutPriceBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class o implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f49782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f49783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayoutCompat f49784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final NormalTextView f49785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final NormalTextView f49786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final NormalTextView f49787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayoutCompat f49788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final NormalTextView f49789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final NormalTextView f49790i;

    private o(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LinearLayoutCompat linearLayoutCompat, @NonNull NormalTextView normalTextView, @NonNull NormalTextView normalTextView2, @NonNull NormalTextView normalTextView3, @NonNull LinearLayoutCompat linearLayoutCompat2, @NonNull NormalTextView normalTextView4, @NonNull NormalTextView normalTextView5) {
        this.f49782a = linearLayout;
        this.f49783b = linearLayout2;
        this.f49784c = linearLayoutCompat;
        this.f49785d = normalTextView;
        this.f49786e = normalTextView2;
        this.f49787f = normalTextView3;
        this.f49788g = linearLayoutCompat2;
        this.f49789h = normalTextView4;
        this.f49790i = normalTextView5;
    }

    @NonNull
    public static o a(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i11 = R.id.markdownContainer;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) na.b.a(view, R.id.markdownContainer);
        if (linearLayoutCompat != null) {
            i11 = R.id.markdownMessage;
            NormalTextView normalTextView = (NormalTextView) na.b.a(view, R.id.markdownMessage);
            if (normalTextView != null) {
                i11 = R.id.markdownPriceDec;
                NormalTextView normalTextView2 = (NormalTextView) na.b.a(view, R.id.markdownPriceDec);
                if (normalTextView2 != null) {
                    i11 = R.id.markdownPriceInt;
                    NormalTextView normalTextView3 = (NormalTextView) na.b.a(view, R.id.markdownPriceInt);
                    if (normalTextView3 != null) {
                        i11 = R.id.priceContainer;
                        LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) na.b.a(view, R.id.priceContainer);
                        if (linearLayoutCompat2 != null) {
                            i11 = R.id.priceDec;
                            NormalTextView normalTextView4 = (NormalTextView) na.b.a(view, R.id.priceDec);
                            if (normalTextView4 != null) {
                                i11 = R.id.priceInt;
                                NormalTextView normalTextView5 = (NormalTextView) na.b.a(view, R.id.priceInt);
                                if (normalTextView5 != null) {
                                    return new o(linearLayout, linearLayout, linearLayoutCompat, normalTextView, normalTextView2, normalTextView3, linearLayoutCompat2, normalTextView4, normalTextView5);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f49782a;
    }
}
