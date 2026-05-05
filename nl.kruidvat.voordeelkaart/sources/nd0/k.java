package nd0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import kotlin.C3238b7;
import kotlin.C3423nc;
import kotlin.C3430o4;
import kotlin.C3456q0;
import kotlin.C3471r0;
import kotlin.C3493s7;
import kotlin.C3543w0;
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
import l30.j0;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.h3;
import t2.i0;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t2.x3;
import v4.r1;

/* JADX INFO: compiled from: ProductListMedicalWarningBottomSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aA\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "Lkotlin/Function0;", "Ll30/j0;", "onGoToDetail", "onAddToCart", "onDismiss", "h", "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Lz30/a;Lz30/a;Lz30/a;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: compiled from: ProductListMedicalWarningBottomSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.utils.ProductListMedicalWarningBottomSheetKt$ProductListMedicalWarningBottomSheet$1$1$1$2$1$1$1", f = "ProductListMedicalWarningBottomSheet.kt", l = {106}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f52429b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C3493s7 c3493s7, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f52429b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f52429b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f52428a;
            if (i11 == 0) {
                l30.v.b(obj);
                C3493s7 c3493s7 = this.f52429b;
                this.f52428a = 1;
                if (c3493s7.o(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductListMedicalWarningBottomSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.plp.utils.ProductListMedicalWarningBottomSheetKt$ProductListMedicalWarningBottomSheet$1$1$1$2$2$1$1", f = "ProductListMedicalWarningBottomSheet.kt", l = {134}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f52430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f52431b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C3493s7 c3493s7, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f52431b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f52431b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f52430a;
            if (i11 == 0) {
                l30.v.b(obj);
                C3493s7 c3493s7 = this.f52431b;
                this.f52430a = 1;
                if (c3493s7.o(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public static final void h(final Product product, final z30.a<j0> onGoToDetail, final z30.a<j0> onAddToCart, final z30.a<j0> onDismiss, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(onGoToDetail, "onGoToDetail");
        kotlin.jvm.internal.s.i(onAddToCart, "onAddToCart");
        kotlin.jvm.internal.s.i(onDismiss, "onDismiss");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-576842027);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(product) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.G(onGoToDetail) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onAddToCart) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(onDismiss) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-576842027, i12, -1, "nl.kruidvat.customer.app.ui.plp.utils.ProductListMedicalWarningBottomSheet (ProductListMedicalWarningBottomSheet.kt:47)");
            }
            final C3493s7 c3493s7T = C3430o4.T(true, null, interfaceC3901qJ, 6, 2);
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE);
            }
            final o0 o0Var = (o0) objE;
            interfaceC3901q2 = interfaceC3901qJ;
            C3238b7.f(null, null, null, null, null, 0, r1.INSTANCE.g(), 0L, null, h4.m.e(346484774, true, new z30.q() { // from class: nd0.h
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return k.i(onDismiss, c3493s7T, product, o0Var, onGoToDetail, onAddToCart, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901q2, 806879232, 447);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nd0.i
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return k.o(product, onGoToDetail, onAddToCart, onDismiss, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(final z30.a aVar, final C3493s7 c3493s7, final Product product, final o0 o0Var, final z30.a aVar2, final z30.a aVar3, h3 paddingValues, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(paddingValues, "paddingValues");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(paddingValues) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(346484774, i12, -1, "nl.kruidvat.customer.app.ui.plp.utils.ProductListMedicalWarningBottomSheet.<anonymous> (ProductListMedicalWarningBottomSheet.kt:57)");
            }
            C3430o4.s(aVar, e3.l(o4.m.INSTANCE, paddingValues), c3493s7, 0.0f, false, null, ce0.a.c(), 0L, 0.0f, 0L, null, null, null, h4.m.e(-1941902204, true, new z30.q() { // from class: nd0.j
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return k.j(product, o0Var, c3493s7, aVar, aVar2, aVar3, (i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 1572864, 3072, 8120);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(Product product, final o0 o0Var, final C3493s7 c3493s7, final z30.a aVar, final z30.a aVar2, final z30.a aVar3, i0 ModalBottomSheet, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(ModalBottomSheet, "$this$ModalBottomSheet");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1941902204, i11, -1, "nl.kruidvat.customer.app.ui.plp.utils.ProductListMedicalWarningBottomSheet.<anonymous>.<anonymous> (ProductListMedicalWarningBottomSheet.kt:62)");
            }
            m.Companion companion = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarP = e3.p(x3.f(companion, 0.0f, 1, null), l6.i.j(f11), 0.0f, 2, null);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion2.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarP);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_detail_medical_warning_title, interfaceC3901q, 6);
            o4.m mVarH = x3.h(e3.r(companion, l6.i.j(f11), 0.0f, l6.i.j(f11), 0.0f, 10, null), 0.0f, 1, null);
            b6.m mVarA = ce0.c.a();
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            C3423nc.o(strB, mVarH, ce0.a.u0(), null, l6.x.g(17), null, companion4.b(), mVarA, 0L, null, i6.j.h(i6.j.INSTANCE.a()), 0L, 0, false, 0, 0, null, null, interfaceC3901q, 14180784, 0, 260904);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            String pharmacyOtcWarning = product.getPharmacyOtcWarning();
            if (pharmacyOtcWarning == null) {
                interfaceC3901q2.Y(365742285);
            } else {
                interfaceC3901q2.Y(365742286);
                C3423nc.o(m7.b.a(pharmacyOtcWarning, 63).toString(), e3.r(companion, 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null), s5.a.a(nl.kruidvat.voordeelkaart.R.color.colorProductDetailProductName, interfaceC3901q2, 6), null, l6.x.g(15), null, null, ce0.c.a(), 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 12607536, 0, 261992);
                interfaceC3901q2 = interfaceC3901q;
                j0 j0Var2 = j0.f45804a;
            }
            interfaceC3901q2.R();
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_detail_medical_warning_question, interfaceC3901q2, 6), e3.r(companion, 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null), 0L, null, l6.x.g(15), null, companion4.b(), ce0.c.a(), 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 14180400, 0, 261932);
            o4.m mVarP2 = e3.p(x3.h(companion, 0.0f, 1, null), 0.0f, l6.i.j(f11), 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.r(l6.i.j(8)), companion2.l(), interfaceC3901q, 6);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarP2);
            z30.a<n5.g> aVarB2 = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            u3 u3Var = u3.f70811a;
            C3471r0 c3471r0 = C3471r0.f79157a;
            long jY = ce0.a.Y();
            int i12 = C3471r0.f79174r;
            C3456q0 c3456q0B = c3471r0.b(jY, 0L, 0L, 0L, interfaceC3901q, (i12 << 12) | 6, 14);
            float f12 = 50;
            float f13 = 2;
            float f14 = 24;
            o4.m mVarA2 = s4.f.a(n2.p.g(x3.b(t3.e(u3Var, companion, 1.0f, false, 2, null), 0.0f, l6.i.j(f12), 1, null), n2.y.a(l6.i.j(f13), ce0.a.i()), b3.g.c(l6.i.j(f14))), b3.g.c(l6.i.j(f14)));
            boolean zG = interfaceC3901q.G(o0Var) | interfaceC3901q.X(c3493s7) | interfaceC3901q.X(aVar) | interfaceC3901q.X(aVar2);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nd0.d
                    @Override // z30.a
                    public final Object invoke() {
                        return k.k(o0Var, aVar2, c3493s7, aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            c cVar = c.f52361a;
            C3543w0.d((z30.a) objE, mVarA2, false, null, c3456q0B, null, null, null, null, cVar.d(), interfaceC3901q, 805306368, 492);
            C3456q0 c3456q0B2 = c3471r0.b(ce0.a.Y(), 0L, 0L, 0L, interfaceC3901q, (i12 << 12) | 6, 14);
            o4.m mVarA3 = s4.f.a(n2.p.g(x3.b(t3.e(u3Var, companion, 1.0f, false, 2, null), 0.0f, l6.i.j(f12), 1, null), n2.y.a(l6.i.j(f13), ce0.a.i()), b3.g.c(l6.i.j(f14))), b3.g.c(l6.i.j(f14)));
            boolean zG2 = interfaceC3901q.G(o0Var) | interfaceC3901q.X(c3493s7) | interfaceC3901q.X(aVar) | interfaceC3901q.X(aVar3);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: nd0.e
                    @Override // z30.a
                    public final Object invoke() {
                        return k.m(o0Var, aVar3, c3493s7, aVar);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3543w0.d((z30.a) objE2, mVarA3, false, null, c3456q0B2, null, null, null, null, cVar.c(), interfaceC3901q, 805306368, 492);
            interfaceC3901q.y();
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(o0 o0Var, z30.a aVar, C3493s7 c3493s7, final z30.a aVar2) {
        f70.k.d(o0Var, null, null, new a(c3493s7, null), 3, null).W0(new z30.l() { // from class: nd0.g
            @Override // z30.l
            public final Object invoke(Object obj) {
                return k.l(aVar2, (Throwable) obj);
            }
        });
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(z30.a aVar, Throwable th2) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(o0 o0Var, z30.a aVar, C3493s7 c3493s7, final z30.a aVar2) {
        f70.k.d(o0Var, null, null, new b(c3493s7, null), 3, null).W0(new z30.l() { // from class: nd0.f
            @Override // z30.l
            public final Object invoke(Object obj) {
                return k.n(aVar2, (Throwable) obj);
            }
        });
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(z30.a aVar, Throwable th2) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(Product product, z30.a aVar, z30.a aVar2, z30.a aVar3, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        h(product, aVar, aVar2, aVar3, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
