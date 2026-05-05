package jg;

import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.PaymentMethodsApiResponse;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kg.DropInPaymentMethodInformation;
import kotlin.Metadata;

/* JADX INFO: compiled from: DropInViewModelFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljg/r;", "", "", "Lkg/f;", "paymentMethodInformationMap", "Ll30/j0;", "a", "(Ljg/r;Ljava/util/Map;)V", "drop-in_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {
    public static final void a(r rVar, Map<String, DropInPaymentMethodInformation> paymentMethodInformationMap) {
        List<PaymentMethod> paymentMethods;
        kotlin.jvm.internal.s.i(rVar, "<this>");
        kotlin.jvm.internal.s.i(paymentMethodInformationMap, "paymentMethodInformationMap");
        for (Map.Entry<String, DropInPaymentMethodInformation> entry : paymentMethodInformationMap.entrySet()) {
            String key = entry.getKey();
            DropInPaymentMethodInformation value = entry.getValue();
            PaymentMethodsApiResponse paymentMethodsApiResponseE = rVar.e();
            if (paymentMethodsApiResponseE != null && (paymentMethods = paymentMethodsApiResponseE.getPaymentMethods()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : paymentMethods) {
                    if (kotlin.jvm.internal.s.e(((PaymentMethod) obj).getType(), key)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    kg.g.a((PaymentMethod) it.next(), value);
                }
            }
        }
    }
}
