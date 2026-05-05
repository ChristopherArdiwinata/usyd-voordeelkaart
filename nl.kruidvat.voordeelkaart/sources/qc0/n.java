package qc0;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import l30.j0;
import qc0.o;

/* JADX INFO: compiled from: MaintenanceScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aC\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lo4/m;", "modifier", "Lqc0/q;", "uiState", "Lkotlin/Function0;", "Ll30/j0;", "onRetry", "Lkotlin/Function1;", "", "onOpenUrl", "b", "(Lo4/m;Lqc0/q;Lz30/a;Lz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {
    public static final void b(o4.m mVar, final MaintenanceUiState uiState, final z30.a<j0> onRetry, final z30.l<? super String, j0> onOpenUrl, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final o4.m mVar2;
        kotlin.jvm.internal.s.i(uiState, "uiState");
        kotlin.jvm.internal.s.i(onRetry, "onRetry");
        kotlin.jvm.internal.s.i(onOpenUrl, "onOpenUrl");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(285243662);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(uiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onRetry) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenUrl) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar;
            if (C3804c0.m()) {
                C3804c0.q(285243662, i13, -1, "nl.kruidvat.customer.app.ui.maintenance.MaintenanceScreen (MaintenanceScreen.kt:13)");
            }
            o maintenance = uiState.getMaintenance();
            if (maintenance instanceof o.b) {
                interfaceC3901qJ.Y(-758739415);
                int i15 = i13 >> 3;
                v.d(mVar3, onRetry, onOpenUrl, interfaceC3901qJ, (i13 & 14) | (i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i15 & 896), 0);
                interfaceC3901qJ.R();
            } else {
                if (!(maintenance instanceof o.BlackFriday)) {
                    interfaceC3901qJ.Y(-758742223);
                    interfaceC3901qJ.R();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3901qJ.Y(-758732588);
                f.e(mVar3, ((o.BlackFriday) maintenance).getParams(), onRetry, onOpenUrl, interfaceC3901qJ, i13 & 8078, 0);
                interfaceC3901qJ = interfaceC3901qJ;
                interfaceC3901qJ.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
        } else {
            interfaceC3901qJ.N();
            mVar2 = mVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: qc0.m
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return n.c(mVar2, uiState, onRetry, onOpenUrl, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(o4.m mVar, MaintenanceUiState maintenanceUiState, z30.a aVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        b(mVar, maintenanceUiState, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
