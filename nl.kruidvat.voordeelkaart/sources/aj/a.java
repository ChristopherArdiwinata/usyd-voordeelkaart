package aj;

import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.paymentmethod.OnlineBankingJPPaymentMethod;
import com.adyen.threeds2.R;
import df.i;
import ef.l;
import ff.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import of.DropInOverrideParams;
import zi.OnlineBankingJPComponentState;
import zi.c;
import zi.d;

/* JADX INFO: compiled from: OnlineBankingJPComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0011\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012JA\u0010\u001b\u001a\u00020\u00022\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010\u00032\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0016¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Laj/a;", "Lpg/a;", "Lzi/a;", "Lzi/c;", "Lcom/adyen/checkout/components/core/paymentmethod/OnlineBankingJPPaymentMethod;", "Lzi/b;", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "<init>", "(Lof/k;Lff/b;)V", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "data", "", "isInputValid", "isReady", "p", "(Lcom/adyen/checkout/components/core/PaymentComponentData;ZZ)Lzi/b;", "Lqg/c;", "delegate", "Ldd/c;", "genericActionDelegate", "Lbd/c;", "actionHandlingComponent", "Lef/l;", "componentEventHandler", "o", "(Lqg/c;Ldd/c;Lbd/c;Lef/l;)Lzi/a;", "q", "()Lcom/adyen/checkout/components/core/paymentmethod/OnlineBankingJPPaymentMethod;", "Ldf/i;", "checkoutConfiguration", "r", "(Ldf/i;)Lzi/c;", "", "", "m", "()Ljava/util/List;", "online-banking-jp_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends pg.a<zi.a, c, OnlineBankingJPPaymentMethod, OnlineBankingJPComponentState> {
    public /* synthetic */ a(DropInOverrideParams dropInOverrideParams, b bVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : dropInOverrideParams, (i11 & 2) != 0 ? null : bVar);
    }

    @Override // pg.a
    public List<String> m() {
        return zi.a.f93418i;
    }

    @Override // pg.a
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public zi.a g(qg.c<OnlineBankingJPPaymentMethod, OnlineBankingJPComponentState> delegate, dd.c genericActionDelegate, bd.c actionHandlingComponent, l<OnlineBankingJPComponentState> componentEventHandler) {
        s.i(delegate, "delegate");
        s.i(genericActionDelegate, "genericActionDelegate");
        s.i(actionHandlingComponent, "actionHandlingComponent");
        s.i(componentEventHandler, "componentEventHandler");
        return new zi.a(delegate, genericActionDelegate, actionHandlingComponent, componentEventHandler);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // pg.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public OnlineBankingJPComponentState h(PaymentComponentData<OnlineBankingJPPaymentMethod> data, boolean isInputValid, boolean isReady) {
        s.i(data, "data");
        return new OnlineBankingJPComponentState(data, isInputValid, isReady);
    }

    @Override // pg.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public OnlineBankingJPPaymentMethod i() {
        return new OnlineBankingJPPaymentMethod(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // pg.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public c l(i checkoutConfiguration) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        return d.a(checkoutConfiguration);
    }

    public a(DropInOverrideParams dropInOverrideParams, b bVar) {
        super(zi.a.class, dropInOverrideParams, bVar, null, 8, null);
    }
}
