package ef;

import com.adyen.threeds2.R;
import ef.b;
import kotlin.Metadata;
import sf.b;

/* JADX INFO: compiled from: DefaultActionComponentEventHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lef/n;", "Lef/c;", "<init>", "()V", "Lef/b;", "event", "Ldf/a;", "actionComponentCallback", "Ll30/j0;", "a", "(Lef/b;Ldf/a;)V", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n implements c {
    @Override // ef.c
    public void a(b event, df.a actionComponentCallback) {
        kotlin.jvm.internal.s.i(event, "event");
        kotlin.jvm.internal.s.i(actionComponentCallback, "actionComponentCallback");
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = n.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "Event received " + event, null);
        }
        if (event instanceof b.a) {
            actionComponentCallback.a(((b.a) event).getData());
            return;
        }
        if (event instanceof b.C0375b) {
            actionComponentCallback.b(((b.C0375b) event).getError());
        } else if (event instanceof b.c) {
            b.c cVar = (b.c) event;
            actionComponentCallback.c(cVar.getRequiredPermission(), cVar.getPermissionCallback());
        }
    }
}
