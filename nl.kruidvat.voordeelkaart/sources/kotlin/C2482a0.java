package kotlin;

import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import kotlin.C2387e0;
import kotlin.InterfaceC2451u0;
import kotlin.Metadata;

/* JADX INFO: renamed from: o6.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Measurer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Ll5/u0;", "", "a", "(Ll5/u0;)Ljava/lang/String;", "anyOrNullId", "constraintlayout-compose_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2482a0 {
    public static final String a(InterfaceC2451u0 interfaceC2451u0) {
        String string;
        Object objA = C2387e0.a(interfaceC2451u0);
        if (objA == null) {
            objA = C2499m.a(interfaceC2451u0);
        }
        return (objA == null || (string = objA.toString()) == null) ? Address.ADDRESS_NULL_PLACEHOLDER : string;
    }
}
