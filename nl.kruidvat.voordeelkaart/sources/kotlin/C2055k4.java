package kotlin;

import b3.g;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.product.Product;
import ee0.l0;
import i6.v;
import ie0.ProductUiState;
import java.util.List;
import kotlin.C1435p;
import kotlin.C1437r;
import kotlin.C3126q1;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.oa;
import l30.j0;
import l6.i;
import l6.x;
import n2.p;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.q3;
import t2.u3;
import t2.x3;
import t2.y;
import v2.f;
import v2.r0;
import v4.r1;
import x5.TextStyle;
import z30.l;
import z30.r;

/* JADX INFO: renamed from: fb0.k4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CartProductsCarouselComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo4/m;", "modifier", "", "Lie0/e0;", "products", "", OTUXParamsKeys.OT_UX_TITLE, "Lkotlin/Function1;", "Ll30/j0;", "onAddToCart", "i", "(Lo4/m;Ljava/util/List;Ljava/lang/String;Lz30/l;Lz3/q;II)V", "productUiState", "Lkotlin/Function0;", "f", "(Lo4/m;Lie0/e0;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2055k4 {

    /* JADX INFO: renamed from: fb0.k4$a */
    /* JADX INFO: compiled from: CartProductsCarouselComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.a<j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ProductUiState f29171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<String, j0> f29172b;

        /* JADX WARN: Multi-variable type inference failed */
        a(ProductUiState productUiState, l<? super String, j0> lVar) {
            this.f29171a = productUiState;
            this.f29172b = lVar;
        }

        public final void a() {
            String code = this.f29171a.getProduct().getCode();
            if (code != null) {
                this.f29172b.invoke(code);
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: fb0.k4$b */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f29173a = new b();

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(ProductUiState productUiState) {
            return null;
        }
    }

    /* JADX INFO: renamed from: fb0.k4$c */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f29174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f29175b;

        public c(l lVar, List list) {
            this.f29174a = lVar;
            this.f29175b = list;
        }

        public final Object a(int i11) {
            return this.f29174a.invoke(this.f29175b.get(i11));
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: fb0.k4$d */
    /* JADX INFO: compiled from: LazyDsl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements r<f, Integer, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f29176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f29177b;

        public d(List list, l lVar) {
            this.f29176a = list;
            this.f29177b = lVar;
        }

        public final void a(f fVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
            int i13;
            if ((i12 & 6) == 0) {
                i13 = (interfaceC3901q.X(fVar) ? 4 : 2) | i12;
            } else {
                i13 = i12;
            }
            if ((i12 & 48) == 0) {
                i13 |= interfaceC3901q.d(i11) ? 32 : 16;
            }
            if (!interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(802480018, i13, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
            }
            ProductUiState productUiState = (ProductUiState) this.f29176a.get(i11);
            interfaceC3901q.Y(960408186);
            m mVarH = x3.h(m.INSTANCE, 0.0f, 1, null);
            boolean zG = interfaceC3901q.G(productUiState) | interfaceC3901q.X(this.f29177b);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(productUiState, this.f29177b);
                interfaceC3901q.w(objE);
            }
            C2055k4.f(mVarH, productUiState, (z30.a) objE, interfaceC3901q, 6, 0);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.r
        public /* bridge */ /* synthetic */ j0 f(f fVar, Integer num, InterfaceC3901q interfaceC3901q, Integer num2) {
            a(fVar, num.intValue(), interfaceC3901q, num2.intValue());
            return j0.f45804a;
        }
    }

    public static final void f(m mVar, final ProductUiState productUiState, final z30.a<j0> onAddToCart, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        m mVar2;
        int i13;
        final m mVar3;
        m.Companion companion;
        s.i(productUiState, "productUiState");
        s.i(onAddToCart, "onAddToCart");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1822687953);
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
            i13 |= interfaceC3901qJ.G(productUiState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onAddToCart) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            m mVar4 = i14 != 0 ? m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1822687953, i13, -1, "nl.kruidvat.customer.app.ui.cart.CartProductComposable (CartProductsCarouselComposable.kt:102)");
            }
            Product product = productUiState.getProduct();
            m mVarH = p.h(x3.w(mVar4, i.j(272)), i.j(1), ce0.a.j(), g.c(i.j(8)));
            e.Companion companion2 = e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = k.e(interfaceC3901qJ, mVarH);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            y yVar = y.f70889a;
            m.Companion companion4 = m.INSTANCE;
            float f11 = 16;
            m mVarH2 = x3.h(e3.n(companion4, i.j(f11)), 0.0f, 1, null);
            e.c cVarI = companion2.i();
            j jVar = j.f70622a;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.r(i.j(f11)), cVarI, interfaceC3901qJ, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            m mVarE2 = k.e(interfaceC3901qJ, mVarH2);
            z30.a<n5.g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            u3 u3Var = u3.f70811a;
            int i15 = i13;
            m mVar5 = mVar4;
            C3126q1.b(C1437r.a(productUiState.getProduct()), x3.r(companion4, i.j(80)), null, null, null, null, null, interfaceC3901qJ, 48, R.styleable.AppCompatTheme_windowMinWidthMajor);
            m mVarA = u3Var.a(companion4, 1.0f, true);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(jVar.e(), companion2.k(), interfaceC3901qJ, 6);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            m mVarE3 = k.e(interfaceC3901qJ, mVarA);
            z30.a<n5.g> aVarB3 = companion3.b();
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
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion3.c());
            C3970z5.g(interfaceC3901qC3, companion3.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String name = productUiState.getProduct().getName();
            if (name == null) {
                name = "";
            }
            C3423nc.o(name, companion4, 0L, null, 0L, null, null, null, 0L, null, null, 0L, v.INSTANCE.b(), false, 3, 3, null, new TextStyle(ce0.a.u0(), x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 221568, 77820);
            Price price = productUiState.getProduct().getPrice();
            if ((price != null ? price.getOldValue() : null) != null) {
                interfaceC3901qJ.Y(-1302906229);
                oa.t(e3.r(companion4, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), C1435p.f(product.getPrice()), null, false, C1435p.e(product.getPrice()), false, interfaceC3901qJ, 390, 40);
                interfaceC3901qJ = interfaceC3901qJ;
                interfaceC3901qJ.R();
                companion = companion4;
            } else {
                interfaceC3901qJ.Y(-1302497959);
                companion = companion4;
                oa.A(e3.r(companion4, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), C1435p.f(product.getPrice()), null, null, null, 0L, null, 0L, false, false, false, false, null, false, null, interfaceC3901qJ, 805306374, 384, 28156);
                interfaceC3901qJ = interfaceC3901qJ;
                interfaceC3901qJ.R();
            }
            interfaceC3901qJ.y();
            m mVarA2 = s4.f.a(companion, b3.g.f());
            boolean z11 = (i15 & 896) == 256;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: fb0.i4
                    @Override // z30.a
                    public final Object invoke() {
                        return C2055k4.g(onAddToCart);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_quantity_add_enabled, interfaceC3901qJ, 6), "add button", l0.l(mVarA2, (z30.a) objE), r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3120, 0);
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: fb0.j4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2055k4.h(mVar3, productUiState, onAddToCart, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(m mVar, ProductUiState productUiState, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, productUiState, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(o4.m r62, final java.util.List<ie0.ProductUiState> r63, java.lang.String r64, final z30.l<? super java.lang.String, l30.j0> r65, kotlin.InterfaceC3901q r66, final int r67, final int r68) {
        /*
            Method dump skipped, instruction units count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2055k4.i(o4.m, java.util.List, java.lang.String, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(m mVar, List list, String str, l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(mVar, list, str, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(List list, l lVar, r0 LazyRow) {
        s.i(LazyRow, "$this$LazyRow");
        LazyRow.c(list.size(), null, new c(b.f29173a, list), h4.m.c(802480018, true, new d(list, lVar)));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(m mVar, List list, String str, l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(mVar, list, str, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
