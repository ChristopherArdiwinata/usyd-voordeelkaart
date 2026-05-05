package e90;

import com.adyen.threeds2.R;
import g80.c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FirebaseAnalyticsListId.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, d2 = {"Lg80/c;", "", "a", "(Lg80/c;)Ljava/lang/String;", "b", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final String a(g80.c cVar) {
        s.i(cVar, "<this>");
        if (cVar instanceof c.Home) {
            return "Homepage";
        }
        if (cVar instanceof c.Folder) {
            return "Promotions page";
        }
        if (cVar instanceof c.Brand) {
            return "Brand page";
        }
        if (cVar instanceof c.Category) {
            return "Category lister page";
        }
        if (cVar instanceof c.Search) {
            return "Search results page";
        }
        if (cVar instanceof c.l) {
            return "Wishlist";
        }
        if (cVar instanceof c.ProductDetail) {
            return "Product detail page";
        }
        if (cVar instanceof c.d) {
            return "Checkout page";
        }
        if ((cVar instanceof c.Upsell) || s.e(cVar, c.b.f31496b)) {
            return "Cart page";
        }
        if (s.e(cVar, c.j.f31504b) || (cVar instanceof c.PurchasedProducts)) {
            return "Static content page";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String b(g80.c cVar) {
        s.i(cVar, "<this>");
        if (cVar instanceof c.Brand) {
            return ((c.Brand) cVar).getName();
        }
        if (s.e(cVar, c.b.f31496b)) {
            return "cart";
        }
        if (cVar instanceof c.Category) {
            return ((c.Category) cVar).getName();
        }
        if (cVar instanceof c.Home) {
            return ((c.Home) cVar).getName();
        }
        if (cVar instanceof c.Folder) {
            return ((c.Folder) cVar).getName();
        }
        if (cVar instanceof c.l) {
            return "Wishlist";
        }
        if (cVar instanceof c.ProductDetail) {
            return ((c.ProductDetail) cVar).getName();
        }
        if (cVar instanceof c.Search) {
            return ((c.Search) cVar).getName();
        }
        if (cVar instanceof c.Upsell) {
            return ((c.Upsell) cVar).getName();
        }
        if (s.e(cVar, c.d.f31498b) || s.e(cVar, c.j.f31504b)) {
            return "";
        }
        if (cVar instanceof c.PurchasedProducts) {
            return ((c.PurchasedProducts) cVar).getName();
        }
        throw new NoWhenBranchMatchedException();
    }
}
