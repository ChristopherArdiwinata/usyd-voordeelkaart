package nl.kruidvat.customer.app.ui.gandalf.composable;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfButtonComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfExtendedBannerCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC3745h1;
import kotlin.C1421b;
import kotlin.C2982b7;
import kotlin.C3007e2;
import kotlin.C3126q1;
import kotlin.C3154t2;
import kotlin.C3423nc;
import kotlin.C3735e0;
import kotlin.C3757l1;
import kotlin.C3780w;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3724a1;
import kotlin.InterfaceC3764o;
import kotlin.InterfaceC3777u0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import n5.g;
import o4.e;
import o4.m;
import t2.j;
import x5.TextStyle;

/* JADX INFO: compiled from: ExtendedBannerCarouselComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aI\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/aswgandalf/model/GandalfExtendedBannerCarouselComponent;", "component", "Lkotlin/Function1;", "", "Ll30/j0;", "onClickUrl", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "onComponentButtonClick", "j", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfExtendedBannerCarouselComponent;Lz30/l;Lz30/l;Lz3/q;II)V", "Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "banner", "Lkotlin/Function0;", "s", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;Lz30/a;Lz3/q;II)V", "", "isTalkbackActive", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y0 {

    /* JADX INFO: compiled from: ExtendedBannerCarouselComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.composable.ExtendedBannerCarouselComposableKt$ExtendedBannerCarouselComposable$1$4$1$1", f = "ExtendedBannerCarouselComposable.kt", l = {153}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f53960b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC3745h1 abstractC3745h1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f53960b = abstractC3745h1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f53960b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f53959a;
            if (i11 == 0) {
                l30.v.b(obj);
                AbstractC3745h1 abstractC3745h1 = this.f53960b;
                this.f53959a = 1;
                if (AbstractC3745h1.p(abstractC3745h1, 0, 0.0f, null, this, 6, null) == objF) {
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

    /* JADX INFO: compiled from: ExtendedBannerCarouselComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.composable.ExtendedBannerCarouselComposableKt$ExtendedBannerCarouselComposable$1$4$1$2", f = "ExtendedBannerCarouselComposable.kt", l = {159}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f53962b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractC3745h1 abstractC3745h1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f53962b = abstractC3745h1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f53962b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f53961a;
            if (i11 == 0) {
                l30.v.b(obj);
                AbstractC3745h1 abstractC3745h1 = this.f53962b;
                int iA = abstractC3745h1.A() + 1;
                this.f53961a = 1;
                if (AbstractC3745h1.p(abstractC3745h1, iA, 0.0f, null, this, 6, null) == objF) {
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

    public static final void j(o4.m mVar, final GandalfExtendedBannerCarouselComponent component, final z30.l<? super String, l30.j0> onClickUrl, final z30.l<? super GandalfComponent, l30.j0> onComponentButtonClick, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        List listN;
        o4.m mVar4;
        int i14;
        t2.j0 j0Var;
        f70.o0 o0Var;
        int i15;
        String str;
        int i16;
        kotlin.jvm.internal.s.i(component, "component");
        kotlin.jvm.internal.s.i(onClickUrl, "onClickUrl");
        kotlin.jvm.internal.s.i(onComponentButtonClick, "onComponentButtonClick");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1312700545);
        int i17 = i12 & 1;
        if (i17 != 0) {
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
            i13 |= interfaceC3901qJ.G(component) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onClickUrl) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(onComponentButtonClick) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        int i18 = i13;
        if (interfaceC3901qJ.q((i18 & 1171) != 1170, i18 & 1)) {
            o4.m mVar5 = i17 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1312700545, i18, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ExtendedBannerCarouselComposable (ExtendedBannerCarouselComposable.kt:61)");
            }
            List<GandalfComponent> gandalfBanners = component.getGandalfBanners();
            if (gandalfBanners != null) {
                listN = new ArrayList();
                for (Object obj : gandalfBanners) {
                    if (obj instanceof GandalfPromoBannerComponent) {
                        listN.add(obj);
                    }
                }
            } else {
                listN = null;
            }
            if (listN == null) {
                listN = kotlin.collections.u.n();
            }
            final List list = listN;
            boolean zG = interfaceC3901qJ.G(list);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.p0
                    @Override // z30.a
                    public final Object invoke() {
                        return Integer.valueOf(y0.k(list));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            final AbstractC3745h1 abstractC3745h1N = C3757l1.n(0, 0.0f, (z30.a) objE, interfaceC3901qJ, 0, 3);
            Object objE2 = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE2 == companion.a()) {
                objE2 = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE2);
            }
            f70.o0 o0Var2 = (f70.o0) objE2;
            InterfaceC3848i2<Boolean> interfaceC3848i2E = c80.d.e(null, interfaceC3901qJ, 0, 1);
            o4.m mVarH = t2.x3.h(mVar5, 0.0f, 1, null);
            j.m mVarK = t2.j.f70622a.k();
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion2.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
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
            t2.j0 j0Var2 = t2.j0.f70646a;
            String header = component.getHeader();
            if (header == null) {
                interfaceC3901qJ.Y(1295893988);
                interfaceC3901qJ.R();
                mVar4 = mVar5;
                j0Var = j0Var2;
                o0Var = o0Var2;
                i15 = 16;
                i14 = i18;
                str = null;
            } else {
                interfaceC3901qJ.Y(1295893989);
                o4.m mVarR = t2.e3.r(o4.m.INSTANCE, l6.i.j(16), 0.0f, 0.0f, 0.0f, 14, null);
                Object objE3 = interfaceC3901qJ.E();
                if (objE3 == companion.a()) {
                    objE3 = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.q0
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return y0.m((u5.i0) obj2);
                        }
                    };
                    interfaceC3901qJ.w(objE3);
                }
                mVar4 = mVar5;
                i14 = i18;
                j0Var = j0Var2;
                o0Var = o0Var2;
                i15 = 16;
                str = null;
                C3423nc.o(header, u5.w.d(mVarR, false, (z30.l) objE3, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), FontWeight.INSTANCE.b(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
                interfaceC3901qJ = interfaceC3901qJ;
                l30.j0 j0Var3 = l30.j0.f45804a;
                interfaceC3901qJ.R();
            }
            float f11 = i15;
            InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
            C3735e0.g(abstractC3745h1N, null, t2.e3.e(l6.i.j(f11)), InterfaceC3764o.a.f88775a, 0, l6.i.j(8), null, C3780w.f88845a.b(abstractC3745h1N, InterfaceC3724a1.INSTANCE.a(0), null, null, 0.0f, interfaceC3901q2, C3780w.f88846b << 15, 28), false, false, null, null, null, null, h4.m.e(1331031032, true, new z30.r() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.r0
                @Override // z30.r
                public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                    return y0.n(list, onClickUrl, (InterfaceC3777u0) obj2, ((Integer) obj3).intValue(), (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                }
            }, interfaceC3901q2, 54), interfaceC3901q2, 200064, 24576, 16210);
            interfaceC3901qJ = interfaceC3901q2;
            GandalfButtonComponent button = component.getButton();
            String buttonText = button != null ? button.getButtonText() : str;
            if (buttonText == null || buttonText.length() == 0) {
                i16 = 1292641035;
                interfaceC3901qJ.Y(1292641035);
            } else {
                interfaceC3901qJ.Y(1297092232);
                o4.m mVarI = t2.x3.i(t2.e3.r(o4.m.INSTANCE, l6.i.j(f11), l6.i.j(f11), 0.0f, 0.0f, 12, null), l6.i.j(48));
                long jY = ce0.a.Y();
                TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(21), FontWeight.INSTANCE.b(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null);
                long jI = ce0.a.i();
                AccessibleIconParams accessibleIconParams = new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.ic_chevron_right_brand, null, null, null, 14, null);
                boolean zG2 = ((i14 & 7168) == 2048) | interfaceC3901qJ.G(component);
                Object objE4 = interfaceC3901qJ.E();
                if (zG2 || objE4 == companion.a()) {
                    objE4 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.s0
                        @Override // z30.a
                        public final Object invoke() {
                            return y0.p(onComponentButtonClick, component);
                        }
                    };
                    interfaceC3901qJ.w(objE4);
                }
                i16 = 1292641035;
                C3007e2.h(buttonText, textStyle, mVarI, jY, 0L, jI, 0.0f, null, false, accessibleIconParams, null, null, false, 0.0f, 0.0f, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE4, interfaceC3901qJ, 200064, 0, 0, 8388048);
                interfaceC3901qJ = interfaceC3901qJ;
            }
            interfaceC3901qJ.R();
            if (abstractC3745h1N.N() > 1) {
                interfaceC3901qJ.Y(1297884344);
                if (l(interfaceC3848i2E)) {
                    interfaceC3901qJ.Y(1297891784);
                    InterfaceC3901q interfaceC3901q3 = interfaceC3901qJ;
                    C3154t2.j(abstractC3745h1N, t2.e3.r(j0Var.c(o4.m.INSTANCE, companion2.g()), 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0L, 0L, interfaceC3901q3, 0, 12);
                    interfaceC3901qJ = interfaceC3901q3;
                    interfaceC3901qJ.R();
                } else {
                    interfaceC3901qJ.Y(1298174256);
                    o4.m mVarR2 = t2.e3.r(j0Var.c(o4.m.INSTANCE, companion2.g()), 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
                    final f70.o0 o0Var3 = o0Var;
                    boolean zX = interfaceC3901qJ.X(abstractC3745h1N) | interfaceC3901qJ.G(list) | interfaceC3901qJ.G(o0Var3);
                    Object objE5 = interfaceC3901qJ.E();
                    if (zX || objE5 == companion.a()) {
                        objE5 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.t0
                            @Override // z30.a
                            public final Object invoke() {
                                return y0.q(abstractC3745h1N, list, o0Var3);
                            }
                        };
                        interfaceC3901qJ.w(objE5);
                    }
                    C2982b7.p(mVarR2, abstractC3745h1N, (z30.a) objE5, interfaceC3901qJ, 0, 0);
                    interfaceC3901qJ.R();
                }
            } else {
                interfaceC3901qJ.Y(i16);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.u0
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return y0.r(mVar3, component, onClickUrl, onComponentButtonClick, i11, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int k(List list) {
        return list.size();
    }

    private static final boolean l(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(List list, final z30.l lVar, InterfaceC3777u0 HorizontalPager, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        kotlin.jvm.internal.s.i(HorizontalPager, "$this$HorizontalPager");
        if (C3804c0.m()) {
            C3804c0.q(1331031032, i12, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ExtendedBannerCarouselComposable.<anonymous>.<anonymous> (ExtendedBannerCarouselComposable.kt:103)");
        }
        final GandalfPromoBannerComponent gandalfPromoBannerComponent = (GandalfPromoBannerComponent) list.get(i11);
        o4.m mVarH = t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null);
        boolean zX = interfaceC3901q.X(lVar) | interfaceC3901q.G(gandalfPromoBannerComponent);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.v0
                @Override // z30.a
                public final Object invoke() {
                    return y0.o(lVar, gandalfPromoBannerComponent);
                }
            };
            interfaceC3901q.w(objE);
        }
        s(mVarH, gandalfPromoBannerComponent, (z30.a) objE, interfaceC3901q, 6, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(z30.l lVar, GandalfPromoBannerComponent gandalfPromoBannerComponent) {
        String urlLink = gandalfPromoBannerComponent.getUrlLink();
        if (urlLink == null) {
            urlLink = "";
        }
        lVar.invoke(urlLink);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(z30.l lVar, GandalfExtendedBannerCarouselComponent gandalfExtendedBannerCarouselComponent) {
        lVar.invoke(gandalfExtendedBannerCarouselComponent);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(AbstractC3745h1 abstractC3745h1, List list, f70.o0 o0Var) {
        if (abstractC3745h1.A() == list.size() - 1) {
            f70.k.d(o0Var, null, null, new a(abstractC3745h1, null), 3, null);
        } else {
            f70.k.d(o0Var, null, null, new b(abstractC3745h1, null), 3, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(o4.m mVar, GandalfExtendedBannerCarouselComponent gandalfExtendedBannerCarouselComponent, z30.l lVar, z30.l lVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(mVar, gandalfExtendedBannerCarouselComponent, lVar, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void s(o4.m mVar, final GandalfPromoBannerComponent gandalfPromoBannerComponent, final z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        GandalfPromoBannerComponent gandalfPromoBannerComponent2;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        String str;
        m.Companion companion;
        o4.m mVar4;
        boolean z11;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1689042583);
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
            gandalfPromoBannerComponent2 = gandalfPromoBannerComponent;
            i13 |= interfaceC3901qJ.G(gandalfPromoBannerComponent2) ? 32 : 16;
        } else {
            gandalfPromoBannerComponent2 = gandalfPromoBannerComponent;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar5 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1689042583, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ExtendedBannerComposable (ExtendedBannerCarouselComposable.kt:174)");
            }
            o4.m mVarH = t2.x3.h(mVar5, 0.0f, 1, null);
            String backgroundColor = gandalfPromoBannerComponent2.getBackgroundColor();
            o4.m mVarD = n2.j.d(mVarH, backgroundColor != null ? C1421b.a(backgroundColor) : ce0.a.c(), null, 2, null);
            boolean z12 = (i13 & 896) == 256;
            Object objE = interfaceC3901qJ.E();
            if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.w0
                    @Override // z30.a
                    public final Object invoke() {
                        return y0.t(aVar);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVarD, (z30.a) objE);
            e.Companion companion2 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            t2.y yVar = t2.y.f70889a;
            m.Companion companion4 = o4.m.INSTANCE;
            o4.m mVarN = t2.e3.n(t2.x3.h(companion4, 0.0f, 1, null), l6.i.j(16));
            t2.j jVar = t2.j.f70622a;
            InterfaceC2455v0 interfaceC2455v0B = t2.q3.b(jVar.j(), companion2.l(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarN);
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
            t2.u3 u3Var = t2.u3.f70811a;
            o4.m mVarA = u3Var.a(companion4, 1.0f, false);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(jVar.k(), companion2.k(), interfaceC3901qJ, 0);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901qJ.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901qJ, mVarA);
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
            String headline = gandalfPromoBannerComponent2.getHeadline();
            if (headline == null) {
                interfaceC3901qJ.Y(-2029037680);
                interfaceC3901qJ.R();
                mVar4 = mVar5;
                companion = companion4;
                interfaceC3901q2 = interfaceC3901qJ;
                z11 = false;
                str = null;
            } else {
                interfaceC3901qJ.Y(-2029037679);
                o4.m mVarH2 = t2.x3.h(companion4, 0.0f, 1, null);
                long jG = l6.x.g(20);
                b6.m mVarA2 = ce0.c.a();
                FontWeight fontWeight = new FontWeight(800);
                String headerColor = gandalfPromoBannerComponent2.getHeaderColor();
                str = null;
                interfaceC3901q2 = interfaceC3901qJ;
                companion = companion4;
                mVar4 = mVar5;
                z11 = false;
                C3423nc.o(headline, mVarH2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(headerColor != null ? C1421b.a(headerColor) : ce0.a.u0(), jG, fontWeight, null, null, mVarA2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), interfaceC3901q2, 48, 0, 131068);
                l30.j0 j0Var2 = l30.j0.f45804a;
                interfaceC3901q2.R();
            }
            interfaceC3901q2.y();
            o4.m mVarA3 = u3Var.a(t2.x3.i(companion, l6.i.j(104)), 1.0f, z11);
            GandalfImage media = gandalfPromoBannerComponent.getMedia();
            C3126q1.b(media != null ? media.getUrl() : str, mVarA3, null, null, InterfaceC2414l.INSTANCE.c(), null, null, interfaceC3901q2, 24576, 108);
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.x0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return y0.u(mVar3, gandalfPromoBannerComponent, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(o4.m mVar, GandalfPromoBannerComponent gandalfPromoBannerComponent, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        s(mVar, gandalfPromoBannerComponent, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
