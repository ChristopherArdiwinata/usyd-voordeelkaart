package d90;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AnalyticsContentGroup.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, d2 = {"Ld90/a;", "", "", "code", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "ONBOARDING", "HOMEPAGE", "FOLDERS", "PTLP", "LOYALTY", "PROFILE", "CART_PAGE", "CHECKOUT", "CHECKOUT_PAGE", "PDP", "SEARCH", "CATEGORY_PLP", "BRAND_PLP", "PROMO_PLP", "PURCHASED", "WISHLIST", "ERRORS", "STATIC", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    private final String code;
    public static final a ONBOARDING = new a("ONBOARDING", 0, "Onboarding");
    public static final a HOMEPAGE = new a("HOMEPAGE", 1, "Homepage");
    public static final a FOLDERS = new a("FOLDERS", 2, "Promo page");
    public static final a PTLP = new a("PTLP", 3, "Promo page");
    public static final a LOYALTY = new a("LOYALTY", 4, "Loyalty");
    public static final a PROFILE = new a("PROFILE", 5, "Profile");
    public static final a CART_PAGE = new a("CART_PAGE", 6, "Cart page");
    public static final a CHECKOUT = new a("CHECKOUT", 7, "Checkout");
    public static final a CHECKOUT_PAGE = new a("CHECKOUT_PAGE", 8, "Checkout page");
    public static final a PDP = new a("PDP", 9, "Product detail page");
    public static final a SEARCH = new a("SEARCH", 10, "Search");
    public static final a CATEGORY_PLP = new a("CATEGORY_PLP", 11, "Category lister page");
    public static final a BRAND_PLP = new a("BRAND_PLP", 12, "Brand page");
    public static final a PROMO_PLP = new a("PROMO_PLP", 13, "Category lister page");
    public static final a PURCHASED = new a("PURCHASED", 14, "Lister");
    public static final a WISHLIST = new a("WISHLIST", 15, "Wishlist");
    public static final a ERRORS = new a("ERRORS", 16, "Error Pages");
    public static final a STATIC = new a("STATIC", 17, "Static content page");

    static {
        a[] aVarArrA = a();
        $VALUES = aVarArrA;
        $ENTRIES = r30.b.a(aVarArrA);
    }

    private a(String str, int i11, String str2) {
        this.code = str2;
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{ONBOARDING, HOMEPAGE, FOLDERS, PTLP, LOYALTY, PROFILE, CART_PAGE, CHECKOUT, CHECKOUT_PAGE, PDP, SEARCH, CATEGORY_PLP, BRAND_PLP, PROMO_PLP, PURCHASED, WISHLIST, ERRORS, STATIC};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCode() {
        return this.code;
    }
}
