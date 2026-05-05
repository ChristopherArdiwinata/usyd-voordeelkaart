package me0;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.LinearLayoutCompat;
import nl.kruidvat.voordeelkaart.R;

/* JADX INFO: compiled from: LayoutRatingStarsBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class p implements na.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final LinearLayoutCompat f49791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f49792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f49793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f49794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f49795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f49796f;

    private p(@NonNull LinearLayoutCompat linearLayoutCompat, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull ImageView imageView4, @NonNull ImageView imageView5) {
        this.f49791a = linearLayoutCompat;
        this.f49792b = imageView;
        this.f49793c = imageView2;
        this.f49794d = imageView3;
        this.f49795e = imageView4;
        this.f49796f = imageView5;
    }

    @NonNull
    public static p a(@NonNull View view) {
        int i11 = R.id.imageVote1;
        ImageView imageView = (ImageView) na.b.a(view, R.id.imageVote1);
        if (imageView != null) {
            i11 = R.id.imageVote2;
            ImageView imageView2 = (ImageView) na.b.a(view, R.id.imageVote2);
            if (imageView2 != null) {
                i11 = R.id.imageVote3;
                ImageView imageView3 = (ImageView) na.b.a(view, R.id.imageVote3);
                if (imageView3 != null) {
                    i11 = R.id.imageVote4;
                    ImageView imageView4 = (ImageView) na.b.a(view, R.id.imageVote4);
                    if (imageView4 != null) {
                        i11 = R.id.imageVote5;
                        ImageView imageView5 = (ImageView) na.b.a(view, R.id.imageVote5);
                        if (imageView5 != null) {
                            return new p((LinearLayoutCompat) view, imageView, imageView2, imageView3, imageView4, imageView5);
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
    public LinearLayoutCompat getRoot() {
        return this.f49791a;
    }
}
