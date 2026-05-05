package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import o4.m;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: KVToggler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n²\u0006\u000e\u0010\t\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "default", "Lo4/m;", "modifier", "Lkotlin/Function1;", "Ll30/j0;", "onCheckChange", "c", "(ZLo4/m;Lz30/l;Lz3/q;II)V", "toggle", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class hg {
    public static final void c(final boolean z11, m mVar, final l<? super Boolean, j0> onCheckChange, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final m mVar2;
        s.i(onCheckChange, "onCheckChange");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1341819526);
        if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.b(z11) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i14 = i12 & 2;
        if (i14 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(mVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onCheckChange) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                mVar = m.INSTANCE;
            }
            m mVar3 = mVar;
            if (C3804c0.m()) {
                C3804c0.q(-1341819526, i13, -1, "nl.kruidvat.customer.app.ui.common.KVToggler (KVToggler.kt:16)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.valueOf(z11), null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            boolean zD = d(interfaceC3848i2);
            boolean z12 = (i13 & 896) == 256;
            Object objE2 = interfaceC3901qJ.E();
            if (z12 || objE2 == companion.a()) {
                objE2 = new a() { // from class: tb0.fg
                    @Override // z30.a
                    public final Object invoke() {
                        return hg.f(onCheckChange, interfaceC3848i2);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            af.e(zD, mVar3, (a) objE2, interfaceC3901qJ, i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 0);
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
            interfaceC3878m4M.a(new p() { // from class: tb0.gg
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return hg.g(z11, mVar2, onCheckChange, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean d(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void e(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(l lVar, InterfaceC3848i2 interfaceC3848i2) {
        e(interfaceC3848i2, !d(interfaceC3848i2));
        lVar.invoke(Boolean.valueOf(d(interfaceC3848i2)));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(boolean z11, m mVar, l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(z11, mVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
