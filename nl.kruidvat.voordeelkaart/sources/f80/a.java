package f80;

import android.net.Uri;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.Product;
import d90.b;
import d90.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.m;
import lb0.KVOrderUiModel;
import zm.PixelBasketItem;

/* JADX INFO: compiled from: BloomreachAnalytics.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J%\u0010\u001b\u001a\u0004\u0018\u00010\u0017*\u00020\u00172\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\bJ/\u0010%\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00101\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010/\u001a\u0004\b+\u00100¨\u00062"}, d2 = {"Lf80/a;", "", "<init>", "()V", "Ld90/b;", "screen", "Ll30/j0;", "h", "(Ld90/b;)V", "Ld90/b$s0;", "i", "(Ld90/b$s0;)V", "Ld90/b$n0;", "page", "Llb0/i;", "orderUIModel", "g", "(Ld90/b$n0;Llb0/i;)V", "Ld90/b$t0;", "listPage", "j", "(Ld90/b$t0;)V", "f", "Landroid/net/Uri;", "", "", "paths", "a", "(Landroid/net/Uri;Ljava/util/List;)Landroid/net/Uri;", "c", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "oldQuantity", "newQuantity", "Lg80/c;", "itemListId", "e", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;IILg80/c;)V", "Lz80/b;", "event", "d", "(Lz80/b;)V", "b", "Landroid/net/Uri;", "lastUrl", "Lf80/b;", "Ll30/m;", "()Lf80/b;", "repository", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28284a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static Uri lastUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final m repository;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f28287d;

    /* JADX INFO: renamed from: f80.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BloomreachAnalytics.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class C0399a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28288a;

        static {
            int[] iArr = new int[d90.a.values().length];
            try {
                iArr[d90.a.SEARCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f28288a = iArr;
        }
    }

    static {
        Uri EMPTY = Uri.EMPTY;
        s.h(EMPTY, "EMPTY");
        lastUrl = EMPTY;
        repository = bk0.b.e(b.class, null, null, 6, null);
        f28287d = 8;
    }

    private a() {
    }

    private final Uri a(Uri uri, List<String> list) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        for (String str : list) {
            if (str == null) {
                str = "";
            }
            builderBuildUpon.appendPath(str);
        }
        return builderBuildUpon.build();
    }

    private final b b() {
        return (b) repository.getValue();
    }

    private final void f(b.ProductListPage listPage) {
        ym.a aVar = ym.a.f90898a;
        String string = lastUrl.toString();
        s.h(string, "toString(...)");
        String strB = d.b(listPage);
        String pageCategoryName = listPage.getPageCategoryName();
        if (pageCategoryName == null) {
            pageCategoryName = "";
        }
        String pageCategoryId = listPage.getPageCategoryId();
        aVar.c(string, strB, pageCategoryId != null ? pageCategoryId : "", pageCategoryName);
    }

    private final void g(b.OrderConfirmationPage page, KVOrderUiModel orderUIModel) {
        Order order;
        Double value;
        String defaultSku;
        Double value2;
        if (orderUIModel == null || (order = orderUIModel.getOrder()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<OrderEntry> entries = order.getEntries();
        double dDoubleValue = 0.0d;
        if (entries != null) {
            for (OrderEntry orderEntry : entries) {
                Product product = orderEntry.getProduct();
                String code = product != null ? product.getCode() : null;
                if (code == null) {
                    code = "";
                }
                String name = product != null ? product.getName() : null;
                if (name == null) {
                    name = "";
                }
                if (product == null || (defaultSku = product.getDefaultSku()) == null) {
                    String code2 = product != null ? product.getCode() : null;
                    defaultSku = code2 == null ? "" : code2;
                }
                Integer quantity = orderEntry.getQuantity();
                String strValueOf = String.valueOf(quantity != null ? quantity.intValue() : 0);
                Price basePriceWithFullDiscount = orderEntry.getBasePriceWithFullDiscount();
                String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf((basePriceWithFullDiscount == null || (value2 = basePriceWithFullDiscount.getValue()) == null) ? 0.0d : value2.doubleValue())}, 1));
                s.h(str, "format(...)");
                arrayList.add(new PixelBasketItem(code, name, defaultSku, strValueOf, str));
            }
        }
        ym.a aVar = ym.a.f90898a;
        String string = lastUrl.toString();
        s.h(string, "toString(...)");
        String strB = d.b(page);
        Price totalPriceWithoutDelivery = order.getTotalPriceWithoutDelivery();
        if (totalPriceWithoutDelivery != null && (value = totalPriceWithoutDelivery.getValue()) != null) {
            dDoubleValue = value.doubleValue();
        }
        String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
        s.h(str2, "format(...)");
        String code3 = order.getCode();
        aVar.d(string, strB, true, str2, code3 == null ? "" : code3, arrayList);
    }

    private final void h(d90.b screen) {
        if (screen instanceof b.HomePage) {
            ym.a aVar = ym.a.f90898a;
            String string = lastUrl.toString();
            s.h(string, "toString(...)");
            aVar.g(string, d.b(screen));
        }
    }

    private final void i(b.ProductDetailPage screen) {
        ym.a aVar = ym.a.f90898a;
        String string = lastUrl.toString();
        s.h(string, "toString(...)");
        ym.a.i(aVar, string, d.b(screen), screen.getProdId(), screen.getProductName(), screen.getSku(), null, 32, null);
    }

    private final void j(b.ProductListPage listPage) {
        ym.a aVar = ym.a.f90898a;
        String string = lastUrl.toString();
        s.h(string, "toString(...)");
        String strB = d.b(listPage);
        String searchTerms = listPage.getSearchTerms();
        if (searchTerms == null) {
            searchTerms = "";
        }
        aVar.l(string, strB, searchTerms);
    }

    public final void c(d90.b screen) {
        s.i(screen, "screen");
        String strB = d.b(screen);
        String currentBaseUrl = b().getCurrentBaseUrl();
        Uri EMPTY = null;
        EMPTY = null;
        EMPTY = null;
        EMPTY = null;
        EMPTY = null;
        Uri uri = currentBaseUrl != null ? Uri.parse(currentBaseUrl) : null;
        Uri uri2 = lastUrl;
        if (screen instanceof b.ProductDetailPage) {
            b.ProductDetailPage productDetailPage = (b.ProductDetailPage) screen;
            i(productDetailPage);
            if (uri != null) {
                EMPTY = a(uri, u.s("product", productDetailPage.getProdId()));
            }
        } else if (screen instanceof b.ProductListPage) {
            b.ProductListPage productListPage = (b.ProductListPage) screen;
            if (C0399a.f28288a[productListPage.getContentGroup().ordinal()] == 1) {
                j(productListPage);
                if (uri != null) {
                    EMPTY = a(uri, u.s("search", productListPage.getSearchTerms()));
                }
            } else {
                f(productListPage);
                if (uri != null) {
                    EMPTY = a(uri, u.s("category", productListPage.getPageCategoryId()));
                }
            }
        } else if (screen instanceof b.OrderConfirmationPage) {
            b.OrderConfirmationPage orderConfirmationPage = (b.OrderConfirmationPage) screen;
            g(orderConfirmationPage, orderConfirmationPage.getOrder());
            if (uri != null) {
                KVOrderUiModel order = orderConfirmationPage.getOrder();
                EMPTY = a(uri, u.s("order", order != null ? order.getOrderCode() : null));
            }
        } else {
            h(screen);
            if (uri != null) {
                EMPTY = a(uri, u.r(strB));
            }
        }
        if (EMPTY == null) {
            EMPTY = Uri.EMPTY;
            s.h(EMPTY, "EMPTY");
        }
        lastUrl = EMPTY;
        lk0.a.INSTANCE.a("Called: oldUri => " + uri2 + ", newUri => " + lastUrl, new Object[0]);
    }

    public final void d(z80.b event) {
        s.i(event, "event");
        g80.c listId = event.getListId();
        String strB = listId != null ? e90.c.b(listId) : null;
        if (strB == null) {
            strB = "";
        }
        String str = strB;
        String searchTerm = event.getSearchTerm();
        if (searchTerm != null) {
            String str2 = searchTerm.length() > 0 ? searchTerm : null;
            if (str2 != null) {
                ym.a aVar = ym.a.f90898a;
                String string = lastUrl.toString();
                s.h(string, "toString(...)");
                ym.a.k(aVar, string, str, str2, null, 8, null);
            }
        }
    }

    public final void e(Product product, int oldQuantity, int newQuantity, g80.c itemListId) {
        String str;
        s.i(product, "product");
        if (oldQuantity < newQuantity) {
            ym.a aVar = ym.a.f90898a;
            String string = lastUrl.toString();
            s.h(string, "toString(...)");
            String strB = itemListId != null ? e90.c.b(itemListId) : null;
            String str2 = strB == null ? "" : strB;
            String code = product.getCode();
            String str3 = code == null ? "" : code;
            String name = product.getName();
            String str4 = name == null ? "" : name;
            String defaultSku = product.getDefaultSku();
            if (defaultSku == null) {
                String code2 = product.getCode();
                str = code2 == null ? "" : code2;
            } else {
                str = defaultSku;
            }
            ym.a.b(aVar, string, str2, str3, str4, str, null, 32, null);
        }
    }
}
