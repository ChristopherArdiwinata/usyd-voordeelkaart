package kotlin;

import b6.FontWeight;
import ce0.a;
import ce0.c;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.product.Product;
import i6.k;
import java.util.Map;
import kotlin.C1435p;
import kotlin.C1437r;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.y2;
import kotlin.z2;
import l30.j0;
import l30.z;
import l6.x;
import o4.m;
import x5.Placeholder;
import x5.SpanStyle;
import x5.e;
import x5.g0;
import z30.p;

/* JADX INFO: compiled from: KVPriceShop4Nop.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "Ll30/j0;", "c", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/product/Product;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ra {
    public static final void c(m mVar, final Product product, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final m mVar3;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar;
        InterfaceC3878m4 interfaceC3878m4M;
        Integer numE;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1364445324);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(product) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            mVar3 = i14 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1364445324, i13, -1, "nl.kruidvat.customer.app.ui.common.KVPriceShop4Nop (KVPriceShop4Nop.kt:33)");
            }
            if (product == null || (numE = C1437r.e(product)) == null) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    pVar = new p() { // from class: tb0.pa
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return ra.d(mVar3, product, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    };
                    interfaceC3878m4M.a(pVar);
                }
                return;
            }
            int iIntValue = numE.intValue();
            Map mapF = r0.f(z.a("innerIcon", new y2(new Placeholder(x.g(14), x.g(14), g0.INSTANCE.e(), null), C3075l0.f72307a.b())));
            e.b bVar = new e.b(0, 1, null);
            z2.a(bVar, "innerIcon", "[icon]");
            bVar.h(" ");
            int iQ = bVar.q(new SpanStyle(a.m0(), x.g(14), new FontWeight(800), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
            try {
                bVar.h("GRATIS voor");
                j0 j0Var = j0.f45804a;
                bVar.n(iQ);
                bVar.h(" ");
                iQ = bVar.q(new SpanStyle(a.m0(), x.g(24), new FontWeight(800), null, null, c.b(), null, x.e(0.24d), null, null, null, 0L, null, null, null, null, 65368, null));
                try {
                    bVar.h(String.valueOf(iIntValue));
                    bVar.n(iQ);
                    bVar.h(" ");
                    iQ = bVar.q(new SpanStyle(a.m0(), x.g(14), new FontWeight(800), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, null, 65496, null));
                    try {
                        bVar.h("punten");
                        bVar.n(iQ);
                        bVar.h("  ");
                        iQ = bVar.q(new SpanStyle(a.v0(), x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.b(), null, 0L, null, null, null, 0L, k.INSTANCE.b(), null, null, null, 61400, null));
                        try {
                            Price price = product.getPrice();
                            bVar.append(price != null ? C1435p.f(price) : null);
                            bVar.n(iQ);
                            interfaceC3901q2 = interfaceC3901qJ;
                            C3423nc.p(bVar.r(), mVar3, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, mapF, null, null, interfaceC3901q2, (i13 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 0, 458748);
                            if (C3804c0.m()) {
                                C3804c0.p();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            pVar = new p() { // from class: tb0.qa
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return ra.e(mVar3, product, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3878m4M.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(m mVar, Product product, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(mVar, product, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(m mVar, Product product, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(mVar, product, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
