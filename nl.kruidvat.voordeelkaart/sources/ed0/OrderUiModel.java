package ed0;

import android.content.Context;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.order.Consignment;
import com.ovolab.asw.consumer2.network.model.order.ConsignmentEntry;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.Status;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryMode;
import com.ovolab.asw.consumer2.network.model.product.Product;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.C1420a;
import kotlin.Metadata;
import x5.TextStyle;

/* JADX INFO: renamed from: ed0.b5, reason: from toString */
/* JADX INFO: compiled from: OrderUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010#\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b%\u0010\u001eJ\u0010\u0010&\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u00101\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u0013\u0010/\u001a\u0004\b0\u0010\u001eR\u0019\u0010 \u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u0010\u001eR\u0017\u00104\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b2\u0010\u001eR\u001f\u00108\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u00107R\u0017\u0010<\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b#\u00109\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Led0/b5;", "", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "order", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;)V", "Lcom/ovolab/asw/consumer2/network/model/order/Consignment;", "consignment", "", "i", "(Lcom/ovolab/asw/consumer2/network/model/order/Consignment;)I", "Lv4/r1;", "e", "(Lcom/ovolab/asw/consumer2/network/model/order/Consignment;)J", "", "Lcom/ovolab/asw/consumer2/network/model/order/ConsignmentEntry;", "entries", "Ll30/y;", "", "b", "(Ljava/util/List;)Ll30/y;", "Lx5/b4;", "m", "(Lcom/ovolab/asw/consumer2/network/model/order/Consignment;)Lx5/b4;", "Landroid/content/Context;", "context", "", "h", "(Landroid/content/Context;)Ljava/lang/String;", "l", "()Ljava/lang/String;", "Lkb0/k;", "deliveryType", "index", "count", "f", "(Lkb0/k;Lcom/ovolab/asw/consumer2/network/model/order/Consignment;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "getOrder", "()Lcom/ovolab/asw/consumer2/network/model/order/Order;", "Ljava/lang/String;", "g", "orderNumber", "c", "d", "deliveryAddress", "Ljava/util/List;", "k", "()Ljava/util/List;", "sortedConsignment", "Z", "j", "()Z", "showOrderActiveIndicator", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OrderUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Order order;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String orderNumber;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String deliveryType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String deliveryAddress;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<Consignment> sortedConsignment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean showOrderActiveIndicator;

    /* JADX INFO: renamed from: ed0.b5$a */
    /* JADX INFO: compiled from: OrderUiModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25528a;

        static {
            int[] iArr = new int[ee0.n.values().length];
            try {
                iArr[ee0.n.DELIVERY_COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ee0.n.PICKUP_COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ee0.n.CANCELLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ee0.n.COMPLETED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ee0.n.READY_FOR_PICKUP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ee0.n.CREATED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ee0.n.ON_VALIDATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ee0.n.PAYMENT_AUTHORIZED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ee0.n.CHECKED_VALID.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ee0.n.ORDER_SPLIT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ee0.n.ORDER_PLACED_NOTIFICATION_SENT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ee0.n.WAITING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ee0.n.SHIPPED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f25528a = iArr;
        }
    }

    /* JADX INFO: renamed from: ed0.b5$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(Integer.valueOf(OrderUiModel.this.i((Consignment) t11)), Integer.valueOf(OrderUiModel.this.i((Consignment) t12)));
        }
    }

    public OrderUiModel(Order order) {
        kotlin.jvm.internal.s.i(order, "order");
        this.order = order;
        this.orderNumber = order.getCode();
        DeliveryMode deliveryMode = order.getDeliveryMode();
        this.deliveryType = deliveryMode != null ? deliveryMode.getType() : null;
        Address deliveryAddress = order.getDeliveryAddress();
        boolean zContains = false;
        String strA = deliveryAddress != null ? C1420a.a(deliveryAddress, false) : null;
        this.deliveryAddress = strA == null ? "" : strA;
        List<Consignment> consignments = order.getConsignments();
        this.sortedConsignment = consignments != null ? kotlin.collections.u.Y0(consignments, new b()) : null;
        List<Consignment> consignments2 = order.getConsignments();
        if (consignments2 == null || consignments2.isEmpty()) {
            String statusName = a5.WAITING.getStatusName();
            Locale locale = Locale.ROOT;
            String upperCase = statusName.toUpperCase(locale);
            kotlin.jvm.internal.s.h(upperCase, "toUpperCase(...)");
            String upperCase2 = a5.PARTIALLY_SHIPPED.getStatusName().toUpperCase(locale);
            kotlin.jvm.internal.s.h(upperCase2, "toUpperCase(...)");
            String upperCase3 = a5.SHIPPED.getStatusName().toUpperCase(locale);
            kotlin.jvm.internal.s.h(upperCase3, "toUpperCase(...)");
            String upperCase4 = a5.NOT_SHIPPED.getStatusName().toUpperCase(locale);
            kotlin.jvm.internal.s.h(upperCase4, "toUpperCase(...)");
            String upperCase5 = a5.PARTLY_DELIVERED.getStatusName().toUpperCase(locale);
            kotlin.jvm.internal.s.h(upperCase5, "toUpperCase(...)");
            String upperCase6 = a5.CREATED.getStatusName().toUpperCase(locale);
            kotlin.jvm.internal.s.h(upperCase6, "toUpperCase(...)");
            List listQ = kotlin.collections.u.q(upperCase, upperCase2, upperCase3, upperCase4, upperCase5, upperCase6);
            String statusDisplay = order.getStatusDisplay();
            String upperCase7 = (statusDisplay != null ? statusDisplay : "").toUpperCase(locale);
            kotlin.jvm.internal.s.h(upperCase7, "toUpperCase(...)");
            zContains = listQ.contains(upperCase7);
        } else {
            List<Consignment> consignments3 = order.getConsignments();
            consignments3 = consignments3 == null ? kotlin.collections.u.n() : consignments3;
            if (consignments3 == null || !consignments3.isEmpty()) {
                Iterator<T> it = consignments3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (kotlin.collections.u.h0(kotlin.collections.u.q(ee0.n.WAITING.getValue(), ee0.n.SHIPPED.getValue(), ee0.n.READY_FOR_PICKUP.getValue()), ((Consignment) it.next()).getStatus())) {
                        zContains = true;
                        break;
                    }
                }
            }
        }
        this.showOrderActiveIndicator = zContains;
    }

    private final l30.y<Boolean, Boolean, Boolean> b(List<ConsignmentEntry> entries) {
        Boolean digitalProduct;
        Boolean marketplaceProduct;
        OrderEntry orderEntry;
        ConsignmentEntry consignmentEntry = (ConsignmentEntry) kotlin.collections.u.u0(entries);
        Product product = (consignmentEntry == null || (orderEntry = consignmentEntry.getOrderEntry()) == null) ? null : orderEntry.getProduct();
        boolean z11 = false;
        boolean zBooleanValue = (product == null || (marketplaceProduct = product.getMarketplaceProduct()) == null) ? false : marketplaceProduct.booleanValue();
        boolean zBooleanValue2 = (product == null || (digitalProduct = product.getDigitalProduct()) == null) ? false : digitalProduct.booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            z11 = true;
        }
        return new l30.y<>(Boolean.valueOf(z11), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2));
    }

    private final long e(Consignment consignment) {
        ee0.n nVar;
        ee0.n nVar2 = null;
        if (consignment != null) {
            Iterator<ee0.n> it = ee0.n.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ee0.n next = it.next();
                if (kotlin.jvm.internal.s.e(next.getValue(), consignment.getStatus())) {
                    nVar2 = next;
                    break;
                }
            }
            nVar = nVar2;
        } else {
            Iterator<ee0.n> it2 = ee0.n.b().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ee0.n next2 = it2.next();
                String value = next2.getValue();
                Status status = this.order.getStatus();
                if (kotlin.jvm.internal.s.e(value, status != null ? status.name() : null)) {
                    nVar2 = next2;
                    break;
                }
            }
            nVar = nVar2;
        }
        int i11 = nVar == null ? -1 : a.f25528a[nVar.ordinal()];
        return (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) ? ce0.a.v0() : i11 != 5 ? ce0.a.u0() : ce0.a.J0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int i(Consignment consignment) {
        Boolean digitalProduct;
        Boolean marketplaceProduct;
        ConsignmentEntry consignmentEntry;
        OrderEntry orderEntry;
        List<ConsignmentEntry> entries = consignment.getEntries();
        Product product = (entries == null || (consignmentEntry = (ConsignmentEntry) kotlin.collections.u.u0(entries)) == null || (orderEntry = consignmentEntry.getOrderEntry()) == null) ? null : orderEntry.getProduct();
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = (product == null || (marketplaceProduct = product.getMarketplaceProduct()) == null) ? false : marketplaceProduct.booleanValue();
        if (product != null && (digitalProduct = product.getDigitalProduct()) != null) {
            zBooleanValue = digitalProduct.booleanValue();
        }
        if (zBooleanValue2 || zBooleanValue) {
            return zBooleanValue2 ? 2 : 3;
        }
        return 1;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDeliveryAddress() {
        return this.deliveryAddress;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDeliveryType() {
        return this.deliveryType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OrderUiModel) && kotlin.jvm.internal.s.e(this.order, ((OrderUiModel) other).order);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String f(kb0.k r11, com.ovolab.asw.consumer2.network.model.order.Consignment r12, java.lang.Integer r13, java.lang.Integer r14) {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ed0.OrderUiModel.f(kb0.k, com.ovolab.asw.consumer2.network.model.order.Consignment, java.lang.Integer, java.lang.Integer):java.lang.String");
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    public final String h(Context context) throws ParseException {
        kotlin.jvm.internal.s.i(context, "context");
        String placed = this.order.getPlaced();
        if (placed == null) {
            return null;
        }
        Date date = new SimpleDateFormat("yyyy-MM-d'T'HH:mm:ss+SSSS", Locale.getDefault()).parse(placed);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEE dd MMMM yyyy", Locale.getDefault());
        if (date == null) {
            return null;
        }
        String string = context.getString(nl.kruidvat.voordeelkaart.R.string.placed_title, simpleDateFormat.format(date));
        kotlin.jvm.internal.s.h(string, "getString(...)");
        if (string.length() <= 0) {
            return string;
        }
        StringBuilder sb2 = new StringBuilder();
        String strValueOf = String.valueOf(string.charAt(0));
        kotlin.jvm.internal.s.g(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.s.h(upperCase, "toUpperCase(...)");
        sb2.append((Object) upperCase);
        String strSubstring = string.substring(1);
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    public int hashCode() {
        return this.order.hashCode();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getShowOrderActiveIndicator() {
        return this.showOrderActiveIndicator;
    }

    public final List<Consignment> k() {
        return this.sortedConsignment;
    }

    public final String l() throws ParseException {
        String placed = this.order.getPlaced();
        if (placed == null) {
            return null;
        }
        Date date = new SimpleDateFormat("yyyy-MM-d'T'HH:mm:ss+SSSS", Locale.getDefault()).parse(placed);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEE dd MMMM yyyy", Locale.getDefault());
        if (date != null) {
            return simpleDateFormat.format(date);
        }
        return null;
    }

    public final TextStyle m(Consignment consignment) {
        ee0.n next;
        ee0.n nVar;
        ee0.n next2;
        if (consignment != null) {
            Iterator<ee0.n> it = ee0.n.b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                if (kotlin.jvm.internal.s.e(next2.getValue(), consignment.getStatus())) {
                    break;
                }
            }
            nVar = next2;
        } else {
            Iterator<ee0.n> it2 = ee0.n.b().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                String value = next.getValue();
                Status status = this.order.getStatus();
                if (kotlin.jvm.internal.s.e(value, status != null ? status.name() : null)) {
                    break;
                }
            }
            nVar = next;
        }
        List<ConsignmentEntry> entries = consignment != null ? consignment.getEntries() : null;
        if (entries == null) {
            entries = kotlin.collections.u.n();
        }
        b(entries);
        int i11 = nVar == null ? -1 : a.f25528a[nVar.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return new TextStyle(e(consignment), l6.x.g(16), FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
        }
        if (i11 != 4) {
            return new TextStyle(e(consignment), l6.x.g(16), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
        }
        return new TextStyle(e(consignment), l6.x.g(16), FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null);
    }

    public String toString() {
        return "OrderUiModel(order=" + this.order + ")";
    }
}
