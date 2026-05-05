package lb0;

import android.content.Context;
import b6.FontWeight;
import b6.m;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.Consignment;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.Status;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryMode;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup;
import ee0.n;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.y;
import l6.x;
import x5.TextStyle;

/* JADX INFO: renamed from: lb0.b, reason: from toString */
/* JADX INFO: compiled from: KVConsignmentUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u00020\n*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\u001d*\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ5\u0010%\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\n¢\u0006\u0004\b,\u0010-J!\u00100\u001a\u00020\u00132\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060.¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b4\u0010-J\u001a\u00106\u001a\u00020\u00132\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b6\u00107R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010<\u001a\u0004\b8\u0010=R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u00103R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010D\u001a\u0004\b>\u0010-R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010E\u001a\u0004\bF\u0010GR\u0016\u0010J\u001a\u0004\u0018\u00010H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010IR\u0017\u0010L\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b@\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010O\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bF\u0010K\u001a\u0004\bN\u0010M¨\u0006P"}, d2 = {"Llb0/b;", "", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "order", "Lcom/ovolab/asw/consumer2/network/model/order/Consignment;", "consignment", "", "orderDeliveryType", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "deliveryOrderGroup", "", "count", "orderIndex", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;Lcom/ovolab/asw/consumer2/network/model/order/Consignment;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;ILjava/lang/Integer;)V", "Lv4/r1;", "d", "(Lcom/ovolab/asw/consumer2/network/model/order/Consignment;)J", "Ll30/y;", "", "b", "()Ll30/y;", "Ljava/util/Calendar;", "Ljava/util/Date;", "startDate", "endDate", "m", "(Ljava/util/Calendar;Ljava/util/Date;Ljava/util/Date;)I", "date", "", "l", "(Ljava/util/Calendar;Ljava/util/Date;)J", "Landroid/content/Context;", "context", "Lkb0/k;", "deliveryType", "index", "f", "(Landroid/content/Context;Lkb0/k;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "e", "(Landroid/content/Context;Lkb0/k;)Ljava/lang/String;", "Lx5/b4;", "o", "(Lcom/ovolab/asw/consumer2/network/model/order/Consignment;)Lx5/b4;", "j", "()I", "", "hiddenConsignments", "n", "(Ljava/util/Map;)Z", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "g", "()Lcom/ovolab/asw/consumer2/network/model/order/Order;", "Lcom/ovolab/asw/consumer2/network/model/order/Consignment;", "()Lcom/ovolab/asw/consumer2/network/model/order/Consignment;", "c", "Ljava/lang/String;", "h", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "getDeliveryOrderGroup", "()Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "I", "Ljava/lang/Integer;", "i", "()Ljava/lang/Integer;", "Lee0/n;", "Lee0/n;", "consignmentStatus", "Z", "isPickup", "()Z", "k", "showCta", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class KVConsignmentUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Order order;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Consignment consignment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String orderDeliveryType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeliveryOrderEntryGroup deliveryOrderGroup;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int count;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer orderIndex;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final n consignmentStatus;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean isPickup;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean showCta;

    /* JADX INFO: renamed from: lb0.b$a */
    /* JADX INFO: compiled from: KVConsignmentUiModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47252a;

        static {
            int[] iArr = new int[n.values().length];
            try {
                iArr[n.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.ON_VALIDATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n.PAYMENT_AUTHORIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n.CHECKED_VALID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[n.ORDER_SPLIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[n.ORDER_PLACED_NOTIFICATION_SENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[n.WAITING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[n.SHIPPED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[n.READY_FOR_PICKUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[n.PICKUP_COMPLETE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[n.DELIVERY_COMPLETED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[n.COMPLETED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[n.CANCELLED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f47252a = iArr;
        }
    }

    public KVConsignmentUiModel(Order order, Consignment consignment, String str, DeliveryOrderEntryGroup deliveryOrderGroup, int i11, Integer num) {
        n next;
        n nVar;
        Status status;
        DeliveryMode deliveryMode;
        DeliveryMode deliveryMode2;
        n next2;
        s.i(deliveryOrderGroup, "deliveryOrderGroup");
        this.order = order;
        this.consignment = consignment;
        this.orderDeliveryType = str;
        this.deliveryOrderGroup = deliveryOrderGroup;
        this.count = i11;
        this.orderIndex = num;
        String type = null;
        if (consignment != null) {
            Iterator<n> it = n.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it.next();
                    if (s.e(next2.getValue(), this.consignment.getStatus())) {
                        break;
                    }
                }
            }
            nVar = next2;
        } else {
            Iterator<n> it2 = n.b().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                String value = next.getValue();
                Order order2 = this.order;
                if (s.e(value, (order2 == null || (status = order2.getStatus()) == null) ? null : status.name())) {
                    break;
                }
            }
            nVar = next;
        }
        this.consignmentStatus = nVar;
        Order order3 = this.order;
        String type2 = (order3 == null || (deliveryMode2 = order3.getDeliveryMode()) == null) ? null : deliveryMode2.getType();
        kb0.k kVar = kb0.k.PICKUP;
        this.isPickup = s.e(type2, kVar.getCode());
        Order order4 = this.order;
        if (order4 != null && (deliveryMode = order4.getDeliveryMode()) != null) {
            type = deliveryMode.getType();
        }
        this.showCta = s.e(type, kVar.getCode()) && nVar == n.READY_FOR_PICKUP;
    }

    private final y<Boolean, Boolean, Boolean> b() {
        Boolean marketplace = this.deliveryOrderGroup.getMarketplace();
        boolean z11 = false;
        boolean zBooleanValue = marketplace != null ? marketplace.booleanValue() : false;
        Boolean digital = this.deliveryOrderGroup.getDigital();
        boolean zBooleanValue2 = digital != null ? digital.booleanValue() : false;
        if (!zBooleanValue && !zBooleanValue2) {
            z11 = true;
        }
        return new y<>(Boolean.valueOf(z11), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2));
    }

    private final long d(Consignment consignment) {
        n nVar;
        Status status;
        n nVar2 = null;
        if (consignment != null) {
            Iterator<n> it = n.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                n next = it.next();
                if (s.e(next.getValue(), consignment.getStatus())) {
                    nVar2 = next;
                    break;
                }
            }
            nVar = nVar2;
        } else {
            Iterator<n> it2 = n.b().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                n next2 = it2.next();
                String value = next2.getValue();
                Order order = this.order;
                if (s.e(value, (order == null || (status = order.getStatus()) == null) ? null : status.name())) {
                    nVar2 = next2;
                    break;
                }
            }
            nVar = nVar2;
        }
        switch (nVar == null ? -1 : a.f47252a[nVar.ordinal()]) {
            case 9:
                return ce0.a.u0();
            case 10:
            case 11:
            case 12:
            case 13:
                return ce0.a.v0();
            default:
                return ce0.a.u0();
        }
    }

    private final long l(Calendar calendar, Date date) {
        Object objClone = calendar.clone();
        s.g(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar2 = (Calendar) objClone;
        calendar2.setTime(date);
        return calendar2.getTimeInMillis();
    }

    private final int m(Calendar calendar, Date date, Date date2) {
        return (int) ((l(calendar, date2) - l(calendar, date)) / ((long) 86400000));
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Consignment getConsignment() {
        return this.consignment;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final String e(Context context, kb0.k deliveryType) throws ParseException {
        String created;
        String str;
        s.i(context, "context");
        s.i(deliveryType, "deliveryType");
        y<Boolean, Boolean, Boolean> yVarB = b();
        String str2 = "";
        if (deliveryType == kb0.k.PICKUP) {
            n nVar = this.consignmentStatus;
            int i11 = nVar == null ? -1 : a.f47252a[nVar.ordinal()];
            if (i11 == 8) {
                String string = context.getString(nl.kruidvat.voordeelkaart.R.string.gandalf_component_last_order_consignment_pickup_status_shipped_message_label);
                s.f(string);
                return string;
            }
            if (i11 != 9) {
                return "";
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ss", Locale.getDefault());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("d MMMM", Locale.getDefault());
            Order order = this.order;
            if (order == null || (created = order.getCreated()) == null) {
                return "";
            }
            Date date = simpleDateFormat.parse(created);
            if (date != null && (str = simpleDateFormat2.format(date)) != null) {
                str2 = str;
            }
            String string2 = context.getString(nl.kruidvat.voordeelkaart.R.string.gandalf_component_last_order_consignment_pickup_status_ready_for_pickup_message_label, str2);
            s.f(string2);
            return string2;
        }
        n nVar2 = this.consignmentStatus;
        n nVar3 = n.SHIPPED;
        if (nVar2 == nVar3 && yVarB.d().booleanValue()) {
            String string3 = context.getString(nl.kruidvat.voordeelkaart.R.string.gandalf_component_last_order_consignment_home_delivery_first_party_status_shipped_message_label);
            s.f(string3);
            return string3;
        }
        if (this.consignmentStatus == nVar3 && !yVarB.d().booleanValue()) {
            String string4 = context.getString(nl.kruidvat.voordeelkaart.R.string.gandalf_component_last_order_consignment_home_delivery_third_party_status_shipped_message_label);
            s.f(string4);
            return string4;
        }
        n nVar4 = n.DELIVERY_COMPLETED;
        n nVar5 = n.COMPLETED;
        if (u.h0(u.q(nVar4, nVar5), this.consignmentStatus) && yVarB.d().booleanValue()) {
            String string5 = context.getString(nl.kruidvat.voordeelkaart.R.string.gandalf_component_last_order_consignment_home_delivery_first_party_status_completed_message_label);
            s.f(string5);
            return string5;
        }
        if (!u.h0(u.q(nVar4, nVar5), this.consignmentStatus) || yVarB.d().booleanValue()) {
            return "";
        }
        String string6 = context.getString(nl.kruidvat.voordeelkaart.R.string.gandalf_component_last_order_consignment_home_delivery_third_party_status_completed_message_label);
        s.f(string6);
        return string6;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KVConsignmentUiModel)) {
            return false;
        }
        KVConsignmentUiModel kVConsignmentUiModel = (KVConsignmentUiModel) other;
        return s.e(this.order, kVConsignmentUiModel.order) && s.e(this.consignment, kVConsignmentUiModel.consignment) && s.e(this.orderDeliveryType, kVConsignmentUiModel.orderDeliveryType) && s.e(this.deliveryOrderGroup, kVConsignmentUiModel.deliveryOrderGroup) && this.count == kVConsignmentUiModel.count && s.e(this.orderIndex, kVConsignmentUiModel.orderIndex);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String f(android.content.Context r11, kb0.k r12, java.lang.Integer r13, java.lang.Integer r14) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lb0.KVConsignmentUiModel.f(android.content.Context, kb0.k, java.lang.Integer, java.lang.Integer):java.lang.String");
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Order getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getOrderDeliveryType() {
        return this.orderDeliveryType;
    }

    public int hashCode() {
        Order order = this.order;
        int iHashCode = (order == null ? 0 : order.hashCode()) * 31;
        Consignment consignment = this.consignment;
        int iHashCode2 = (iHashCode + (consignment == null ? 0 : consignment.hashCode())) * 31;
        String str = this.orderDeliveryType;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.deliveryOrderGroup.hashCode()) * 31) + Integer.hashCode(this.count)) * 31;
        Integer num = this.orderIndex;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Integer getOrderIndex() {
        return this.orderIndex;
    }

    public final int j() {
        Boolean marketplace = this.deliveryOrderGroup.getMarketplace();
        boolean zBooleanValue = marketplace != null ? marketplace.booleanValue() : false;
        Boolean digital = this.deliveryOrderGroup.getDigital();
        boolean zBooleanValue2 = digital != null ? digital.booleanValue() : false;
        if (zBooleanValue || zBooleanValue2) {
            return zBooleanValue ? 2 : 3;
        }
        return 1;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getShowCta() {
        return this.showCta;
    }

    public final boolean n(Map<String, String> hiddenConsignments) throws ParseException {
        Integer numValueOf;
        DeliveryMode deliveryMode;
        DeliveryMode deliveryMode2;
        String statusDate;
        s.i(hiddenConsignments, "hiddenConsignments");
        Consignment consignment = this.consignment;
        if (consignment == null && this.count > 1) {
            return false;
        }
        String type = null;
        String code = consignment != null ? consignment.getCode() : null;
        if (code == null) {
            code = "";
        }
        if (hiddenConsignments.containsKey(code)) {
            Consignment consignment2 = this.consignment;
            String status = consignment2 != null ? consignment2.getStatus() : null;
            Consignment consignment3 = this.consignment;
            String code2 = consignment3 != null ? consignment3.getCode() : null;
            if (s.e(status, hiddenConsignments.get(code2 != null ? code2 : ""))) {
                return false;
            }
        }
        y<Boolean, Boolean, Boolean> yVarB = b();
        if (yVarB.f().booleanValue()) {
            return false;
        }
        Consignment consignment4 = this.consignment;
        if (consignment4 == null || (statusDate = consignment4.getStatusDate()) == null) {
            numValueOf = null;
        } else {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.getDefault());
            Calendar calendar = Calendar.getInstance();
            s.h(calendar, "getInstance(...)");
            Date date = simpleDateFormat.parse(statusDate);
            if (date == null) {
                date = new Date();
            }
            numValueOf = Integer.valueOf(Math.max(0, m(calendar, date, new Date())));
        }
        Order order = this.order;
        if ((s.e((order == null || (deliveryMode2 = order.getDeliveryMode()) == null) ? null : deliveryMode2.getType(), kb0.k.DELIVERY.getCode()) && yVarB.d().booleanValue()) || yVarB.e().booleanValue()) {
            n nVar = this.consignmentStatus;
            int i11 = nVar == null ? -1 : a.f47252a[nVar.ordinal()];
            if (i11 != 8) {
                if (i11 != 11 && i11 != 12) {
                    return false;
                }
                if (numValueOf != null && numValueOf.intValue() > 3) {
                    return false;
                }
            } else if (numValueOf != null && numValueOf.intValue() > 4) {
                return false;
            }
        }
        if (yVarB.d().booleanValue()) {
            Order order2 = this.order;
            if (order2 != null && (deliveryMode = order2.getDeliveryMode()) != null) {
                type = deliveryMode.getType();
            }
            if (s.e(type, kb0.k.PICKUP.getCode())) {
                n nVar2 = this.consignmentStatus;
                int i12 = nVar2 != null ? a.f47252a[nVar2.ordinal()] : -1;
                if (i12 != 8) {
                    if (i12 != 9) {
                        return false;
                    }
                    if (numValueOf != null && numValueOf.intValue() > 21) {
                        return false;
                    }
                } else if (numValueOf != null && numValueOf.intValue() > 4) {
                    return false;
                }
            }
        }
        return true;
    }

    public final TextStyle o(Consignment consignment) {
        KVConsignmentUiModel kVConsignmentUiModel;
        n nVar;
        Status status;
        n nVar2 = null;
        if (consignment != null) {
            Iterator<n> it = n.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                n next = it.next();
                if (s.e(next.getValue(), consignment.getStatus())) {
                    nVar2 = next;
                    break;
                }
            }
            nVar = nVar2;
            kVConsignmentUiModel = this;
        } else {
            Iterator<n> it2 = n.b().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    kVConsignmentUiModel = this;
                    break;
                }
                n next2 = it2.next();
                String value = next2.getValue();
                kVConsignmentUiModel = this;
                Order order = kVConsignmentUiModel.order;
                if (s.e(value, (order == null || (status = order.getStatus()) == null) ? null : status.name())) {
                    nVar2 = next2;
                    break;
                }
            }
            nVar = nVar2;
        }
        y<Boolean, Boolean, Boolean> yVarB = kVConsignmentUiModel.b();
        switch (nVar == null ? -1 : a.f47252a[nVar.ordinal()]) {
            case 10:
            case 11:
            case 13:
                return new TextStyle(d(consignment), x.g(16), FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
            case 12:
                m mVarA = ce0.c.a();
                return new TextStyle(d(consignment), x.g(16), yVarB.f().booleanValue() ? FontWeight.INSTANCE.k() : FontWeight.INSTANCE.h(), null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
            default:
                return new TextStyle(d(consignment), x.g(16), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null);
        }
    }

    public String toString() {
        return "KVConsignmentUiModel(order=" + this.order + ", consignment=" + this.consignment + ", orderDeliveryType=" + this.orderDeliveryType + ", deliveryOrderGroup=" + this.deliveryOrderGroup + ", count=" + this.count + ", orderIndex=" + this.orderIndex + ")";
    }

    public /* synthetic */ KVConsignmentUiModel(Order order, Consignment consignment, String str, DeliveryOrderEntryGroup deliveryOrderEntryGroup, int i11, Integer num, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(order, consignment, str, deliveryOrderEntryGroup, i11, (i12 & 32) != 0 ? null : num);
    }
}
