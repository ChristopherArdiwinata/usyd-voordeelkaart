package ed0;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import java.io.File;
import java.net.URLEncoder;
import java.util.List;
import kotlin.AbstractC1895y1;
import kotlin.C1424e;
import kotlin.C1803a0;
import kotlin.C1815d0;
import kotlin.C1851m0;
import kotlin.C1864p1;
import kotlin.C1876s1;
import kotlin.C1878t;
import kotlin.C3238b7;
import kotlin.C3804c0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.ToolbarItem;
import kotlin.aa;
import kotlin.coroutines.Continuation;
import kotlin.rg;

/* JADX INFO: compiled from: OrderHostScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a{\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012²\u0006\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00108\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onBack", "", "orderDetailsCode", "onOpenCustomerService", "onBackHome", "Lkotlin/Function1;", "onOpenCard", "onCheckLoyaltyPoints", "Lna0/h;", "cartState", "r", "(Lo4/m;Lz30/a;Ljava/lang/String;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lna0/h;Lz3/q;II)V", "Ljava/io/File;", "pdfFile", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z4 {

    /* JADX INFO: compiled from: OrderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderHostScreenKt$OrderHostScreen$1$1$1$1$1", f = "OrderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f26158b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z30.a<l30.j0> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f26158b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f26158b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f26157a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f26158b.invoke();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OrderHostScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.orders.OrderHostScreenKt$OrderHostScreen$1$1$4$1$1", f = "OrderHostScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a<l30.j0> f26160b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z30.a<l30.j0> aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f26160b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f26160b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f26159a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            this.f26160b.invoke();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 A(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 B(C1803a0 navArgument) {
        kotlin.jvm.internal.s.i(navArgument, "$this$navArgument");
        navArgument.d(AbstractC1895y1.f25285q);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(o4.m mVar, final C1876s1 c1876s1, InterfaceC2205g composable, C1815d0 navBackStackEntry, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(navBackStackEntry, "navBackStackEntry");
        if (C3804c0.m()) {
            C3804c0.q(-964287696, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrderHostScreen.<anonymous>.<anonymous>.<anonymous> (OrderHostScreen.kt:118)");
        }
        Bundle bundleB = navBackStackEntry.b();
        final String string = bundleB != null ? bundleB.getString("invoiceUrl") : null;
        if (string == null) {
            string = "";
        }
        final Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = C3886n5.e(null, null, 2, null);
            interfaceC3901q.w(objE);
        }
        final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
        C3238b7.f(t2.x3.f(mVar, 0.0f, 1, null), h4.m.e(143245036, true, new z30.p() { // from class: ed0.l4
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return z4.F(context, c1876s1, interfaceC3848i2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }, interfaceC3901q, 54), null, null, null, 0, 0L, 0L, null, h4.m.e(154602369, true, new z30.q() { // from class: ed0.m4
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return z4.I(string, interfaceC3848i2, (t2.h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, interfaceC3901q, 54), interfaceC3901q, 805306416, 508);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    private static final File D(InterfaceC3848i2<File> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void E(InterfaceC3848i2<File> interfaceC3848i2, File file) {
        interfaceC3848i2.setValue(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(final Context context, final C1876s1 c1876s1, final InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(143245036, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrderHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrderHostScreen.kt:128)");
            }
            long jC = ce0.a.c();
            o4.m mVarD = n2.j.d(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), ce0.a.c(), null, 2, null);
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_share, interfaceC3901q, 6);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_share, interfaceC3901q, 6);
            long jB = ce0.a.B();
            boolean zG = interfaceC3901q.G(context);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: ed0.n4
                    @Override // z30.a
                    public final Object invoke() {
                        return z4.G(interfaceC3848i2, context);
                    }
                };
                interfaceC3901q.w(objE);
            }
            List listE = kotlin.collections.u.e(new ToolbarItem(cVarC, jB, strB, (z30.a) objE, false, null, 48, null));
            boolean zG2 = interfaceC3901q.G(c1876s1);
            Object objE2 = interfaceC3901q.E();
            if (zG2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.a() { // from class: ed0.o4
                    @Override // z30.a
                    public final Object invoke() {
                        return z4.H(c1876s1);
                    }
                };
                interfaceC3901q.w(objE2);
            }
            rg.h(mVarD, jC, false, null, null, null, null, 0L, listE, false, null, (z30.a) objE2, interfaceC3901q, (z4.c.f91912g << 24) | 54, 0, 1788);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G(InterfaceC3848i2 interfaceC3848i2, Context context) {
        File fileD = D(interfaceC3848i2);
        if (fileD != null) {
            ee0.q0.a(fileD, context);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(C1876s1 c1876s1) {
        c1876s1.V();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(String str, final InterfaceC3848i2 interfaceC3848i2, t2.h3 innerPadding, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(innerPadding, "innerPadding");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(innerPadding) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(154602369, i12, -1, "nl.kruidvat.customer.app.ui.orders.OrderHostScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrderHostScreen.kt:150)");
            }
            o4.m mVarF = t2.x3.f(t2.e3.l(o4.m.INSTANCE, innerPadding), 0.0f, 1, null);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: ed0.p4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return z4.J(interfaceC3848i2, (File) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            aa.d(mVarF, str, null, null, null, null, (z30.l) objE, interfaceC3901q, 1572864, 60);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(InterfaceC3848i2 interfaceC3848i2, File file) {
        E(interfaceC3848i2, file);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(o4.m mVar, z30.a aVar, String str, z30.a aVar2, z30.a aVar3, z30.l lVar, z30.a aVar4, na0.h hVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        r(mVar, aVar, str, aVar2, aVar3, lVar, aVar4, hVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void r(o4.m r25, final z30.a<l30.j0> r26, java.lang.String r27, final z30.a<l30.j0> r28, final z30.a<l30.j0> r29, final z30.l<? super java.lang.String, l30.j0> r30, final z30.a<l30.j0> r31, final na0.h r32, kotlin.InterfaceC3901q r33, final int r34, final int r35) {
        /*
            Method dump skipped, instruction units count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ed0.z4.r(o4.m, z30.a, java.lang.String, z30.a, z30.a, z30.l, z30.a, na0.h, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(final z30.a aVar, final C1876s1 c1876s1, final z30.a aVar2, final String str, final z30.a aVar3, final z30.a aVar4, final z30.l lVar, final na0.h hVar, final o4.m mVar, C1864p1 KVNavHost) {
        kotlin.jvm.internal.s.i(KVNavHost, "$this$KVNavHost");
        g9.s.c(KVNavHost, x3.ORDER_HISTORY.getDestination(), null, null, null, null, null, null, null, h4.m.c(-391670872, true, new z30.r() { // from class: ed0.r4
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return z4.t(aVar, c1876s1, aVar2, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 254, null);
        g9.s.c(KVNavHost, x3.ORDER_DETAILS.getDestination(), kotlin.collections.u.q(C1878t.a("orderCode", new z30.l() { // from class: ed0.s4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return z4.v(str, (C1803a0) obj);
            }
        }), C1878t.a("isOnline", new z30.l() { // from class: ed0.t4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return z4.w((C1803a0) obj);
            }
        })), null, null, null, null, null, null, h4.m.c(639716177, true, new z30.r() { // from class: ed0.u4
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return z4.x(aVar, str, c1876s1, aVar3, aVar4, lVar, hVar, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 252, null);
        g9.s.c(KVNavHost, x3.ONLINE_INVOICE.getDestination(), kotlin.collections.u.e(C1878t.a("invoiceUrl", new z30.l() { // from class: ed0.v4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return z4.B((C1803a0) obj);
            }
        })), null, null, null, null, null, null, h4.m.c(-964287696, true, new z30.r() { // from class: ed0.w4
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return z4.C(mVar, c1876s1, (InterfaceC2205g) obj, (C1815d0) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 252, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(z30.a aVar, final C1876s1 c1876s1, z30.a aVar2, InterfaceC2205g composable, C1815d0 it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(it, "it");
        if (C3804c0.m()) {
            C3804c0.q(-391670872, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrderHostScreen.<anonymous>.<anonymous>.<anonymous> (OrderHostScreen.kt:61)");
        }
        boolean zX = interfaceC3901q.X(aVar);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new a(aVar, null);
            interfaceC3901q.w(objE);
        }
        C1424e.c(null, (z30.p) objE, interfaceC3901q, 0, 1);
        o4.m mVarF = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.p() { // from class: ed0.x4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return z4.u(c1876s1, (String) obj, ((Boolean) obj2).booleanValue());
                }
            };
            interfaceC3901q.w(objE2);
        }
        t5.q(mVarF, (z30.p) objE2, aVar2, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(C1876s1 c1876s1, String code, boolean z11) {
        kotlin.jvm.internal.s.i(code, "code");
        C1851m0.T(c1876s1, "ORDER_DETAILS/" + code + "/" + z11, null, null, 6, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(String str, C1803a0 navArgument) {
        kotlin.jvm.internal.s.i(navArgument, "$this$navArgument");
        navArgument.d(AbstractC1895y1.f25285q);
        navArgument.b(str);
        navArgument.c(true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(C1803a0 navArgument) {
        kotlin.jvm.internal.s.i(navArgument, "$this$navArgument");
        navArgument.d(AbstractC1895y1.f25282n);
        navArgument.b(Boolean.TRUE);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(z30.a aVar, final String str, final C1876s1 c1876s1, final z30.a aVar2, final z30.a aVar3, z30.l lVar, na0.h hVar, InterfaceC2205g composable, C1815d0 navBackStackEntry, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(composable, "$this$composable");
        kotlin.jvm.internal.s.i(navBackStackEntry, "navBackStackEntry");
        if (C3804c0.m()) {
            C3804c0.q(639716177, i11, -1, "nl.kruidvat.customer.app.ui.orders.OrderHostScreen.<anonymous>.<anonymous>.<anonymous> (OrderHostScreen.kt:81)");
        }
        Bundle bundleB = navBackStackEntry.b();
        String string = bundleB != null ? bundleB.getString("orderCode") : null;
        if (string == null) {
            string = "";
        }
        Bundle bundleB2 = navBackStackEntry.b();
        boolean z11 = bundleB2 != null ? bundleB2.getBoolean("isOnline") : false;
        boolean zX = interfaceC3901q.X(aVar);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new b(aVar, null);
            interfaceC3901q.w(objE);
        }
        C1424e.c(null, (z30.p) objE, interfaceC3901q, 0, 1);
        o4.m mVarF = t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null);
        boolean zX2 = interfaceC3901q.X(str) | interfaceC3901q.G(c1876s1) | interfaceC3901q.X(aVar2);
        Object objE2 = interfaceC3901q.E();
        if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new z30.a() { // from class: ed0.y4
                @Override // z30.a
                public final Object invoke() {
                    return z4.y(str, c1876s1, aVar2);
                }
            };
            interfaceC3901q.w(objE2);
        }
        z30.a aVar4 = (z30.a) objE2;
        boolean zG = interfaceC3901q.G(c1876s1);
        Object objE3 = interfaceC3901q.E();
        if (zG || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.l() { // from class: ed0.j4
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return z4.z(c1876s1, (String) obj);
                }
            };
            interfaceC3901q.w(objE3);
        }
        z30.l lVar2 = (z30.l) objE3;
        boolean zX3 = interfaceC3901q.X(aVar3);
        Object objE4 = interfaceC3901q.E();
        if (zX3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new z30.a() { // from class: ed0.k4
                @Override // z30.a
                public final Object invoke() {
                    return z4.A(aVar3);
                }
            };
            interfaceC3901q.w(objE4);
        }
        o3.S(mVarF, string, z11, aVar4, lVar2, (z30.a) objE4, lVar, hVar, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(String str, C1876s1 c1876s1, z30.a aVar) {
        if (str == null || str.length() == 0) {
            c1876s1.V();
        } else {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 z(C1876s1 c1876s1, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        C1851m0.T(c1876s1, "ONLINE_INVOICE/" + URLEncoder.encode(it), null, null, 6, null);
        return l30.j0.f45804a;
    }
}
