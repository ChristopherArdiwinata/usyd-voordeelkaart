package hd0;

import android.content.Context;
import com.adyen.checkout.components.core.paymentmethod.GiftCardPaymentMethod;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.order.payment.PaymentMode;
import com.ovolab.asw.consumer2.network.model.order.payment.PaymentModeList;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: PaymentModeUiMode.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\b\u0012\u0004\u0012\u00020\u000b0\u00072\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentModeList;", "Landroid/content/Context;", "context", "", "giftcardCartEnabled", "", "currentPaymentModeCode", "", "Lhd0/d;", "a", "(Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentModeList;Landroid/content/Context;ZLjava/lang/String;)Ljava/util/List;", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentMode;", "b", "(Ljava/util/List;Landroid/content/Context;ZLjava/lang/String;)Ljava/util/List;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(Integer.valueOf(((PaymentModeUiModel) t11).getPosition()), Integer.valueOf(((PaymentModeUiModel) t12).getPosition()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(Boolean.valueOf(!s.e(((PaymentModeUiModel) t12).getCode(), GiftCardPaymentMethod.PAYMENT_METHOD_TYPE)), Boolean.valueOf(!s.e(((PaymentModeUiModel) t11).getCode(), GiftCardPaymentMethod.PAYMENT_METHOD_TYPE)));
        }
    }

    public static final List<PaymentModeUiModel> a(PaymentModeList paymentModeList, Context context, boolean z11, String str) {
        s.i(paymentModeList, "<this>");
        s.i(context, "context");
        List<PaymentMode> paymentModes = paymentModeList.getPaymentModes();
        if (paymentModes != null) {
            return b(paymentModes, context, z11, str);
        }
        return null;
    }

    public static final List<PaymentModeUiModel> b(List<PaymentMode> list, Context context, boolean z11, String str) {
        List list2;
        int iIntValue;
        s.i(list, "<this>");
        Context context2 = context;
        s.i(context2, "context");
        ArrayList arrayList = new ArrayList();
        for (PaymentMode paymentMode : list) {
            List list3 = (List) KVApp.INSTANCE.get().E(aa0.a.PaymentSupportedMethods);
            PaymentModeUiModel paymentModeUiModel = null;
            paymentModeUiModel = null;
            paymentModeUiModel = null;
            paymentModeUiModel = null;
            if (list3 != null && !s.e(paymentMode.getCode(), "payWithPoints") && list3.contains(paymentMode.getCode()) && (z11 || !s.e(paymentMode.getCode(), GiftCardPaymentMethod.PAYMENT_METHOD_TYPE))) {
                String code = paymentMode.getCode();
                String name = paymentMode.getName();
                List listE = s.e(paymentMode.getCode(), GiftCardPaymentMethod.PAYMENT_METHOD_TYPE) ? u.e(Integer.valueOf(nl.kruidvat.voordeelkaart.R.drawable.ic_giftcard)) : u.n();
                boolean zE = true ^ s.e(paymentMode.getCode(), GiftCardPaymentMethod.PAYMENT_METHOD_TYPE);
                ImageResource logo = paymentMode.getLogo();
                String url = logo != null ? logo.getUrl() : null;
                Integer position = paymentMode.getPosition();
                if (position != null) {
                    list2 = listE;
                    iIntValue = position.intValue();
                } else {
                    list2 = listE;
                    iIntValue = 0;
                }
                paymentModeUiModel = new PaymentModeUiModel(context2, code, name, list2, url, false, zE, iIntValue, 32, null);
            }
            if (paymentModeUiModel != null) {
                arrayList.add(paymentModeUiModel);
            }
            context2 = context;
        }
        List listY0 = u.Y0(u.Y0(arrayList, new a()), new b());
        ArrayList arrayList2 = new ArrayList(u.y(listY0, 10));
        int i11 = 0;
        for (Object obj : listY0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                u.x();
            }
            PaymentModeUiModel paymentModeUiModel2 = (PaymentModeUiModel) obj;
            arrayList2.add(PaymentModeUiModel.b(paymentModeUiModel2, null, null, null, null, null, str != null ? s.e(paymentModeUiModel2.getCode(), str) : i11 == 0, false, 0, 223, null));
            i11 = i12;
        }
        return arrayList2;
    }
}
