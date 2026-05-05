package com.adyen.checkout.dropin.internal.ui;

import android.app.Application;
import androidx.view.d1;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.components.core.internal.data.model.OrderPaymentMethod;
import com.adyen.checkout.dropin.internal.ui.w;
import com.adyen.threeds2.R;
import df.l;
import i70.b0;
import i70.p0;
import i70.r0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kg.DropInParams;
import kg.GiftCardPaymentMethodModel;
import kg.OrderModel;
import kg.PaymentMethodHeader;
import kg.PaymentMethodModel;
import kg.PaymentMethodNote;
import kotlin.Metadata;
import of.DropInOverrideParams;
import pl.i;
import sf.b;

/* JADX INFO: compiled from: PaymentMethodsListViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 r2\u00020\u00012\u00020\u00022\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003:\u0001<BM\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0007*\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0007*\b\u0012\u0004\u0012\u00020\n0\u0007H\u0002¢\u0006\u0004\b \u0010\u001eJ\u001b\u0010#\u001a\u00020\u001c*\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0007H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0007*\b\u0012\u0004\u0012\u00020(0\u0007H\u0002¢\u0006\u0004\b*\u0010\u001eJ\u0017\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u001cH\u0000¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u00020\u00162\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00162\u0006\u00104\u001a\u000203H\u0000¢\u0006\u0004\b5\u00106J\u001b\u00108\u001a\u00020\u00162\n\u00107\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u00162\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00162\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u001b\u0010B\u001a\u00020\u00162\n\u00107\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\bB\u00109J\u001d\u0010E\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u001f¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u0016¢\u0006\u0004\bG\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010HR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010QR \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u00070R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR&\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u00070W8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001e\u0010^\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010JR2\u0010c\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.0_j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.``8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020e0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020e0i8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001c\u0010q\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006s"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/x;", "Landroidx/lifecycle/d1;", "Ldf/k;", "Ldf/l;", "Ldf/o;", "Landroid/app/Application;", "application", "", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethods", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethods", "Lkg/k;", "order", "Ldf/i;", "checkoutConfiguration", "Lkg/d;", "dropInParams", "Lof/k;", "dropInOverrideParams", "<init>", "(Landroid/app/Application;Ljava/util/List;Ljava/util/List;Lkg/k;Ldf/i;Lkg/d;Lof/k;)V", "Ll30/j0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Ljava/util/List;)V", "t", "()V", "F", "Lkg/n;", "B", "(Ljava/util/List;)Ljava/util/List;", "Lkg/u;", "C", "", "index", "A", "(Lcom/adyen/checkout/components/core/PaymentMethod;I)Lkg/n;", "Lpl/i;", "y", "()Ljava/util/List;", "Lcom/adyen/checkout/components/core/internal/data/model/OrderPaymentMethod;", "Lkg/j;", "z", "paymentMethodModel", "v", "(Lkg/n;)Lcom/adyen/checkout/components/core/PaymentMethod;", "", "isAvailable", "paymentMethod", "g", "(ZLcom/adyen/checkout/components/core/PaymentMethod;)V", "", "id", "G", "(Ljava/lang/String;)V", "state", "p", "(Ldf/o;)V", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "a", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "Ldf/m;", "componentError", "b", "(Ldf/m;)V", "j", "storedPaymentMethod", "storedPaymentMethodModel", "E", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;Lkg/u;)V", m20.a.f49006c, "Landroid/app/Application;", "c", "Ljava/util/List;", "d", "Lkg/k;", "e", "Ldf/i;", "f", "Lkg/d;", "Lof/k;", "Li70/b0;", "Lkg/m;", "h", "Li70/b0;", "_paymentMethodsFlow", "Li70/p0;", "i", "Li70/p0;", "w", "()Li70/p0;", "paymentMethodsFlow", "", "storedPaymentMethodsList", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "k", "Ljava/util/HashMap;", "paymentMethodsAvailabilityMap", "Lh70/g;", "Lcom/adyen/checkout/dropin/internal/ui/w;", "l", "Lh70/g;", "eventsChannel", "Li70/g;", "m", "Li70/g;", "u", "()Li70/g;", "eventsFlow", "n", "Ldf/o;", "componentState", "o", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x extends d1 implements df.k, df.l<df.o<?>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Application application;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<PaymentMethod> paymentMethods;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final OrderModel order;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final df.i checkoutConfiguration;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final DropInParams dropInParams;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final DropInOverrideParams dropInOverrideParams;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final b0<List<kg.m>> _paymentMethodsFlow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final p0<List<kg.m>> paymentMethodsFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private List<kg.u> storedPaymentMethodsList;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private HashMap<PaymentMethod, Boolean> paymentMethodsAvailabilityMap;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final h70.g<w> eventsChannel;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final i70.g<w> eventsFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private df.o<?> componentState;

    /* JADX INFO: compiled from: PaymentMethodsListViewModel.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ r30.a<rj.a> f13769a = r30.b.a(rj.a.values());
    }

    /* JADX INFO: compiled from: PaymentMethodsListViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkg/u;", "it", "", "a", "(Lkg/u;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<kg.u, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f13770b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(1);
            this.f13770b = str;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(kg.u it) {
            kotlin.jvm.internal.s.i(it, "it");
            return Boolean.valueOf(kotlin.jvm.internal.s.e(it.getId(), this.f13770b));
        }
    }

    public x(Application application, List<PaymentMethod> paymentMethods, List<StoredPaymentMethod> storedPaymentMethods, OrderModel orderModel, df.i checkoutConfiguration, DropInParams dropInParams, DropInOverrideParams dropInOverrideParams) {
        kotlin.jvm.internal.s.i(application, "application");
        kotlin.jvm.internal.s.i(paymentMethods, "paymentMethods");
        kotlin.jvm.internal.s.i(storedPaymentMethods, "storedPaymentMethods");
        kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
        kotlin.jvm.internal.s.i(dropInParams, "dropInParams");
        kotlin.jvm.internal.s.i(dropInOverrideParams, "dropInOverrideParams");
        this.application = application;
        this.paymentMethods = paymentMethods;
        this.order = orderModel;
        this.checkoutConfiguration = checkoutConfiguration;
        this.dropInParams = dropInParams;
        this.dropInOverrideParams = dropInOverrideParams;
        b0<List<kg.m>> b0VarA = r0.a(kotlin.collections.u.n());
        this._paymentMethodsFlow = b0VarA;
        this.paymentMethodsFlow = b0VarA;
        this.paymentMethodsAvailabilityMap = new HashMap<>();
        h70.g<w> gVarA = pf.c.a();
        this.eventsChannel = gVarA;
        this.eventsFlow = i70.i.S(gVarA);
        this.storedPaymentMethodsList = kotlin.collections.u.n1(C(storedPaymentMethods));
        H(paymentMethods);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kg.PaymentMethodModel A(com.adyen.checkout.components.core.PaymentMethod r11, int r12) {
        /*
            r10 = this;
            java.lang.String r0 = r11.getType()
            java.lang.String r1 = "googlepay"
            if (r0 == 0) goto L41
            int r2 = r0.hashCode()
            r3 = -907987547(0xffffffffc9e135a5, float:-1844916.6)
            if (r2 == r3) goto L35
            r3 = 849792064(0x32a6cc40, float:1.9417826E-8)
            if (r2 == r3) goto L27
            r3 = 1200873767(0x4793e127, float:75714.305)
            if (r2 == r3) goto L1c
            goto L41
        L1c:
            java.lang.String r2 = "paywithgoogle"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L25
            goto L41
        L25:
            r0 = r1
            goto L45
        L27:
            java.lang.String r2 = "giftcard"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L30
            goto L41
        L30:
            java.lang.String r0 = r11.getBrand()
            goto L45
        L35:
            java.lang.String r2 = "scheme"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L3e
            goto L41
        L3e:
            java.lang.String r0 = "card"
            goto L45
        L41:
            java.lang.String r0 = r11.getType()
        L45:
            boolean r1 = kotlin.jvm.internal.s.e(r0, r1)
            r7 = r1 ^ 1
            kg.n r2 = new kg.n
            java.lang.String r1 = r11.getType()
            java.lang.String r3 = ""
            if (r1 != 0) goto L57
            r4 = r3
            goto L58
        L57:
            r4 = r1
        L58:
            java.lang.String r1 = r11.getName()
            if (r1 != 0) goto L60
            r5 = r3
            goto L61
        L60:
            r5 = r1
        L61:
            if (r0 != 0) goto L65
            r6 = r3
            goto L66
        L65:
            r6 = r0
        L66:
            kg.d r0 = r10.dropInParams
            com.adyen.checkout.core.Environment r8 = r0.getEnvironment()
            java.lang.String r11 = r11.getType()
            java.lang.String r0 = "paybybank_AIS_DD"
            boolean r11 = kotlin.jvm.internal.s.e(r11, r0)
            if (r11 == 0) goto L7f
            java.util.List r11 = r10.y()
        L7c:
            r9 = r11
            r3 = r12
            goto L84
        L7f:
            java.util.List r11 = kotlin.collections.u.n()
            goto L7c
        L84:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.checkout.dropin.internal.ui.x.A(com.adyen.checkout.components.core.PaymentMethod, int):kg.n");
    }

    private final List<PaymentMethodModel> B(List<PaymentMethod> list) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            PaymentMethod paymentMethod = (PaymentMethod) obj;
            Boolean bool = this.paymentMethodsAvailabilityMap.get(paymentMethod);
            if (bool == null) {
                throw new IllegalArgumentException("payment method not found in map");
            }
            kotlin.jvm.internal.s.h(bool, "requireNotNull(...)");
            PaymentMethodModel paymentMethodModelA = bool.booleanValue() ? A(paymentMethod, i11) : null;
            if (paymentMethodModelA != null) {
                arrayList.add(paymentMethodModelA);
            }
            i11 = i12;
        }
        return arrayList;
    }

    private final List<kg.u> C(List<StoredPaymentMethod> list) {
        ArrayList arrayList = new ArrayList();
        for (StoredPaymentMethod storedPaymentMethod : list) {
            kg.u uVarB = lg.c.a(storedPaymentMethod) ? lg.c.b(storedPaymentMethod, this.dropInParams.getIsRemovingStoredPaymentMethodsEnabled(), this.dropInParams.getEnvironment()) : null;
            if (uVarB != null) {
                arrayList.add(uVarB);
            }
        }
        return arrayList;
    }

    private final void F() {
        List<kg.u> list;
        Amount remainingAmount;
        List<OrderPaymentMethod> listE;
        ArrayList arrayList = new ArrayList();
        OrderModel orderModel = this.order;
        Integer num = null;
        List<GiftCardPaymentMethodModel> listZ = (orderModel == null || (listE = orderModel.e()) == null) ? null : z(listE);
        if (listZ == null) {
            listZ = kotlin.collections.u.n();
        }
        if (!listZ.isEmpty()) {
            arrayList.add(new PaymentMethodHeader(3));
            arrayList.addAll(listZ);
        }
        boolean zIsEmpty = listZ.isEmpty();
        OrderModel orderModel2 = this.order;
        if (orderModel2 != null && (remainingAmount = orderModel2.getRemainingAmount()) != null) {
            String string = this.application.getString(eg.l.f26448e, pf.i.f61442a.b(remainingAmount, this.dropInParams.getShopperLocale()));
            kotlin.jvm.internal.s.h(string, "getString(...)");
            arrayList.add(new PaymentMethodNote(string));
        }
        boolean z11 = this.storedPaymentMethodsList != null ? !r3.isEmpty() : false;
        if (z11 && (list = this.storedPaymentMethodsList) != null) {
            arrayList.add(new PaymentMethodHeader(0));
            arrayList.addAll(list);
        }
        List<PaymentMethodModel> listB = B(this.paymentMethods);
        if (!listB.isEmpty()) {
            if (z11) {
                num = 1;
            } else if (!zIsEmpty) {
                num = 2;
            }
            if (num != null) {
                arrayList.add(new PaymentMethodHeader(num.intValue()));
            }
            arrayList.addAll(listB);
        }
        this._paymentMethodsFlow.a(arrayList);
    }

    private final void H(List<PaymentMethod> paymentMethods) {
        for (PaymentMethod paymentMethod : paymentMethods) {
            String type = paymentMethod.getType();
            if (type == null) {
                throw new IllegalArgumentException("PaymentMethod type is null");
            }
            df.p pVar = df.p.f24081a;
            if (pVar.a().contains(type)) {
                sf.a aVar = sf.a.DEBUG;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = x.class.getName();
                    kotlin.jvm.internal.s.f(name);
                    String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = x60.r.I0(strC1, "Kt");
                    }
                    sf.b bVarA = companion.a();
                    bVarA.a(aVar, "CO." + name, "Supported payment method: " + type, null);
                }
                hg.c.a(this.application, paymentMethod, this.checkoutConfiguration, this.dropInOverrideParams, this);
            } else if (pVar.b().contains(type)) {
                sf.a aVar2 = sf.a.ERROR;
                b.Companion companion2 = sf.b.INSTANCE;
                if (companion2.a().b(aVar2)) {
                    String name2 = x.class.getName();
                    kotlin.jvm.internal.s.f(name2);
                    String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC12.length() != 0) {
                        name2 = x60.r.I0(strC12, "Kt");
                    }
                    sf.b bVarA2 = companion2.a();
                    bVarA2.a(aVar2, "CO." + name2, "PaymentMethod not yet supported - " + type, null);
                }
                this.paymentMethodsAvailabilityMap.put(paymentMethod, Boolean.FALSE);
            } else {
                sf.a aVar3 = sf.a.DEBUG;
                b.Companion companion3 = sf.b.INSTANCE;
                if (companion3.a().b(aVar3)) {
                    String name3 = x.class.getName();
                    kotlin.jvm.internal.s.f(name3);
                    String strC13 = x60.r.c1(x60.r.g1(name3, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC13.length() != 0) {
                        name3 = x60.r.I0(strC13, "Kt");
                    }
                    sf.b bVarA3 = companion3.a();
                    bVarA3.a(aVar3, "CO." + name3, "No availability check required - " + type, null);
                }
                this.paymentMethodsAvailabilityMap.put(paymentMethod, Boolean.TRUE);
            }
        }
        t();
    }

    private final void t() {
        if (this.paymentMethods.size() == this.paymentMethodsAvailabilityMap.size()) {
            F();
        }
    }

    private final List<pl.i> y() {
        r30.a<rj.a> aVar = b.f13769a;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(aVar, 10));
        Iterator<rj.a> it = aVar.iterator();
        while (it.hasNext()) {
            arrayList.add(new i.LogoItem(it.next().getPath(), this.dropInParams.getEnvironment()));
        }
        return kotlin.collections.u.A(kotlin.collections.u.q(arrayList, kotlin.collections.u.e(new i.TextItem(eg.l.f26457n))));
    }

    private final List<GiftCardPaymentMethodModel> z(List<OrderPaymentMethod> list) {
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(list, 10));
        for (OrderPaymentMethod orderPaymentMethod : list) {
            arrayList.add(new GiftCardPaymentMethodModel(orderPaymentMethod.getType(), orderPaymentMethod.getLastFour(), orderPaymentMethod.getAmount(), orderPaymentMethod.getTransactionLimit(), this.dropInParams.getShopperLocale(), this.dropInParams.getEnvironment()));
        }
        return arrayList;
    }

    public final void D() {
        df.o<?> oVar = this.componentState;
        if (oVar == null || oVar == null || !oVar.isValid()) {
            return;
        }
        this.eventsChannel.a(new w.RequestPaymentsCall(oVar));
    }

    public final void E(StoredPaymentMethod storedPaymentMethod, kg.u storedPaymentMethodModel) {
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        kotlin.jvm.internal.s.i(storedPaymentMethodModel, "storedPaymentMethodModel");
        df.o<?> oVar = this.componentState;
        if (oVar == null || !oVar.getIsInputValid()) {
            this.eventsChannel.a(new w.e(storedPaymentMethod));
            return;
        }
        h70.g<w> gVar = this.eventsChannel;
        String name = storedPaymentMethod.getName();
        if (name == null) {
            name = "";
        }
        gVar.a(new w.c(name, storedPaymentMethodModel));
    }

    public final void G(String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        List<kg.u> list = this.storedPaymentMethodsList;
        if (list != null) {
            kotlin.collections.u.K(list, new c(id2));
        }
        F();
    }

    @Override // df.l
    public void a(ActionComponentData actionComponentData) {
        kotlin.jvm.internal.s.i(actionComponentData, "actionComponentData");
        this.eventsChannel.a(new w.AdditionalDetails(actionComponentData));
    }

    @Override // df.l
    public void b(df.m componentError) {
        kotlin.jvm.internal.s.i(componentError, "componentError");
        this.eventsChannel.a(new w.ShowError(componentError));
    }

    @Override // df.l
    public void c(String str, sf.f fVar) {
        l.a.a(this, str, fVar);
    }

    @Override // df.k
    public void g(boolean isAvailable, PaymentMethod paymentMethod) {
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = x.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "onAvailabilityResult - " + paymentMethod.getType() + ": " + isAvailable, null);
        }
        this.paymentMethodsAvailabilityMap.put(paymentMethod, Boolean.valueOf(isAvailable));
        t();
    }

    @Override // df.l
    public void j(df.o<?> state) {
        kotlin.jvm.internal.s.i(state, "state");
        this.componentState = state;
    }

    @Override // df.l
    public void p(df.o<?> state) {
        kotlin.jvm.internal.s.i(state, "state");
    }

    public final i70.g<w> u() {
        return this.eventsFlow;
    }

    public final PaymentMethod v(PaymentMethodModel paymentMethodModel) {
        kotlin.jvm.internal.s.i(paymentMethodModel, "paymentMethodModel");
        return this.paymentMethods.get(paymentMethodModel.getIndex());
    }

    public final p0<List<kg.m>> w() {
        return this.paymentMethodsFlow;
    }
}
