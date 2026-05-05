package vl;

import com.adyen.checkout.components.core.AppData;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import wl.b;

/* JADX INFO: compiled from: AppDataUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "Lcom/adyen/checkout/components/core/AppData;", "Lcom/adyen/checkout/core/Environment;", "environment", "", "selectedAppId", "Lwl/b$b;", "a", "(Ljava/util/List;Lcom/adyen/checkout/core/Environment;Ljava/lang/String;)Ljava/util/List;", "upi_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final List<b.PaymentApp> a(List<AppData> list, Environment environment, String str) {
        s.i(list, "<this>");
        s.i(environment, "environment");
        ArrayList arrayList = new ArrayList();
        for (AppData appData : list) {
            String id2 = appData.getId();
            String name = appData.getName();
            b.PaymentApp paymentApp = (id2 == null || id2.length() == 0 || name == null || name.length() == 0) ? null : new b.PaymentApp(id2, name, environment, s.e(str, id2));
            if (paymentApp != null) {
                arrayList.add(paymentApp);
            }
        }
        return arrayList;
    }
}
