package jg;

import com.adyen.threeds2.R;
import java.util.Map;
import kg.DropInParams;
import kotlin.Metadata;
import kotlin.collections.r0;

/* JADX INFO: compiled from: DropInConfigDataGenerator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ljg/q;", "", "<init>", "()V", "Lkg/d;", "configuration", "", "", "a", "(Lkg/d;)Ljava/util/Map;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {
    public final Map<String, String> a(DropInParams configuration) {
        kotlin.jvm.internal.s.i(configuration, "configuration");
        return r0.l(l30.z.a("skipPaymentMethodList", String.valueOf(configuration.getSkipListWhenSinglePaymentMethod())), l30.z.a("openFirstStoredPaymentMethod", String.valueOf(configuration.getShowPreselectedStoredPaymentMethod())), l30.z.a("isRemovingStoredPaymentMethodsEnabled", String.valueOf(configuration.getIsRemovingStoredPaymentMethodsEnabled())));
    }
}
