package kotlin;

import ce0.a;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import o4.m;
import s5.f;
import v4.r1;
import z30.p;

/* JADX INFO: renamed from: tb0.f7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVLabel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aE\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lo4/m;", "modifier", "", "text", "Lv4/r1;", OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, OTUXParamsKeys.OT_UX_BORDER_COLOR, "", "maxLines", "Ll30/j0;", "d", "(Lo4/m;Ljava/lang/String;JJLv4/r1;ILz3/q;II)V", "f", "(Lo4/m;Lz3/q;II)V", "h", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3022f7 {
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(o4.m r44, final java.lang.String r45, final long r46, final long r48, final v4.r1 r50, int r51, kotlin.InterfaceC3901q r52, final int r53, final int r54) {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3022f7.d(o4.m, java.lang.String, long, long, v4.r1, int, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(m mVar, String str, long j11, long j12, r1 r1Var, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        d(mVar, str, j11, j12, r1Var, i11, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    public static final void f(final m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1741457910);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if (interfaceC3901qJ.q((i13 & 3) != 2, i13 & 1)) {
            if (i14 != 0) {
                mVar = m.INSTANCE;
            }
            m mVar2 = mVar;
            if (C3804c0.m()) {
                C3804c0.q(1741457910, i13, -1, "nl.kruidvat.customer.app.ui.common.KVMarketplaceLabel (KVLabel.kt:71)");
            }
            d(mVar2, f.b(nl.kruidvat.voordeelkaart.R.string.product_list_marketplace_label, interfaceC3901qJ, 6), a.t0(), r1.INSTANCE.a(), null, 0, interfaceC3901qJ, (i13 & 14) | 28032, 32);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar = mVar2;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.e7
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3022f7.g(mVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void h(final m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1316002008);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if (interfaceC3901qJ.q((i13 & 3) != 2, i13 & 1)) {
            if (i14 != 0) {
                mVar = m.INSTANCE;
            }
            m mVar2 = mVar;
            if (C3804c0.m()) {
                C3804c0.q(1316002008, i13, -1, "nl.kruidvat.customer.app.ui.common.KVPriceUnavailable (KVLabel.kt:97)");
            }
            d(mVar2, f.b(nl.kruidvat.voordeelkaart.R.string.product_no_price, interfaceC3901qJ, 6), a.t0(), a.A0(), null, 0, interfaceC3901qJ, (i13 & 14) | 28032, 32);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar = mVar2;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.d7
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3022f7.i(mVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
