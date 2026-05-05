package nl.kruidvat.customer.app.ui.gandalf.composable;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfButtonComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfImageCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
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
import kotlin.C3886n5;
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

/* JADX INFO: compiled from: ImageCarouselComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a3\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0015²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfImageCarouselComponent;", "component", "", "creativeSlotPrefix", "Lkotlin/Function1;", "Ll30/j0;", "onClickUrl", "m", "(Lcom/ovolab/aswgandalf/model/GandalfImageCarouselComponent;Ljava/lang/String;Lz30/l;Lz3/q;I)V", "Lo4/m;", "modifier", "Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;", "banner", "Lkotlin/Function0;", "onClick", "j", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfPromoBannerComponent;Lz30/a;Lz3/q;II)V", "", "isRestarting", "isTalkbackActive", "isVisible", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q1 {

    /* JADX INFO: compiled from: ImageCarouselComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.composable.ImageCarouselComposableKt$ImageCarouselComposable$1$1$1$1", f = "ImageCarouselComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f53700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f53701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ GandalfImageCarouselComponent f53702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ GandalfPromoBannerComponent f53703e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f53704f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f53705g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i11, String str, GandalfImageCarouselComponent gandalfImageCarouselComponent, GandalfPromoBannerComponent gandalfPromoBannerComponent, String str2, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f53700b = i11;
            this.f53701c = str;
            this.f53702d = gandalfImageCarouselComponent;
            this.f53703e = gandalfPromoBannerComponent;
            this.f53704f = str2;
            this.f53705g = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f53700b, this.f53701c, this.f53702d, this.f53703e, this.f53704f, this.f53705g, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f53699a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f53700b == 0 || !q1.o(this.f53705g)) {
                d80.a.f23479a.l(this.f53701c, this.f53702d, this.f53703e, this.f53700b, this.f53704f);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ImageCarouselComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.composable.ImageCarouselComposableKt$ImageCarouselComposable$1$2$1$1", f = "ImageCarouselComposable.kt", l = {166}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f53707b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractC3745h1 abstractC3745h1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f53707b = abstractC3745h1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f53707b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f53706a;
            if (i11 == 0) {
                l30.v.b(obj);
                AbstractC3745h1 abstractC3745h1 = this.f53707b;
                this.f53706a = 1;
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

    /* JADX INFO: compiled from: ImageCarouselComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.gandalf.composable.ImageCarouselComposableKt$ImageCarouselComposable$1$2$1$2", f = "ImageCarouselComposable.kt", l = {173}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f53708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC3745h1 f53709b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AbstractC3745h1 abstractC3745h1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f53709b = abstractC3745h1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f53709b, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f53708a;
            if (i11 == 0) {
                l30.v.b(obj);
                AbstractC3745h1 abstractC3745h1 = this.f53709b;
                int iA = abstractC3745h1.A() + 1;
                this.f53708a = 1;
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

    /* JADX WARN: Multi-variable type inference failed */
    private static final void j(o4.m mVar, final GandalfPromoBannerComponent gandalfPromoBannerComponent, final z30.a<l30.j0> aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        GandalfPromoBannerComponent gandalfPromoBannerComponent2;
        final o4.m mVar3;
        Integer num;
        int i14;
        m.Companion companion;
        String url;
        m.Companion companion2;
        int i15;
        String str;
        o4.m mVar4;
        Integer num2;
        int i16;
        int i17;
        int i18;
        m.Companion companion3;
        Object obj;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(709200709);
        int i19 = i12 & 1;
        if (i19 != 0) {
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
            o4.m mVar5 = i19 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(709200709, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ImageBannerComposable (ImageCarouselComposable.kt:187)");
            }
            o4.m mVarH = t2.x3.h(mVar5, 0.0f, 1, null);
            String backgroundColor = gandalfPromoBannerComponent2.getBackgroundColor();
            v4.r1 r1VarJ = backgroundColor != null ? v4.r1.j(C1421b.a(backgroundColor)) : null;
            if (r1VarJ != null) {
                mVarH = n2.j.d(mVarH, r1VarJ.getValue(), null, 2, null);
            }
            o4.m mVar6 = mVarH;
            boolean z11 = (i13 & 896) == 256;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.o1
                    @Override // z30.a
                    public final Object invoke() {
                        return q1.k(aVar);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarL = ee0.l0.l(mVar6, (z30.a) objE);
            e.Companion companion4 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion4.e(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarL);
            g.Companion companion5 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion5.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion5.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion5.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion5.c());
            C3970z5.g(interfaceC3901qC, companion5.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion5.e());
            t2.y yVar = t2.y.f70889a;
            GandalfImage backgroundImage = gandalfPromoBannerComponent2.getBackgroundImage();
            String url2 = backgroundImage != null ? backgroundImage.getUrl() : null;
            if (url2 == null) {
                interfaceC3901qJ.Y(2025710116);
                interfaceC3901qJ.R();
                num = null;
                i14 = i13;
            } else {
                interfaceC3901qJ.Y(2025710117);
                if (url2.length() == 0) {
                    num = null;
                    i14 = i13;
                } else {
                    num = null;
                    i14 = i13;
                    C3126q1.b(url2, t2.x3.f(o4.m.INSTANCE, 0.0f, 1, null), null, null, InterfaceC2414l.INSTANCE.a(), null, null, interfaceC3901qJ, 24624, 108);
                }
                l30.j0 j0Var = l30.j0.f45804a;
                interfaceC3901qJ.R();
            }
            m.Companion companion6 = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarH2 = t2.x3.h(t2.e3.o(companion6, l6.i.j(f11), l6.i.j(24)), 0.0f, 1, num);
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), companion4.k(), interfaceC3901qJ, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH2);
            z30.a<n5.g> aVarB2 = companion5.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0A, companion5.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion5.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion5.c());
            C3970z5.g(interfaceC3901qC2, companion5.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion5.e());
            t2.j0 j0Var2 = t2.j0.f70646a;
            o4.m mVarI = t2.x3.i(t2.x3.h(companion6, 0.0f, 1, num), l6.i.j(169));
            InterfaceC2414l interfaceC2414lE = InterfaceC2414l.INSTANCE.e();
            GandalfImage media = gandalfPromoBannerComponent.getMedia();
            if (media != null) {
                companion = companion6;
                url = media.getUrl();
            } else {
                companion = companion6;
                url = num;
            }
            C3126q1.b(url, mVarI, null, null, interfaceC2414lE, null, null, interfaceC3901qJ, 24624, 108);
            String headline = gandalfPromoBannerComponent.getHeadline();
            if (headline == null) {
                interfaceC3901qJ.Y(-1996124730);
                interfaceC3901qJ.R();
                mVar4 = mVar5;
                str = "text(...)";
                i17 = 6;
                num2 = num;
                i15 = 16;
                companion2 = companion;
                i16 = 2;
            } else {
                interfaceC3901qJ.Y(-1996124729);
                o4.m mVarR = t2.e3.r(companion, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
                companion2 = companion;
                String strW1 = yi0.a.c(headline).w1();
                kotlin.jvm.internal.s.h(strW1, "text(...)");
                int iC = c80.d.c(2, num, interfaceC3901qJ, 6, 2);
                int iB = i6.v.INSTANCE.b();
                long jG = l6.x.g(30);
                long jG2 = l6.x.g(36);
                b6.m mVarA = ce0.c.a();
                FontWeight fontWeight = new FontWeight(800);
                String headerColor = gandalfPromoBannerComponent.getHeaderColor();
                i15 = 16;
                str = "text(...)";
                mVar4 = mVar5;
                num2 = num;
                i16 = 2;
                i17 = 6;
                C3423nc.o(strW1, mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, iB, false, iC, 0, null, new TextStyle(headerColor != null ? C1421b.a(headerColor) : ce0.a.u0(), jG, fontWeight, null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 384, 110588);
                interfaceC3901qJ = interfaceC3901qJ;
                l30.j0 j0Var3 = l30.j0.f45804a;
                interfaceC3901qJ.R();
            }
            String content = gandalfPromoBannerComponent.getContent();
            if (content == null) {
                interfaceC3901qJ.Y(-1995474009);
                interfaceC3901qJ.R();
                i18 = 8;
            } else {
                interfaceC3901qJ.Y(-1995474008);
                o4.m mVarR2 = t2.e3.r(companion2, 0.0f, l6.i.j(8), 0.0f, 0.0f, 13, null);
                String strW12 = yi0.a.c(content).w1();
                kotlin.jvm.internal.s.h(strW12, str);
                int iC2 = c80.d.c(i16, num2, interfaceC3901qJ, i17, i16);
                int iB2 = i6.v.INSTANCE.b();
                long jG3 = l6.x.g(20);
                long jG4 = l6.x.g(26);
                b6.m mVarA2 = ce0.c.a();
                FontWeight fontWeight2 = new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE);
                String headerColor2 = gandalfPromoBannerComponent.getHeaderColor();
                TextStyle textStyle = new TextStyle(headerColor2 != null ? C1421b.a(headerColor2) : ce0.a.u0(), jG3, fontWeight2, null, null, mVarA2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG4, null, null, null, 0, 0, null, 16646104, null);
                i18 = 8;
                InterfaceC3901q interfaceC3901q2 = interfaceC3901qJ;
                C3423nc.o(strW12, mVarR2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, iB2, false, iC2, 0, null, textStyle, interfaceC3901q2, 48, 384, 110588);
                interfaceC3901qJ = interfaceC3901q2;
                l30.j0 j0Var4 = l30.j0.f45804a;
                interfaceC3901qJ.R();
            }
            GandalfButtonComponent button = gandalfPromoBannerComponent.getButton();
            Object buttonText = button != null ? button.getButtonText() : num2;
            if (buttonText == null) {
                interfaceC3901qJ.Y(-1994809090);
                interfaceC3901qJ.R();
                obj = num2;
                companion3 = companion2;
            } else {
                interfaceC3901qJ.Y(-1994809089);
                m.Companion companion7 = companion2;
                t2.a4.a(t2.i0.e(j0Var2, companion7, 1.0f, false, 2, null), interfaceC3901qJ, 0);
                o4.m mVarR3 = t2.e3.r(companion7, 0.0f, l6.i.j(i18), 0.0f, 0.0f, 13, null);
                float fG = k00.a.g(40, interfaceC3901qJ, i17);
                InterfaceC3901q interfaceC3901q3 = interfaceC3901qJ;
                companion3 = companion7;
                C3007e2.h(buttonText, new TextStyle(ce0.a.r(), l6.x.g(i15), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, l6.x.g(24), null, null, null, 0, 0, null, 16613336, null), mVarR3, 0L, 0L, 0L, 0.0f, null, false, new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_brand, null, null, null, 14, null), null, null, false, fG, 0.0f, 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901q3, 384, 0, (i14 << 3) & 7168, 8379896);
                interfaceC3901qJ = interfaceC3901q3;
                l30.j0 j0Var5 = l30.j0.f45804a;
                interfaceC3901qJ.R();
                obj = l30.j0.f45804a;
            }
            if (obj == null) {
                interfaceC3901qJ.Y(-1994070452);
                t2.a4.a(t2.x3.i(companion3, l6.i.j(40)), interfaceC3901qJ, 6);
                l30.j0 j0Var6 = l30.j0.f45804a;
                interfaceC3901qJ.R();
            } else {
                interfaceC3901qJ.Y(-757086097);
                interfaceC3901qJ.R();
            }
            interfaceC3901qJ.y();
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
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.p1
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return q1.l(mVar3, gandalfPromoBannerComponent, aVar, i11, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(o4.m mVar, GandalfPromoBannerComponent gandalfPromoBannerComponent, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        j(mVar, gandalfPromoBannerComponent, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void m(final GandalfImageCarouselComponent component, final String creativeSlotPrefix, final z30.l<? super String, l30.j0> onClickUrl, InterfaceC3901q interfaceC3901q, final int i11) {
        List listN;
        kotlin.jvm.internal.s.i(component, "component");
        kotlin.jvm.internal.s.i(creativeSlotPrefix, "creativeSlotPrefix");
        kotlin.jvm.internal.s.i(onClickUrl, "onClickUrl");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2117180138);
        int i12 = (i11 & 6) == 0 ? (interfaceC3901qJ.G(component) ? 4 : 2) | i11 : i11;
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(creativeSlotPrefix) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onClickUrl) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2117180138, i12, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ImageCarouselComposable (ImageCarouselComposable.kt:67)");
            }
            List<GandalfComponent> gandalfBanners = component.getGandalfBanners();
            if (gandalfBanners == null) {
                gandalfBanners = null;
            }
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
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3833g1.j(p30.i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE);
            }
            final f70.o0 o0Var = (f70.o0) objE;
            boolean zG = interfaceC3901qJ.G(list);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.h1
                    @Override // z30.a
                    public final Object invoke() {
                        return Integer.valueOf(q1.n(list));
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            final AbstractC3745h1 abstractC3745h1N = C3757l1.n(0, 0.0f, (z30.a) objE2, interfaceC3901qJ, 0, 3);
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE3);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE3;
            InterfaceC3848i2<Boolean> interfaceC3848i2E = c80.d.e(null, interfaceC3901qJ, 0, 1);
            m.Companion companion2 = o4.m.INSTANCE;
            float f11 = 16;
            o4.m mVarH = t2.x3.h(t2.e3.r(companion2, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            j.m mVarK = t2.j.f70622a.k();
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion3.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion4.b();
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
            t2.j0 j0Var = t2.j0.f70646a;
            c7.f(t2.e3.r(companion2, l6.i.j(f11), 0.0f, l6.i.j(f11), 0.0f, 10, null), component.getTitle(), null, v4.r1.j(ce0.a.u0()), null, null, interfaceC3901qJ, 3078, 52);
            String title = component.getTitle();
            o4.m mVarH2 = t2.x3.h(t2.e3.r(companion2, 0.0f, (title == null || x60.r.q0(title)) ? l6.i.j(0) : l6.i.j(f11), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            InterfaceC3764o.a aVar = InterfaceC3764o.a.f88775a;
            float fJ = l6.i.j(8);
            int iA = abstractC3745h1N.A();
            C3735e0.g(abstractC3745h1N, mVarH2, iA == 0 ? t2.e3.i(0.0f, 0.0f, l6.i.j(list.size() > 1 ? 32 : 0), 0.0f, 11, null) : iA == list.size() - 1 ? t2.e3.i(l6.i.j(32), 0.0f, 0.0f, 0.0f, 14, null) : t2.e3.i(l6.i.j(f11), 0.0f, l6.i.j(f11), 0.0f, 10, null), aVar, 0, fJ, null, C3780w.f88845a.b(abstractC3745h1N, InterfaceC3724a1.INSTANCE.a(0), null, null, 0.0f, interfaceC3901qJ, C3780w.f88846b << 15, 28), false, false, null, null, null, null, h4.m.e(-1219054765, true, new z30.r() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.i1
                @Override // z30.r
                public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                    return q1.r(list, component, creativeSlotPrefix, onClickUrl, interfaceC3848i2, (InterfaceC3777u0) obj2, ((Integer) obj3).intValue(), (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 199680, 24576, 16208);
            interfaceC3901qJ = interfaceC3901qJ;
            if (abstractC3745h1N.N() > 1) {
                interfaceC3901qJ.Y(-1828053733);
                if (q(interfaceC3848i2E)) {
                    interfaceC3901qJ.Y(-1828047130);
                    C3154t2.j(abstractC3745h1N, t2.e3.r(j0Var.c(companion2, companion3.g()), 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0L, 0L, interfaceC3901qJ, 0, 12);
                    interfaceC3901qJ.R();
                } else {
                    interfaceC3901qJ.Y(-1827759016);
                    o4.m mVarR = t2.e3.r(j0Var.c(companion2, companion3.g()), 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
                    boolean zX = interfaceC3901qJ.X(abstractC3745h1N) | interfaceC3901qJ.G(list) | interfaceC3901qJ.G(o0Var);
                    Object objE4 = interfaceC3901qJ.E();
                    if (zX || objE4 == companion.a()) {
                        objE4 = new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.j1
                            @Override // z30.a
                            public final Object invoke() {
                                return q1.x(abstractC3745h1N, list, o0Var, interfaceC3848i2);
                            }
                        };
                        interfaceC3901qJ.w(objE4);
                    }
                    C2982b7.p(mVarR, abstractC3745h1N, (z30.a) objE4, interfaceC3901qJ, 0, 0);
                    interfaceC3901qJ.R();
                }
            } else {
                interfaceC3901qJ.Y(-1833882322);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.k1
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return q1.y(component, creativeSlotPrefix, onClickUrl, i11, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(List list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void p(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    private static final boolean q(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064 A[PHI: r0
      0x0064: PHI (r0v9 java.lang.String) = (r0v8 java.lang.String), (r0v10 java.lang.String) binds: [B:24:0x0070, B:18:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 r(java.util.List r18, com.ovolab.aswgandalf.model.GandalfImageCarouselComponent r19, final java.lang.String r20, final z30.l r21, kotlin.InterfaceC3848i2 r22, kotlin.InterfaceC3777u0 r23, final int r24, kotlin.InterfaceC3901q r25, int r26) {
        /*
            Method dump skipped, instruction units count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.q1.r(java.util.List, com.ovolab.aswgandalf.model.GandalfImageCarouselComponent, java.lang.String, z30.l, z3.i2, y2.u0, int, z3.q, int):l30.j0");
    }

    private static final boolean s(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void t(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        t(interfaceC3848i2, z11);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(String str, GandalfImageCarouselComponent gandalfImageCarouselComponent, GandalfPromoBannerComponent gandalfPromoBannerComponent, int i11, String str2, z30.l lVar) {
        d80.a.f23479a.j(str, gandalfImageCarouselComponent, gandalfPromoBannerComponent, i11, str2);
        String strU = nl.kruidvat.customer.app.core.c.INSTANCE.u(str);
        if (strU != null) {
            lVar.invoke(strU);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(AbstractC3745h1 abstractC3745h1, List list, f70.o0 o0Var, InterfaceC3848i2 interfaceC3848i2) {
        if (abstractC3745h1.A() == list.size() - 1) {
            p(interfaceC3848i2, true);
            f70.k.d(o0Var, null, null, new b(abstractC3745h1, null), 3, null);
        } else {
            p(interfaceC3848i2, false);
            f70.k.d(o0Var, null, null, new c(abstractC3745h1, null), 3, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(GandalfImageCarouselComponent gandalfImageCarouselComponent, String str, z30.l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        m(gandalfImageCarouselComponent, str, lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
