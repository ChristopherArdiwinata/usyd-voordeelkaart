package lb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.Consignment;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryMode;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: lb0.d, reason: from toString */
/* JADX INFO: compiled from: KVOrderDetailUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006¢\u0006\u0004\b\u0010\u0010\tJ'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0019\u0010\fJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010'\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\fR\u0017\u0010*\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010\fR\u0017\u0010,\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b+\u0010\fR\u0017\u0010/\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b.\u0010\fR\u0017\u00103\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\"\u00100\u001a\u0004\b1\u00102R\u0019\u00107\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b+\u00104\u001a\u0004\b5\u00106R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002080\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u00109\u001a\u0004\b$\u0010\tR\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00160\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\b;\u0010\tR\u0019\u0010=\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b-\u0010\fR\u0019\u0010?\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b>\u0010\fR\u0019\u0010B\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b@\u00104\u001a\u0004\bA\u00106R\u0017\u0010C\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b@\u0010\fR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u00109R\u0019\u0010F\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\bD\u0010\fR\u0019\u0010G\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u0010\u00104\u001a\u0004\b(\u00106¨\u0006H"}, d2 = {"Llb0/d;", "", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "order", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;)V", "", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "j", "()Ljava/util/List;", "", "m", "()Ljava/lang/String;", "d", "i", "Llb0/k;", "p", "", "hiddenConsignments", "Llb0/b;", "a", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/ovolab/asw/consumer2/network/model/order/Consignment;", "h", "()Lcom/ovolab/asw/consumer2/network/model/order/Consignment;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "f", "()Lcom/ovolab/asw/consumer2/network/model/order/Order;", "b", "Ljava/lang/String;", "o", "userName", "c", "getUserEmail", "userEmail", "g", "orderCode", "e", "k", "statusDisplay", "Z", "q", "()Z", "isPickup", "Ljava/lang/Integer;", "getUserPoints", "()Ljava/lang/Integer;", "userPoints", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "Ljava/util/List;", "deliveryOrderGroups", "getConsignments", "consignments", "invoiceUrl", "getDeliveryType", "deliveryType", "l", "getRewardLoyaltyPoints", "rewardLoyaltyPoints", "storeAddress", "n", "unconsignedEntries", "totalGiftCardsAmount", "earnedDigitalSavingsStamps", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class KVOrderDetailUiModel {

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
    private final boolean isPickup;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Integer userPoints;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List<DeliveryOrderEntryGroup> deliveryOrderGroups;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<Consignment> consignments;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final String invoiceUrl;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String deliveryType;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Integer rewardLoyaltyPoints;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final String storeAddress;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final List<OrderEntry> unconsignedEntries;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final String totalGiftCardsAmount;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Integer earnedDigitalSavingsStamps;

    /* JADX INFO: renamed from: lb0.d$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(Integer.valueOf(((KVConsignmentUiModel) t11).j()), Integer.valueOf(((KVConsignmentUiModel) t12).j()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public KVOrderDetailUiModel(com.ovolab.asw.consumer2.network.model.order.Order r24) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lb0.KVOrderDetailUiModel.<init>(com.ovolab.asw.consumer2.network.model.order.Order):void");
    }

    public final List<KVConsignmentUiModel> a(Map<String, String> hiddenConsignments) {
        Object next;
        s.i(hiddenConsignments, "hiddenConsignments");
        List<DeliveryOrderEntryGroup> deliveryOrderGroups = this.order.getDeliveryOrderGroups();
        if (deliveryOrderGroups == null) {
            deliveryOrderGroups = u.n();
        }
        ArrayList arrayList = new ArrayList(u.y(deliveryOrderGroups, 10));
        for (DeliveryOrderEntryGroup deliveryOrderEntryGroup : deliveryOrderGroups) {
            List<Consignment> consignments = this.order.getConsignments();
            if (consignments == null) {
                consignments = u.n();
            }
            Iterator<T> it = consignments.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((Consignment) next).getCode(), deliveryOrderEntryGroup.getConsignmentCode())) {
                    break;
                }
            }
            Consignment consignment = (Consignment) next;
            Order order = this.order;
            DeliveryMode deliveryMode = order.getDeliveryMode();
            String type = deliveryMode != null ? deliveryMode.getType() : null;
            List<DeliveryOrderEntryGroup> deliveryOrderGroups2 = this.order.getDeliveryOrderGroups();
            if (deliveryOrderGroups2 == null) {
                deliveryOrderGroups2 = u.n();
            }
            arrayList.add(c.a(consignment, order, type, deliveryOrderEntryGroup, deliveryOrderGroups2.size()));
        }
        List listY0 = u.Y0(arrayList, new a());
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listY0) {
            if (((KVConsignmentUiModel) obj).n(hiddenConsignments)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final List<DeliveryOrderEntryGroup> b() {
        return this.deliveryOrderGroups;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getEarnedDigitalSavingsStamps() {
        return this.earnedDigitalSavingsStamps;
    }

    public final String d() throws ParseException {
        String created = this.order.getCreated();
        if (created == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.getDefault());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("d MMMM yyyy", Locale.getDefault());
        Date date = simpleDateFormat.parse(created);
        if (date == null) {
            return "";
        }
        String str = simpleDateFormat2.format(date);
        s.h(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getInvoiceUrl() {
        return this.invoiceUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof KVOrderDetailUiModel) && s.e(this.order, ((KVOrderDetailUiModel) other).order);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Order getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getOrderCode() {
        return this.orderCode;
    }

    public final Consignment h() {
        Object next;
        List<Consignment> consignments = this.order.getConsignments();
        Object obj = null;
        if (consignments == null) {
            return null;
        }
        Iterator<T> it = consignments.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            Consignment consignment = (Consignment) next2;
            Iterator<T> it2 = this.deliveryOrderGroups.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                String consignmentCode = ((DeliveryOrderEntryGroup) next).getConsignmentCode();
                String code = consignment.getCode();
                if (code == null) {
                    code = "";
                }
                if (s.e(consignmentCode, code)) {
                    break;
                }
            }
            DeliveryOrderEntryGroup deliveryOrderEntryGroup = (DeliveryOrderEntryGroup) next;
            boolean z11 = false;
            if (!(deliveryOrderEntryGroup != null ? s.e(deliveryOrderEntryGroup.getDigital(), Boolean.TRUE) : false)) {
                if (!(deliveryOrderEntryGroup != null ? s.e(deliveryOrderEntryGroup.getMarketplace(), Boolean.TRUE) : false)) {
                    z11 = true;
                }
            }
            if (z11) {
                obj = next2;
                break;
            }
        }
        return (Consignment) obj;
    }

    public int hashCode() {
        return this.order.hashCode();
    }

    public final String i() throws ParseException {
        String placed = this.order.getPlaced();
        if (placed == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.getDefault());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("d MMMM yyyy HH:mm", Locale.getDefault());
        Date date = simpleDateFormat.parse(placed);
        if (date == null) {
            return "";
        }
        String str = simpleDateFormat2.format(date);
        s.h(str, "format(...)");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ovolab.asw.consumer2.network.model.order.OrderEntry> j() {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lb0.KVOrderDetailUiModel.j():java.util.List");
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getStatusDisplay() {
        return this.statusDisplay;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getStoreAddress() {
        return this.storeAddress;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00af A[PHI: r5
      0x00af: PHI (r5v10 java.lang.String) = 
      (r5v8 java.lang.String)
      (r5v15 java.lang.String)
      (r5v20 java.lang.String)
      (r5v25 java.lang.String)
      (r5v30 java.lang.String)
      (r5v35 java.lang.String)
     binds: [B:83:0x0118, B:76:0x0103, B:69:0x00ee, B:62:0x00d9, B:55:0x00c4, B:47:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m() {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lb0.KVOrderDetailUiModel.m():java.lang.String");
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getTotalGiftCardsAmount() {
        return this.totalGiftCardsAmount;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<lb0.KVWeekdayOpeningUiModel> p() {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lb0.KVOrderDetailUiModel.p():java.util.List");
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsPickup() {
        return this.isPickup;
    }

    public String toString() {
        return "KVOrderDetailUiModel(order=" + this.order + ")";
    }
}
