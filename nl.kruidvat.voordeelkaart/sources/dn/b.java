package dn;

import com.adyen.threeds2.R;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import zm.CatalogItem;
import zm.PixelObject;

/* JADX INFO: compiled from: PageViewPixelFormatter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ9\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\u000b\u0010\nJ9\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\f\u0010\nJ9\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\r\u0010\nJ9\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\u000e\u0010\nJ9\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Ldn/b;", "", "<init>", "()V", "Lzm/f;", "pixelObject", "", "", "queryMap", "e", "(Lzm/f;Ljava/util/Map;)Ljava/util/Map;", "b", "c", "f", "a", "d", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public final Map<String, String> a(PixelObject pixelObject, Map<String, String> queryMap) {
        s.i(pixelObject, "pixelObject");
        s.i(queryMap, "queryMap");
        queryMap.put("cat", pixelObject.getCat());
        queryMap.put("cat_id", pixelObject.getCatId());
        return queryMap;
    }

    public final Map<String, String> b(PixelObject pixelObject, Map<String, String> queryMap) {
        s.i(pixelObject, "pixelObject");
        s.i(queryMap, "queryMap");
        List<CatalogItem> listF = pixelObject.f();
        if (listF != null && !listF.isEmpty()) {
            queryMap.put("catalogs", a.f24382a.b(pixelObject.f()));
        }
        queryMap.put("item_id", pixelObject.getItemId());
        queryMap.put("item_name", pixelObject.getItemName());
        return queryMap;
    }

    public final Map<String, String> c(PixelObject pixelObject, Map<String, String> queryMap) {
        s.i(pixelObject, "pixelObject");
        s.i(queryMap, "queryMap");
        List<CatalogItem> listF = pixelObject.f();
        if (listF != null && !listF.isEmpty()) {
            queryMap.put("catalogs", a.f24382a.b(pixelObject.f()));
        }
        queryMap.put("search_term", pixelObject.getSearchTerm());
        return queryMap;
    }

    public final Map<String, String> d(PixelObject pixelObject, Map<String, String> queryMap) {
        s.i(pixelObject, "pixelObject");
        s.i(queryMap, "queryMap");
        queryMap.put("is_conversion", String.valueOf(pixelObject.getIsConversion()));
        queryMap.put("basket_value", pixelObject.getBasketValue());
        queryMap.put("order_id", pixelObject.getOrderId());
        queryMap.put("basket", a.f24382a.a(pixelObject.a()));
        return queryMap;
    }

    public final Map<String, String> e(PixelObject pixelObject, Map<String, String> queryMap) {
        s.i(pixelObject, "pixelObject");
        s.i(queryMap, "queryMap");
        queryMap.put("prod_id", pixelObject.getProdId());
        queryMap.put("prod_name", pixelObject.getProdName());
        if (pixelObject.getProdSku() != null) {
            queryMap.put("sku", pixelObject.getProdSku());
        }
        return queryMap;
    }

    public final Map<String, String> f(PixelObject pixelObject, Map<String, String> queryMap) {
        s.i(pixelObject, "pixelObject");
        s.i(queryMap, "queryMap");
        queryMap.put("search_term", pixelObject.getSearchTerm());
        return queryMap;
    }
}
