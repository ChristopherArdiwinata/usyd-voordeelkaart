package kotlin;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f70.o0;
import kotlin.C3246c0;
import kotlin.C3364jd;
import kotlin.C3423nc;
import kotlin.C3493s7;
import kotlin.C3503t2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.x;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import q30.b;
import t2.f0;
import t2.i0;
import t2.j;
import t2.t3;
import u5.g0;
import u5.w;
import v4.r1;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: tb0.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppBottomSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aS\u0010\f\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", OTUXParamsKeys.OT_UX_TITLE, "Lo4/m;", "modifier", "Lv3/s7;", "sheetState", "", "showDialog", "Lkotlin/Function0;", "Ll30/j0;", "onClose", "content", "h", "(Ljava/lang/String;Lo4/m;Lv3/s7;ZLz30/a;Lz30/p;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3179w {

    /* JADX INFO: renamed from: tb0.w$a */
    /* JADX INFO: compiled from: AppBottomSheet.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.AppBottomSheetKt$AppBottomSheet$2$1$2$1$1$1", f = "AppBottomSheet.kt", l = {R.styleable.AppCompatTheme_listChoiceIndicatorMultipleAnimated}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f73091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f73092c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C3493s7 c3493s7, z30.a<j0> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f73091b = c3493s7;
            this.f73092c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f73091b, this.f73092c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f73090a;
            if (i11 == 0) {
                v.b(obj);
                C3493s7 c3493s7 = this.f73091b;
                this.f73090a = 1;
                if (c3493s7.o(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            this.f73092c.invoke();
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(final java.lang.String r30, o4.m r31, kotlin.C3493s7 r32, boolean r33, final z30.a<l30.j0> r34, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r35, kotlin.InterfaceC3901q r36, final int r37, final int r38) {
        /*
            Method dump skipped, instruction units count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3179w.h(java.lang.String, o4.m, v3.s7, boolean, z30.a, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(p pVar, final String str, final o0 o0Var, final C3493s7 c3493s7, final z30.a aVar, i0 ModalBottomSheet, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(ModalBottomSheet, "$this$ModalBottomSheet");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1748915194, i11, -1, "nl.kruidvat.customer.app.ui.common.AppBottomSheet.<anonymous> (AppBottomSheet.kt:50)");
            }
            j.m mVarK = j.f70622a.k();
            m.Companion companion = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = f0.a(mVarK, e.INSTANCE.k(), interfaceC3901q, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = k.e(interfaceC3901q, companion);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3246c0.o(h4.m.e(1151147873, true, new p() { // from class: tb0.s
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3179w.k(str, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), null, C2995d0.f71715a.d(), h4.m.e(253352204, true, new q() { // from class: tb0.t
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C3179w.m(o0Var, c3493s7, aVar, (t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), 0.0f, null, C3364jd.f78397a.i(r1.INSTANCE.g(), 0L, 0L, 0L, 0L, 0L, interfaceC3901q, (C3364jd.f78407k << 18) | 6, 62), null, interfaceC3901q, 3462, 178);
            pVar.invoke(interfaceC3901q, 0);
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
    public static final j0 k(String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1151147873, i11, -1, "nl.kruidvat.customer.app.ui.common.AppBottomSheet.<anonymous>.<anonymous>.<anonymous> (AppBottomSheet.kt:61)");
            }
            if (str == null) {
                interfaceC3901q.Y(-1467529438);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1467529437);
                m.Companion companion = o4.m.INSTANCE;
                Object objE = interfaceC3901q.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new l() { // from class: tb0.v
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C3179w.l((u5.i0) obj);
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                C3423nc.o(str, w.d(companion, false, (l) objE, 1, null), 0L, null, x.g(17), null, FontWeight.INSTANCE.b(), null, x.e(0.5d), null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 102260736, 0, 261804);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(u5.i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.r(semantics);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(final o0 o0Var, final C3493s7 c3493s7, final z30.a aVar, t3 CenterAlignedTopAppBar, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(CenterAlignedTopAppBar, "$this$CenterAlignedTopAppBar");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(253352204, i11, -1, "nl.kruidvat.customer.app.ui.common.AppBottomSheet.<anonymous>.<anonymous>.<anonymous> (AppBottomSheet.kt:71)");
            }
            boolean zG = interfaceC3901q.G(o0Var) | interfaceC3901q.X(c3493s7) | interfaceC3901q.X(aVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: tb0.u
                    @Override // z30.a
                    public final Object invoke() {
                        return C3179w.n(o0Var, c3493s7, aVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3503t2.c((z30.a) objE, null, false, null, null, null, C2995d0.f71715a.c(), interfaceC3901q, 1572864, 62);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(o0 o0Var, C3493s7 c3493s7, z30.a aVar) {
        f70.k.d(o0Var, null, null, new a(c3493s7, aVar, null), 3, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(String str, o4.m mVar, C3493s7 c3493s7, boolean z11, z30.a aVar, p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(str, mVar, c3493s7, z11, aVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
