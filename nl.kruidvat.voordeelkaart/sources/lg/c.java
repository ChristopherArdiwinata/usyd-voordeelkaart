package lg;

import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.threeds2.R;
import df.p;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: StoredUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "", "isRemovingEnabled", "Lcom/adyen/checkout/core/Environment;", "environment", "Lkg/u;", "b", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;ZLcom/adyen/checkout/core/Environment;)Lkg/u;", "a", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)Z", "drop-in_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final boolean a(StoredPaymentMethod storedPaymentMethod) {
        String id2;
        s.i(storedPaymentMethod, "<this>");
        String type = storedPaymentMethod.getType();
        return (type == null || type.length() == 0 || (id2 = storedPaymentMethod.getId()) == null || id2.length() == 0 || !u.h0(p.f24081a.a(), storedPaymentMethod.getType()) || !storedPaymentMethod.isEcommerce()) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kg.u b(com.adyen.checkout.components.core.StoredPaymentMethod r11, boolean r12, com.adyen.checkout.core.Environment r13) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lg.c.b(com.adyen.checkout.components.core.StoredPaymentMethod, boolean, com.adyen.checkout.core.Environment):kg.u");
    }
}
