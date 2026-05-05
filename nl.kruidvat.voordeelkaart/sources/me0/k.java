package me0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: ItemProductOfTheDayBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class k implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayout f49760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final m f49761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final n f49762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final o f49763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final p f49764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f49765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f49766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final ImageView f49767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f49768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final TextView f49769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f49770k;

    private k(@NonNull LinearLayout linearLayout, @NonNull m mVar, @NonNull n nVar, @NonNull o oVar, @NonNull p pVar, @NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f49760a = linearLayout;
        this.f49761b = mVar;
        this.f49762c = nVar;
        this.f49763d = oVar;
        this.f49764e = pVar;
        this.f49765f = frameLayout;
        this.f49766g = linearLayout2;
        this.f49767h = imageView;
        this.f49768i = textView;
        this.f49769j = textView2;
        this.f49770k = textView3;
    }

    @NonNull
    public static k a(@NonNull View view) {
        int i11 = R.id.cartButtons;
        View viewA = na.b.a(view, R.id.cartButtons);
        if (viewA != null) {
            m mVarA = m.a(viewA);
            i11 = R.id.includeComponentHeader;
            View viewA2 = na.b.a(view, R.id.includeComponentHeader);
            if (viewA2 != null) {
                n nVarA = n.a(viewA2);
                i11 = R.id.includePrice;
                View viewA3 = na.b.a(view, R.id.includePrice);
                if (viewA3 != null) {
                    o oVarA = o.a(viewA3);
                    i11 = R.id.includeProductOfDayRating;
                    View viewA4 = na.b.a(view, R.id.includeProductOfDayRating);
                    if (viewA4 != null) {
                        p pVarA = p.a(viewA4);
                        i11 = R.id.productContainer;
                        FrameLayout frameLayout = (FrameLayout) na.b.a(view, R.id.productContainer);
                        if (frameLayout != null) {
                            i11 = R.id.productInfo;
                            LinearLayout linearLayout = (LinearLayout) na.b.a(view, R.id.productInfo);
                            if (linearLayout != null) {
                                i11 = R.id.productOfTheDayImage;
                                ImageView imageView = (ImageView) na.b.a(view, R.id.productOfTheDayImage);
                                if (imageView != null) {
                                    i11 = R.id.txtProductOfTheDayDescr;
                                    TextView textView = (TextView) na.b.a(view, R.id.txtProductOfTheDayDescr);
                                    if (textView != null) {
                                        i11 = R.id.txtProductOfTheDayName;
                                        TextView textView2 = (TextView) na.b.a(view, R.id.txtProductOfTheDayName);
                                        if (textView2 != null) {
                                            i11 = R.id.txtProductOfTheDayReviews;
                                            TextView textView3 = (TextView) na.b.a(view, R.id.txtProductOfTheDayReviews);
                                            if (textView3 != null) {
                                                return new k((LinearLayout) view, mVarA, nVarA, oVarA, pVarA, frameLayout, linearLayout, imageView, textView, textView2, textView3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(R.layout.item_product_of_the_day, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @Override // na.a
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f49760a;
    }
}
