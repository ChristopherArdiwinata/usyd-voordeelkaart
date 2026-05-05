package ef;

import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.threeds2.R;
import df.o;
import ef.s;
import f70.o0;
import kotlin.Metadata;
import sf.b;

/* JADX INFO: compiled from: DefaultComponentEventHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J%\u0010\u0010\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lef/o;", "Ldf/o;", "T", "Lef/l;", "<init>", "()V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "q", "(Lf70/o0;)V", "f", "Lef/s;", "event", "Lef/g;", "componentCallback", "r", "(Lef/s;Lef/g;)V", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o<T extends df.o<?>> implements l<T> {
    @Override // ef.l
    public void q(o0 coroutineScope) {
        kotlin.jvm.internal.s.i(coroutineScope, "coroutineScope");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ef.l
    public void r(s<T> event, g componentCallback) {
        kotlin.jvm.internal.s.i(event, "event");
        kotlin.jvm.internal.s.i(componentCallback, "componentCallback");
        df.l lVar = componentCallback instanceof df.l ? (df.l) componentCallback : 0;
        if (lVar == 0) {
            throw new CheckoutException("Callback must be type of " + df.l.class.getCanonicalName(), null, 2, null);
        }
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = o.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "Event received " + event, null);
        }
        if (event instanceof s.a) {
            lVar.a(((s.a) event).getData());
            return;
        }
        if (event instanceof s.b) {
            lVar.b(((s.b) event).getError());
            return;
        }
        if (event instanceof s.d) {
            lVar.j(((s.d) event).a());
            return;
        }
        if (event instanceof s.e) {
            lVar.p(((s.e) event).a());
        } else if (event instanceof s.c) {
            s.c cVar = (s.c) event;
            lVar.c(cVar.getRequiredPermission(), cVar.getPermissionCallback());
        }
    }

    @Override // ef.l
    public void f() {
    }
}
