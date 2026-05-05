package nl.kruidvat.customer.utils;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import v2.z0;

/* JADX INFO: compiled from: ComposeScrollUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lv2/z0;", "lazyListState", "Lnl/kruidvat/customer/utils/r;", "a", "(Lv2/z0;Lz3/q;I)Lnl/kruidvat/customer/utils/r;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    public static final r a(z0 lazyListState, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(lazyListState, "lazyListState");
        if (C3804c0.m()) {
            C3804c0.q(-727315829, i11, -1, "nl.kruidvat.customer.utils.rememberDirectionalLazyListState (ComposeScrollUtils.kt:17)");
        }
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new r(lazyListState);
            interfaceC3901q.w(objE);
        }
        r rVar = (r) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return rVar;
    }
}
