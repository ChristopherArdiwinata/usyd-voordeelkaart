package kotlin;

import b3.g;
import com.adyen.threeds2.R;
import f70.o0;
import i2.CubicBezierEasing;
import i2.e;
import i2.l;
import i2.t2;
import kotlin.AbstractC3745h1;
import kotlin.C3342i6;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3835g3;
import kotlin.C3905q3;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.i;
import o4.e;
import q30.b;
import t2.j;
import t2.x3;
import v2.r0;
import z30.p;
import z30.r;

/* JADX INFO: renamed from: tb0.b7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVImageBannerAnimatedIndicator.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0010²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u000f\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Ly2/h1;", "pagerState", "Lkotlin/Function0;", "Ll30/j0;", "onAnimationFinished", "p", "(Lo4/m;Ly2/h1;Lz30/a;Lz3/q;II)V", "", "currentPage", "h", "(Lz30/a;ILz3/q;I)V", "", "progress", "progressAnimation", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2982b7 {

    /* JADX INFO: renamed from: tb0.b7$a */
    /* JADX INFO: compiled from: KVImageBannerAnimatedIndicator.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVImageBannerAnimatedIndicatorKt$KVAnimatedLinearProgressIndicator$3$1", f = "KVImageBannerAnimatedIndicator.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f71531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3827f2 f71532b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3827f2 interfaceC3827f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f71532b = interfaceC3827f2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f71532b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f71531a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            C2982b7.j(this.f71532b, 1.0f);
            return j0.f45804a;
        }
    }

    private static final void h(final z30.a<j0> aVar, final int i11, InterfaceC3901q interfaceC3901q, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-68123672);
        if ((i12 & 6) == 0) {
            i13 = (interfaceC3901qJ.G(aVar) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901qJ.d(i11) ? 32 : 16;
        }
        int i14 = i13;
        if (interfaceC3901qJ.q((i14 & 19) != 18, i14 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-68123672, i14, -1, "nl.kruidvat.customer.app.ui.common.KVAnimatedLinearProgressIndicator (KVImageBannerAnimatedIndicator.kt:63)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3835g3.a(0.0f);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3827f2 interfaceC3827f2 = (InterfaceC3827f2) objE;
            float fI = i(interfaceC3827f2);
            t2 t2VarL = l.l(4000, 0, new CubicBezierEasing(1.0f, 1.0f, 1.0f, 1.0f), 2, null);
            boolean z11 = (i14 & 14) == 4;
            Object objE2 = interfaceC3901qJ.E();
            if (z11 || objE2 == companion.a()) {
                objE2 = new z30.l() { // from class: tb0.x6
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2982b7.k(aVar, interfaceC3827f2, ((Float) obj).floatValue());
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            final InterfaceC3928t5<Float> interfaceC3928t5E = e.e(fI, t2VarL, 0.0f, "", (z30.l) objE2, interfaceC3901qJ, 3120, 4);
            long j11 = ce0.a.j();
            long jQ = ce0.a.Q();
            float fJ = i.j(0);
            o4.m mVarA = s4.f.a(x3.i(x3.w(o4.m.INSTANCE, k00.a.g(80, interfaceC3901qJ, 6)), k00.a.g(8, interfaceC3901qJ, 6)), g.c(k00.a.g(8, interfaceC3901qJ, 6)));
            boolean zX = interfaceC3901qJ.X(interfaceC3928t5E);
            Object objE3 = interfaceC3901qJ.E();
            if (zX || objE3 == companion.a()) {
                objE3 = new z30.a() { // from class: tb0.y6
                    @Override // z30.a
                    public final Object invoke() {
                        return Float.valueOf(C2982b7.m(interfaceC3928t5E));
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            z30.a aVar2 = (z30.a) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = new z30.l() { // from class: tb0.z6
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2982b7.n((x4.f) obj);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            C3342i6.p(aVar2, mVarA, jQ, j11, 0, fJ, (z30.l) objE4, interfaceC3901qJ, 1772928, 16);
            Integer numValueOf = Integer.valueOf(i11);
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = new a(interfaceC3827f2, null);
                interfaceC3901qJ.w(objE5);
            }
            C3833g1.f(numValueOf, (p) objE5, interfaceC3901qJ, (i14 >> 3) & 14);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.a7
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2982b7.o(aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float i(InterfaceC3827f2 interfaceC3827f2) {
        return interfaceC3827f2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(InterfaceC3827f2 interfaceC3827f2, float f11) {
        interfaceC3827f2.J(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(z30.a aVar, InterfaceC3827f2 interfaceC3827f2, float f11) {
        aVar.invoke();
        j(interfaceC3827f2, 0.0f);
        return j0.f45804a;
    }

    private static final float l(InterfaceC3928t5<Float> interfaceC3928t5) {
        return interfaceC3928t5.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float m(InterfaceC3928t5 interfaceC3928t5) {
        return l(interfaceC3928t5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(x4.f LinearProgressIndicator) {
        s.i(LinearProgressIndicator, "$this$LinearProgressIndicator");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(aVar, i11, interfaceC3901q, C3905q3.a(i12 | 1));
        return j0.f45804a;
    }

    public static final void p(o4.m mVar, final AbstractC3745h1 pagerState, final z30.a<j0> onAnimationFinished, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        s.i(pagerState, "pagerState");
        s.i(onAnimationFinished, "onAnimationFinished");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(321807063);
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
            i13 |= interfaceC3901qJ.X(pagerState) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onAnimationFinished) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                mVar2 = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(321807063, i13, -1, "nl.kruidvat.customer.app.ui.common.KVImageBannerAnimatedIndicator (KVImageBannerAnimatedIndicator.kt:37)");
            }
            e.c cVarI = o4.e.INSTANCE.i();
            j.f fVarR = j.f70622a.r(i.j(8));
            boolean z11 = ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | ((i13 & 896) == 256);
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: tb0.u6
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2982b7.q(pagerState, onAnimationFinished, (r0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            v2.e.h(mVar2, null, null, false, fVarR, cVarI, null, false, null, (z30.l) objE, interfaceC3901qJ, (i13 & 14) | 221184, 462);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        final o4.m mVar3 = mVar2;
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: tb0.v6
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2982b7.s(mVar3, pagerState, onAnimationFinished, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(final AbstractC3745h1 abstractC3745h1, final z30.a aVar, r0 LazyRow) {
        s.i(LazyRow, "$this$LazyRow");
        r0.i(LazyRow, abstractC3745h1.N(), null, null, h4.m.c(295047851, true, new r() { // from class: tb0.w6
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return C2982b7.r(abstractC3745h1, aVar, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(AbstractC3745h1 abstractC3745h1, z30.a aVar, v2.f items, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        s.i(items, "$this$items");
        if ((i12 & 48) == 0) {
            i12 |= interfaceC3901q.d(i11) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 145) != 144, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(295047851, i12, -1, "nl.kruidvat.customer.app.ui.common.KVImageBannerAnimatedIndicator.<anonymous>.<anonymous>.<anonymous> (KVImageBannerAnimatedIndicator.kt:45)");
            }
            if (i11 == abstractC3745h1.A()) {
                interfaceC3901q.Y(-2027443061);
                h(aVar, abstractC3745h1.A(), interfaceC3901q, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-2027250799);
                t2.s.b(n2.j.d(x3.r(s4.f.a(o4.m.INSTANCE, g.f()), k00.a.g(8, interfaceC3901q, 6)), ce0.a.j(), null, 2, null), interfaceC3901q, 0);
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
    public static final j0 s(o4.m mVar, AbstractC3745h1 abstractC3745h1, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        p(mVar, abstractC3745h1, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
