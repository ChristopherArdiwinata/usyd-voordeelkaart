package ym;

import android.util.Log;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import dn.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import zm.BrPixel;
import zm.CatalogItem;
import zm.PixelBasketItem;
import zm.PixelObject;
import zm.d;
import zm.h;

/* JADX INFO: compiled from: PixelTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJE\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0016\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aJC\u0010\"\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f¢\u0006\u0004\b\"\u0010#JA\u0010%\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b%\u0010\u0013J7\u0010(\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u001f¢\u0006\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0016\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u0010\bR\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00102¨\u00064"}, d2 = {"Lym/a;", "", "<init>", "()V", "Lzm/a;", "brPixel", "Ll30/j0;", "f", "(Lzm/a;)V", "", "ref", OTUXParamsKeys.OT_UX_TITLE, "g", "(Ljava/lang/String;Ljava/lang/String;)V", "prodId", "prodName", "sku", "brPSuggQ", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "categoryId", "category", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "searchTerm", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "isConversion", "basketValue", "orderId", "", "Lzm/e;", "basket", "d", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "prodCollectionId", "a", "Lzm/b;", "catalogs", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "b", "Ljava/lang/String;", "TAG", "Lzm/a;", "e", "()Lzm/a;", "m", "Ldn/c;", "Ldn/c;", "pixelProcessor", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f90898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final String TAG;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static BrPixel brPixel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final c pixelProcessor;

    static {
        a aVar = new a();
        f90898a = aVar;
        String simpleName = aVar.getClass().getSimpleName();
        s.h(simpleName, "PixelTracker.javaClass.simpleName");
        TAG = simpleName;
        pixelProcessor = new c();
    }

    private a() {
    }

    public static /* synthetic */ void b(a aVar, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            str6 = null;
        }
        aVar.a(str, str2, str3, str4, str5, str6);
    }

    public static /* synthetic */ void i(a aVar, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str5 = null;
        }
        if ((i11 & 32) != 0) {
            str6 = null;
        }
        aVar.h(str, str2, str3, str4, str5, str6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k(a aVar, String str, String str2, String str3, List list, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            list = null;
        }
        aVar.j(str, str2, str3, list);
    }

    public final void a(String ref, String title, String prodId, String prodName, String sku, String prodCollectionId) {
        s.i(ref, "ref");
        s.i(title, "title");
        s.i(prodId, "prodId");
        s.i(prodName, "prodName");
        s.i(sku, "sku");
        if (brPixel == null) {
            Log.e(TAG, "Pixel Tracker not initialised");
        } else {
            pixelProcessor.g(new PixelObject(h.EVENT, d.PRODUCT_PAGE, title, ref, "click-add", prodId, prodName, sku, prodCollectionId, null, null, null, null, null, null, null, zm.c.CART, null, null, null, null, null, 4128256, null));
        }
    }

    public final void c(String ref, String title, String categoryId, String category) {
        s.i(ref, "ref");
        s.i(title, "title");
        s.i(categoryId, "categoryId");
        s.i(category, "category");
        if (brPixel == null) {
            Log.e(TAG, "Pixel Tracker not initialised");
        } else {
            pixelProcessor.g(new PixelObject(h.PAGE_VIEW, d.CATEGORY_PAGE, title, ref, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, categoryId, category, null, 2621424, null));
        }
    }

    public final void d(String ref, String title, boolean isConversion, String basketValue, String orderId, List<PixelBasketItem> basket) {
        s.i(ref, "ref");
        s.i(title, "title");
        s.i(basketValue, "basketValue");
        s.i(orderId, "orderId");
        s.i(basket, "basket");
        if (brPixel == null) {
            Log.e(TAG, "Pixel Tracker not initialised");
        } else {
            pixelProcessor.g(new PixelObject(h.PAGE_VIEW, d.CONVERSION, title, ref, null, null, null, null, null, null, null, null, Integer.valueOf(isConversion ? 1 : 0), basketValue, orderId, basket, null, null, null, null, null, null, 4132848, null));
        }
    }

    public final BrPixel e() {
        BrPixel brPixel2 = brPixel;
        if (brPixel2 != null) {
            return brPixel2;
        }
        s.y("brPixel");
        return null;
    }

    public final void f(BrPixel brPixel2) {
        s.i(brPixel2, "brPixel");
        m(brPixel2);
    }

    public final void g(String ref, String title) {
        s.i(ref, "ref");
        s.i(title, "title");
        if (brPixel == null) {
            Log.e(TAG, "Pixel Tracker not initialised");
        } else {
            pixelProcessor.g(new PixelObject(h.PAGE_VIEW, d.HOME_PAGE, title, ref, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194288, null));
        }
    }

    public final void h(String ref, String title, String prodId, String prodName, String sku, String brPSuggQ) {
        s.i(ref, "ref");
        s.i(title, "title");
        s.i(prodId, "prodId");
        s.i(prodName, "prodName");
        if (brPixel == null) {
            Log.e(TAG, "Pixel Tracker not initialised");
        } else {
            pixelProcessor.g(new PixelObject(h.PAGE_VIEW, d.PRODUCT_PAGE, title, ref, null, prodId, prodName, sku, null, null, null, null, null, null, null, null, null, null, null, null, null, brPSuggQ, 2096912, null));
        }
    }

    public final void j(String ref, String title, String searchTerm, List<CatalogItem> catalogs) {
        s.i(ref, "ref");
        s.i(title, "title");
        s.i(searchTerm, "searchTerm");
        if (brPixel == null) {
            Log.e(TAG, "Pixel Tracker not initialised");
        } else {
            pixelProcessor.g(new PixelObject(h.EVENT, d.SEARCH_PAGE, title, ref, "submit", null, null, null, null, catalogs, null, null, null, null, null, null, zm.c.SUGGEST, searchTerm, null, null, null, null, 3997152, null));
        }
    }

    public final void l(String ref, String title, String searchTerm) {
        s.i(ref, "ref");
        s.i(title, "title");
        s.i(searchTerm, "searchTerm");
        if (brPixel == null) {
            Log.e(TAG, "Pixel Tracker not initialised");
        } else {
            pixelProcessor.g(new PixelObject(h.PAGE_VIEW, d.SEARCH_PAGE, title, ref, null, null, null, null, null, null, null, null, null, null, null, null, null, searchTerm, null, null, null, null, 4063216, null));
        }
    }

    public final void m(BrPixel brPixel2) {
        s.i(brPixel2, "<set-?>");
        brPixel = brPixel2;
    }
}
