package kotlin;

import cd0.k;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import nl.kruidvat.customer.app.ui.common.OfflineScreenType;
import nl.kruidvat.customer.utils.ConnectionUiState;
import o4.m;
import z30.p;

/* JADX INFO: renamed from: tb0.u9, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: KVOfflineModeScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001ag\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000f²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", "onlineContent", "offlineContent", "offlineModalContent", "onOfflineModalDismiss", "onOfflineModalRetry", "Lnl/kruidvat/customer/app/ui/common/OfflineScreenType;", "type", "i", "(Lz30/p;Lz30/p;Lz30/p;Lz30/a;Lz30/a;Lnl/kruidvat/customer/app/ui/common/OfflineScreenType;Lz3/q;II)V", "Lnl/kruidvat/customer/utils/m;", "connectionState", "", "showBottomSheet", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3169u9 {

    /* JADX INFO: renamed from: tb0.u9$a */
    /* JADX INFO: compiled from: KVOfflineModeScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73007a;

        static {
            int[] iArr = new int[OfflineScreenType.values().length];
            try {
                iArr[OfflineScreenType.MODAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfflineScreenType.FULL_SCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f73007a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r34, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r35, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r36, z30.a<l30.j0> r37, z30.a<l30.j0> r38, nl.kruidvat.customer.app.ui.common.OfflineScreenType r39, kotlin.InterfaceC3901q r40, final int r41, final int r42) {
        /*
            Method dump skipped, instruction units count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3169u9.i(z30.p, z30.p, z30.p, z30.a, z30.a, nl.kruidvat.customer.app.ui.common.OfflineScreenType, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(p pVar, p pVar2, p pVar3, z30.a aVar, z30.a aVar2, OfflineScreenType offlineScreenType, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(pVar, pVar2, pVar3, aVar, aVar2, offlineScreenType, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(p pVar, p pVar2, p pVar3, z30.a aVar, z30.a aVar2, OfflineScreenType offlineScreenType, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(pVar, pVar2, pVar3, aVar, aVar2, offlineScreenType, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    private static final ConnectionUiState o(InterfaceC3928t5<ConnectionUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final boolean p(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void q(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        q(interfaceC3848i2, false);
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(p pVar, z30.a aVar, final InterfaceC3848i2 interfaceC3848i2, m modifier, z30.a aVar2, InterfaceC3901q interfaceC3901q, int i11) {
        j0 j0Var;
        InterfaceC3901q interfaceC3901q2;
        s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(modifier) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 131) != 130, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2088730986, i11, -1, "nl.kruidvat.customer.app.ui.common.KVOfflineModeScreen.<anonymous> (KVOfflineModeScreen.kt:70)");
            }
            if (pVar == null) {
                interfaceC3901q.Y(101446243);
                interfaceC3901q.R();
                j0Var = null;
            } else {
                interfaceC3901q.Y(-1520748194);
                pVar.invoke(interfaceC3901q, 0);
                interfaceC3901q.R();
                j0Var = j0.f45804a;
            }
            if (j0Var == null) {
                interfaceC3901q.Y(-1520747512);
                Object objE = interfaceC3901q.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: tb0.t9
                        @Override // z30.a
                        public final Object invoke() {
                            return C3169u9.t(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                interfaceC3901q2 = interfaceC3901q;
                k.u(modifier, aVar, (z30.a) objE, interfaceC3901q2, (i11 & 14) | 384, 0);
            } else {
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.Y(-1520748535);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(InterfaceC3848i2 interfaceC3848i2) {
        q(interfaceC3848i2, false);
        return j0.f45804a;
    }
}
