package ig;

import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.threeds2.R;
import df.LookupAddress;
import df.o;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import ne.BinLookupData;
import z30.l;

/* JADX INFO: compiled from: BaseDropInServiceInterfaces.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J$\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\u00042\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\u00042\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH&¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H&¢\u0006\u0004\b\u001d\u0010\u0012J\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\u00020\u00042\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H&¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u001eH&¢\u0006\u0004\b(\u0010!J\u0017\u0010+\u001a\u00020\u00152\u0006\u0010*\u001a\u00020)H&¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lig/b;", "", "Lkotlin/Function1;", "Leg/c;", "Ll30/j0;", "callback", "a", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldf/o;", "paymentComponentState", "i", "(Ldf/o;)V", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "j", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "m", "g", "()V", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "", "isDropInCancelledByUser", "h", "(Lcom/adyen/checkout/components/core/OrderRequest;Z)V", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "k", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)V", "e", "", "binValue", "f", "(Ljava/lang/String;)V", "", "Lne/b;", "data", "b", "(Ljava/util/List;)V", "query", "l", "Ldf/n;", "lookupAddress", "c", "(Ldf/n;)Z", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b {
    Object a(l<? super eg.c, j0> lVar, Continuation<? super j0> continuation);

    void b(List<BinLookupData> data);

    boolean c(LookupAddress lookupAddress);

    void e();

    void f(String binValue);

    void g();

    void h(OrderRequest order, boolean isDropInCancelledByUser);

    void i(o<?> paymentComponentState);

    void j(ActionComponentData actionComponentData);

    void k(StoredPaymentMethod storedPaymentMethod);

    void l(String query);

    void m(o<?> paymentComponentState);
}
