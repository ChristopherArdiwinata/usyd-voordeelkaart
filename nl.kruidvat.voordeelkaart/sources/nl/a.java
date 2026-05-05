package nl;

import com.adyen.checkout.ui.core.internal.data.model.AddressItem;
import com.adyen.threeds2.R;
import f70.o0;
import i70.g;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: AddressRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lnl/a;", "", "Ljava/util/Locale;", "shopperLocale", "", "countryCode", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "d", "(Ljava/util/Locale;Ljava/lang/String;Lf70/o0;)V", "a", "(Ljava/util/Locale;Lf70/o0;)V", "Li70/g;", "", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "c", "()Li70/g;", "statesFlow", "b", "countriesFlow", "ui-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface a {
    void a(Locale shopperLocale, o0 coroutineScope);

    g<List<AddressItem>> b();

    g<List<AddressItem>> c();

    void d(Locale shopperLocale, String countryCode, o0 coroutineScope);
}
