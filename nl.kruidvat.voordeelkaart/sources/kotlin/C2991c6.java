package kotlin;

import b6.FontWeight;
import ce0.c;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import h4.m;
import i6.j;
import kotlin.C3423nc;
import kotlin.C3471r0;
import kotlin.C3543w0;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.x;
import t2.t3;
import t2.x3;
import x5.TextStyle;
import z30.a;
import z30.q;

/* JADX INFO: renamed from: tb0.c6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVGenericSingleButtonDialog.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a]\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lo4/m;", "modifier", "", OTUXParamsKeys.OT_UX_TITLE, "content", "buttonText", "Lv4/r1;", OTUXParamsKeys.OT_UX_TEXT_COLOR, "buttonTextColor", "containerColor", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "f", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2991c6 {
    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(o4.m r28, final java.lang.String r29, final java.lang.String r30, final java.lang.String r31, long r32, long r34, long r36, final z30.a<l30.j0> r38, kotlin.InterfaceC3901q r39, final int r40, final int r41) {
        /*
            Method dump skipped, instruction units count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2991c6.f(o4.m, java.lang.String, java.lang.String, java.lang.String, long, long, long, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(a aVar, long j11, final long j12, final String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1789052859, i11, -1, "nl.kruidvat.customer.app.ui.common.KVGenericSingleButtonDialog.<anonymous> (KVGenericSingleButtonDialog.kt:58)");
            }
            C3543w0.d(aVar, null, false, null, C3471r0.f79157a.b(j11, 0L, 0L, 0L, interfaceC3901q, C3471r0.f79174r << 12, 14), null, null, null, null, m.e(-716978741, true, new q() { // from class: tb0.b6
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C2991c6.h(j12, str, (t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 805306368, 494);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(long j11, String str, t3 Button, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(Button, "$this$Button");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-716978741, i11, -1, "nl.kruidvat.customer.app.ui.common.KVGenericSingleButtonDialog.<anonymous>.<anonymous> (KVGenericSingleButtonDialog.kt:64)");
            }
            C3423nc.o(str, x3.h(o4.m.INSTANCE, 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j11, x.g(21), FontWeight.INSTANCE.h(), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, j.INSTANCE.a(), 0, x.g(24), null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 48, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(String str, long j11, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1935553847, i11, -1, "nl.kruidvat.customer.app.ui.common.KVGenericSingleButtonDialog.<anonymous> (KVGenericSingleButtonDialog.kt:36)");
            }
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j11, x.g(21), new FontWeight(700), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(String str, long j11, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(898437270, i11, -1, "nl.kruidvat.customer.app.ui.common.KVGenericSingleButtonDialog.<anonymous> (KVGenericSingleButtonDialog.kt:47)");
            }
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j11, x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(o4.m mVar, String str, String str2, String str3, long j11, long j12, long j13, a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, str, str2, str3, j11, j12, j13, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
