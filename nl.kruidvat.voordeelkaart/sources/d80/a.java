package d80;

import android.net.Uri;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfMobile;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import da0.CartUpdate;
import g80.c;
import id0.e4;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import l30.s;
import l30.z;
import nl.kruidvat.customer.app.core.c;
import nl.kruidvat.customer.model.PLPType;
import w80.d;
import w80.e;
import x60.r;

/* JADX INFO: compiled from: AnalyticsProxy.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J;\u0010(\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u001e¢\u0006\u0004\b(\u0010)J=\u0010-\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u001e2\b\u0010+\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u001e2\b\u0010,\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b-\u0010.J;\u0010/\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u001e¢\u0006\u0004\b/\u0010)J\u0015\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J=\u00104\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u001e2\b\u0010+\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u001e2\b\u0010,\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b4\u0010.J\u0015\u00106\u001a\u00020\u00062\u0006\u00101\u001a\u000205¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u0004\u0018\u00010\u001e2\b\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b:\u0010;J\u0019\u0010<\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b<\u0010!¨\u0006="}, d2 = {"Ld80/a;", "", "<init>", "()V", "Ld90/b;", "screen", "Ll30/j0;", "e", "(Ld90/b;)V", "Lid0/e4$j;", "headerUiState", "n", "(Lid0/e4$j;)V", "Lnl/kruidvat/customer/model/PLPType;", "Lg80/c;", "g", "(Lnl/kruidvat/customer/model/PLPType;)Lg80/c;", "Lda0/f;", "cartUpdate", "i", "(Lda0/f;)V", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "oldQuantity", "newQuantity", "index", "itemListId", "h", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;IILjava/lang/Integer;Lg80/c;)V", "", "url", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "component", "Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "gandalfBanner", "zeroIndex", "creativeSlotPrefix", "l", "(Ljava/lang/String;Lcom/ovolab/aswgandalf/model/GandalfComponent;Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;ILjava/lang/String;)V", "promotionId", "promotionName", "creativeName", "m", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "j", "Lh80/a;", "event", "d", "(Lh80/a;)V", "k", "Lz80/b;", "f", "(Lz80/b;)V", "Lcom/ovolab/aswgandalf/model/GandalfImage;", "gandalfImage", "a", "(Lcom/ovolab/aswgandalf/model/GandalfImage;)Ljava/lang/String;", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23479a = new a();

    /* JADX INFO: renamed from: d80.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnalyticsProxy.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class C0327a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23480a;

        static {
            int[] iArr = new int[PLPType.values().length];
            try {
                iArr[PLPType.BRAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PLPType.CATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PLPType.PROMOTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PLPType.SEARCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PLPType.PURCHASED_PRODUCTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PLPType.PURCHASED_PRODUCTS_IN_OFFER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f23480a = iArr;
        }
    }

    private a() {
    }

    public final String a(GandalfImage gandalfImage) {
        String url;
        if (gandalfImage != null && (url = gandalfImage.getUrl()) != null) {
            String lastPathSegment = Uri.parse(url).getLastPathSegment();
            String strP = lastPathSegment != null ? r.P(lastPathSegment, ".png", "", false, 4, null) : null;
            if (strP != null) {
                return r.r1(strP, 256);
            }
        }
        return null;
    }

    public final String b(String url) {
        if (url != null) {
            String lastPathSegment = Uri.parse(url).getLastPathSegment();
            String strP = lastPathSegment != null ? r.P(lastPathSegment, ".png", "", false, 4, null) : null;
            if (strP != null) {
                return r.r1(strP, 256);
            }
        }
        return null;
    }

    public final String c(String url) {
        s sVarA;
        c.Companion companion = c.INSTANCE;
        String strU = companion.u(url);
        if (strU == null) {
            return null;
        }
        Uri uri = Uri.parse(strU);
        String strJ = companion.j(uri);
        if (strJ == null || (sVarA = z.a(strJ, " | promotion")) == null) {
            String strI = companion.i(uri);
            if (strI != null) {
                sVarA = z.a(strI, " | product");
            } else {
                String strM = companion.m(uri);
                s sVarA2 = strM != null ? z.a(strM, " | search") : null;
                sVarA = sVarA2 == null ? z.a(strU, " | other") : sVarA2;
            }
        }
        String str = (String) sVarA.a();
        String str2 = (String) sVarA.b();
        return r.r1(str, 256 - str2.length()) + str2;
    }

    public final void d(h80.a event) {
        kotlin.jvm.internal.s.i(event, "event");
        e90.a.f25306a.a(event);
    }

    public final void e(d90.b screen) {
        kotlin.jvm.internal.s.i(screen, "screen");
        f80.a.f28284a.c(screen);
        e90.a.f25306a.b(screen);
    }

    public final void f(z80.b event) {
        kotlin.jvm.internal.s.i(event, "event");
        e90.a.f25306a.a(event);
        f80.a.f28284a.d(event);
    }

    public final g80.c g(PLPType pLPType) {
        switch (pLPType == null ? -1 : C0327a.f23480a[pLPType.ordinal()]) {
            case -1:
                return c.j.f31504b;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return new c.Brand("Lister");
            case 2:
                return new c.Category("Lister");
            case 3:
                return new c.Category("Lister");
            case 4:
                return new c.Search("Lister");
            case 5:
                return new c.PurchasedProducts("Eerder gekocht");
            case 6:
                return new c.PurchasedProducts("Eerder gekocht");
        }
    }

    public final void h(Product product, int oldQuantity, int newQuantity, Integer index, g80.c itemListId) {
        kotlin.jvm.internal.s.i(product, "product");
        f80.a.f28284a.e(product, oldQuantity, newQuantity, itemListId);
        e90.a.f25306a.h(product, oldQuantity, newQuantity, index, itemListId);
    }

    public final void i(CartUpdate cartUpdate) {
        kotlin.jvm.internal.s.i(cartUpdate, "cartUpdate");
        int newQuantity = cartUpdate.getQuantityUpdate().getNewQuantity();
        h(cartUpdate.getProduct(), cartUpdate.getQuantityUpdate().getInitialQuantity(), newQuantity, cartUpdate.getIndex(), cartUpdate.getListId());
    }

    public final void j(String url, GandalfComponent component, GandalfPromoBannerComponent gandalfBanner, int zeroIndex, String creativeSlotPrefix) {
        String name;
        GandalfImage media;
        GandalfMobile responsiveMedia;
        kotlin.jvm.internal.s.i(component, "component");
        kotlin.jvm.internal.s.i(creativeSlotPrefix, "creativeSlotPrefix");
        String strC = c(url);
        if (gandalfBanner == null || (name = gandalfBanner.getName()) == null) {
            name = component.getName();
        }
        String str = name;
        if (gandalfBanner == null || (responsiveMedia = gandalfBanner.getResponsiveMedia()) == null || (media = responsiveMedia.getMobile()) == null) {
            media = gandalfBanner != null ? gandalfBanner.getMedia() : null;
        }
        k(strC, str, zeroIndex, creativeSlotPrefix, a(media));
    }

    public final void k(String promotionId, String promotionName, int zeroIndex, String creativeSlotPrefix, String creativeName) {
        kotlin.jvm.internal.s.i(creativeSlotPrefix, "creativeSlotPrefix");
        if (promotionId != null) {
            e90.a.f25306a.a(new d(promotionId, promotionName, creativeName, creativeSlotPrefix + "_" + (zeroIndex + 1)));
        }
    }

    public final void l(String url, GandalfComponent component, GandalfPromoBannerComponent gandalfBanner, int zeroIndex, String creativeSlotPrefix) {
        String name;
        GandalfImage media;
        GandalfMobile responsiveMedia;
        kotlin.jvm.internal.s.i(component, "component");
        kotlin.jvm.internal.s.i(creativeSlotPrefix, "creativeSlotPrefix");
        String strC = c(url);
        if (gandalfBanner == null || (name = gandalfBanner.getName()) == null) {
            name = component.getName();
        }
        String str = name;
        if (gandalfBanner == null || (responsiveMedia = gandalfBanner.getResponsiveMedia()) == null || (media = responsiveMedia.getMobile()) == null) {
            media = gandalfBanner != null ? gandalfBanner.getMedia() : null;
        }
        m(strC, str, zeroIndex, creativeSlotPrefix, a(media));
    }

    public final void m(String promotionId, String promotionName, int zeroIndex, String creativeSlotPrefix, String creativeName) {
        kotlin.jvm.internal.s.i(creativeSlotPrefix, "creativeSlotPrefix");
        e90.a.f25306a.a(new e(promotionId, promotionName, creativeName, creativeSlotPrefix + "_" + (zeroIndex + 1)));
    }

    public final void n(e4.ProductListHeaderUiState headerUiState) {
        kotlin.jvm.internal.s.i(headerUiState, "headerUiState");
        e90.a.f25306a.a(new z80.e(headerUiState.getSearchedText(), Integer.valueOf(headerUiState.getProductsCount()), "result_page"));
    }
}
