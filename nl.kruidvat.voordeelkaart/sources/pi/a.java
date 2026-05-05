package pi;

import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.paymentmethod.MolpayPaymentMethod;
import com.adyen.threeds2.R;
import df.i;
import ef.l;
import ff.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import of.DropInOverrideParams;
import oi.MolpayComponentState;
import oi.c;
import oi.d;

/* JADX INFO: compiled from: MolpayComponentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJA\u0010\u0014\u001a\u00020\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010\u00032\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lpi/a;", "Lwh/a;", "Loi/a;", "Loi/c;", "Lcom/adyen/checkout/components/core/paymentmethod/MolpayPaymentMethod;", "Loi/b;", "Lof/k;", "dropInOverrideParams", "Lff/b;", "analyticsManager", "<init>", "(Lof/k;Lff/b;)V", "Lxh/c;", "delegate", "Ldd/c;", "genericActionDelegate", "Lbd/c;", "actionHandlingComponent", "Lef/l;", "componentEventHandler", "r", "(Lxh/c;Ldd/c;Lbd/c;Lef/l;)Loi/a;", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "data", "", "isInputValid", "isReady", "s", "(Lcom/adyen/checkout/components/core/PaymentComponentData;ZZ)Loi/b;", "t", "()Lcom/adyen/checkout/components/core/paymentmethod/MolpayPaymentMethod;", "", "", "p", "()Ljava/util/List;", "Ldf/i;", "checkoutConfiguration", "u", "(Ldf/i;)Loi/c;", "molpay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends wh.a<oi.a, c, MolpayPaymentMethod, MolpayComponentState> {
    public /* synthetic */ a(DropInOverrideParams dropInOverrideParams, b bVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : dropInOverrideParams, (i11 & 2) != 0 ? null : bVar);
    }

    @Override // wh.a
    protected List<String> p() {
        return oi.a.f58106i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // wh.a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public oi.a i(xh.c<MolpayPaymentMethod, MolpayComponentState> delegate, dd.c genericActionDelegate, bd.c actionHandlingComponent, l<MolpayComponentState> componentEventHandler) {
        s.i(delegate, "delegate");
        s.i(genericActionDelegate, "genericActionDelegate");
        s.i(actionHandlingComponent, "actionHandlingComponent");
        s.i(componentEventHandler, "componentEventHandler");
        return new oi.a(delegate, genericActionDelegate, actionHandlingComponent, componentEventHandler);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // wh.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public MolpayComponentState j(PaymentComponentData<MolpayPaymentMethod> data, boolean isInputValid, boolean isReady) {
        s.i(data, "data");
        return new MolpayComponentState(data, isInputValid, isReady);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // wh.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public MolpayPaymentMethod l() {
        return new MolpayPaymentMethod(null, null, null, null, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // wh.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public c o(i checkoutConfiguration) {
        s.i(checkoutConfiguration, "checkoutConfiguration");
        return d.a(checkoutConfiguration);
    }

    public a(DropInOverrideParams dropInOverrideParams, b bVar) {
        super(oi.a.class, dropInOverrideParams, bVar, false, null, 24, null);
    }
}
