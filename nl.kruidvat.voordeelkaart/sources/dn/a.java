package dn;

import android.net.Uri;
import android.util.Log;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import zm.CatalogItem;
import zm.PixelBasketItem;
import zm.d;
import zm.i;

/* JADX INFO: compiled from: FormatterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00042\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00042\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0012¢\u0006\u0004\b\u0019\u0010\u0016J#\u0010\u001d\u001a\u00020\u001c2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001a¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Ldn/a;", "", "<init>", "()V", "", "e", "()Ljava/lang/String;", "uuid", "Lzm/i;", "hitcount", "c", "(Ljava/lang/String;Lzm/i;)Ljava/lang/String;", "baseurl", "pType", OTUXParamsKeys.OT_UX_TITLE, "brPSuggQ", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "Lzm/b;", "catalogs", "b", "(Ljava/util/List;)Ljava/lang/String;", "Lzm/e;", "basketItems", "a", "", "queryMap", "Landroid/net/Uri$Builder;", "f", "(Ljava/util/Map;)Landroid/net/Uri$Builder;", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f24382a = new a();

    private a() {
    }

    public final String a(List<PixelBasketItem> basketItems) {
        if (basketItems == null || basketItems.isEmpty()) {
            Log.e(f24382a.getClass().getSimpleName(), "Basket is Null or Empty");
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (PixelBasketItem pixelBasketItem : basketItems) {
            sb2.append("!i" + pixelBasketItem.getProdId());
            String sku = pixelBasketItem.getSku();
            if (sku != null && sku.length() != 0) {
                sb2.append("'s" + pixelBasketItem.getSku());
            }
            sb2.append("'n" + pixelBasketItem.getName());
            sb2.append("'q" + pixelBasketItem.getQuantity());
            sb2.append("'p" + pixelBasketItem.getPrice());
        }
        String string = sb2.toString();
        s.h(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String b(List<CatalogItem> catalogs) {
        if (catalogs == null || catalogs.isEmpty()) {
            Log.i(f24382a.getClass().getSimpleName(), "Catalogs is Null or Empty");
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        for (CatalogItem catalogItem : catalogs) {
            int i12 = i11 + 1;
            if (i11 != 0) {
                sb2.append("!");
            }
            sb2.append("cat" + i11 + "=" + catalogItem.getName());
            List<String> listB = catalogItem.b();
            if (listB != null && !listB.isEmpty()) {
                int i13 = 0;
                for (String str : catalogItem.b()) {
                    int i14 = i13 + 1;
                    if (i13 == 0) {
                        sb2.append(":");
                    } else {
                        sb2.append(".");
                    }
                    sb2.append("v" + i13 + "=" + str);
                    i13 = i14;
                }
            }
            i11 = i12;
        }
        String string = sb2.toString();
        s.h(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String c(String uuid, i hitcount) {
        s.i(uuid, "uuid");
        s.i(hitcount, "hitcount");
        return "uid=" + uuid + ":v=app:ts=0:hc=" + hitcount.getHitCount();
    }

    public final String d(String baseurl, String pType, String title, String brPSuggQ) {
        s.i(baseurl, "baseurl");
        s.i(pType, "pType");
        s.i(title, "title");
        if (pType.length() == 0) {
            return baseurl;
        }
        if (!s.e(pType, d.PRODUCT_PAGE.getPType()) || brPSuggQ == null || brPSuggQ.length() == 0) {
            return baseurl + pType + "/" + title;
        }
        return baseurl + pType + "/" + title + "?_br_psugg_q=" + brPSuggQ;
    }

    public final String e() {
        return String.valueOf(d40.c.INSTANCE.f());
    }

    public final Uri.Builder f(Map<String, String> queryMap) {
        s.i(queryMap, "queryMap");
        Uri.Builder builder = new Uri.Builder();
        for (Map.Entry<String, String> entry : queryMap.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value == null) {
                value = "";
            }
            builder.appendQueryParameter(key, value);
        }
        return builder;
    }
}
