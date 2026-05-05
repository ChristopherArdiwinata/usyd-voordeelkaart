package f90;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.payment.PaymentMode;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.StockLevelStatus;
import com.ovolab.asw.consumer2.network.model.voucher.Voucher;
import g80.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.z;

/* JADX INFO: compiled from: FirebaseParametersExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\f*\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014\u001a%\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u000f*\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0018\u001a\u00020\f*\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019\u001ae\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b#\u0010$\u001a5\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f*\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "", "j", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;)J", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "k", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;)J", "", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "l", "(Ljava/util/List;)J", "Lcom/ovolab/asw/consumer2/network/model/voucher/Voucher;", "", "a", "(Ljava/util/List;)Ljava/lang/String;", "", "Lg80/a;", "g", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;)Ljava/util/Map;", "h", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;)Ljava/util/Map;", "i", "(Ljava/util/List;)Ljava/util/Map;", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentMode;", "f", "(Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentMode;)Ljava/lang/String;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "", "quantity", "index", "", "isSponsored", "itemListName", "itemListId", "eventLabel", "c", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "b", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;ILjava/lang/Integer;)Ljava/util/Map;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: compiled from: FirebaseParametersExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28339a;

        static {
            int[] iArr = new int[StockLevelStatus.values().length];
            try {
                iArr[StockLevelStatus.IN_STOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StockLevelStatus.IN_STORE_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StockLevelStatus.LOW_STOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StockLevelStatus.OUT_OF_STOCK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f28339a = iArr;
        }
    }

    public static final String a(List<Voucher> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String code = ((Voucher) it.next()).getCode();
                if (code != null) {
                    arrayList.add(code);
                }
            }
            String strC0 = u.C0(arrayList, "_", null, null, 0, null, null, 62, null);
            if (strC0 == null || strC0.length() == 0) {
                return null;
            }
            return strC0;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, g80.a> b(com.ovolab.asw.consumer2.network.model.order.OrderEntry r18, int r19, java.lang.Integer r20) {
        /*
            Method dump skipped, instruction units count: 671
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f90.b.b(com.ovolab.asw.consumer2.network.model.order.OrderEntry, int, java.lang.Integer):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0268 A[PHI: r2
      0x0268: PHI (r2v51 java.lang.Double) = (r2v33 java.lang.Double), (r2v52 java.lang.Double) binds: [B:156:0x0279, B:150:0x0266] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, g80.a> c(com.ovolab.asw.consumer2.network.model.product.Product r17, java.lang.Integer r18, java.lang.Integer r19, java.lang.Boolean r20, java.lang.String r21, java.lang.String r22, java.lang.String r23) {
        /*
            Method dump skipped, instruction units count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f90.b.c(com.ovolab.asw.consumer2.network.model.product.Product, java.lang.Integer, java.lang.Integer, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String):java.util.Map");
    }

    public static /* synthetic */ Map d(OrderEntry orderEntry, int i11, Integer num, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 1;
        }
        if ((i12 & 2) != 0) {
            num = null;
        }
        return b(orderEntry, i11, num);
    }

    public static /* synthetic */ Map e(Product product, Integer num, Integer num2, Boolean bool, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = null;
        }
        if ((i11 & 2) != 0) {
            num2 = null;
        }
        if ((i11 & 4) != 0) {
            bool = null;
        }
        if ((i11 & 8) != 0) {
            str = null;
        }
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        if ((i11 & 32) != 0) {
            str3 = null;
        }
        return c(product, num, num2, bool, str, str2, str3);
    }

    public static final String f(PaymentMode paymentMode) {
        s.i(paymentMode, "<this>");
        String name = paymentMode.getName();
        return name == null ? "" : name;
    }

    public static final Map<String, g80.a> g(Cart cart) {
        s.i(cart, "<this>");
        return i(cart.getEntries());
    }

    public static final Map<String, g80.a> h(Order order) {
        s.i(order, "<this>");
        return i(order.getEntries());
    }

    public static final Map<String, g80.a> i(List<OrderEntry> list) {
        List listN = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (OrderEntry orderEntry : list) {
                Integer quantity = orderEntry.getQuantity();
                Map mapD = d(orderEntry, quantity != null ? quantity.intValue() : 0, null, 2, null);
                if (mapD != null) {
                    arrayList.add(mapD);
                }
            }
            listN = arrayList;
        }
        if (listN == null) {
            listN = u.n();
        }
        return r0.f(z.a("items", new a.List(listN)));
    }

    public static final long j(Cart cart) {
        s.i(cart, "<this>");
        return l(cart.getEntries());
    }

    public static final long k(Order order) {
        s.i(order, "<this>");
        return l(order.getEntries());
    }

    public static final long l(List<OrderEntry> list) {
        if (list == null) {
            return 0L;
        }
        Iterator<T> it = list.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            Integer quantity = ((OrderEntry) it.next()).getQuantity();
            iIntValue += quantity != null ? quantity.intValue() : 0;
        }
        return iIntValue;
    }
}
