package bd0;

import androidx.compose.ui.platform.c1;
import androidx.compose.ui.platform.z1;
import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.APDGroup;
import da0.APDSubSection;
import da0.b;
import f70.o0;
import i6.j;
import ie0.ProductUiState;
import java.util.List;
import kotlin.C1437r;
import kotlin.C3007e2;
import kotlin.C3126q1;
import kotlin.C3210z3;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import kotlin.lf;
import l00.a;
import n2.v2;
import n5.g;
import nl.kruidvat.customer.app.ui.main.MainTabActivity;
import o4.e;
import o4.m;
import t2.e3;
import t2.j;
import t2.q3;
import t2.s2;
import t2.t3;
import t2.u3;
import t2.x3;
import v4.r1;
import x5.SpanStyle;
import x5.TextStyle;
import x5.e;

/* JADX INFO: compiled from: FreeOnlineProductItemComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u008f\u0001\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0001¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001b²\u0006\u000e\u0010\u0018\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0019\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lie0/e0;", "productUiState", "", "availablePoints", "", "hasError", "Lda0/b$c;", "informationDetails", "labelDetails", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "Ll30/j0;", "onRemoveFreeProduct", "onAddFreeProduct", "Lkotlin/Function0;", "onShowAddWarning", "onGetDetails", "k", "(Lo4/m;Lie0/e0;IZLda0/b$c;Lda0/b$c;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz3/q;II)V", "apdItem", "y", "(Lda0/b$c;Lz3/q;I)V", "inProgress", "isAddWarningShown", "showAPDDialog", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: compiled from: FreeOnlineProductItemComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.FreeOnlineProductItemComposableKt$FreeOnlineProductItemComposable$1$1", f = "FreeOnlineProductItemComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f10228b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f10228b = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f10228b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f10227a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            m.t(this.f10228b, false);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(nl.kruidvat.customer.app.core.c cVar, MainTabActivity mainTabActivity, String str) {
        if (cVar != null) {
            nl.kruidvat.customer.app.core.c.y(cVar, mainTabActivity, str, null, false, 12, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(b.TextBottomSheetItem textBottomSheetItem, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        y(textBottomSheetItem, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    public static final void k(o4.m mVar, final ProductUiState productUiState, final int i11, final boolean z11, b.TextBottomSheetItem textBottomSheetItem, b.TextBottomSheetItem textBottomSheetItem2, final z30.l<? super Product, l30.j0> onRemoveFreeProduct, final z30.l<? super Product, l30.j0> onAddFreeProduct, final z30.a<l30.j0> onShowAddWarning, final z30.l<? super Product, l30.j0> onGetDetails, InterfaceC3901q interfaceC3901q, final int i12, final int i13) {
        o4.m mVar2;
        int i14;
        int i15;
        final o4.m mVar3;
        Object obj;
        String strC;
        Double pointsForRedemption;
        final b.TextBottomSheetItem textBottomSheetItem3 = textBottomSheetItem;
        final b.TextBottomSheetItem textBottomSheetItem4 = textBottomSheetItem2;
        kotlin.jvm.internal.s.i(productUiState, "productUiState");
        kotlin.jvm.internal.s.i(onRemoveFreeProduct, "onRemoveFreeProduct");
        kotlin.jvm.internal.s.i(onAddFreeProduct, "onAddFreeProduct");
        kotlin.jvm.internal.s.i(onShowAddWarning, "onShowAddWarning");
        kotlin.jvm.internal.s.i(onGetDetails, "onGetDetails");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1331611059);
        int i16 = i13 & 1;
        if (i16 != 0) {
            i14 = i12 | 6;
            mVar2 = mVar;
        } else if ((i12 & 6) == 0) {
            mVar2 = mVar;
            i14 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i12;
        } else {
            mVar2 = mVar;
            i14 = i12;
        }
        int i17 = i14;
        if ((i12 & 48) == 0) {
            i15 = i17 | (interfaceC3901qJ.G(productUiState) ? 32 : 16);
        } else {
            i15 = i17;
        }
        if ((i12 & 384) == 0) {
            i15 |= interfaceC3901qJ.d(i11) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i15 |= interfaceC3901qJ.b(z11) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i12 & 24576) == 0) {
            i15 |= interfaceC3901qJ.G(textBottomSheetItem3) ? 16384 : 8192;
        }
        if ((196608 & i12) == 0) {
            i15 |= interfaceC3901qJ.G(textBottomSheetItem4) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i12) == 0) {
            i15 |= interfaceC3901qJ.G(onRemoveFreeProduct) ? 1048576 : 524288;
        }
        if ((12582912 & i12) == 0) {
            i15 |= interfaceC3901qJ.G(onAddFreeProduct) ? 8388608 : 4194304;
        }
        if ((100663296 & i12) == 0) {
            i15 |= interfaceC3901qJ.G(onShowAddWarning) ? 67108864 : 33554432;
        }
        if ((805306368 & i12) == 0) {
            i15 |= interfaceC3901qJ.G(onGetDetails) ? 536870912 : 268435456;
        }
        int i18 = i15;
        if (interfaceC3901qJ.q((i18 & 306783379) != 306783378, i18 & 1)) {
            o4.m mVar4 = i16 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1331611059, i18, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.FreeOnlineProductItemComposable (FreeOnlineProductItemComposable.kt:93)");
            }
            final Product product = productUiState.getProduct();
            TopPromotion topPromotion = product.getTopPromotion();
            int iDoubleValue = (topPromotion == null || (pointsForRedemption = topPromotion.getPointsForRedemption()) == null) ? 0 : (int) pointsForRedemption.doubleValue();
            boolean z12 = iDoubleValue <= i11;
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                InterfaceC3848i2 interfaceC3848i2E = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(interfaceC3848i2E);
                objE = interfaceC3848i2E;
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            Boolean boolValueOf = Boolean.valueOf(productUiState.getIsInShop4Nop());
            Boolean boolValueOf2 = Boolean.valueOf(z11);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new a(interfaceC3848i2, null);
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.e(boolValueOf, boolValueOf2, (z30.p) objE2, interfaceC3901qJ, (i18 >> 6) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE3);
            }
            final InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE3;
            final c5.a aVar = (c5.a) interfaceC3901qJ.Q(c1.l());
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                obj = null;
                objE4 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE4);
            } else {
                obj = null;
            }
            final InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE4;
            int i19 = iDoubleValue;
            o4.m mVarH = x3.h(mVar4, 0.0f, 1, obj);
            boolean zG = ((i18 & 1879048192) == 536870912) | interfaceC3901qJ.G(product);
            Object objE5 = interfaceC3901qJ.E();
            if (zG || objE5 == companion.a()) {
                objE5 = new z30.a() { // from class: bd0.c
                    @Override // z30.a
                    public final Object invoke() {
                        return m.m(onGetDetails, product, interfaceC3848i23);
                    }
                };
                interfaceC3901qJ.w(objE5);
            }
            o4.m mVarL = ee0.l0.l(mVarH, (z30.a) objE5);
            t2.j jVar = t2.j.f70622a;
            j.f fVarR = jVar.r(l6.i.j(32));
            e.Companion companion2 = o4.e.INSTANCE;
            o4.m mVar5 = mVar4;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, companion2.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarL);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.j0 j0Var = t2.j0.f70646a;
            float fJ = l6.i.j(160);
            float f11 = 24;
            float fJ2 = l6.i.j(f11);
            m.Companion companion4 = o4.m.INSTANCE;
            o4.m mVarP = e3.p(e3.r(j0Var.c(x3.h(x3.i(companion4, fJ), 0.0f, 1, null), companion2.g()), 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null), fJ2, 0.0f, 2, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarP);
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            t2.y yVar = t2.y.f70889a;
            C3126q1.b(C1437r.a(product), yVar.j(x3.h(companion4, 0.0f, 1, null), companion2.b()), null, null, InterfaceC2414l.INSTANCE.a(), null, null, interfaceC3901qJ, 24576, 108);
            float fJ3 = l6.i.j(12);
            float f12 = 4;
            float fJ4 = l6.i.j(f12);
            float f13 = 8;
            o4.m mVarR = e3.r(n2.j.c(s4.t.a(s2.e(yVar.j(companion4, companion2.n()), l6.i.j(0.6f * fJ2), l6.i.j(0.1f * fJ)), -3.0f), r1.INSTANCE.a(), b3.g.c(l6.i.j(f13))), 0.0f, 0.0f, 0.0f, fJ3, 7, null);
            InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion2.o(), false);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarR);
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
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion3.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion3.c());
            C3970z5.g(interfaceC3901qC3, companion3.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion3.e());
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.r(l6.i.j(-l6.i.j(f12))), companion2.g(), interfaceC3901qJ, 54);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901qJ.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901qJ, companion4);
            z30.a<n5.g> aVarB4 = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB4);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0A2, companion3.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion3.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion3.c());
            C3970z5.g(interfaceC3901qC4, companion3.a());
            C3970z5.i(interfaceC3901qC4, mVarE4, companion3.e());
            float f14 = 2;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.shop4nop_badge_title, interfaceC3901qJ, 6), e3.r(e3.p(companion4, fJ4, 0.0f, 2, null), 0.0f, l6.i.j(fJ4 / f14), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.t0(), k00.a.h(l6.x.g(20), interfaceC3901qJ, 6), new FontWeight(800), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, k00.a.h(l6.x.g(24), interfaceC3901qJ, 6), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            List listP0 = x60.r.P0(s5.f.b(nl.kruidvat.voordeelkaart.R.string.shop4nop_badge_subtitle, interfaceC3901qJ, 6), new String[]{"{points}"}, false, 0, 6, null);
            e.b bVar = new e.b(0, 1, null);
            bVar.h((String) (listP0.size() > 0 ? listP0.get(0) : ""));
            int iQ = bVar.q(new SpanStyle(0L, 0L, new FontWeight(800), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
            try {
                bVar.h(String.valueOf(i19));
                l30.j0 j0Var2 = l30.j0.f45804a;
                bVar.n(iQ);
                bVar.h((String) (1 < listP0.size() ? listP0.get(1) : ""));
                x5.e eVarR = bVar.r();
                long jH = k00.a.h(l6.x.g(10), interfaceC3901qJ, 6);
                long jH2 = k00.a.h(l6.x.g(12), interfaceC3901qJ, 6);
                b6.m mVarA = ce0.c.a();
                FontWeight fontWeight = new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE);
                long jT0 = ce0.a.t0();
                j.Companion companion5 = i6.j.INSTANCE;
                C3423nc.p(eVarR, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, new TextStyle(jT0, jH, fontWeight, null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, companion5.a(), 0, jH2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901qJ, 0, 0, 262142);
                interfaceC3901qJ.y();
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.shop4nop_badge_label_bottom, interfaceC3901qJ, 6);
                TextStyle textStyle = new TextStyle(ce0.a.t0(), k00.a.h(l6.x.g(10), interfaceC3901qJ, 6), new FontWeight(800), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, companion5.e(), 0, k00.a.h(l6.x.g(12), interfaceC3901qJ, 6), null, null, null, 0, 0, null, 16613336, null);
                float f15 = 6;
                C3423nc.o(strB, e3.o(n2.j.c(s2.e(yVar.j(companion4, companion2.c()), l6.i.j(fJ4 * 1.2f), l6.i.j(fJ3 * 1.5f)), ce0.a.B0(), b3.g.c(l6.i.j(f15))), l6.i.j(f15), l6.i.j(f14)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901qJ, 0, 0, 131068);
                interfaceC3901qJ.y();
                interfaceC3901qJ.y();
                bVar = new e.b(0, 1, null);
                iQ = bVar.q(new SpanStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, null, 65368, null));
                try {
                    String name = product.getName();
                    if (name == null) {
                        name = "";
                    }
                    bVar.h(name);
                    bVar.n(iQ);
                    bVar.h("\n");
                    iQ = bVar.q(new SpanStyle(ce0.a.s(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, null, 65368, null));
                    try {
                        String shortDescription = product.getShortDescription();
                        if (shortDescription == null) {
                            shortDescription = "";
                        }
                        bVar.h(shortDescription);
                        bVar.n(iQ);
                        x5.e eVarR2 = bVar.r();
                        Boolean displayOnly = product.getDisplayOnly();
                        Boolean bool = Boolean.FALSE;
                        C3423nc.p(eVarR2, kotlin.jvm.internal.s.e(displayOnly, bool) ? companion4 : e3.n(companion4, l6.i.j(f11)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 4, 4, null, null, null, interfaceC3901qJ, 0, 221184, 475132);
                        interfaceC3901qJ = interfaceC3901qJ;
                        if (kotlin.jvm.internal.s.e(product.getDisplayOnly(), bool)) {
                            interfaceC3901qJ.Y(1276461427);
                            float fD = k00.a.d(36, 0.0f, new a.Max(l6.i.j(48), null), interfaceC3901qJ, 6, 1);
                            o4.m mVarC = j0Var.c(x3.i(companion4, l6.i.j(l6.i.j(f13) + fD)), companion2.g());
                            InterfaceC2455v0 interfaceC2455v0I3 = t2.s.i(companion2.o(), false);
                            int iHashCode5 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                            InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901qJ.t();
                            o4.m mVarE5 = o4.k.e(interfaceC3901qJ, mVarC);
                            z30.a<n5.g> aVarB5 = companion3.b();
                            if (interfaceC3901qJ.l() == null) {
                                C3873m.d();
                            }
                            interfaceC3901qJ.J();
                            if (interfaceC3901qJ.getInserting()) {
                                interfaceC3901qJ.M(aVarB5);
                            } else {
                                interfaceC3901qJ.u();
                            }
                            InterfaceC3901q interfaceC3901qC5 = C3970z5.c(interfaceC3901qJ);
                            C3970z5.i(interfaceC3901qC5, interfaceC2455v0I3, companion3.d());
                            C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion3.f());
                            C3970z5.d(interfaceC3901qC5, Integer.valueOf(iHashCode5), companion3.c());
                            C3970z5.g(interfaceC3901qC5, companion3.a());
                            C3970z5.i(interfaceC3901qC5, mVarE5, companion3.e());
                            if (productUiState.getIsInShop4Nop()) {
                                if (productUiState.getIsInShop4Nop()) {
                                    interfaceC3901qJ.Y(-1111212431);
                                    j.f fVarR2 = jVar.r(l6.i.j(f13));
                                    e.c cVarI = companion2.i();
                                    String str = null;
                                    o4.m mVarF = x3.f(companion4, 0.0f, 1, null);
                                    InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR2, cVarI, interfaceC3901qJ, 54);
                                    int iHashCode6 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
                                    InterfaceC3888o0 interfaceC3888o0T6 = interfaceC3901qJ.t();
                                    o4.m mVarE6 = o4.k.e(interfaceC3901qJ, mVarF);
                                    z30.a<n5.g> aVarB6 = companion3.b();
                                    if (interfaceC3901qJ.l() == null) {
                                        C3873m.d();
                                    }
                                    interfaceC3901qJ.J();
                                    if (interfaceC3901qJ.getInserting()) {
                                        interfaceC3901qJ.M(aVarB6);
                                    } else {
                                        interfaceC3901qJ.u();
                                    }
                                    InterfaceC3901q interfaceC3901qC6 = C3970z5.c(interfaceC3901qJ);
                                    C3970z5.i(interfaceC3901qC6, interfaceC2455v0B, companion3.d());
                                    C3970z5.i(interfaceC3901qC6, interfaceC3888o0T6, companion3.f());
                                    C3970z5.d(interfaceC3901qC6, Integer.valueOf(iHashCode6), companion3.c());
                                    C3970z5.g(interfaceC3901qC6, companion3.a());
                                    C3970z5.i(interfaceC3901qC6, mVarE6, companion3.e());
                                    u3 u3Var = u3.f70811a;
                                    String name2 = product.getName();
                                    if (name2 == null) {
                                        interfaceC3901qJ.Y(533546276);
                                        interfaceC3901qJ.R();
                                    } else {
                                        interfaceC3901qJ.Y(533546277);
                                        String strC2 = s5.f.c(nl.kruidvat.voordeelkaart.R.string.accessibility_cart_buttons_minus, new Object[]{String.valueOf(1), name2}, interfaceC3901qJ, 6);
                                        interfaceC3901qJ.R();
                                        str = strC2;
                                    }
                                    boolean zG2 = interfaceC3901qJ.G(aVar) | ((i18 & 3670016) == 1048576) | interfaceC3901qJ.G(product);
                                    Object objE6 = interfaceC3901qJ.E();
                                    if (zG2 || objE6 == companion.a()) {
                                        objE6 = new z30.a() { // from class: bd0.e
                                            @Override // z30.a
                                            public final Object invoke() {
                                                return m.o(aVar, onRemoveFreeProduct, product, interfaceC3848i2);
                                            }
                                        };
                                        interfaceC3901qJ.w(objE6);
                                    }
                                    C3210z3.n0(null, true, fD, str, (z30.a) objE6, interfaceC3901qJ, 48, 1);
                                    C3210z3.z0(t3.e(u3Var, companion4, 1.0f, false, 2, null), 1, fD, null, interfaceC3901qJ, 48, 8);
                                    boolean z13 = !u(interfaceC3848i22);
                                    boolean zG3 = interfaceC3901qJ.G(aVar) | ((i18 & 234881024) == 67108864);
                                    Object objE7 = interfaceC3901qJ.E();
                                    if (zG3 || objE7 == companion.a()) {
                                        objE7 = new z30.a() { // from class: bd0.f
                                            @Override // z30.a
                                            public final Object invoke() {
                                                return m.p(aVar, onShowAddWarning, interfaceC3848i22);
                                            }
                                        };
                                        interfaceC3901qJ.w(objE7);
                                    }
                                    C3210z3.v0(null, z13, fD, null, (z30.a) objE7, interfaceC3901qJ, 3072, 1);
                                    interfaceC3901qJ = interfaceC3901qJ;
                                    interfaceC3901qJ.y();
                                } else {
                                    interfaceC3901qJ.Y(-1124206298);
                                }
                                interfaceC3901qJ.R();
                            } else {
                                interfaceC3901qJ.Y(-1113048158);
                                boolean zL = l(interfaceC3848i2);
                                long jA = ce0.a.a();
                                long jU = ce0.a.U();
                                if (z12) {
                                    interfaceC3901qJ.Y(-728623316);
                                    strC = s5.f.b(nl.kruidvat.voordeelkaart.R.string.free_product_add_button, interfaceC3901qJ, 6);
                                    interfaceC3901qJ.R();
                                } else {
                                    interfaceC3901qJ.Y(-728620331);
                                    strC = s5.f.c(nl.kruidvat.voordeelkaart.R.string.missing_points_button, new Object[]{Integer.valueOf(i19 - i11)}, interfaceC3901qJ, 6);
                                    interfaceC3901qJ.R();
                                }
                                String str2 = strC;
                                AccessibleIconParams accessibleIconParams = z12 ? new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_add_small, null, null, null, 14, null) : null;
                                TextStyle textStyle2 = new TextStyle(ce0.a.r(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.32d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16645976, null);
                                float fJ5 = l6.i.j(f15);
                                o4.m mVarH2 = x3.h(companion4, 0.0f, 1, null);
                                boolean zG4 = ((i18 & 29360128) == 8388608) | interfaceC3901qJ.G(product);
                                Object objE8 = interfaceC3901qJ.E();
                                if (zG4 || objE8 == companion.a()) {
                                    objE8 = new z30.a() { // from class: bd0.d
                                        @Override // z30.a
                                        public final Object invoke() {
                                            return m.n(onAddFreeProduct, product, interfaceC3848i2);
                                        }
                                    };
                                    interfaceC3901qJ.w(objE8);
                                }
                                C3007e2.h(str2, textStyle2, mVarH2, jU, jA, 0L, 0.0f, null, z12, accessibleIconParams, null, null, false, fD, fJ5, 0.0f, null, 0, null, zL, false, null, null, (z30.a) objE8, interfaceC3901qJ, 28032, 24576, 0, 7838944);
                                interfaceC3901qJ = interfaceC3901qJ;
                                interfaceC3901qJ.R();
                            }
                            interfaceC3901qJ.y();
                        } else {
                            interfaceC3901qJ.Y(1265575653);
                        }
                        interfaceC3901qJ.R();
                        interfaceC3901qJ.y();
                        if (w(interfaceC3848i23)) {
                            interfaceC3901qJ.Y(1718201453);
                            Object objE9 = interfaceC3901qJ.E();
                            if (objE9 == companion.a()) {
                                objE9 = new z30.a() { // from class: bd0.g
                                    @Override // z30.a
                                    public final Object invoke() {
                                        return m.q(interfaceC3848i23);
                                    }
                                };
                                interfaceC3901qJ.w(objE9);
                            }
                            textBottomSheetItem3 = textBottomSheetItem;
                            textBottomSheetItem4 = textBottomSheetItem2;
                            InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
                            a9.p(null, null, null, null, 0L, 0L, null, null, 0L, 0.0f, false, 0.0f, false, null, null, (z30.a) objE9, null, null, null, null, h4.m.e(2028324992, true, new z30.r() { // from class: bd0.h
                                @Override // z30.r
                                public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                                    return m.r(textBottomSheetItem3, textBottomSheetItem4, (o4.m) obj2, (z30.a) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                                }
                            }, interfaceC3901qJ, 54), interfaceC3901q2, 0, 196608, 6, 1015807);
                            interfaceC3901qJ = interfaceC3901q2;
                        } else {
                            textBottomSheetItem3 = textBottomSheetItem;
                            textBottomSheetItem4 = textBottomSheetItem2;
                            interfaceC3901qJ.Y(1703068431);
                        }
                        interfaceC3901qJ.R();
                        if (C3804c0.m()) {
                            C3804c0.p();
                        }
                        mVar3 = mVar5;
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: bd0.i
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return m.s(mVar3, productUiState, i11, z11, textBottomSheetItem3, textBottomSheetItem4, onRemoveFreeProduct, onAddFreeProduct, onShowAddWarning, onGetDetails, i12, i13, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean l(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(z30.l lVar, Product product, InterfaceC3848i2 interfaceC3848i2) {
        lVar.invoke(product);
        x(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(z30.l lVar, Product product, InterfaceC3848i2 interfaceC3848i2) {
        if (!l(interfaceC3848i2)) {
            t(interfaceC3848i2, true);
            lVar.invoke(product);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(c5.a aVar, z30.l lVar, Product product, InterfaceC3848i2 interfaceC3848i2) {
        aVar.a(c5.b.INSTANCE.f());
        if (!l(interfaceC3848i2)) {
            t(interfaceC3848i2, true);
            lVar.invoke(product);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(c5.a aVar, z30.a aVar2, InterfaceC3848i2 interfaceC3848i2) {
        aVar.a(c5.b.INSTANCE.f());
        v(interfaceC3848i2, true);
        aVar2.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(InterfaceC3848i2 interfaceC3848i2) {
        x(interfaceC3848i2, false);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(b.TextBottomSheetItem textBottomSheetItem, b.TextBottomSheetItem textBottomSheetItem2, o4.m mod, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(mod, "mod");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(mod) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 131) != 130, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2028324992, i12, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.FreeOnlineProductItemComposable.<anonymous> (FreeOnlineProductItemComposable.kt:363)");
            }
            float f11 = 16;
            o4.m mVarI = v2.i(e3.p(e3.r(x3.h(mod, 0.0f, 1, null), 0.0f, l6.i.j(f11), 0.0f, l6.i.j(8), 5, null), l6.i.j(f11), 0.0f, 2, null), v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarI);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            y(textBottomSheetItem, interfaceC3901q, 0);
            y(textBottomSheetItem2, interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(o4.m mVar, ProductUiState productUiState, int i11, boolean z11, b.TextBottomSheetItem textBottomSheetItem, b.TextBottomSheetItem textBottomSheetItem2, z30.l lVar, z30.l lVar2, z30.a aVar, z30.l lVar3, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        k(mVar, productUiState, i11, z11, textBottomSheetItem, textBottomSheetItem2, lVar, lVar2, aVar, lVar3, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean u(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void v(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean w(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void x(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    public static final void y(final b.TextBottomSheetItem textBottomSheetItem, InterfaceC3901q interfaceC3901q, final int i11) {
        InterfaceC3901q interfaceC3901q2;
        float f11;
        int i12;
        MainTabActivity mainTabActivity;
        int i13;
        InterfaceC3901q interfaceC3901q3;
        final MainTabActivity mainTabActivity2;
        o4.m mVarL;
        int i14;
        float fJ;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1536660131);
        int i15 = (i11 & 6) == 0 ? (interfaceC3901qJ.G(textBottomSheetItem) ? 4 : 2) | i11 : i11;
        if (interfaceC3901qJ.q((i15 & 3) != 2, i15 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1536660131, i15, -1, "nl.kruidvat.customer.app.ui.mykruidvat.shop4nop.Shop4NopAdditionalDetailsComposable (FreeOnlineProductItemComposable.kt:378)");
            }
            if (textBottomSheetItem == null) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    interfaceC3878m4M.a(new z30.p() { // from class: bd0.j
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return m.z(textBottomSheetItem, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            boolean zBooleanValue = ((Boolean) interfaceC3901qJ.Q(z1.a())).booleanValue();
            interfaceC3901qJ.Y(-1168520582);
            xj0.a aVarI = ij0.f.i(interfaceC3901qJ, 0);
            interfaceC3901qJ.Y(-1633490746);
            boolean zX = interfaceC3901qJ.X(null) | interfaceC3901qJ.X(aVarI);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = xj0.a.c(aVarI, kotlin.jvm.internal.o0.c(nl.kruidvat.customer.app.core.c.class), null, null, 4, null);
                interfaceC3901qJ.w(objE);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.R();
            if (zBooleanValue) {
                objE = null;
            }
            final nl.kruidvat.customer.app.core.c cVar = (nl.kruidvat.customer.app.core.c) objE;
            Object objQ = interfaceC3901qJ.Q(d0.f.a());
            MainTabActivity mainTabActivity3 = objQ instanceof MainTabActivity ? (MainTabActivity) objQ : null;
            float f12 = 8;
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f12));
            m.Companion companion = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, o4.e.INSTANCE.k(), interfaceC3901qJ, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, companion);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            MainTabActivity mainTabActivity4 = mainTabActivity3;
            String sheetTitle = textBottomSheetItem.getSheetTitle();
            if (sheetTitle == null) {
                interfaceC3901qJ.Y(2112964182);
                interfaceC3901qJ.R();
                mainTabActivity = mainTabActivity4;
                f11 = f12;
                i12 = 0;
            } else {
                interfaceC3901qJ.Y(2112964183);
                f11 = f12;
                i12 = 0;
                mainTabActivity = mainTabActivity4;
                C3423nc.o(sheetTitle, null, ce0.a.u0(), null, l6.x.g(24), null, FontWeight.INSTANCE.b(), ce0.c.b(), 0L, null, null, l6.x.g(30), 0, false, 0, 0, null, null, interfaceC3901qJ, 14180736, 48, 259882);
                interfaceC3901qJ = interfaceC3901qJ;
                l30.j0 j0Var2 = l30.j0.f45804a;
                interfaceC3901qJ.R();
            }
            interfaceC3901qJ.Y(206719534);
            int i16 = i12;
            for (Object obj : textBottomSheetItem.d()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    kotlin.collections.u.x();
                }
                APDGroup aPDGroup = (APDGroup) obj;
                String title = aPDGroup.getTitle();
                if (title == null || x60.r.q0(title)) {
                    i13 = 24;
                    interfaceC3901qJ.Y(-2050874846);
                } else {
                    interfaceC3901qJ.Y(-2034403833);
                    String title2 = aPDGroup.getTitle();
                    m.Companion companion3 = o4.m.INSTANCE;
                    if (i16 == 0) {
                        fJ = l6.i.j(i12);
                        i14 = 24;
                    } else {
                        i14 = 24;
                        fJ = l6.i.j(24);
                    }
                    InterfaceC3901q interfaceC3901q4 = interfaceC3901qJ;
                    i13 = i14;
                    C3423nc.o(title2, e3.r(companion3, 0.0f, fJ, 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(i14), new FontWeight(700), null, null, ce0.c.b(), null, l6.x.e(0.24d), null, null, null, 0L, null, null, null, 0, 0, l6.x.g(32), null, null, null, 0, 0, null, 16645976, null), interfaceC3901q4, 0, 0, 131068);
                    interfaceC3901qJ = interfaceC3901q4;
                }
                interfaceC3901qJ.R();
                interfaceC3901qJ.Y(206739829);
                int i18 = 0;
                for (Object obj2 : aPDGroup.a()) {
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        kotlin.collections.u.x();
                    }
                    APDSubSection aPDSubSection = (APDSubSection) obj2;
                    String title3 = aPDSubSection.getTitle();
                    if (title3 == null || x60.r.q0(title3)) {
                        interfaceC3901qJ.Y(-767744689);
                    } else {
                        interfaceC3901qJ.Y(-750593009);
                        String title4 = aPDSubSection.getTitle();
                        interfaceC3901qJ.Y(807078178);
                        o4.m mVarR = e3.r(o4.m.INSTANCE, 0.0f, i18 == 0 ? l6.i.j(f11) : l6.i.j(i13), 0.0f, 0.0f, 13, null);
                        final String url = aPDSubSection.getUrl();
                        if (url == null || x60.r.q0(url)) {
                            url = null;
                        }
                        if (url == null) {
                            interfaceC3901qJ.Y(1201497894);
                            interfaceC3901qJ.R();
                            mVarL = null;
                            mainTabActivity2 = mainTabActivity;
                        } else {
                            interfaceC3901qJ.Y(1201497895);
                            mainTabActivity2 = mainTabActivity;
                            boolean zG = interfaceC3901qJ.G(cVar) | interfaceC3901qJ.G(mainTabActivity2) | interfaceC3901qJ.X(url);
                            Object objE2 = interfaceC3901qJ.E();
                            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                                objE2 = new z30.a() { // from class: bd0.k
                                    @Override // z30.a
                                    public final Object invoke() {
                                        return m.A(cVar, mainTabActivity2, url);
                                    }
                                };
                                interfaceC3901qJ.w(objE2);
                            }
                            mVarL = ee0.l0.l(mVarR, (z30.a) objE2);
                            interfaceC3901qJ.R();
                        }
                        if (mVarL != null) {
                            mVarR = mVarL;
                        }
                        interfaceC3901qJ.R();
                        InterfaceC3901q interfaceC3901q5 = interfaceC3901qJ;
                        mainTabActivity = mainTabActivity2;
                        C3423nc.o(title4, mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.b(), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q5, 0, 0, 131068);
                        interfaceC3901qJ = interfaceC3901q5;
                    }
                    interfaceC3901qJ.R();
                    String content = aPDSubSection.getContent();
                    if (content == null) {
                        interfaceC3901qJ.Y(-749558850);
                        interfaceC3901qJ.R();
                        interfaceC3901q3 = interfaceC3901qJ;
                    } else {
                        interfaceC3901qJ.Y(-749558849);
                        lf.h(content, null, new TextStyle(ce0.a.u0(), l6.x.g(16), null, null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646108, null), false, interfaceC3901qJ, 0, 10);
                        interfaceC3901q3 = interfaceC3901qJ;
                        l30.j0 j0Var3 = l30.j0.f45804a;
                        interfaceC3901q3.R();
                    }
                    interfaceC3901qJ = interfaceC3901q3;
                    i18 = i19;
                }
                interfaceC3901qJ.R();
                i16 = i17;
                i12 = 0;
            }
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M2 = interfaceC3901q2.m();
        if (interfaceC3878m4M2 != null) {
            interfaceC3878m4M2.a(new z30.p() { // from class: bd0.l
                @Override // z30.p
                public final Object invoke(Object obj3, Object obj4) {
                    return m.B(textBottomSheetItem, i11, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(b.TextBottomSheetItem textBottomSheetItem, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        y(textBottomSheetItem, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
