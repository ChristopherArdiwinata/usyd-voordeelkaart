package kotlin;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import ee0.l0;
import f70.o0;
import g80.c;
import gb0.b0;
import kotlin.C1435p;
import kotlin.C1437r;
import kotlin.C3126q1;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.oa;
import l30.j0;
import l30.v;
import l6.i;
import l6.x;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import q30.b;
import t2.e3;
import t2.f0;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import t2.y;
import u5.g0;
import u5.i0;
import u5.w;
import v4.r1;
import v80.d;
import x5.TextStyle;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: SuperDealComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "Lkotlin/Function0;", "Ll30/j0;", "onAddToCart", "d", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/product/Product;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p8 {

    /* JADX INFO: compiled from: SuperDealComposable.kt */
    @f(c = "nl.kruidvat.customer.app.ui.cart.SuperDealComposableKt$SuperDealComposable$1$1", f = "SuperDealComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Product f29341b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Product product, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29341b = product;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29341b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f29340a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            e90.a.f25306a.a(new d(this.f29341b, null, new c.Upsell(null, 1, null), null, null, 24, null));
            return j0.f45804a;
        }
    }

    public static final void d(o4.m mVar, final Product product, final z30.a<j0> onAddToCart, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        boolean z11;
        float f11;
        m.Companion companion;
        m.Companion companion2;
        InterfaceC3901q interfaceC3901q3;
        s.i(product, "product");
        s.i(onAddToCart, "onAddToCart");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(528540267);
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
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onAddToCart) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(528540267, i13, -1, "nl.kruidvat.customer.app.ui.cart.SuperDealComposable (SuperDealComposable.kt:50)");
            }
            j0 j0Var = j0.f45804a;
            boolean zG = interfaceC3901qJ.G(product);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(product, null);
                interfaceC3901qJ.w(objE);
            }
            C3833g1.f(j0Var, (p) objE, interfaceC3901qJ, 6);
            j jVar = j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion3 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, companion3.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = k.e(interfaceC3901qJ, mVar4);
            g.Companion companion4 = g.INSTANCE;
            z30.a<g> aVarB = companion4.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            t2.j0 j0Var2 = t2.j0.f70646a;
            m.Companion companion5 = o4.m.INSTANCE;
            Object objE2 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion6 = InterfaceC3901q.INSTANCE;
            if (objE2 == companion6.a()) {
                objE2 = new l() { // from class: fb0.m8
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return p8.e((i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarD = w.d(companion5, false, (l) objE2, 1, null);
            int i15 = i13;
            o4.m mVar5 = mVar4;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.superdeals_title, interfaceC3901qJ, 6), mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(21), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
            float f12 = 16;
            float f13 = 8;
            o4.m mVarC = n2.j.c(s4.f.a(e3.r(companion5, 0.0f, i.j(f12), 0.0f, 0.0f, 13, null), b3.g.c(i.j(f13))), ce0.a.v(), b3.g.c(i.j(f13)));
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion3.o(), false);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = k.e(interfaceC3901qJ, mVarC);
            z30.a<g> aVarB2 = companion4.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB2);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion4.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
            C3970z5.g(interfaceC3901qC2, companion4.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
            y yVar = y.f70889a;
            o4.m mVarN = e3.n(x3.h(companion5, 0.0f, 1, null), i.j(f12));
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.h(), companion3.i(), interfaceC3901qJ, 54);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = k.e(interfaceC3901qJ, mVarN);
            z30.a<g> aVarB3 = companion4.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB3);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0B, companion4.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion4.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion4.c());
            C3970z5.g(interfaceC3901qC3, companion4.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion4.e());
            u3 u3Var = u3.f70811a;
            C3126q1.b(C1437r.a(product), x3.r(companion5, i.j(80)), null, null, null, null, null, interfaceC3901qJ, 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
            InterfaceC3901q interfaceC3901q4 = interfaceC3901qJ;
            o4.m mVarC2 = u3Var.c(t3.e(u3Var, e3.r(companion5, i.j(f12), 0.0f, i.j(f12), 0.0f, 10, null), 1.0f, false, 2, null), companion3.l());
            InterfaceC2455v0 interfaceC2455v0A2 = f0.a(jVar.k(), companion3.k(), interfaceC3901q4, 0);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901q4, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901q4.t();
            o4.m mVarE4 = k.e(interfaceC3901q4, mVarC2);
            z30.a<g> aVarB4 = companion4.b();
            if (interfaceC3901q4.l() == null) {
                C3873m.d();
            }
            interfaceC3901q4.J();
            if (interfaceC3901q4.getInserting()) {
                interfaceC3901q4.M(aVarB4);
            } else {
                interfaceC3901q4.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901q4);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0A2, companion4.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion4.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion4.c());
            C3970z5.g(interfaceC3901qC4, companion4.a());
            C3970z5.i(interfaceC3901qC4, mVarE4, companion4.e());
            String name = product.getName();
            if (name == null) {
                interfaceC3901q4.Y(-215568852);
                interfaceC3901q4.R();
                z11 = false;
                f11 = f12;
            } else {
                interfaceC3901q4.Y(-215568851);
                z11 = false;
                f11 = f12;
                C3423nc.o(name, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q4, 0, 0, 131070);
                interfaceC3901q4 = interfaceC3901q4;
                interfaceC3901q4.R();
            }
            String shortDescription = product.getShortDescription();
            if (shortDescription == null) {
                interfaceC3901q4.Y(-215046006);
            } else {
                interfaceC3901q4.Y(-215046005);
                InterfaceC3901q interfaceC3901q5 = interfaceC3901q4;
                C3423nc.o(shortDescription, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), x.g(16), FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q5, 0, 0, 131070);
                interfaceC3901q4 = interfaceC3901q5;
            }
            interfaceC3901q4.R();
            TopPromotion topPromotion = product.getTopPromotion();
            if (topPromotion == null) {
                interfaceC3901q4.Y(-214518634);
                interfaceC3901q4.R();
                companion = companion5;
            } else {
                interfaceC3901q4.Y(-214518633);
                String description = topPromotion.getDescription();
                if (description == null) {
                    interfaceC3901q4.Y(-595755471);
                    interfaceC3901q4.R();
                    companion = companion5;
                } else {
                    interfaceC3901q4.Y(-595755470);
                    InterfaceC3901q interfaceC3901q6 = interfaceC3901q4;
                    companion = companion5;
                    b0.h(e3.r(companion5, 0.0f, i.j(f13), 0.0f, 0.0f, 13, null), null, description, true, false, ce0.a.g0(), 0L, ce0.a.t0(), 0L, i.j(2), i.j(6), interfaceC3901q6, 818113542, 6, 322);
                    interfaceC3901q4 = interfaceC3901q6;
                    interfaceC3901q4.R();
                }
                interfaceC3901q4.R();
            }
            Price price = product.getPrice();
            if ((price != null ? price.getOldValue() : null) != null) {
                interfaceC3901q4.Y(-213783189);
                m.Companion companion7 = companion;
                InterfaceC3901q interfaceC3901q7 = interfaceC3901q4;
                oa.t(e3.r(companion7, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), C1435p.f(product.getPrice()), null, false, C1435p.e(product.getPrice()), false, interfaceC3901q7, 390, 40);
                interfaceC3901q3 = interfaceC3901q7;
                interfaceC3901q3.R();
                companion2 = companion7;
            } else {
                m.Companion companion8 = companion;
                interfaceC3901q4.Y(-213339486);
                companion2 = companion8;
                InterfaceC3901q interfaceC3901q8 = interfaceC3901q4;
                oa.A(e3.r(companion8, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), C1435p.f(product.getPrice()), null, null, null, 0L, null, 0L, false, true, false, false, null, false, null, interfaceC3901q8, 805306374, 384, 28156);
                interfaceC3901q3 = interfaceC3901q8;
                interfaceC3901q3.R();
            }
            interfaceC3901q3.y();
            o4.m mVarA = s4.f.a(companion2, b3.g.f());
            boolean z12 = (i15 & 896) == 256 ? true : z11;
            Object objE3 = interfaceC3901q3.E();
            if (z12 || objE3 == companion6.a()) {
                objE3 = new z30.a() { // from class: fb0.n8
                    @Override // z30.a
                    public final Object invoke() {
                        return p8.f(onAddToCart);
                    }
                };
                interfaceC3901q3.w(objE3);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_quantity_add_enabled, interfaceC3901q3, 6), "add button", l0.l(mVarA, (z30.a) objE3), r1.INSTANCE.h(), interfaceC3901q3, z4.c.f91912g | 3120, 0);
            interfaceC3901q2 = interfaceC3901q3;
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: fb0.o8
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return p8.g(mVar3, product, onAddToCart, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(o4.m mVar, Product product, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, product, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
