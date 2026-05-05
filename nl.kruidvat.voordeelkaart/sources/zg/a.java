package zg;

import com.adyen.checkout.components.core.paymentmethod.GiftCardPaymentMethod;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.giftcard.GiftCardException;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import ef.g;
import ef.l;
import ef.s;
import f70.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import sf.b;
import x60.r;
import xg.GiftCardComponentState;
import xg.a;
import xg.c;

/* JADX INFO: compiled from: GiftCardComponentEventHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J%\u0010\u000f\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lzg/a;", "Lef/l;", "Lxg/d;", "<init>", "()V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "q", "(Lf70/o0;)V", "f", "Lef/s;", "event", "Lef/g;", "componentCallback", "r", "(Lef/s;Lef/g;)V", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements l<GiftCardComponentState> {
    @Override // ef.l
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
    }

    @Override // ef.l
    public void r(ef.s<GiftCardComponentState> event, g componentCallback) {
        s.i(event, "event");
        s.i(componentCallback, "componentCallback");
        j0 j0Var = null;
        c cVar = componentCallback instanceof c ? (c) componentCallback : null;
        if (cVar == null) {
            throw new CheckoutException("Callback must be type of " + c.class.getCanonicalName(), null, 2, null);
        }
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "Event received " + event, null);
        }
        if (event instanceof s.a) {
            cVar.a(((s.a) event).getData());
            return;
        }
        if (event instanceof s.b) {
            cVar.b(((s.b) event).getError());
            return;
        }
        if (event instanceof s.d) {
            cVar.j(((s.d) event).a());
            return;
        }
        if (event instanceof s.c) {
            s.c cVar2 = (s.c) event;
            cVar.c(cVar2.getRequiredPermission(), cVar2.getPermissionCallback());
            return;
        }
        if (event instanceof s.e) {
            s.e eVar = (s.e) event;
            xg.a giftCardAction = ((GiftCardComponentState) eVar.a()).getGiftCardAction();
            if (giftCardAction instanceof a.C1286a) {
                if (((GiftCardPaymentMethod) ((GiftCardComponentState) eVar.a()).getData().getPaymentMethod()) != null) {
                    cVar.r(eVar.a());
                    j0Var = j0.f45804a;
                }
                if (j0Var == null) {
                    throw new GiftCardException("onBalanceCheck cannot be performed due to payment method being null.");
                }
                return;
            }
            if (giftCardAction instanceof a.d) {
                cVar.p(eVar.a());
                return;
            }
            if (giftCardAction instanceof a.b) {
                cVar.q();
                return;
            }
            if (giftCardAction instanceof a.c) {
                sf.a aVar2 = sf.a.DEBUG;
                if (companion.a().b(aVar2)) {
                    String name2 = a.class.getName();
                    kotlin.jvm.internal.s.f(name2);
                    String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
                    if (strC12.length() != 0) {
                        name2 = r.I0(strC12, "Kt");
                    }
                    companion.a().a(aVar2, "CO." + name2, "No action to be taken.", null);
                }
            }
        }
    }

    @Override // ef.l
    public void f() {
    }
}
