package xc0;

import b6.FontWeight;
import c80.AccessibleIconParams;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.promotion.PromotionTile;
import com.ovolab.aswgandalf.model.GandalfButtonComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfImageTextBannerComponent;
import ha0.AccountBannerCarouselComponent;
import i6.v;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C1430k;
import kotlin.C2415l0;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3007e2;
import kotlin.C3126q1;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l00.a;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.h3;
import t2.j;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: ProductsComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0091\u0001\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b26\u0010\u0010\u001a2\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0099\u0002\u0010(\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00042\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010$\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u00042\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b2\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000bH\u0007¢\u0006\u0004\b(\u0010)\u001a!\u0010,\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"Lo4/m;", "modifier", "Lha0/a;", "personalOffersComponent", "", "showHeart", "", "userPoints", "Lkotlin/Function0;", "Ll30/j0;", "onShowAll", "Lkotlin/Function1;", "", "onCarouselItemClick", "Lkotlin/Function6;", "Ld80/b;", "onTrackPromo", "s", "(Lo4/m;Lha0/a;ZLjava/lang/Integer;Lz30/a;Lz30/l;Lz30/t;Lz3/q;II)V", "Lcom/ovolab/asw/consumer2/network/model/promotion/PromotionTile;", "item", "text", "Lv4/r1;", OTUXParamsKeys.OT_UX_TEXT_COLOR, "subTitleText", "image", "contentDescription", "buttonText", "url", "offerPoints", "showButton", "showButtonIcon", "isDetail", "isCarousel", "forceEnableClick", "availabilityText", "takeAvailabilityTextSpace", "showBabyClubHeartBackground", "showBabyClubCloudBackground", "onInactiveTileClick", "n", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/promotion/PromotionTile;Ljava/lang/String;Lv4/r1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZZZZZLjava/lang/String;ZZZLz30/l;Lz30/l;Lz3/q;IIII)V", "Lz4/c;", "background", "l", "(Lo4/m;Lz4/c;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v1 {

    /* JADX INFO: compiled from: ProductsComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.components.ProductsComposableKt$CarouselItemComponent$3$1", f = "ProductsComposable.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f87105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f87106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3834g2 f87107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f87108d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Integer num, InterfaceC3834g2 interfaceC3834g2, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f87106b = num;
            this.f87107c = interfaceC3834g2;
            this.f87108d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f87106b, this.f87107c, this.f87108d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f87105a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            if (this.f87106b != null) {
                InterfaceC3834g2 interfaceC3834g2 = this.f87107c;
                String str = this.f87108d;
                interfaceC3834g2.k((str != null ? Integer.parseInt(str) : 0) - this.f87106b.intValue());
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f87109a = new b();

        b() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
            constrainAs.o(companion.a());
            constrainAs.r(companion.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f87110a = new c();

        c() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.b());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PromotionTile f87111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f87112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f87113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.l<String, l30.j0> f87114d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f87115e;

        /* JADX WARN: Multi-variable type inference failed */
        d(PromotionTile promotionTile, z30.l<? super String, l30.j0> lVar, boolean z11, z30.l<? super String, l30.j0> lVar2, String str) {
            this.f87111a = promotionTile;
            this.f87112b = lVar;
            this.f87113c = z11;
            this.f87114d = lVar2;
            this.f87115e = str;
        }

        public final void a() {
            PromotionTile promotionTile = this.f87111a;
            String availabilityText = promotionTile != null ? promotionTile.getAvailabilityText() : null;
            if (availabilityText != null && availabilityText.length() != 0) {
                PromotionTile promotionTile2 = this.f87111a;
                if (promotionTile2 != null ? kotlin.jvm.internal.s.e(promotionTile2.getAvailable(), Boolean.FALSE) : false) {
                    z30.l<String, l30.j0> lVar = this.f87112b;
                    String availabilityPopupText = this.f87111a.getAvailabilityPopupText();
                    lVar.invoke(availabilityPopupText != null ? availabilityPopupText : "");
                    return;
                }
            }
            if (this.f87113c) {
                z30.l<String, l30.j0> lVar2 = this.f87114d;
                String str = this.f87115e;
                lVar2.invoke(str != null ? str : "");
            } else {
                String str2 = this.f87115e;
                if (str2 != null) {
                    this.f87114d.invoke(str2);
                }
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.q<InterfaceC2461x0, InterfaceC2451u0, l6.c, InterfaceC2458w0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f87116a = new e();

        /* JADX INFO: compiled from: ProductsComposable.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AbstractC2444s1 f87117a;

            a(AbstractC2444s1 abstractC2444s1) {
                this.f87117a = abstractC2444s1;
            }

            public final void a(AbstractC2444s1.a layout) {
                kotlin.jvm.internal.s.i(layout, "$this$layout");
                AbstractC2444s1.a.C(layout, this.f87117a, 0, 0, 0.0f, 4, null);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        e() {
        }

        public final InterfaceC2458w0 a(InterfaceC2461x0 layout, InterfaceC2451u0 measurable, long j11) {
            kotlin.jvm.internal.s.i(layout, "$this$layout");
            kotlin.jvm.internal.s.i(measurable, "measurable");
            AbstractC2444s1 abstractC2444s1N0 = measurable.n0(l6.c.d(j11, 0, l6.c.l(j11) + (layout.O0(l6.i.j(8)) * 2), 0, 0, 13, null));
            return InterfaceC2461x0.U1(layout, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC2444s1N0), 4, null);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ InterfaceC2458w0 invoke(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, l6.c cVar) {
            return a(interfaceC2461x0, interfaceC2451u0, cVar.getValue());
        }
    }

    /* JADX INFO: compiled from: ProductsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f87118a = new f();

        f() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.o(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.q<InterfaceC2461x0, InterfaceC2451u0, l6.c, InterfaceC2458w0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f87119a = new g();

        /* JADX INFO: compiled from: ProductsComposable.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class a implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AbstractC2444s1 f87120a;

            a(AbstractC2444s1 abstractC2444s1) {
                this.f87120a = abstractC2444s1;
            }

            public final void a(AbstractC2444s1.a layout) {
                kotlin.jvm.internal.s.i(layout, "$this$layout");
                AbstractC2444s1.a.C(layout, this.f87120a, 0, 0, 0.0f, 4, null);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        g() {
        }

        public final InterfaceC2458w0 a(InterfaceC2461x0 layout, InterfaceC2451u0 measurable, long j11) {
            kotlin.jvm.internal.s.i(layout, "$this$layout");
            kotlin.jvm.internal.s.i(measurable, "measurable");
            AbstractC2444s1 abstractC2444s1N0 = measurable.n0(l6.c.d(j11, 0, l6.c.l(j11) + (layout.O0(l6.i.j(8)) * 2), 0, 0, 13, null));
            return InterfaceC2461x0.U1(layout, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC2444s1N0), 4, null);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ InterfaceC2458w0 invoke(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, l6.c cVar) {
            return a(interfaceC2461x0, interfaceC2451u0, cVar.getValue());
        }
    }

    /* JADX INFO: compiled from: ProductsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class h implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f87121a = new h();

        h() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ProductsComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class i implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f87122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2491f f87123b;

        i(C2491f c2491f, C2491f c2491f2) {
            this.f87122a = c2491f;
            this.f87123b = c2491f2;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f87122a.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), this.f87123b.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class j implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f87124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f87125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f87126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f87127d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f87128e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f87129b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f87130c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f87131d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f87129b = c2512z;
                this.f87130c = list;
                this.f87131d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f87129b.h(aVar, this.f87130c, this.f87131d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        public j(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f87124a = interfaceC3848i2;
            this.f87125b = c2512z;
            this.f87126c = c2502p;
            this.f87127d = i11;
            this.f87128e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f87124a.getValue();
            long jI = this.f87125b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f87126c, list, linkedHashMap, this.f87127d);
            this.f87128e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f87125b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f87132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f87133c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f87132b = interfaceC3848i2;
            this.f87133c = c2502p;
        }

        public final void a() {
            this.f87132b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f87133c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class l extends kotlin.jvm.internal.u implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f87134b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C2512z c2512z) {
            super(1);
            this.f87134b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f87134b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class m extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {
        final /* synthetic */ boolean A;
        final /* synthetic */ v4.r1 B;
        final /* synthetic */ String C;
        final /* synthetic */ boolean D;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f87135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f87136c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f87137d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f87138e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f87139f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f87140g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f87141h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f87142i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f87143j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ String f87144k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Integer f87145l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f87146m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ PromotionTile f87147n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ z30.l f87148o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f87149p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ z30.l f87150q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f87151r;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f87152x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String f87153y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, boolean z11, boolean z12, boolean z13, String str, String str2, boolean z14, String str3, Integer num, boolean z15, PromotionTile promotionTile, z30.l lVar, boolean z16, z30.l lVar2, String str4, String str5, String str6, boolean z17, v4.r1 r1Var, String str7, boolean z18) {
            super(2);
            this.f87135b = interfaceC3848i2;
            this.f87136c = c2498l;
            this.f87137d = aVar;
            this.f87138e = z11;
            this.f87139f = z12;
            this.f87140g = z13;
            this.f87141h = str;
            this.f87142i = str2;
            this.f87143j = z14;
            this.f87144k = str3;
            this.f87145l = num;
            this.f87146m = z15;
            this.f87147n = promotionTile;
            this.f87148o = lVar;
            this.f87149p = z16;
            this.f87150q = lVar2;
            this.f87151r = str4;
            this.f87152x = str5;
            this.f87153y = str6;
            this.A = z17;
            this.B = r1Var;
            this.C = str7;
            this.D = z18;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            int i12;
            m.Companion companion;
            float f11;
            C2491f c2491f;
            C2498l c2498l;
            int i13;
            l30.j0 j0Var;
            m.Companion companion2;
            int i14;
            int i15;
            o4.m mVarR;
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            InterfaceC3848i2 interfaceC3848i2 = this.f87135b;
            l30.j0 j0Var2 = l30.j0.f45804a;
            interfaceC3848i2.setValue(j0Var2);
            int helpersHashCode = this.f87136c.getHelpersHashCode();
            this.f87136c.d();
            C2498l c2498l2 = this.f87136c;
            interfaceC3901q.Y(-1362022893);
            C2498l.b bVarG = c2498l2.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            C2491f c2491fC = bVarG.c();
            C2491f c2491fD = bVarG.d();
            if (this.f87138e) {
                interfaceC3901q.Y(-1362137191);
                m.Companion companion3 = o4.m.INSTANCE;
                Object objE = interfaceC3901q.E();
                InterfaceC3901q.Companion companion4 = InterfaceC3901q.INSTANCE;
                if (objE == companion4.a()) {
                    objE = b.f87109a;
                    interfaceC3901q.w(objE);
                }
                o4.m mVarE = c2498l2.e(companion3, c2491fD, (z30.l) objE);
                Object objE2 = interfaceC3901q.E();
                if (objE2 == companion4.a()) {
                    objE2 = e.f87116a;
                    interfaceC3901q.w(objE2);
                }
                v1.l(C2415l0.a(mVarE, (z30.q) objE2), s5.d.c(2131165460, interfaceC3901q, 6), interfaceC3901q, z4.c.f91912g << 3, 0);
            } else {
                interfaceC3901q.Y(-1377912347);
            }
            interfaceC3901q.R();
            if (this.f87139f) {
                interfaceC3901q.Y(-1361096459);
                m.Companion companion5 = o4.m.INSTANCE;
                Object objE3 = interfaceC3901q.E();
                InterfaceC3901q.Companion companion6 = InterfaceC3901q.INSTANCE;
                if (objE3 == companion6.a()) {
                    objE3 = f.f87118a;
                    interfaceC3901q.w(objE3);
                }
                o4.m mVarE2 = c2498l2.e(companion5, c2491fD, (z30.l) objE3);
                Object objE4 = interfaceC3901q.E();
                if (objE4 == companion6.a()) {
                    objE4 = g.f87119a;
                    interfaceC3901q.w(objE4);
                }
                v1.l(C2415l0.a(mVarE2, (z30.q) objE4), s5.d.c(2131165361, interfaceC3901q, 6), interfaceC3901q, z4.c.f91912g << 3, 0);
            } else {
                interfaceC3901q.Y(-1377912347);
            }
            interfaceC3901q.R();
            m.Companion companion7 = o4.m.INSTANCE;
            Object objE5 = interfaceC3901q.E();
            InterfaceC3901q.Companion companion8 = InterfaceC3901q.INSTANCE;
            if (objE5 == companion8.a()) {
                objE5 = h.f87121a;
                interfaceC3901q.w(objE5);
            }
            o4.m mVarE3 = c2498l2.e(companion7, c2491fA, (z30.l) objE5);
            if (this.f87140g) {
                mVarE3 = e3.r(mVarE3, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null);
            }
            C3126q1.b(this.f87141h, x3.i(x3.h(mVarE3, 0.0f, 1, null), l6.i.j(!this.f87140g ? 144 : 180)), null, null, InterfaceC2414l.INSTANCE.e(), this.f87142i, null, interfaceC3901q, 24576, 76);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            boolean zX = interfaceC3901q2.X(c2491fA) | interfaceC3901q2.X(c2491fC);
            Object objE6 = interfaceC3901q2.E();
            if (zX || objE6 == companion8.a()) {
                objE6 = new i(c2491fA, c2491fC);
                interfaceC3901q2.w(objE6);
            }
            float f12 = 8;
            o4.m mVarR2 = e3.r(c2498l2.e(companion7, c2491fB, (z30.l) objE6), 0.0f, 0.0f, 0.0f, l6.i.j(f12), 7, null);
            j.m mVarK = t2.j.f70622a.k();
            e.Companion companion9 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion9.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901q2, mVarR2);
            g.Companion companion10 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion10.b();
            if (interfaceC3901q2.l() == null) {
                C3873m.d();
            }
            interfaceC3901q2.J();
            if (interfaceC3901q2.getInserting()) {
                interfaceC3901q2.M(aVarB);
            } else {
                interfaceC3901q2.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q2);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion10.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion10.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion10.c());
            C3970z5.g(interfaceC3901qC, companion10.a());
            C3970z5.i(interfaceC3901qC, mVarE4, companion10.e());
            t2.j0 j0Var3 = t2.j0.f70646a;
            Object objE7 = interfaceC3901q2.E();
            if (objE7 == companion8.a()) {
                objE7 = new TextStyle(ce0.a.L0(), l6.x.g(13), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(16), null, null, null, 0, 0, null, 16646104, null);
                interfaceC3901q2.w(objE7);
            }
            TextStyle textStyle = (TextStyle) objE7;
            if (this.f87152x == null) {
                interfaceC3901q2.Y(1390601706);
                interfaceC3901q2.R();
                f11 = f12;
                companion = companion7;
                c2491f = c2491fC;
                c2498l = c2498l2;
                i13 = helpersHashCode;
                j0Var = null;
                i12 = 1;
            } else {
                interfaceC3901q2.Y(1390601707);
                float f13 = 16;
                o4.m mVarC = n2.j.c(e3.r(companion7, l6.i.j(f13), l6.i.j(f13), 0.0f, 0.0f, 12, null), ce0.a.D0(), b3.g.c(l6.i.j(4)));
                InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion9.e(), false);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                o4.m mVarE5 = o4.k.e(interfaceC3901q2, mVarC);
                z30.a<n5.g> aVarB2 = companion10.b();
                if (interfaceC3901q2.l() == null) {
                    C3873m.d();
                }
                interfaceC3901q2.J();
                if (interfaceC3901q2.getInserting()) {
                    interfaceC3901q2.M(aVarB2);
                } else {
                    interfaceC3901q2.u();
                }
                InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q2);
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion10.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion10.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion10.c());
                C3970z5.g(interfaceC3901qC2, companion10.a());
                C3970z5.i(interfaceC3901qC2, mVarE5, companion10.e());
                t2.y yVar = t2.y.f70889a;
                o4.m mVarN = e3.n(companion7, l6.i.j(6));
                String str = this.f87152x;
                if (str == null) {
                    str = "";
                }
                i12 = 1;
                companion = companion7;
                f11 = f12;
                c2491f = c2491fC;
                c2498l = c2498l2;
                i13 = helpersHashCode;
                C3423nc.o(str, mVarN, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, c80.d.c(1, null, interfaceC3901q2, 6, 2), 0, null, textStyle, interfaceC3901q, 48, 12583296, 110588);
                textStyle = textStyle;
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.y();
                interfaceC3901q2.R();
                j0Var = j0Var2;
            }
            if (j0Var == null) {
                interfaceC3901q2.Y(1391318613);
                if (this.D) {
                    interfaceC3901q2.Y(147209096);
                    float f14 = 16;
                    m.Companion companion11 = companion;
                    o4.m mVarR3 = e3.r(companion11, l6.i.j(f14), l6.i.j(f14), 0.0f, 0.0f, 12, null);
                    InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion9.e(), false);
                    int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                    InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q2.t();
                    o4.m mVarE6 = o4.k.e(interfaceC3901q2, mVarR3);
                    z30.a<n5.g> aVarB3 = companion10.b();
                    if (interfaceC3901q2.l() == null) {
                        C3873m.d();
                    }
                    interfaceC3901q2.J();
                    if (interfaceC3901q2.getInserting()) {
                        interfaceC3901q2.M(aVarB3);
                    } else {
                        interfaceC3901q2.u();
                    }
                    InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q2);
                    C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion10.d());
                    C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion10.f());
                    C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion10.c());
                    C3970z5.g(interfaceC3901qC3, companion10.a());
                    C3970z5.i(interfaceC3901qC3, mVarE6, companion10.e());
                    t2.y yVar2 = t2.y.f70889a;
                    i14 = 16;
                    i15 = 0;
                    companion2 = companion11;
                    C3423nc.o("", e3.n(companion11, l6.i.j(6)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, 1, 0, null, textStyle, interfaceC3901q, 54, 12607872, 110588);
                    interfaceC3901q2 = interfaceC3901q;
                    interfaceC3901q2.y();
                } else {
                    companion2 = companion;
                    i14 = 16;
                    i15 = 0;
                    interfaceC3901q2.Y(127612291);
                }
                interfaceC3901q2.R();
                interfaceC3901q2.R();
            } else {
                companion2 = companion;
                i14 = 16;
                i15 = 0;
                interfaceC3901q2.Y(-509331085);
                interfaceC3901q2.R();
            }
            o4.m mVarO = e3.o(companion2, l6.i.j(f11), l6.i.j(f11));
            String str2 = this.f87153y;
            if (str2 == null) {
                str2 = "";
            }
            String strW1 = yi0.a.c(str2).w1();
            kotlin.jvm.internal.s.h(strW1, "text(...)");
            int i16 = (this.f87140g || this.A) ? 2 : i12;
            int iC = c80.d.c(2, null, interfaceC3901q2, 6, 2);
            v.Companion companion12 = i6.v.INSTANCE;
            int iB = companion12.b();
            long jG = l6.x.g(i14);
            long jG2 = l6.x.g(20);
            b6.m mVarA = ce0.c.a();
            FontWeight fontWeightK = this.A ? FontWeight.INSTANCE.k() : FontWeight.INSTANCE.l();
            v4.r1 r1Var = this.B;
            m.Companion companion13 = companion2;
            C3423nc.o(strW1, mVarO, 0L, null, 0L, null, null, null, 0L, null, null, 0L, iB, false, iC, i16, null, new TextStyle(r1Var != null ? r1Var.getValue() : ce0.a.u0(), jG, fontWeightK, null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 384, 77820);
            InterfaceC3901q interfaceC3901q3 = interfaceC3901q;
            if (this.C == null) {
                interfaceC3901q3.Y(1392717363);
            } else {
                interfaceC3901q3.Y(1392717364);
                String str3 = this.C;
                o4.m mVarP = e3.p(companion13, l6.i.j(f11), 0.0f, 2, null);
                String strW12 = yi0.a.c(str3).w1();
                kotlin.jvm.internal.s.h(strW12, "text(...)");
                int iC2 = c80.d.c(2, null, interfaceC3901q3, 6, 2);
                int iB2 = companion12.b();
                long jG3 = l6.x.g(i14);
                long jG4 = l6.x.g(20);
                b6.m mVarA2 = ce0.c.a();
                FontWeight fontWeightH = FontWeight.INSTANCE.h();
                v4.r1 r1Var2 = this.B;
                companion13 = companion13;
                C3423nc.o(strW12, mVarP, 0L, null, 0L, null, null, null, 0L, null, null, 0L, iB2, false, iC2, 0, null, new TextStyle(r1Var2 != null ? r1Var2.getValue() : ce0.a.u0(), jG3, fontWeightH, null, null, mVarA2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG4, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 384, 110588);
                interfaceC3901q3 = interfaceC3901q;
            }
            interfaceC3901q3.R();
            interfaceC3901q3.y();
            if (this.f87143j) {
                interfaceC3901q3.Y(-1356193902);
                String str4 = this.f87144k;
                String str5 = str4 != null ? str4 : "";
                long jA = this.f87145l != null ? ce0.a.a() : ce0.a.Q();
                TextStyle textStyle2 = new TextStyle(ce0.a.r(), l6.x.g(i14), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null);
                float fD = k00.a.d(36, 0.0f, new a.Max(l6.i.j(48), null), interfaceC3901q3, 6, 1);
                float fD2 = k00.a.d(16, -1.0f, null, interfaceC3901q, 6, 2);
                AccessibleIconParams accessibleIconParams = this.f87146m ? new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_brand, v4.r1.j(ce0.a.C()), null, null, 12, null) : null;
                if (this.f87140g) {
                    float f15 = i14;
                    mVarR = e3.r(companion13, l6.i.j(f15), 0.0f, l6.i.j(f15), l6.i.j(f15), 2, null);
                } else {
                    mVarR = companion13;
                }
                String str6 = this.f87144k;
                if (str6 == null || str6.length() == 0) {
                    i15 = i12;
                }
                o4.m mVarB = ee0.l0.B(mVarR, i15 ^ 1);
                Object objE8 = interfaceC3901q.E();
                if (objE8 == companion8.a()) {
                    objE8 = c.f87110a;
                    interfaceC3901q.w(objE8);
                }
                o4.m mVarE7 = c2498l.e(mVarB, c2491f, (z30.l) objE8);
                boolean zG = interfaceC3901q.G(this.f87147n) | interfaceC3901q.X(this.f87148o) | interfaceC3901q.b(this.f87149p) | interfaceC3901q.X(this.f87150q) | interfaceC3901q.X(this.f87151r);
                Object objE9 = interfaceC3901q.E();
                if (zG || objE9 == companion8.a()) {
                    d dVar = new d(this.f87147n, this.f87148o, this.f87149p, this.f87150q, this.f87151r);
                    interfaceC3901q.w(dVar);
                    objE9 = dVar;
                }
                C3007e2.h(str5, textStyle2, mVarE7, jA, 0L, 0L, 0.0f, null, false, accessibleIconParams, null, null, true, fD, fD2, 0.0f, null, 0, null, false, false, null, null, (z30.a) objE9, interfaceC3901q, 0, 384, 0, 8359408);
                interfaceC3901q3 = interfaceC3901q;
            } else {
                interfaceC3901q3.Y(-1377912347);
            }
            interfaceC3901q3.R();
            interfaceC3901q3.R();
            if (this.f87136c.getHelpersHashCode() != i13) {
                C3833g1.h(this.f87137d, interfaceC3901q3, 6);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    public static final void l(final o4.m mVar, z4.c background, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final z4.c cVar;
        kotlin.jvm.internal.s.i(background, "background");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1996287264);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= (i11 & 64) == 0 ? interfaceC3901qJ.X(background) : interfaceC3901qJ.G(background) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1996287264, i13, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.BabyClubBackground (ProductsComposable.kt:551)");
            }
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar);
            g.Companion companion = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.y yVar = t2.y.f70889a;
            InterfaceC2414l interfaceC2414lA = InterfaceC2414l.INSTANCE.a();
            int i15 = z4.c.f91912g | 24624 | ((i13 >> 3) & 14);
            cVar = background;
            n2.k1.c(cVar, "background", null, null, interfaceC2414lA, 0.0f, null, interfaceC3901qJ, i15, 108);
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            cVar = background;
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: xc0.u1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return v1.m(mVar, cVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(o4.m mVar, z4.c cVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(mVar, cVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:403:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(o4.m r74, com.ovolab.asw.consumer2.network.model.promotion.PromotionTile r75, java.lang.String r76, v4.r1 r77, java.lang.String r78, java.lang.String r79, java.lang.String r80, java.lang.String r81, java.lang.String r82, java.lang.String r83, java.lang.Integer r84, boolean r85, boolean r86, boolean r87, boolean r88, boolean r89, java.lang.String r90, boolean r91, boolean r92, boolean r93, z30.l<? super java.lang.String, l30.j0> r94, z30.l<? super java.lang.String, l30.j0> r95, kotlin.InterfaceC3901q r96, final int r97, final int r98, final int r99, final int r100) {
        /*
            Method dump skipped, instruction units count: 1656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xc0.v1.n(o4.m, com.ovolab.asw.consumer2.network.model.promotion.PromotionTile, java.lang.String, v4.r1, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, boolean, boolean, boolean, boolean, boolean, java.lang.String, boolean, boolean, boolean, z30.l, z30.l, z3.q, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l30.j0 q(com.ovolab.asw.consumer2.network.model.promotion.PromotionTile r3, z30.l r4, boolean r5, z30.l r6, java.lang.String r7) {
        /*
            if (r3 == 0) goto L7
            java.lang.String r0 = r3.getAvailabilityText()
            goto L8
        L7:
            r0 = 0
        L8:
            java.lang.String r1 = ""
            if (r0 == 0) goto L2f
            int r0 = r0.length()
            if (r0 != 0) goto L13
            goto L2f
        L13:
            if (r3 == 0) goto L20
            java.lang.Boolean r0 = r3.getAvailable()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.s.e(r0, r2)
            goto L21
        L20:
            r0 = 0
        L21:
            if (r0 == 0) goto L2f
            java.lang.String r3 = r3.getAvailabilityPopupText()
            if (r3 != 0) goto L2a
            goto L2b
        L2a:
            r1 = r3
        L2b:
            r4.invoke(r1)
            goto L3d
        L2f:
            if (r5 == 0) goto L38
            if (r7 != 0) goto L34
            r7 = r1
        L34:
            r6.invoke(r7)
            goto L3d
        L38:
            if (r7 == 0) goto L3d
            r6.invoke(r7)
        L3d:
            l30.j0 r3 = l30.j0.f45804a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: xc0.v1.q(com.ovolab.asw.consumer2.network.model.promotion.PromotionTile, z30.l, boolean, z30.l, java.lang.String):l30.j0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(o4.m mVar, PromotionTile promotionTile, String str, v4.r1 r1Var, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str8, boolean z16, boolean z17, boolean z18, z30.l lVar, z30.l lVar2, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        n(mVar, promotionTile, str, r1Var, str2, str3, str4, str5, str6, str7, num, z11, z12, z13, z14, z15, str8, z16, z17, z18, lVar, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), i14);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void s(o4.m r18, final ha0.AccountBannerCarouselComponent r19, boolean r20, java.lang.Integer r21, final z30.a<l30.j0> r22, final z30.l<? super java.lang.String, l30.j0> r23, final z30.t<? super java.lang.String, ? super java.lang.String, ? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, ? super d80.b, l30.j0> r24, kotlin.InterfaceC3901q r25, final int r26, final int r27) {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xc0.v1.s(o4.m, ha0.a, boolean, java.lang.Integer, z30.a, z30.l, z30.t, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(final AccountBannerCarouselComponent accountBannerCarouselComponent, final z30.t tVar, final Integer num, final z30.l lVar, z30.a aVar, t2.i0 KVTitleWithContent, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(KVTitleWithContent, "$this$KVTitleWithContent");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-401679849, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.ProductsCarouselComponent.<anonymous> (ProductsComposable.kt:91)");
            }
            float f11 = 16;
            h3 h3VarG = e3.g(l6.i.j(f11), 0.0f, 2, null);
            m.Companion companion = o4.m.INSTANCE;
            float f12 = 8;
            o4.m mVarR = e3.r(x3.h(companion, 0.0f, 1, null), 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null);
            j.f fVarR = t2.j.f70622a.r(l6.i.j(f12));
            boolean zG = interfaceC3901q.G(accountBannerCarouselComponent) | interfaceC3901q.X(tVar) | interfaceC3901q.X(num) | interfaceC3901q.X(lVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: xc0.l1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return v1.u(accountBannerCarouselComponent, tVar, num, lVar, (v2.r0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            v2.e.h(mVarR, null, h3VarG, false, fVarR, null, null, false, null, (z30.l) objE, interfaceC3901q, 24966, 490);
            String buttonText = accountBannerCarouselComponent.getButtonText();
            if (buttonText == null || x60.r.q0(buttonText)) {
                buttonText = null;
            }
            if (buttonText == null) {
                interfaceC3901q.Y(-662675607);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-662675606);
                long jJ0 = ce0.a.j0();
                TextStyle textStyle = new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null);
                float fD = k00.a.d(36, 0.0f, new a.Max(l6.i.j(48), null), interfaceC3901q, 6, 1);
                C3007e2.h(buttonText, textStyle, e3.r(companion, l6.i.j(f11), l6.i.j(f11), 0.0f, 0.0f, 12, null), jJ0, 0L, ce0.a.a(), l6.i.j(1), null, false, new AccessibleIconParams(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_brand, v4.r1.j(ce0.a.u0()), null, null, 12, null), null, null, false, fD, l6.i.j(f11), 0.0f, null, 0, null, false, false, null, null, aVar, interfaceC3901q, 1772544, 24576, 0, 8363408);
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
    public static final l30.j0 u(final AccountBannerCarouselComponent accountBannerCarouselComponent, final z30.t tVar, final Integer num, final z30.l lVar, v2.r0 LazyRow) {
        kotlin.jvm.internal.s.i(LazyRow, "$this$LazyRow");
        List<GandalfImageTextBannerComponent> gandalfBanners = accountBannerCarouselComponent.getGandalfBanners();
        v2.r0.i(LazyRow, gandalfBanners != null ? gandalfBanners.size() : 0, null, null, h4.m.c(1816186091, true, new z30.r() { // from class: xc0.k1
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return v1.v(accountBannerCarouselComponent, tVar, num, lVar, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(final AccountBannerCarouselComponent accountBannerCarouselComponent, final z30.t tVar, Integer num, final z30.l lVar, v2.f items, final int i11, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        String str;
        kotlin.jvm.internal.s.i(items, "$this$items");
        if ((i12 & 48) == 0) {
            i13 = i12 | (interfaceC3901q.d(i11) ? 32 : 16);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 145) != 144, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1816186091, i13, -1, "nl.kruidvat.customer.app.ui.mykruidvat.components.ProductsCarouselComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductsComposable.kt:99)");
            }
            List<GandalfImageTextBannerComponent> gandalfBanners = accountBannerCarouselComponent.getGandalfBanners();
            final GandalfImageTextBannerComponent gandalfImageTextBannerComponent = gandalfBanners != null ? gandalfBanners.get(i11) : null;
            if (gandalfImageTextBannerComponent == null) {
                interfaceC3901q.Y(-1998008079);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-1998008078);
                boolean zX = interfaceC3901q.X(accountBannerCarouselComponent);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    String urlLink = gandalfImageTextBannerComponent.getUrlLink();
                    objE = (urlLink == null || x60.r.q0(urlLink)) ? null : urlLink;
                    interfaceC3901q.w(objE);
                }
                final String str2 = (String) objE;
                GandalfImage media = gandalfImageTextBannerComponent.getMedia();
                String strC = x1.c(media != null ? media.getUrl() : null, interfaceC3901q, 0);
                String headline = gandalfImageTextBannerComponent.getHeadline();
                GandalfButtonComponent button = gandalfImageTextBannerComponent.getButton();
                String buttonText = button != null ? button.getButtonText() : null;
                String urlLink2 = gandalfImageTextBannerComponent.getUrlLink();
                float f11 = 8;
                o4.m mVarG = n2.p.g(x3.w(n2.j.c(o4.m.INSTANCE, ce0.a.j0(), b3.g.c(l6.i.j(f11))), k00.a.d(160, 0.0f, new a.ScreenWidth(0.75f), interfaceC3901q, 6, 1)), n2.y.a(l6.i.j(1), ce0.a.a()), b3.g.c(l6.i.j(f11)));
                boolean zG = interfaceC3901q.G(accountBannerCarouselComponent) | interfaceC3901q.X(tVar) | interfaceC3901q.X(str2) | interfaceC3901q.G(gandalfImageTextBannerComponent);
                int i14 = i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle;
                boolean z11 = (i14 == 32) | zG;
                Object objE2 = interfaceC3901q.E();
                if (z11 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    final GandalfImageTextBannerComponent gandalfImageTextBannerComponent2 = gandalfImageTextBannerComponent;
                    Object obj = new z30.l() { // from class: xc0.m1
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return v1.w(accountBannerCarouselComponent, tVar, str2, gandalfImageTextBannerComponent2, i11, ((Boolean) obj2).booleanValue());
                        }
                    };
                    str = str2;
                    gandalfImageTextBannerComponent = gandalfImageTextBannerComponent2;
                    interfaceC3901q.w(obj);
                    objE2 = obj;
                } else {
                    str = str2;
                }
                o4.m mVarV = ee0.l0.v(mVarG, 99, null, (z30.l) objE2, 2, null);
                boolean zX2 = interfaceC3901q.X(tVar) | interfaceC3901q.X(str) | interfaceC3901q.G(gandalfImageTextBannerComponent) | interfaceC3901q.G(accountBannerCarouselComponent) | (i14 == 32) | interfaceC3901q.X(lVar);
                Object objE3 = interfaceC3901q.E();
                if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
                    final String str3 = str;
                    Object obj2 = new z30.l() { // from class: xc0.n1
                        @Override // z30.l
                        public final Object invoke(Object obj3) {
                            return v1.x(tVar, str3, gandalfImageTextBannerComponent, accountBannerCarouselComponent, i11, lVar, (String) obj3);
                        }
                    };
                    interfaceC3901q.w(obj2);
                    objE3 = obj2;
                }
                n(mVarV, null, headline, null, null, strC, null, buttonText, urlLink2, null, num, false, false, false, true, false, null, false, false, false, (z30.l) objE3, null, interfaceC3901q, 0, 24576, 0, 3127898);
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
    public static final l30.j0 w(AccountBannerCarouselComponent accountBannerCarouselComponent, z30.t tVar, String str, GandalfImageTextBannerComponent gandalfImageTextBannerComponent, int i11, boolean z11) {
        if (kotlin.jvm.internal.s.e(accountBannerCarouselComponent.getLayout(), ga0.c.DONATE_POINTS.getValue())) {
            return l30.j0.f45804a;
        }
        d80.a aVar = d80.a.f23479a;
        String strC = aVar.c(str);
        String name = gandalfImageTextBannerComponent.getName();
        String str2 = (name == null && (name = accountBannerCarouselComponent.getName()) == null) ? "" : name;
        Integer numValueOf = Integer.valueOf(i11);
        String strA = C1430k.a(accountBannerCarouselComponent, i11);
        tVar.j(strC, str2, numValueOf, strA == null ? "" : strA, aVar.a(gandalfImageTextBannerComponent.getBackgroundImage()), d80.b.VIEW);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(z30.t tVar, String str, GandalfImageTextBannerComponent gandalfImageTextBannerComponent, AccountBannerCarouselComponent accountBannerCarouselComponent, int i11, z30.l lVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        d80.a aVar = d80.a.f23479a;
        String strC = aVar.c(str);
        String name = gandalfImageTextBannerComponent.getName();
        String str2 = (name == null && (name = accountBannerCarouselComponent.getName()) == null) ? "" : name;
        Integer numValueOf = Integer.valueOf(i11);
        String strA = C1430k.a(accountBannerCarouselComponent, i11);
        tVar.j(strC, str2, numValueOf, strA == null ? "" : strA, aVar.a(gandalfImageTextBannerComponent.getBackgroundImage()), d80.b.SELECT);
        lVar.invoke(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(o4.m mVar, AccountBannerCarouselComponent accountBannerCarouselComponent, boolean z11, Integer num, z30.a aVar, z30.l lVar, z30.t tVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        s(mVar, accountBannerCarouselComponent, z11, num, aVar, lVar, tVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
