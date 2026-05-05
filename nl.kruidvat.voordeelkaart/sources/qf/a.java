package qf;

import com.adyen.checkout.components.core.paymentmethod.ConvenienceStoresJPPaymentMethod;
import com.adyen.threeds2.R;
import ef.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ConvenienceStoresJPComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB;\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lqf/a;", "Log/a;", "Lcom/adyen/checkout/components/core/paymentmethod/ConvenienceStoresJPPaymentMethod;", "Lqf/b;", "Lqg/c;", "delegate", "Ldd/c;", "genericActionDelegate", "Lbd/c;", "actionHandlingComponent", "Lef/l;", "componentEventHandler", "<init>", "(Lqg/c;Ldd/c;Lbd/c;Lef/l;)V", "g", "a", "convenience-stores-jp_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends og.a<ConvenienceStoresJPPaymentMethod, ConvenienceStoresJPComponentState> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final rf.a f63104h = new rf.a(null, null, 3, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final List<String> f63105i = u.e(ConvenienceStoresJPPaymentMethod.PAYMENT_METHOD_TYPE);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(qg.c<ConvenienceStoresJPPaymentMethod, ConvenienceStoresJPComponentState> delegate, dd.c genericActionDelegate, bd.c actionHandlingComponent, l<ConvenienceStoresJPComponentState> componentEventHandler) {
        super(delegate, genericActionDelegate, actionHandlingComponent, componentEventHandler);
        s.i(delegate, "delegate");
        s.i(genericActionDelegate, "genericActionDelegate");
        s.i(actionHandlingComponent, "actionHandlingComponent");
        s.i(componentEventHandler, "componentEventHandler");
    }
}
