package gf;

import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: AnalyticsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lgf/a;", "", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lff/a;", "event", "Ll30/j0;", "a", "(Lff/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface a {
    Object a(ff.a aVar, Continuation<? super j0> continuation);

    Object b(Continuation<? super String> continuation);

    Object c(String str, Continuation<? super j0> continuation);
}
