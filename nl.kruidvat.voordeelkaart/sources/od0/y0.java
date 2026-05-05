package od0;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.AbstractC1837i2;
import kotlin.C1815d0;
import kotlin.C1819e0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.a9;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.model.modiface.ModiFaceMediaComponent;
import od0.q;
import tc0.ModifaceUiState;

/* JADX INFO: compiled from: ModifaceSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aK\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0011²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Ltc0/c;", "modifaceUseCase", "", "productCode", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "Lkotlin/Function1;", "onSelectProduct", "o", "(Lo4/m;Ltc0/c;Ljava/lang/String;Lz30/a;Lz30/l;Lz3/q;II)V", "", "isBackVisible", "Ltc0/a;", "uiState", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {

    /* JADX INFO: compiled from: ModifaceSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ModifaceSheetKt$ModifaceSheet$1$1", f = "ModifaceSheet.kt", l = {R.styleable.AppCompatTheme_colorControlNormal}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ tc0.c f57852b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(tc0.c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f57852b = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f57852b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f57851a;
            if (i11 == 0) {
                l30.v.b(obj);
                tc0.c cVar = this.f57852b;
                this.f57851a = 1;
                if (tc0.c.d(cVar, null, this, 1, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ModifaceSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ModifaceSheetKt$ModifaceSheet$4$1$1$1$1$1", f = "ModifaceSheet.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ tc0.c f57854b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(tc0.c cVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f57854b = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f57854b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f57853a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f57854b.getModiFaceManager().k();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ModifaceSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ModifaceSheetKt$ModifaceSheet$4$1$1$1$2$1$1", f = "ModifaceSheet.kt", l = {R.styleable.AppCompatTheme_ratingBarStyleIndicator}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ tc0.c f57856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f57857c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(tc0.c cVar, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f57856b = cVar;
            this.f57857c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f57856b, this.f57857c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f57855a;
            if (i11 == 0) {
                l30.v.b(obj);
                tc0.c cVar = this.f57856b;
                String str = this.f57857c;
                this.f57855a = 1;
                if (cVar.f(str, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ModifaceSheet.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.productdetail.ModifaceSheetKt$ModifaceSheet$4$1$1$1$3$1$1", f = "ModifaceSheet.kt", l = {R.styleable.AppCompatTheme_spinnerDropDownItemStyle}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f57858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ tc0.c f57859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f57860c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(tc0.c cVar, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f57859b = cVar;
            this.f57860c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f57859b, this.f57860c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f57858a;
            if (i11 == 0) {
                l30.v.b(obj);
                tc0.c cVar = this.f57859b;
                String str = this.f57860c;
                this.f57858a = 1;
                if (cVar.f(str, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(z30.a aVar) {
        if (aVar != null) {
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(InterfaceC3848i2 interfaceC3848i2, final tc0.c cVar, final z30.l lVar, final z30.a aVar, final InterfaceC3928t5 interfaceC3928t5, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-2105064060, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ModifaceSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModifaceSheet.kt:118)");
        }
        q(interfaceC3848i2, true);
        long jU0 = ce0.a.u0();
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: od0.l0
                @Override // z30.a
                public final Object invoke() {
                    return y0.C();
                }
            };
            interfaceC3901q.w(objE);
        }
        eb0.i.e(jU0, (z30.a) objE, h4.m.e(1992022292, true, new z30.p() { // from class: od0.m0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return y0.D(cVar, lVar, aVar, interfaceC3928t5, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }, interfaceC3901q, 54), interfaceC3901q, 438, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(tc0.c cVar, z30.l lVar, final z30.a aVar, InterfaceC3928t5 interfaceC3928t5, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1992022292, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ModifaceSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModifaceSheet.kt:123)");
            }
            ModifaceUiState modifaceUiStateR = r(interfaceC3928t5);
            boolean zX = interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: od0.o0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.E(aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            g0.d(cVar, modifaceUiStateR, null, lVar, (z30.a) objE, interfaceC3901q, 384);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(z30.a aVar) {
        if (aVar != null) {
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(o4.m mVar, tc0.c cVar, String str, z30.a aVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        o(mVar, cVar, str, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void o(o4.m mVar, final tc0.c modifaceUseCase, final String productCode, final z30.a<l30.j0> onDismiss, final z30.l<? super String, l30.j0> onSelectProduct, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        z30.a aVar;
        kotlin.jvm.internal.s.i(modifaceUseCase, "modifaceUseCase");
        kotlin.jvm.internal.s.i(productCode, "productCode");
        kotlin.jvm.internal.s.i(onDismiss, "onDismiss");
        kotlin.jvm.internal.s.i(onSelectProduct, "onSelectProduct");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1467239747);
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
            i13 |= interfaceC3901qJ.G(modifaceUseCase) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(productCode) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onDismiss) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onSelectProduct) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1467239747, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.ModifaceSheet (ModifaceSheet.kt:49)");
            }
            final C1876s1 c1876s1B = g9.t.b(new AbstractC1837i2[0], interfaceC3901qJ, 0);
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            l30.j0 j0Var = l30.j0.f45804a;
            boolean zG = interfaceC3901qJ.G(modifaceUseCase);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new a(modifaceUseCase, null);
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.f(j0Var, (z30.p) objE2, interfaceC3901qJ, 6);
            int i15 = i13;
            boolean z11 = false;
            final InterfaceC3928t5 interfaceC3928t5C = v8.a.c(modifaceUseCase.g(), null, null, null, interfaceC3901qJ, 0, 7);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.sheet_virtual_tryon_title, interfaceC3901qJ, 6);
            long jC = ce0.a.c();
            boolean zP = p(interfaceC3848i2);
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_close, interfaceC3901qJ, 6);
            if (p(interfaceC3848i2)) {
                interfaceC3901qJ.Y(657949763);
                boolean zG2 = interfaceC3901qJ.G(c1876s1B);
                Object objE3 = interfaceC3901qJ.E();
                if (zG2 || objE3 == companion.a()) {
                    objE3 = new z30.a() { // from class: od0.k0
                        @Override // z30.a
                        public final Object invoke() {
                            return y0.s(c1876s1B);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                interfaceC3901qJ.R();
                aVar = (z30.a) objE3;
            } else {
                interfaceC3901qJ.Y(658013498);
                interfaceC3901qJ.R();
                aVar = null;
            }
            boolean zG3 = interfaceC3901qJ.G(modifaceUseCase);
            if ((i15 & 7168) == 2048) {
                z11 = true;
            }
            boolean z12 = zG3 | z11;
            Object objE4 = interfaceC3901qJ.E();
            if (z12 || objE4 == companion.a()) {
                objE4 = new z30.a() { // from class: od0.p0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.t(modifaceUseCase, onDismiss);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            o4.m mVar5 = mVar4;
            a9.p(mVar5, null, cVarC, null, jC, 0L, null, null, 0L, 0.0f, false, 0.0f, zP, strB, aVar, (z30.a) objE4, null, null, null, null, h4.m.e(-210954677, true, new z30.r() { // from class: od0.q0
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return y0.u(c1876s1B, modifaceUseCase, interfaceC3928t5C, productCode, onSelectProduct, interfaceC3848i2, (o4.m) obj, (z30.a) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, (i15 & 14) | 24576 | (z4.c.f91912g << 6), 0, 6, 987114);
            interfaceC3901qJ = interfaceC3901qJ;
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
            interfaceC3878m4M.a(new z30.p() { // from class: od0.r0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y0.F(mVar3, modifaceUseCase, productCode, onDismiss, onSelectProduct, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean p(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void q(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final ModifaceUiState r(InterfaceC3928t5<ModifaceUiState> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(C1876s1 c1876s1) {
        c1876s1.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(tc0.c cVar, z30.a aVar) {
        cVar.getModiFaceManager().k();
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(final C1876s1 c1876s1, final tc0.c cVar, final InterfaceC3928t5 interfaceC3928t5, final String str, final z30.l lVar, final InterfaceC3848i2 interfaceC3848i2, o4.m mdf, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(mdf, "mdf");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(mdf) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? 32 : 16;
        }
        int i13 = i12;
        if (interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-210954677, i13, -1, "nl.kruidvat.customer.app.ui.productdetail.ModifaceSheet.<anonymous> (ModifaceSheet.kt:74)");
            }
            o4.m mVarD = n2.j.d(mdf, ce0.a.c(), null, 2, null);
            q.c cVar2 = q.c.INSTANCE;
            boolean zG = interfaceC3901q.G(cVar) | interfaceC3901q.X(interfaceC3928t5) | interfaceC3901q.X(str) | interfaceC3901q.G(c1876s1) | interfaceC3901q.X(lVar) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                z30.l lVar2 = new z30.l() { // from class: od0.s0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return y0.v(cVar, str, c1876s1, interfaceC3848i2, interfaceC3928t5, lVar, aVar, (C1864p1) obj);
                    }
                };
                interfaceC3901q.w(lVar2);
                objE = lVar2;
            }
            g9.s0.u(c1876s1, cVar2, mVarD, null, null, null, null, null, null, null, null, (z30.l) objE, interfaceC3901q, 0, 0, 2040);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(final tc0.c cVar, final String str, final C1876s1 c1876s1, final InterfaceC3848i2 interfaceC3848i2, final InterfaceC3928t5 interfaceC3928t5, final z30.l lVar, final z30.a aVar, C1864p1 NavHost) {
        kotlin.jvm.internal.s.i(NavHost, "$this$NavHost");
        h4.f fVarC = h4.m.c(734181324, true, new z30.r() { // from class: od0.t0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return y0.w(cVar, str, c1876s1, interfaceC3848i2, interfaceC3928t5, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        });
        g9.s.a(NavHost, kotlin.jvm.internal.o0.c(q.c.class), kotlin.collections.r0.i(), kotlin.collections.u.n(), null, null, null, null, null, fVarC);
        h4.f fVarC2 = h4.m.c(1092585347, true, new z30.r() { // from class: od0.u0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return y0.z(cVar, lVar, aVar, interfaceC3848i2, interfaceC3928t5, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        });
        g9.s.a(NavHost, kotlin.jvm.internal.o0.c(q.Model.class), kotlin.collections.r0.i(), kotlin.collections.u.n(), null, null, null, null, null, fVarC2);
        h4.f fVarC3 = h4.m.c(-2105064060, true, new z30.r() { // from class: od0.v0
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return y0.B(interfaceC3848i2, cVar, lVar, aVar, interfaceC3928t5, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        });
        g9.s.a(NavHost, kotlin.jvm.internal.o0.c(q.a.class), kotlin.collections.r0.i(), kotlin.collections.u.n(), null, null, null, null, null, fVarC3);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(final tc0.c cVar, final String str, final C1876s1 c1876s1, InterfaceC3848i2 interfaceC3848i2, InterfaceC3928t5 interfaceC3928t5, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(734181324, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ModifaceSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModifaceSheet.kt:81)");
        }
        q(interfaceC3848i2, false);
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = C3833g1.j(p30.i.f60821a, interfaceC3901q);
            interfaceC3901q.w(objE);
        }
        final f70.o0 o0Var = (f70.o0) objE;
        l30.j0 j0Var = l30.j0.f45804a;
        boolean zG = interfaceC3901q.G(cVar);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == companion.a()) {
            objE2 = new b(cVar, null);
            interfaceC3901q.w(objE2);
        }
        C3833g1.f(j0Var, (z30.p) objE2, interfaceC3901q, 6);
        List<ModiFaceMediaComponent> listE = r(interfaceC3928t5).e();
        boolean zG2 = interfaceC3901q.G(o0Var) | interfaceC3901q.G(cVar) | interfaceC3901q.X(str) | interfaceC3901q.G(c1876s1);
        Object objE3 = interfaceC3901q.E();
        if (zG2 || objE3 == companion.a()) {
            objE3 = new z30.l() { // from class: od0.w0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return y0.x(o0Var, c1876s1, cVar, str, (String) obj);
                }
            };
            interfaceC3901q.w(objE3);
        }
        z30.l lVar = (z30.l) objE3;
        boolean zG3 = interfaceC3901q.G(o0Var) | interfaceC3901q.G(cVar) | interfaceC3901q.X(str) | interfaceC3901q.G(c1876s1);
        Object objE4 = interfaceC3901q.E();
        if (zG3 || objE4 == companion.a()) {
            objE4 = new z30.a() { // from class: od0.x0
                @Override // z30.a
                public final Object invoke() {
                    return y0.y(o0Var, c1876s1, cVar, str);
                }
            };
            interfaceC3901q.w(objE4);
        }
        j0.c(listE, lVar, (z30.a) objE4, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(f70.o0 o0Var, C1876s1 c1876s1, tc0.c cVar, String str, String imageUrl) {
        kotlin.jvm.internal.s.i(imageUrl, "imageUrl");
        f70.k.d(o0Var, f70.e1.b(), null, new c(cVar, str, null), 2, null);
        C1851m0.S(c1876s1, new q.Model(imageUrl), null, null, 6, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(f70.o0 o0Var, C1876s1 c1876s1, tc0.c cVar, String str) {
        f70.k.d(o0Var, f70.e1.b(), null, new d(cVar, str, null), 2, null);
        C1851m0.S(c1876s1, q.a.INSTANCE, null, null, 6, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(tc0.c cVar, z30.l lVar, final z30.a aVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3928t5 interfaceC3928t5, InterfaceC2205g composable, C1815d0 backStackEntry, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(backStackEntry, "backStackEntry");
        if (C3804c0.m()) {
            C3804c0.q(1092585347, i11, -1, "nl.kruidvat.customer.app.ui.productdetail.ModifaceSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ModifaceSheet.kt:106)");
        }
        q(interfaceC3848i2, true);
        q.Model model = (q.Model) C1819e0.a(backStackEntry, kotlin.jvm.internal.o0.c(q.Model.class));
        ModifaceUiState modifaceUiStateR = r(interfaceC3928t5);
        String imageUrl = model.getImageUrl();
        boolean zX = interfaceC3901q.X(aVar);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: od0.n0
                @Override // z30.a
                public final Object invoke() {
                    return y0.A(aVar);
                }
            };
            interfaceC3901q.w(objE);
        }
        g0.d(cVar, modifaceUiStateR, imageUrl, lVar, (z30.a) objE, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }
}
