package yd0;

import b6.FontWeight;
import c6.TextFieldValue;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.C3423nc;
import kotlin.C3503t2;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.g3;
import o4.m;
import t2.e3;
import x5.TextStyle;

/* JADX INFO: compiled from: StoreSearchComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0097\u0001\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0018²\u0006\f\u0010\u0015\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lc6/t0;", "textFieldValue", "", "placeHolder", "", "isEditing", "isSearching", "Lt4/o;", "focusManager", "Lkotlin/Function1;", "Ll30/j0;", "onTextChange", "Lkotlin/Function0;", "onClearSearch", "onRetrieveUserPosition", "onKeyboardClose", "onSearch", "u", "(Lo4/m;Lc6/t0;Ljava/lang/String;ZZLt4/o;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz3/q;III)V", "isPressed", "Lnl/kruidvat/customer/utils/p;", "job", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o2 {

    /* JADX INFO: compiled from: StoreSearchComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.store.StoreSearchComposableKt$StoreSearchComposable$2$1", f = "StoreSearchComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f90669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Boolean> f90670b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3928t5<Boolean> interfaceC3928t5, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f90670b = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f90670b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f90669a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (o2.v(this.f90670b)) {
                e90.a.f25306a.a(new c90.e());
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(TextFieldValue textFieldValue, z30.l lVar, t4.o oVar, g3 KeyboardActions) {
        kotlin.jvm.internal.s.i(KeyboardActions, "$this$KeyboardActions");
        if (textFieldValue.l().length() > 0) {
            lVar.invoke(textFieldValue.l());
            t4.o.A(oVar, false, 1, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(z30.l lVar, InterfaceC3848i2 interfaceC3848i2, f70.o0 o0Var, InterfaceC3848i2 interfaceC3848i22, final z30.l lVar2, final TextFieldValue it) {
        kotlin.jvm.internal.s.i(it, "it");
        lVar.invoke(it);
        interfaceC3848i2.setValue(it.l());
        w(interfaceC3848i22).a();
        x(interfaceC3848i22, new nl.kruidvat.customer.utils.p());
        w(interfaceC3848i22).c(o0Var, 2000L, new z30.a() { // from class: yd0.a2
            @Override // z30.a
            public final Object invoke() {
                return o2.C(lVar2, it);
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(z30.l lVar, TextFieldValue textFieldValue) {
        lVar.invoke(textFieldValue.l());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(701047238, i11, -1, "nl.kruidvat.customer.app.ui.store.StoreSearchComposable.<anonymous>.<anonymous> (StoreSearchComposable.kt:140)");
            }
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            C3423nc.o(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), jG, FontWeight.INSTANCE.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(final z30.l lVar, final String str, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1764713721, i11, -1, "nl.kruidvat.customer.app.ui.store.StoreSearchComposable.<anonymous>.<anonymous> (StoreSearchComposable.kt:153)");
            }
            boolean zX = interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: yd0.y1
                    @Override // z30.a
                    public final Object invoke() {
                        return o2.F(lVar, interfaceC3848i2);
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar = (z30.a) objE;
            m.Companion companion = o4.m.INSTANCE;
            boolean zX2 = interfaceC3901q.X(str);
            Object objE2 = interfaceC3901q.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: yd0.z1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return o2.G(str, (u5.i0) obj);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            C3503t2.c(aVar, u5.w.d(companion, false, (z30.l) objE2, 1, null), false, null, null, null, l.f90606a.e(), interfaceC3901q, 1572864, 60);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(z30.l lVar, InterfaceC3848i2 interfaceC3848i2) {
        lVar.invoke(interfaceC3848i2.getValue());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        u5.g0.b0(semantics, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(boolean z11, final z30.a aVar, final String str, final z30.a aVar2, final String str2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(64492616, i11, -1, "nl.kruidvat.customer.app.ui.store.StoreSearchComposable.<anonymous>.<anonymous> (StoreSearchComposable.kt:175)");
            }
            if (z11) {
                interfaceC3901q.Y(1449192693);
                boolean zX = interfaceC3901q.X(aVar);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: yd0.b2
                        @Override // z30.a
                        public final Object invoke() {
                            return o2.I(aVar);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                z30.a aVar3 = (z30.a) objE;
                m.Companion companion = o4.m.INSTANCE;
                boolean zX2 = interfaceC3901q.X(str);
                Object objE2 = interfaceC3901q.E();
                if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.l() { // from class: yd0.c2
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return o2.J(str, (u5.i0) obj);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                C3503t2.c(aVar3, u5.w.d(companion, false, (z30.l) objE2, 1, null), false, null, null, null, l.f90606a.f(), interfaceC3901q, 1572864, 60);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1449777787);
                boolean zX3 = interfaceC3901q.X(aVar2);
                Object objE3 = interfaceC3901q.E();
                if (zX3 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    objE3 = new z30.a() { // from class: yd0.d2
                        @Override // z30.a
                        public final Object invoke() {
                            return o2.K(aVar2);
                        }
                    };
                    interfaceC3901q.w(objE3);
                }
                z30.a aVar4 = (z30.a) objE3;
                m.Companion companion2 = o4.m.INSTANCE;
                boolean zX4 = interfaceC3901q.X(str2);
                Object objE4 = interfaceC3901q.E();
                if (zX4 || objE4 == InterfaceC3901q.INSTANCE.a()) {
                    objE4 = new z30.l() { // from class: yd0.e2
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return o2.L(str2, (u5.i0) obj);
                        }
                    };
                    interfaceC3901q.w(objE4);
                }
                C3503t2.c(aVar4, u5.w.d(companion2, false, (z30.l) objE4, 1, null), false, null, null, null, l.f90606a.d(), interfaceC3901q, 1572864, 60);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        u5.g0.b0(semantics, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        u5.g0.b0(semantics, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O(final z30.a aVar, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(-116104057, i11, -1, "nl.kruidvat.customer.app.ui.store.StoreSearchComposable.<anonymous>.<anonymous> (StoreSearchComposable.kt:215)");
        }
        m.Companion companion = o4.m.INSTANCE;
        boolean zX = interfaceC3901q.X(aVar);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: yd0.w1
                @Override // z30.a
                public final Object invoke() {
                    return o2.P(aVar);
                }
            };
            interfaceC3901q.w(objE);
        }
        o4.m mVarR = e3.r(n2.f0.p(companion, false, null, null, null, (z30.a) objE, 15, null), l6.i.j(8), 0.0f, 0.0f, 0.0f, 14, null);
        Object objE2 = interfaceC3901q.E();
        if (objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.l() { // from class: yd0.x1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return o2.Q((u5.i0) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        o4.m mVarD = u5.w.d(mVarR, false, (z30.l) objE2, 1, null);
        String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.store_search_abort, interfaceC3901q, 6);
        int iA = i6.j.INSTANCE.a();
        long jG = l6.x.g(13);
        long jG2 = l6.x.g(16);
        C3423nc.o(strB, mVarD, 0L, null, 0L, null, null, null, 0L, null, i6.j.h(iA), 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 130044);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R(o4.m mVar, TextFieldValue textFieldValue, String str, boolean z11, boolean z12, t4.o oVar, z30.l lVar, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.l lVar2, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        u(mVar, textFieldValue, str, z11, z12, oVar, lVar, aVar, aVar2, aVar3, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void u(o4.m r123, final c6.TextFieldValue r124, final java.lang.String r125, boolean r126, boolean r127, final t4.o r128, final z30.l<? super c6.TextFieldValue, l30.j0> r129, final z30.a<l30.j0> r130, final z30.a<l30.j0> r131, z30.a<l30.j0> r132, final z30.l<? super java.lang.String, l30.j0> r133, kotlin.InterfaceC3901q r134, final int r135, final int r136, final int r137) {
        /*
            Method dump skipped, instruction units count: 1422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yd0.o2.u(o4.m, c6.t0, java.lang.String, boolean, boolean, t4.o, z30.l, z30.a, z30.a, z30.a, z30.l, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    private static final nl.kruidvat.customer.utils.p w(InterfaceC3848i2<nl.kruidvat.customer.utils.p> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void x(InterfaceC3848i2<nl.kruidvat.customer.utils.p> interfaceC3848i2, nl.kruidvat.customer.utils.p pVar) {
        interfaceC3848i2.setValue(pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(t4.o oVar, InterfaceC3928t5 interfaceC3928t5) {
        if (v(interfaceC3928t5)) {
            oVar.C(true);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(String str, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, str);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int M(int i11) {
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int N(int i11) {
        return i11;
    }
}
