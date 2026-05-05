package ej;

import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.paymentmethod.OnlineBankingSKPaymentMethod;
import com.adyen.threeds2.R;
import df.i;
import dj.OnlineBankingSKComponentState;
import dj.c;
import dj.d;
import ef.l;
import ff.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import of.DropInOverrideParams;

/* JADX INFO: compiled from: OnlineBankingSKComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0019\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010#\u001a\u00020\u00022\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050!H\u0014¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010\u00032\u0006\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lej/a;", "Lti/a;", "Ldj/a;", "Ldj/c;", "Lcom/adyen/checkout/components/core/paymentmethod/OnlineBankingSKPaymentMethod;", "Ldj/b;", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "<init>", "(Lof/k;Lff/b;)V", "r", "()Lcom/adyen/checkout/components/core/paymentmethod/OnlineBankingSKPaymentMethod;", "", "", "m", "()Ljava/util/List;", "n", "()Ljava/lang/String;", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "data", "", "isInputValid", "isReady", "q", "(Lcom/adyen/checkout/components/core/PaymentComponentData;ZZ)Ldj/b;", "Lui/c;", "delegate", "Ldd/c;", "genericActionDelegate", "Lbd/c;", "actionHandlingComponent", "Lef/l;", "componentEventHandler", "p", "(Lui/c;Ldd/c;Lbd/c;Lef/l;)Ldj/a;", "Ldf/i;", "checkoutConfiguration", "s", "(Ldf/i;)Ldj/c;", "online-banking-sk_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends ti.a<dj.a, c, OnlineBankingSKPaymentMethod, OnlineBankingSKComponentState> {
    public /* synthetic */ a(DropInOverrideParams dropInOverrideParams, b bVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : dropInOverrideParams, (i11 & 2) != 0 ? null : bVar);
    }

    @Override // ti.a
    protected List<String> m() {
        return dj.a.f24336h;
    }

    @Override // ti.a
    protected String n() {
        return "https://static.payu.com/sites/terms/files/payu_privacy_policy_sk.pdf";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ti.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public dj.a g(ui.c<OnlineBankingSKPaymentMethod, OnlineBankingSKComponentState> delegate, dd.c genericActionDelegate, bd.c actionHandlingComponent, l<OnlineBankingSKComponentState> componentEventHandler) {
        s.i(delegate, "delegate");
        s.i(genericActionDelegate, "genericActionDelegate");
        s.i(actionHandlingComponent, "actionHandlingComponent");
        s.i(componentEventHandler, "componentEventHandler");
        return new dj.a(delegate, genericActionDelegate, actionHandlingComponent, componentEventHandler);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ti.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public OnlineBankingSKComponentState h(PaymentComponentData<OnlineBankingSKPaymentMethod> data, boolean isInputValid, boolean isReady) {
        s.i(data, "data");
        return new OnlineBankingSKComponentState(data, isInputValid, isReady);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ti.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public OnlineBankingSKPaymentMethod i() {
        return new OnlineBankingSKPaymentMethod(null, null, null, null, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ti.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public c l(i checkoutConfiguration) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        return d.a(checkoutConfiguration);
    }

    public a(DropInOverrideParams dropInOverrideParams, b bVar) {
        super(dj.a.class, dropInOverrideParams, bVar, null, 8, null);
    }
}
