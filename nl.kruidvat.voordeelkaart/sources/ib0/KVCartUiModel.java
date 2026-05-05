package ib0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.cart.CartPromotion;
import com.ovolab.asw.consumer2.network.model.order.GiftCardTransaction;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.payment.Tax;
import com.ovolab.asw.consumer2.network.model.product.MissedPromotion;
import com.ovolab.asw.consumer2.network.model.product.Product;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ib0.f, reason: from toString */
/* JADX INFO: compiled from: KVCartUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\rJ\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\rJ\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\rJ\u0015\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J@\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010+\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010)\u001a\u0004\b*\u0010\u001bR\u0017\u0010-\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0018\u0010)\u001a\u0004\b,\u0010\u001bR\u0017\u00100\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u0010\u001bR\u0017\u00102\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b1\u0010\u001bR\u0017\u00105\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u0010\u001bR\u0019\u00108\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b6\u0010)\u001a\u0004\b7\u0010\u001bR\u0019\u0010:\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b9\u0010\u001bR\u0017\u0010>\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010\u001eR\u0017\u0010A\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\b@\u0010\u001eR\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u00048\u0006¢\u0006\f\n\u0004\b=\u0010%\u001a\u0004\b6\u0010'R\u0017\u0010G\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010\rR\u0019\u0010I\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bH\u0010)\u001a\u0004\b;\u0010\u001bR\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020J0\u00048\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\bD\u0010'R\u0017\u0010O\u001a\u00020L8\u0006¢\u0006\f\n\u0004\b&\u0010M\u001a\u0004\b3\u0010NR\u0019\u0010R\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b7\u0010P\u001a\u0004\b?\u0010QR\u0014\u0010U\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010TR\u0014\u0010W\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0\u00048\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\bV\u0010'R\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b9\u0010%\u001a\u0004\bH\u0010'¨\u0006["}, d2 = {"Lib0/f;", "", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "cart", "", "Lib0/j;", "onlineEntries", "Lib0/i;", "offlineEntries", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;Ljava/util/List;Ljava/util/List;)V", "", "b", "()Z", "c", "B", "z", "C", m20.a.f49006c, "a", "", "productCode", "d", "(Ljava/lang/String;)Z", "e", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;Ljava/util/List;Ljava/util/List;)Lib0/f;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "j", "()Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "Ljava/util/List;", "q", "()Ljava/util/List;", "p", "Ljava/lang/String;", "u", "totalDiscountsValue", "x", "totalPriceFormattedValue", "f", "s", "subTotalFormattedValue", "g", "amountToPayFormattedValue", "h", "y", "totalPriceWithTaxes", "i", "r", "payWithPointsFormattedValue", "v", "totalGiftCardsAmount", "k", "I", "m", "entriesNumber", "l", "w", "totalItemCount", "Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;", "appliedPromotions", "n", "Z", "A", "isCheckoutBlocked", "o", "checkoutBlockedText", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCardTransaction;", "giftCardTransactions", "Lcom/ovolab/asw/consumer2/network/model/Price;", "Lcom/ovolab/asw/consumer2/network/model/Price;", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "appliedGiftCardsAmountPrice", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "earnedDigitalSavingsStamps", "Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;", "Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;", "hTax", "t", "lTax", "Lib0/p;", "taxesList", "loyaltyPointsEntries", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class KVCartUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Cart cart;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOnlineOrderEntryUiModel> onlineEntries;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<KVOfflineOrderEntryUiModel> offlineEntries;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String totalDiscountsValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String totalPriceFormattedValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String subTotalFormattedValue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String amountToPayFormattedValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String totalPriceWithTaxes;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String payWithPointsFormattedValue;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final String totalGiftCardsAmount;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final int entriesNumber;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final int totalItemCount;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final List<CartPromotion> appliedPromotions;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final boolean isCheckoutBlocked;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final String checkoutBlockedText;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final List<GiftCardTransaction> giftCardTransactions;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Price appliedGiftCardsAmountPrice;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Integer earnedDigitalSavingsStamps;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final Tax hTax;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final Tax lTax;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final List<TaxUiModel> taxesList;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final List<KVOnlineOrderEntryUiModel> loyaltyPointsEntries;

    public KVCartUiModel() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KVCartUiModel f(KVCartUiModel kVCartUiModel, Cart cart, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cart = kVCartUiModel.cart;
        }
        if ((i11 & 2) != 0) {
            list = kVCartUiModel.onlineEntries;
        }
        if ((i11 & 4) != 0) {
            list2 = kVCartUiModel.offlineEntries;
        }
        return kVCartUiModel.e(cart, list, list2);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final boolean getIsCheckoutBlocked() {
        return this.isCheckoutBlocked;
    }

    public final boolean B() {
        if (this.cart != null && this.entriesNumber != 0) {
            return false;
        }
        List<KVOfflineOrderEntryUiModel> list = this.offlineEntries;
        return list == null || list.isEmpty();
    }

    public final boolean C() {
        List<KVOnlineOrderEntryUiModel> list = this.onlineEntries;
        if (list == null) {
            return false;
        }
        if (list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((KVOnlineOrderEntryUiModel) it.next()).getIsDigitalProduct()) {
                return false;
            }
        }
        return true;
    }

    public final boolean D() {
        List<KVOnlineOrderEntryUiModel> list = this.onlineEntries;
        if (list == null) {
            return false;
        }
        if (list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((KVOnlineOrderEntryUiModel) it.next()).getIsLoyaltyProduct()) {
                return false;
            }
        }
        return true;
    }

    public final boolean a() {
        List<KVOnlineOrderEntryUiModel> list = this.onlineEntries;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<MissedPromotion> listE = ((KVOnlineOrderEntryUiModel) it.next()).E();
            if (!(listE == null || listE.isEmpty())) {
                return true;
            }
        }
        return false;
    }

    public final boolean b() {
        List<KVOnlineOrderEntryUiModel> list = this.onlineEntries;
        if (list != null && !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((KVOnlineOrderEntryUiModel) it.next()).getIsSelected()) {
                    return true;
                }
            }
        }
        List<KVOfflineOrderEntryUiModel> list2 = this.offlineEntries;
        if (list2 == null || list2.isEmpty()) {
            return false;
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (((KVOfflineOrderEntryUiModel) it2.next()).getIsSelected()) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        List<KVOnlineOrderEntryUiModel> list = this.onlineEntries;
        if (list != null && !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((KVOnlineOrderEntryUiModel) it.next()).getIsSelected()) {
                    return true;
                }
            }
        }
        List<KVOfflineOrderEntryUiModel> list2 = this.offlineEntries;
        if (list2 == null || list2.isEmpty()) {
            return false;
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (!((KVOfflineOrderEntryUiModel) it2.next()).getIsSelected()) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(String productCode) {
        List<OrderEntry> entries;
        s.i(productCode, "productCode");
        Cart cart = this.cart;
        if (cart != null && (entries = cart.getEntries()) != null) {
            ArrayList<Product> arrayList = new ArrayList(u.y(entries, 10));
            Iterator<T> it = entries.iterator();
            while (it.hasNext()) {
                arrayList.add(((OrderEntry) it.next()).getProduct());
            }
            if (arrayList.isEmpty()) {
                return false;
            }
            for (Product product : arrayList) {
                if (s.e(product != null ? product.getCode() : null, productCode)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final KVCartUiModel e(Cart cart, List<KVOnlineOrderEntryUiModel> onlineEntries, List<KVOfflineOrderEntryUiModel> offlineEntries) {
        return new KVCartUiModel(cart, onlineEntries, offlineEntries);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KVCartUiModel)) {
            return false;
        }
        KVCartUiModel kVCartUiModel = (KVCartUiModel) other;
        return s.e(this.cart, kVCartUiModel.cart) && s.e(this.onlineEntries, kVCartUiModel.onlineEntries) && s.e(this.offlineEntries, kVCartUiModel.offlineEntries);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getAmountToPayFormattedValue() {
        return this.amountToPayFormattedValue;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Price getAppliedGiftCardsAmountPrice() {
        return this.appliedGiftCardsAmountPrice;
    }

    public int hashCode() {
        Cart cart = this.cart;
        int iHashCode = (cart == null ? 0 : cart.hashCode()) * 31;
        List<KVOnlineOrderEntryUiModel> list = this.onlineEntries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<KVOfflineOrderEntryUiModel> list2 = this.offlineEntries;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final List<CartPromotion> i() {
        return this.appliedPromotions;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Cart getCart() {
        return this.cart;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getCheckoutBlockedText() {
        return this.checkoutBlockedText;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Integer getEarnedDigitalSavingsStamps() {
        return this.earnedDigitalSavingsStamps;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getEntriesNumber() {
        return this.entriesNumber;
    }

    public final List<GiftCardTransaction> n() {
        return this.giftCardTransactions;
    }

    public final List<KVOnlineOrderEntryUiModel> o() {
        return this.loyaltyPointsEntries;
    }

    public final List<KVOfflineOrderEntryUiModel> p() {
        return this.offlineEntries;
    }

    public final List<KVOnlineOrderEntryUiModel> q() {
        return this.onlineEntries;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getPayWithPointsFormattedValue() {
        return this.payWithPointsFormattedValue;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getSubTotalFormattedValue() {
        return this.subTotalFormattedValue;
    }

    public final List<TaxUiModel> t() {
        return this.taxesList;
    }

    public String toString() {
        return "KVCartUiModel(cart=" + this.cart + ", onlineEntries=" + this.onlineEntries + ", offlineEntries=" + this.offlineEntries + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getTotalDiscountsValue() {
        return this.totalDiscountsValue;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getTotalGiftCardsAmount() {
        return this.totalGiftCardsAmount;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final int getTotalItemCount() {
        return this.totalItemCount;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getTotalPriceFormattedValue() {
        return this.totalPriceFormattedValue;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getTotalPriceWithTaxes() {
        return this.totalPriceWithTaxes;
    }

    public final boolean z() {
        return this.cart == null || this.entriesNumber == 0;
    }

    public /* synthetic */ KVCartUiModel(Cart cart, List list, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : cart, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? null : list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public KVCartUiModel(com.ovolab.asw.consumer2.network.model.cart.Cart r44, java.util.List<ib0.KVOnlineOrderEntryUiModel> r45, java.util.List<ib0.KVOfflineOrderEntryUiModel> r46) {
        /*
            Method dump skipped, instruction units count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ib0.KVCartUiModel.<init>(com.ovolab.asw.consumer2.network.model.cart.Cart, java.util.List, java.util.List):void");
    }
}
