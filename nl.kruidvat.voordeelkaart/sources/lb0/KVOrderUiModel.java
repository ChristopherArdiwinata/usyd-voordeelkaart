package lb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.loyalty.PromotionLoyaltyPoints;
import com.ovolab.asw.consumer2.network.model.order.GiftCardTransaction;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryMode;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup;
import com.ovolab.asw.consumer2.network.model.user.Principal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C1420a;
import kotlin.C1435p;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: lb0.i, reason: from toString */
/* JADX INFO: compiled from: KVOrderUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0018\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001e\u0010\bR\u0019\u0010$\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b\u0011\u0010(R\u0019\u0010*\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\bR\u0019\u0010,\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b \u0010#R\u0017\u0010/\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010\u0016\u001a\u0004\b.\u0010\bR\u0019\u00101\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b0\u0010!\u001a\u0004\b\u0019\u0010#R\u001a\u00104\u001a\b\u0012\u0004\u0012\u0002020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010'R\u0019\u00107\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b5\u0010\u0016\u001a\u0004\b6\u0010\b¨\u00068"}, d2 = {"Llb0/i;", "", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "order", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;)V", "", "g", "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "d", "()Lcom/ovolab/asw/consumer2/network/model/order/Order;", "b", "Ljava/lang/String;", "getUserName", "userName", "c", "h", "userEmail", "e", "orderCode", "getStatusDisplay", "statusDisplay", "f", "Ljava/lang/Integer;", "getUserPoints", "()Ljava/lang/Integer;", "userPoints", "", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "Ljava/util/List;", "()Ljava/util/List;", "deliveryOrderGroups", "deliveryType", "i", "rewardLoyaltyPoints", "j", "getStoreAddress", "storeAddress", "k", "earnedDigitalSavingsStamps", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "l", "unconsignedEntries", "m", "getTotalGiftCardsAmount", "totalGiftCardsAmount", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class KVOrderUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Order order;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String userName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String userEmail;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String orderCode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String statusDisplay;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Integer userPoints;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<DeliveryOrderEntryGroup> deliveryOrderGroups;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String deliveryType;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Integer rewardLoyaltyPoints;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final String storeAddress;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Integer earnedDigitalSavingsStamps;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final List<OrderEntry> unconsignedEntries;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final String totalGiftCardsAmount;

    public KVOrderUiModel(Order order) {
        Integer numValueOf;
        Double value;
        s.i(order, "order");
        this.order = order;
        Principal user = order.getUser();
        Double dValueOf = null;
        String name = user != null ? user.getName() : null;
        this.userName = name == null ? "" : name;
        Principal user2 = order.getUser();
        String uid = user2 != null ? user2.getUid() : null;
        this.userEmail = uid == null ? "" : uid;
        String code = order.getCode();
        this.orderCode = code == null ? "" : code;
        String statusDisplay = order.getStatusDisplay();
        this.statusDisplay = statusDisplay == null ? "" : statusDisplay;
        this.userPoints = order.getPointTotalAfterOrder();
        List<DeliveryOrderEntryGroup> deliveryOrderGroups = order.getDeliveryOrderGroups();
        this.deliveryOrderGroups = deliveryOrderGroups == null ? u.n() : deliveryOrderGroups;
        DeliveryMode deliveryMode = order.getDeliveryMode();
        this.deliveryType = deliveryMode != null ? deliveryMode.getType() : null;
        this.rewardLoyaltyPoints = order.getRewardLoyaltyPoints();
        Address deliveryAddress = order.getDeliveryAddress();
        String strA = deliveryAddress != null ? C1420a.a(deliveryAddress, false) : null;
        this.storeAddress = strA != null ? strA : "";
        List<PromotionLoyaltyPoints> promotionsLoyaltyPoints = order.getPromotionsLoyaltyPoints();
        if (promotionsLoyaltyPoints != null) {
            Iterator<T> it = promotionsLoyaltyPoints.iterator();
            int iIntValue = 0;
            while (it.hasNext()) {
                Integer earnedPoints = ((PromotionLoyaltyPoints) it.next()).getEarnedPoints();
                iIntValue += earnedPoints != null ? earnedPoints.intValue() : 0;
            }
            numValueOf = Integer.valueOf(iIntValue);
        } else {
            numValueOf = null;
        }
        this.earnedDigitalSavingsStamps = numValueOf;
        List<OrderEntry> unconsignedEntries = this.order.getUnconsignedEntries();
        this.unconsignedEntries = unconsignedEntries == null ? u.n() : unconsignedEntries;
        List<GiftCardTransaction> giftCardTransactions = this.order.getGiftCardTransactions();
        if (giftCardTransactions != null) {
            ArrayList<Price> arrayList = new ArrayList(u.y(giftCardTransactions, 10));
            Iterator<T> it2 = giftCardTransactions.iterator();
            while (it2.hasNext()) {
                arrayList.add(((GiftCardTransaction) it2.next()).getAppliedAmount());
            }
            double dDoubleValue = 0.0d;
            for (Price price : arrayList) {
                dDoubleValue += (price == null || (value = price.getValue()) == null) ? 0.0d : value.doubleValue();
            }
            dValueOf = Double.valueOf(dDoubleValue);
        }
        this.totalGiftCardsAmount = C1435p.g(new Price(null, null, null, null, null, null, null, null, null, null, null, null, dValueOf, null, null, null, 61439, null));
    }

    public final List<DeliveryOrderEntryGroup> a() {
        return this.deliveryOrderGroups;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDeliveryType() {
        return this.deliveryType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getEarnedDigitalSavingsStamps() {
        return this.earnedDigitalSavingsStamps;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Order getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOrderCode() {
        return this.orderCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof KVOrderUiModel) && s.e(this.order, ((KVOrderUiModel) other).order);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getRewardLoyaltyPoints() {
        return this.rewardLoyaltyPoints;
    }

    public final String g() {
        String name;
        String firstName;
        if (s.e(this.deliveryType, kb0.k.DELIVERY.getCode())) {
            Address deliveryAddress = this.order.getDeliveryAddress();
            name = deliveryAddress != null ? deliveryAddress.getFirstName() : null;
            return name == null ? "" : name;
        }
        Address marketplaceDeliveryAddress = this.order.getMarketplaceDeliveryAddress();
        if (marketplaceDeliveryAddress != null && (firstName = marketplaceDeliveryAddress.getFirstName()) != null) {
            return firstName;
        }
        Address paymentAddress = this.order.getPaymentAddress();
        String firstName2 = paymentAddress != null ? paymentAddress.getFirstName() : null;
        if (firstName2 != null) {
            return firstName2;
        }
        Principal user = this.order.getUser();
        name = user != null ? user.getName() : null;
        return name == null ? "" : name;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getUserEmail() {
        return this.userEmail;
    }

    public int hashCode() {
        return this.order.hashCode();
    }

    public String toString() {
        return "KVOrderUiModel(order=" + this.order + ")";
    }
}
