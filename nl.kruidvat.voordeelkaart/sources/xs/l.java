package xs;

import android.content.Context;
import android.content.Intent;
import com.google.android.play.core.review.ReviewException;
import ys.t;
import ys.v;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.2 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ys.i f88313c = new ys.i("ReviewService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    t f88314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f88315b;

    /* JADX WARN: Type inference failed for: r7v0, types: [xs.h] */
    public l(Context context) {
        this.f88315b = context.getPackageName();
        if (v.a(context)) {
            this.f88314a = new t(context, f88313c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), new Object() { // from class: xs.h
            }, null);
        }
    }

    public final sr.j a() {
        String str = this.f88315b;
        ys.i iVar = f88313c;
        iVar.c("requestInAppReview (%s)", str);
        if (this.f88314a == null) {
            iVar.a("Play Store app is either not installed or not the official version", new Object[0]);
            return sr.m.e(new ReviewException(-1));
        }
        sr.k kVar = new sr.k();
        this.f88314a.s(new i(this, kVar, kVar), kVar);
        return kVar.a();
    }
}
