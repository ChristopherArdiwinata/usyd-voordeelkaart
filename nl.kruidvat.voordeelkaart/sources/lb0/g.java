package lb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.CartPromotion;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import ib0.KVOnlineOrderEntryUiModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: KVOrderEntriesUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\b*\u00020\u0001¢\u0006\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "Lib0/j;", "e", "(Ljava/util/List;)Ljava/util/List;", "Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;", "a", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;)Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;", "", "c", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;)Z", "", "d", "(Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;)Ljava/lang/Integer;", "b", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final CartPromotion a(OrderEntry orderEntry) {
        s.i(orderEntry, "<this>");
        List<CartPromotion> appliedPromotions = orderEntry.getAppliedPromotions();
        Object obj = null;
        if (appliedPromotions == null) {
            return null;
        }
        Iterator<T> it = appliedPromotions.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (s.e(((CartPromotion) next).getApprovablePromoType(), "DIGITAL_SAVING")) {
                obj = next;
                break;
            }
        }
        return (CartPromotion) obj;
    }

    public static final boolean b(OrderEntry orderEntry) {
        s.i(orderEntry, "<this>");
        List<CartPromotion> appliedPromotions = orderEntry.getAppliedPromotions();
        if (appliedPromotions != null && !appliedPromotions.isEmpty()) {
            Iterator<T> it = appliedPromotions.iterator();
            while (it.hasNext()) {
                if (s.e(((CartPromotion) it.next()).getApprovablePromoType(), "DIGITAL_SAVING")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean c(OrderEntry orderEntry) {
        TopPromotion topPromotion;
        Integer code;
        s.i(orderEntry, "<this>");
        Product product = orderEntry.getProduct();
        if (product != null && (topPromotion = product.getTopPromotion()) != null) {
            if (!s.e(topPromotion.getShop4Nop(), Boolean.TRUE)) {
                topPromotion = null;
            }
            if (topPromotion != null && (code = topPromotion.getCode()) != null) {
                int iIntValue = code.intValue();
                List<CartPromotion> appliedPromotions = orderEntry.getAppliedPromotions();
                if (appliedPromotions != null && !appliedPromotions.isEmpty()) {
                    Iterator<T> it = appliedPromotions.iterator();
                    while (it.hasNext()) {
                        Integer promoNumber = ((CartPromotion) it.next()).getPromoNumber();
                        if (promoNumber != null && promoNumber.intValue() == iIntValue) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final Integer d(OrderEntry orderEntry) {
        TopPromotion topPromotion;
        Double pointsForRedemption;
        s.i(orderEntry, "<this>");
        Product product = orderEntry.getProduct();
        if (product != null && (topPromotion = product.getTopPromotion()) != null) {
            if (!s.e(topPromotion.getShop4Nop(), Boolean.TRUE)) {
                topPromotion = null;
            }
            if (topPromotion != null && (pointsForRedemption = topPromotion.getPointsForRedemption()) != null) {
                return Integer.valueOf((int) pointsForRedemption.doubleValue());
            }
        }
        return null;
    }

    public static final List<KVOnlineOrderEntryUiModel> e(List<OrderEntry> list) {
        s.i(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModelH = ib0.k.h((OrderEntry) it.next(), null, 1, null);
            OrderEntry entry = kVOnlineOrderEntryUiModelH.getEntry();
            CartPromotion cartPromotionA = entry != null ? a(entry) : null;
            if (cartPromotionA != null) {
                Integer approvedQuantity = cartPromotionA.getApprovedQuantity();
                int iIntValue = approvedQuantity != null ? approvedQuantity.intValue() : 1;
                OrderEntry entry2 = kVOnlineOrderEntryUiModelH.getEntry();
                arrayList.add(KVOnlineOrderEntryUiModel.d(kVOnlineOrderEntryUiModelH, entry2.copy(((-4194305) & 1) != 0 ? entry2.appliedPromotions : null, ((-4194305) & 2) != 0 ? entry2.basePrice : null, ((-4194305) & 4) != 0 ? entry2.displayPrice : null, ((-4194305) & 8) != 0 ? entry2.basePriceWithDiscount : null, ((-4194305) & 16) != 0 ? entry2.cancellableQuantity : null, ((-4194305) & 32) != 0 ? entry2.cancelledItemsPrice : null, ((-4194305) & 64) != 0 ? entry2.configurationInfos : null, ((-4194305) & 128) != 0 ? entry2.deliveryMode : null, ((-4194305) & 256) != 0 ? entry2.deliveryPointOfService : null, ((-4194305) & 512) != 0 ? entry2.entryNumber : null, ((-4194305) & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? entry2.freeSample : null, ((-4194305) & 2048) != 0 ? entry2.giftOptions : null, ((-4194305) & 4096) != 0 ? entry2.giveAway : null, ((-4194305) & 8192) != 0 ? entry2.gwpPromotion : null, ((-4194305) & 16384) != 0 ? entry2.isGwp : null, ((-4194305) & 32768) != 0 ? entry2.missedOfferMessages : null, ((-4194305) & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? entry2.missedPromotions : null, ((-4194305) & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? entry2.modifiedTime : null, ((-4194305) & 262144) != 0 ? entry2.multiGwp : null, ((-4194305) & 524288) != 0 ? entry2.otherTotalPrices : null, ((-4194305) & 1048576) != 0 ? entry2.product : null, ((-4194305) & 2097152) != 0 ? entry2.giftOptionsTotal : null, ((-4194305) & 4194304) != 0 ? entry2.quantity : Integer.valueOf(iIntValue), ((-4194305) & 8388608) != 0 ? entry2.redeemLoyaltyPoints : null, ((-4194305) & 16777216) != 0 ? entry2.redeemLoyaltyPointsForProduct : null, ((-4194305) & 33554432) != 0 ? entry2.returnableQuantity : null, ((-4194305) & 67108864) != 0 ? entry2.returnedItemsPrice : null, ((-4194305) & 134217728) != 0 ? entry2.rewardLoyaltyPoints : null, ((-4194305) & 268435456) != 0 ? entry2.stockData : null, ((-4194305) & 536870912) != 0 ? entry2.totalDiscount : null, ((-4194305) & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? entry2.totalPrice : null, ((-4194305) & Integer.MIN_VALUE) != 0 ? entry2.totalPriceWithoutGiftOptions : null, (4095 & 1) != 0 ? entry2.totalPriceWithoutPromotions : null, (4095 & 2) != 0 ? entry2.basePriceWithFullDiscount : null, (4095 & 4) != 0 ? entry2.totalPriceWithoutPromotionsWithoutGiftOptions : null, (4095 & 8) != 0 ? entry2.triggeredByProduct : null, (4095 & 16) != 0 ? entry2.updateable : null, (4095 & 32) != 0 ? entry2.requiredAdjustments : null, (4095 & 64) != 0 ? entry2.shopName : null, (4095 & 128) != 0 ? entry2.shopId : null, (4095 & 256) != 0 ? entry2.vipReward : null, (4095 & 512) != 0 ? entry2.questionnaire : null, (4095 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? entry2.offerId : null, (4095 & 2048) != 0 ? entry2.offersSummary : null), false, null, false, false, true, 30, null));
                int quantity = kVOnlineOrderEntryUiModelH.getQuantity();
                if (quantity > iIntValue) {
                    OrderEntry entry3 = kVOnlineOrderEntryUiModelH.getEntry();
                    arrayList.add(KVOnlineOrderEntryUiModel.d(kVOnlineOrderEntryUiModelH, entry3.copy(((-4194305) & 1) != 0 ? entry3.appliedPromotions : null, ((-4194305) & 2) != 0 ? entry3.basePrice : null, ((-4194305) & 4) != 0 ? entry3.displayPrice : null, ((-4194305) & 8) != 0 ? entry3.basePriceWithDiscount : null, ((-4194305) & 16) != 0 ? entry3.cancellableQuantity : null, ((-4194305) & 32) != 0 ? entry3.cancelledItemsPrice : null, ((-4194305) & 64) != 0 ? entry3.configurationInfos : null, ((-4194305) & 128) != 0 ? entry3.deliveryMode : null, ((-4194305) & 256) != 0 ? entry3.deliveryPointOfService : null, ((-4194305) & 512) != 0 ? entry3.entryNumber : null, ((-4194305) & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? entry3.freeSample : null, ((-4194305) & 2048) != 0 ? entry3.giftOptions : null, ((-4194305) & 4096) != 0 ? entry3.giveAway : null, ((-4194305) & 8192) != 0 ? entry3.gwpPromotion : null, ((-4194305) & 16384) != 0 ? entry3.isGwp : null, ((-4194305) & 32768) != 0 ? entry3.missedOfferMessages : null, ((-4194305) & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? entry3.missedPromotions : null, ((-4194305) & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? entry3.modifiedTime : null, ((-4194305) & 262144) != 0 ? entry3.multiGwp : null, ((-4194305) & 524288) != 0 ? entry3.otherTotalPrices : null, ((-4194305) & 1048576) != 0 ? entry3.product : null, ((-4194305) & 2097152) != 0 ? entry3.giftOptionsTotal : null, ((-4194305) & 4194304) != 0 ? entry3.quantity : Integer.valueOf(quantity - iIntValue), ((-4194305) & 8388608) != 0 ? entry3.redeemLoyaltyPoints : null, ((-4194305) & 16777216) != 0 ? entry3.redeemLoyaltyPointsForProduct : null, ((-4194305) & 33554432) != 0 ? entry3.returnableQuantity : null, ((-4194305) & 67108864) != 0 ? entry3.returnedItemsPrice : null, ((-4194305) & 134217728) != 0 ? entry3.rewardLoyaltyPoints : null, ((-4194305) & 268435456) != 0 ? entry3.stockData : null, ((-4194305) & 536870912) != 0 ? entry3.totalDiscount : null, ((-4194305) & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? entry3.totalPrice : null, ((-4194305) & Integer.MIN_VALUE) != 0 ? entry3.totalPriceWithoutGiftOptions : null, (4095 & 1) != 0 ? entry3.totalPriceWithoutPromotions : null, (4095 & 2) != 0 ? entry3.basePriceWithFullDiscount : null, (4095 & 4) != 0 ? entry3.totalPriceWithoutPromotionsWithoutGiftOptions : null, (4095 & 8) != 0 ? entry3.triggeredByProduct : null, (4095 & 16) != 0 ? entry3.updateable : null, (4095 & 32) != 0 ? entry3.requiredAdjustments : null, (4095 & 64) != 0 ? entry3.shopName : null, (4095 & 128) != 0 ? entry3.shopId : null, (4095 & 256) != 0 ? entry3.vipReward : null, (4095 & 512) != 0 ? entry3.questionnaire : null, (4095 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? entry3.offerId : null, (4095 & 2048) != 0 ? entry3.offersSummary : null), false, null, false, false, false, 30, null));
                }
            } else {
                OrderEntry entry4 = kVOnlineOrderEntryUiModelH.getEntry();
                if (entry4 == null || !c(entry4)) {
                    arrayList.add(kVOnlineOrderEntryUiModelH);
                } else {
                    OrderEntry entry5 = kVOnlineOrderEntryUiModelH.getEntry();
                    arrayList.add(KVOnlineOrderEntryUiModel.d(kVOnlineOrderEntryUiModelH, entry5.copy(((-4194305) & 1) != 0 ? entry5.appliedPromotions : null, ((-4194305) & 2) != 0 ? entry5.basePrice : null, ((-4194305) & 4) != 0 ? entry5.displayPrice : null, ((-4194305) & 8) != 0 ? entry5.basePriceWithDiscount : null, ((-4194305) & 16) != 0 ? entry5.cancellableQuantity : null, ((-4194305) & 32) != 0 ? entry5.cancelledItemsPrice : null, ((-4194305) & 64) != 0 ? entry5.configurationInfos : null, ((-4194305) & 128) != 0 ? entry5.deliveryMode : null, ((-4194305) & 256) != 0 ? entry5.deliveryPointOfService : null, ((-4194305) & 512) != 0 ? entry5.entryNumber : null, ((-4194305) & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? entry5.freeSample : null, ((-4194305) & 2048) != 0 ? entry5.giftOptions : null, ((-4194305) & 4096) != 0 ? entry5.giveAway : null, ((-4194305) & 8192) != 0 ? entry5.gwpPromotion : null, ((-4194305) & 16384) != 0 ? entry5.isGwp : null, ((-4194305) & 32768) != 0 ? entry5.missedOfferMessages : null, ((-4194305) & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? entry5.missedPromotions : null, ((-4194305) & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? entry5.modifiedTime : null, ((-4194305) & 262144) != 0 ? entry5.multiGwp : null, ((-4194305) & 524288) != 0 ? entry5.otherTotalPrices : null, ((-4194305) & 1048576) != 0 ? entry5.product : null, ((-4194305) & 2097152) != 0 ? entry5.giftOptionsTotal : null, ((-4194305) & 4194304) != 0 ? entry5.quantity : 1, ((-4194305) & 8388608) != 0 ? entry5.redeemLoyaltyPoints : null, ((-4194305) & 16777216) != 0 ? entry5.redeemLoyaltyPointsForProduct : null, ((-4194305) & 33554432) != 0 ? entry5.returnableQuantity : null, ((-4194305) & 67108864) != 0 ? entry5.returnedItemsPrice : null, ((-4194305) & 134217728) != 0 ? entry5.rewardLoyaltyPoints : null, ((-4194305) & 268435456) != 0 ? entry5.stockData : null, ((-4194305) & 536870912) != 0 ? entry5.totalDiscount : null, ((-4194305) & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? entry5.totalPrice : null, ((-4194305) & Integer.MIN_VALUE) != 0 ? entry5.totalPriceWithoutGiftOptions : null, (4095 & 1) != 0 ? entry5.totalPriceWithoutPromotions : null, (4095 & 2) != 0 ? entry5.basePriceWithFullDiscount : null, (4095 & 4) != 0 ? entry5.totalPriceWithoutPromotionsWithoutGiftOptions : null, (4095 & 8) != 0 ? entry5.triggeredByProduct : null, (4095 & 16) != 0 ? entry5.updateable : null, (4095 & 32) != 0 ? entry5.requiredAdjustments : null, (4095 & 64) != 0 ? entry5.shopName : null, (4095 & 128) != 0 ? entry5.shopId : null, (4095 & 256) != 0 ? entry5.vipReward : null, (4095 & 512) != 0 ? entry5.questionnaire : null, (4095 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? entry5.offerId : null, (4095 & 2048) != 0 ? entry5.offersSummary : null), false, null, false, true, false, 46, null));
                    int quantity2 = kVOnlineOrderEntryUiModelH.getQuantity();
                    if (quantity2 > 1) {
                        OrderEntry entry6 = kVOnlineOrderEntryUiModelH.getEntry();
                        arrayList.add(KVOnlineOrderEntryUiModel.d(kVOnlineOrderEntryUiModelH, entry6.copy(((-4194305) & 1) != 0 ? entry6.appliedPromotions : null, ((-4194305) & 2) != 0 ? entry6.basePrice : null, ((-4194305) & 4) != 0 ? entry6.displayPrice : null, ((-4194305) & 8) != 0 ? entry6.basePriceWithDiscount : null, ((-4194305) & 16) != 0 ? entry6.cancellableQuantity : null, ((-4194305) & 32) != 0 ? entry6.cancelledItemsPrice : null, ((-4194305) & 64) != 0 ? entry6.configurationInfos : null, ((-4194305) & 128) != 0 ? entry6.deliveryMode : null, ((-4194305) & 256) != 0 ? entry6.deliveryPointOfService : null, ((-4194305) & 512) != 0 ? entry6.entryNumber : null, ((-4194305) & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? entry6.freeSample : null, ((-4194305) & 2048) != 0 ? entry6.giftOptions : null, ((-4194305) & 4096) != 0 ? entry6.giveAway : null, ((-4194305) & 8192) != 0 ? entry6.gwpPromotion : null, ((-4194305) & 16384) != 0 ? entry6.isGwp : null, ((-4194305) & 32768) != 0 ? entry6.missedOfferMessages : null, ((-4194305) & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? entry6.missedPromotions : null, ((-4194305) & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? entry6.modifiedTime : null, ((-4194305) & 262144) != 0 ? entry6.multiGwp : null, ((-4194305) & 524288) != 0 ? entry6.otherTotalPrices : null, ((-4194305) & 1048576) != 0 ? entry6.product : null, ((-4194305) & 2097152) != 0 ? entry6.giftOptionsTotal : null, ((-4194305) & 4194304) != 0 ? entry6.quantity : Integer.valueOf(quantity2 - 1), ((-4194305) & 8388608) != 0 ? entry6.redeemLoyaltyPoints : null, ((-4194305) & 16777216) != 0 ? entry6.redeemLoyaltyPointsForProduct : null, ((-4194305) & 33554432) != 0 ? entry6.returnableQuantity : null, ((-4194305) & 67108864) != 0 ? entry6.returnedItemsPrice : null, ((-4194305) & 134217728) != 0 ? entry6.rewardLoyaltyPoints : null, ((-4194305) & 268435456) != 0 ? entry6.stockData : null, ((-4194305) & 536870912) != 0 ? entry6.totalDiscount : null, ((-4194305) & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? entry6.totalPrice : null, ((-4194305) & Integer.MIN_VALUE) != 0 ? entry6.totalPriceWithoutGiftOptions : null, (4095 & 1) != 0 ? entry6.totalPriceWithoutPromotions : null, (4095 & 2) != 0 ? entry6.basePriceWithFullDiscount : null, (4095 & 4) != 0 ? entry6.totalPriceWithoutPromotionsWithoutGiftOptions : null, (4095 & 8) != 0 ? entry6.triggeredByProduct : null, (4095 & 16) != 0 ? entry6.updateable : null, (4095 & 32) != 0 ? entry6.requiredAdjustments : null, (4095 & 64) != 0 ? entry6.shopName : null, (4095 & 128) != 0 ? entry6.shopId : null, (4095 & 256) != 0 ? entry6.vipReward : null, (4095 & 512) != 0 ? entry6.questionnaire : null, (4095 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? entry6.offerId : null, (4095 & 2048) != 0 ? entry6.offersSummary : null), false, null, false, false, false, 46, null));
                    }
                }
            }
        }
        return arrayList;
    }
}
