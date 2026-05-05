package eg;

import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.core.exception.MethodNotImplementedException;
import com.adyen.threeds2.R;
import df.LookupAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ne.BinLookupData;

/* JADX INFO: compiled from: BaseDropInServiceContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Leg/b;", "", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b {

    /* JADX INFO: compiled from: BaseDropInServiceContract.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static boolean a(b bVar, LookupAddress lookupAddress) {
            s.i(lookupAddress, "lookupAddress");
            return false;
        }

        public static void b(b bVar, String query) {
            s.i(query, "query");
            throw new MethodNotImplementedException("Method onAddressLookupQueryChanged is not implemented", null, 2, null);
        }

        public static void c(b bVar, List<BinLookupData> data) {
            s.i(data, "data");
        }

        public static void d(b bVar, String binValue) {
            s.i(binValue, "binValue");
        }

        public static void f(b bVar, StoredPaymentMethod storedPaymentMethod) {
            s.i(storedPaymentMethod, "storedPaymentMethod");
            throw new MethodNotImplementedException("Method onRemoveStoredPaymentMethod is not implemented", null, 2, null);
        }

        public static void e(b bVar) {
        }
    }
}
