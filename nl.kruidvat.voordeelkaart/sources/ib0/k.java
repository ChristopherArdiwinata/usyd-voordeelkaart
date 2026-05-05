package ib0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.extension.product.ProductExtKt;
import com.ovolab.asw.consumer2.network.model.cart.CartPromotion;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.MissedPromotion;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.store.OpeningSchedule;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.store.WeekdayOpening;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import lb0.KVWeekdayOpeningUiModel;
import x60.r;

/* JADX INFO: compiled from: KVOnlineOrderEntryUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\u0007*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n*\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u0007*\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "", "userPoints", "Lib0/j;", "g", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Ljava/lang/Integer;)Lib0/j;", "Lcom/ovolab/asw/consumer2/network/model/product/MissedPromotion;", "", "f", "(Lcom/ovolab/asw/consumer2/network/model/product/MissedPromotion;)Z", "", "b", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;)Ljava/util/List;", "e", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;)Z", "Llb0/k;", "c", "(Lib0/j;)Ljava/util/List;", "d", "(Lib0/j;)Z", "", "a", "(Lib0/j;)Ljava/lang/String;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(Boolean.valueOf(ProductExtKt.isInStock((Product) t12)), Boolean.valueOf(ProductExtKt.isInStock((Product) t11)));
        }
    }

    public static final String a(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
        CartPromotion cartPromotionA;
        s.i(kVOnlineOrderEntryUiModel, "<this>");
        OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
        if (entry == null || (cartPromotionA = lb0.g.a(entry)) == null) {
            return null;
        }
        return cartPromotionA.getMessage();
    }

    public static final List<MissedPromotion> b(OrderEntry orderEntry) {
        List<MissedPromotion> missedOfferMessages;
        List<MissedPromotion> listN = null;
        if (orderEntry != null && (missedOfferMessages = orderEntry.getMissedOfferMessages()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : missedOfferMessages) {
                MissedPromotion missedPromotion = (MissedPromotion) obj;
                if (s.e(missedPromotion.getRewardType(), "PERCENT_DISCOUNT")) {
                    String rewardValue = missedPromotion.getRewardValue();
                    if (s.b(rewardValue != null ? r.s(rewardValue) : null, 100.0d)) {
                        arrayList.add(obj);
                    }
                }
            }
            listN = arrayList;
        }
        if (listN == null) {
            listN = u.n();
        }
        ArrayList arrayList2 = new ArrayList(u.y(listN, 10));
        for (MissedPromotion missedPromotion2 : listN) {
            List<Product> rewardProducts = missedPromotion2.getRewardProducts();
            if (rewardProducts == null) {
                rewardProducts = u.n();
            }
            arrayList2.add(missedPromotion2.copy((12287 & 1) != 0 ? missedPromotion2.freeShippingMessage : null, (12287 & 2) != 0 ? missedPromotion2.messages : null, (12287 & 4) != 0 ? missedPromotion2.priority : null, (12287 & 8) != 0 ? missedPromotion2.productCodes : null, (12287 & 16) != 0 ? missedPromotion2.promoUrl : null, (12287 & 32) != 0 ? missedPromotion2.promotionCategoryId : null, (12287 & 64) != 0 ? missedPromotion2.promotionCode : null, (12287 & 128) != 0 ? missedPromotion2.title : null, (12287 & 256) != 0 ? missedPromotion2.type : null, (12287 & 512) != 0 ? missedPromotion2.rewardType : null, (12287 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? missedPromotion2.rewardValue : null, (12287 & 2048) != 0 ? missedPromotion2.products : null, (12287 & 4096) != 0 ? missedPromotion2.rewardProducts : u.Y0(rewardProducts, new a()), (12287 & 8192) != 0 ? missedPromotion2.remainingValueToTrigger : null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            List<Product> products = ((MissedPromotion) obj2).getProducts();
            if (products == null) {
                products = u.n();
            }
            if (products == null || !products.isEmpty()) {
                Iterator<T> it = products.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (ProductExtKt.isInStock((Product) it.next())) {
                        arrayList3.add(obj2);
                        break;
                    }
                }
            }
        }
        return arrayList3;
    }

    public static final List<KVWeekdayOpeningUiModel> c(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
        StoreStock deliveryPointOfService;
        OpeningSchedule openingHours;
        s.i(kVOnlineOrderEntryUiModel, "<this>");
        OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
        List<WeekdayOpening> weekDayOpeningList = (entry == null || (deliveryPointOfService = entry.getDeliveryPointOfService()) == null || (openingHours = deliveryPointOfService.getOpeningHours()) == null) ? null : openingHours.getWeekDayOpeningList();
        if (weekDayOpeningList == null) {
            weekDayOpeningList = u.n();
        }
        ArrayList arrayList = new ArrayList(u.y(weekDayOpeningList, 10));
        Iterator<T> it = weekDayOpeningList.iterator();
        while (it.hasNext()) {
            arrayList.add(lb0.e.b((WeekdayOpening) it.next()));
        }
        return arrayList;
    }

    public static final boolean d(KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel) {
        s.i(kVOnlineOrderEntryUiModel, "<this>");
        OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
        return (entry != null ? lb0.g.a(entry) : null) != null;
    }

    public static final boolean e(OrderEntry orderEntry) {
        List<MissedPromotion> listB = b(orderEntry);
        if (listB.isEmpty()) {
            listB = null;
        }
        if (listB == null || listB.isEmpty()) {
            return false;
        }
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            List<Product> rewardProducts = ((MissedPromotion) it.next()).getRewardProducts();
            if ((rewardProducts != null ? rewardProducts.size() : 0) > 0) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(MissedPromotion missedPromotion) {
        return s.e(missedPromotion != null ? missedPromotion.getRewardType() : null, "PERCENT_DISCOUNT") && s.e(missedPromotion.getRewardValue(), "100.0");
    }

    public static final KVOnlineOrderEntryUiModel g(OrderEntry orderEntry, Integer num) {
        s.i(orderEntry, "<this>");
        return new KVOnlineOrderEntryUiModel(orderEntry, false, num, false, false, false, 58, null);
    }

    public static /* synthetic */ KVOnlineOrderEntryUiModel h(OrderEntry orderEntry, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = null;
        }
        return g(orderEntry, num);
    }
}
