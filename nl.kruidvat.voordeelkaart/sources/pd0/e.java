package pd0;

import com.adyen.threeds2.R;
import kotlin.C3126q1;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import n5.g;
import o4.m;
import t2.x3;
import t2.y;
import z30.p;

/* JADX INFO: compiled from: ProductImagePage.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lo4/m;", "modifier", "Lpd0/c;", "page", "", "pageNumber", "Ll30/j0;", "b", "(Lo4/m;Lpd0/c;ILz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final void b(m mVar, final ProductImagePage page, final int i11, InterfaceC3901q interfaceC3901q, final int i12, final int i13) {
        m mVar2;
        int i14;
        final m mVar3;
        s.i(page, "page");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(603396493);
        int i15 = i13 & 1;
        if (i15 != 0) {
            i14 = i12 | 6;
            mVar2 = mVar;
        } else if ((i12 & 6) == 0) {
            mVar2 = mVar;
            i14 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i12;
        } else {
            mVar2 = mVar;
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= interfaceC3901qJ.X(page) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= interfaceC3901qJ.d(i11) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i14 & 147) != 146, i14 & 1)) {
            mVar3 = i15 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(603396493, i14, -1, "nl.kruidvat.customer.app.ui.productdetail.composable.ProductImagePage (ProductImagePage.kt:24)");
            }
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = o4.k.e(interfaceC3901qJ, mVar3);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            y yVar = y.f70889a;
            C3126q1.b(page.getImage(), x3.l(x3.h(m.INSTANCE, 0.0f, 1, null), l6.i.j(240)), null, null, InterfaceC2414l.INSTANCE.e(), s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_carousel_image_number, new Object[]{Integer.valueOf(i11)}, interfaceC3901qJ, 6), null, interfaceC3901qJ, 24624, 76);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: pd0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e.c(mVar3, page, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(m mVar, ProductImagePage productImagePage, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        b(mVar, productImagePage, i11, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }
}
