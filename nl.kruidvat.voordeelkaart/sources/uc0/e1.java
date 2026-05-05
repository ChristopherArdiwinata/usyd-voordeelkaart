package uc0;

import ab0.BabyClubJoinState;
import b3.RoundedCornerShape;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.user.User;
import d90.b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.AbstractC2495i;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3232b1;
import kotlin.C3423nc;
import kotlin.C3571y0;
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
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jg;
import lc0.b3;
import n2.v2;
import n5.g;
import o4.e;
import o4.m;
import t2.e3;
import t2.q3;
import t2.s2;
import t2.u3;
import t2.x3;
import x5.TextStyle;

/* JADX INFO: compiled from: MyKruidvatScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aÁ\u0003\u0010*\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\r0\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\r0\u000f2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010 \u0012\u0004\u0012\u00020\r0\u000f2\u0014\u0010\"\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\r0\u000f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\f26\u0010(\u001a2\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\r0%2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b*\u0010+\u001aË\u0001\u00108\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\b\b\u0002\u0010/\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\f\u00102\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0016\b\u0002\u00105\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\r0\u000f2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b8\u00109\u001a1\u0010;\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010/\u001a\u00020\u00142\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b;\u0010<\u001a\u0019\u0010=\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b=\u0010>\u001a)\u0010?\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b?\u0010@\u001ak\u0010I\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010F\u001a\u00020\u00142\b\b\u0002\u0010G\u001a\u00020\u00142\b\b\u0002\u0010H\u001a\u00020&2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\bI\u0010J\u001a9\u0010O\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u00102\u0006\u0010N\u001a\u00020MH\u0007¢\u0006\u0004\bO\u0010P¨\u0006R²\u0006\u000e\u0010Q\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Llc0/b3;", "gandalfPageUseCase", "Lie0/l0;", "shop4NopOnlineProductsUseCase", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "userState", "Luc0/h1;", "myKvAccountState", "Luc0/a;", "accountOffersState", "Lkotlin/Function0;", "Ll30/j0;", "onAccountClick", "Lkotlin/Function1;", "", "onActivateOffer", "onConfirmationStatusShown", "Lkotlin/Function2;", "", "onShowAll", "onDonate", "onGratisExtraKorting", "onBabyClub", "onBecomeMemberClick", "onAddCardClick", "onBannerDismiss", "onUrlClick", "onGoToLogin", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "onOpenProduct", "Lnl/kruidvat/customer/app/model/Shop4NopType;", "onOpendFeedProducts", "onOpenDigitalSavings", "onCheckLoyaltyPoints", "onRefresh", "Lkotlin/Function6;", "", "Ld80/b;", "onTrackPromo", "onMyCardClick", "d0", "(Lo4/m;Llc0/b3;Lie0/l0;Lcom/ovolab/asw/consumer2/network/model/user/User;Luc0/h1;Luc0/a;Lz30/a;Lz30/l;Lz30/l;Lz30/p;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lz30/a;Lz30/t;Lz30/a;Lz3/q;IIII)V", "user", "Lab0/i;", "babyClubJoinState", "babyClub", "Lkc0/a1;", "babyClubformStepUseCase", "onBabyClubBirthDateSelected", "onBabyClubReset", "onBabyClubSubmitted", "onBabyClubBirthDateCheck", "onNavigateToMyKVPage", "onLogin", "N", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/user/User;Lab0/i;ZLuc0/h1;Lkc0/a1;Lz30/a;Lz30/a;Lz30/a;Lz30/l;Lz30/a;Lz30/a;Lz30/a;Lz30/a;Lz3/q;III)V", "onClick", m20.a.f49006c, "(Lo4/m;ZLz30/a;Lz3/q;II)V", "I", "(Lo4/m;Lz3/q;II)V", "F", "(Lo4/m;Lz30/a;Lz3/q;II)V", "", "Luc0/b;", "advantages", "header", "content", "showTitle", "isBabyClubView", "buttonTextId", "K", "(Lo4/m;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZZILz30/a;Lz3/q;II)V", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "Lz4/c;", "endImage", "B", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lz4/c;Lz3/q;II)V", "showJoinBabyClub", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e1 {

    /* JADX INFO: compiled from: MyKruidvatScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f75689a = new a();

        a() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f75690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2491f f75691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2491f f75692c;

        b(boolean z11, C2491f c2491f, C2491f c2491f2) {
            this.f75690a = z11;
            this.f75691b = c2491f;
            this.f75692c = c2491f2;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            if (this.f75690a) {
                InterfaceC2509w.b(constrainAs.getTop(), this.f75691b.getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC2490e0.a(constrainAs.getStart(), this.f75691b.getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC2490e0.a(constrainAs.getEnd(), this.f75691b.getEnd(), 0.0f, 0.0f, 6, null);
                constrainAs.r(InterfaceC2506t.INSTANCE.a());
                return;
            }
            InterfaceC2509w.b(constrainAs.getTop(), this.f75691b.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), this.f75691b.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), this.f75692c.getStart(), 0.0f, 0.0f, 6, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f75693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2491f f75694b;

        c(boolean z11, C2491f c2491f) {
            this.f75693a = z11;
            this.f75694b = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            if (this.f75693a) {
                InterfaceC2509w.b(constrainAs.getTop(), this.f75694b.getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            } else {
                InterfaceC2509w.b(constrainAs.getTop(), this.f75694b.getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC2509w.b(constrainAs.getBottom(), this.f75694b.getBottom(), 0.0f, 0.0f, 6, null);
                InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC2495i.HorizontalAnchor f75695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.k0 f75696b;

        d(AbstractC2495i.HorizontalAnchor horizontalAnchor, kotlin.jvm.internal.k0 k0Var) {
            this.f75695a = horizontalAnchor;
            this.f75696b = k0Var;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f75695a, this.f75696b.f45119a, 0.0f, 4, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: MyKruidvatScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f75697a;

        e(C2491f c2491f) {
            this.f75697a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getBottom(), this.f75697a.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getTop(), this.f75697a.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), this.f75697a.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), this.f75697a.getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class f implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f75698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f75699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f75700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f75701d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f75702e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f75703b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f75704c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f75705d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f75703b = c2512z;
                this.f75704c = list;
                this.f75705d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f75703b.h(aVar, this.f75704c, this.f75705d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        public f(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f75698a = interfaceC3848i2;
            this.f75699b = c2512z;
            this.f75700c = c2502p;
            this.f75701d = i11;
            this.f75702e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f75698a.getValue();
            long jI = this.f75699b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f75700c, list, linkedHashMap, this.f75701d);
            this.f75702e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f75699b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f75706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f75707c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f75706b = interfaceC3848i2;
            this.f75707c = c2502p;
        }

        public final void a() {
            this.f75706b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f75707c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f75708b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C2512z c2512z) {
            super(1);
            this.f75708b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f75708b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class i extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f75709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f75710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f75711d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f75712e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f75713f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f75714g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f75715h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ List f75716i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, boolean z11, String str, boolean z12, String str2, List list) {
            super(2);
            this.f75709b = interfaceC3848i2;
            this.f75710c = c2498l;
            this.f75711d = aVar;
            this.f75712e = z11;
            this.f75713f = str;
            this.f75714g = z12;
            this.f75715h = str2;
            this.f75716i = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v2, types: [o6.l] */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r1v24, types: [z4.c] */
        /* JADX WARN: Type inference failed for: r9v3, types: [o6.f] */
        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            int i12;
            ?? r11;
            int i13;
            int i14;
            int i15;
            C2491f c2491f;
            int i16;
            AbstractC2495i.HorizontalAnchor bottom;
            Object obj;
            C2491f c2491f2;
            Object objC;
            int i17;
            int i18;
            int i19;
            String strB;
            char c11;
            String strB2;
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            if ((i11 & 3) == 2 && interfaceC3901q2.k()) {
                interfaceC3901q2.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f75709b.setValue(l30.j0.f45804a);
            int helpersHashCode = this.f75710c.getHelpersHashCode();
            this.f75710c.d();
            C2498l c2498l = this.f75710c;
            interfaceC3901q2.Y(1668586294);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            C2491f c2491fC = bVarG.c();
            if (this.f75712e) {
                interfaceC3901q2.Y(1668525719);
                m.Companion companion = o4.m.INSTANCE;
                Object objE = interfaceC3901q2.E();
                InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
                if (objE == companion2.a()) {
                    objE = a.f75689a;
                    interfaceC3901q2.w(objE);
                }
                o4.m mVarE = c2498l.e(companion, c2491fA, (z30.l) objE);
                if (this.f75713f == null) {
                    interfaceC3901q2.Y(885112529);
                    strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.kruidvat_club_advantages_title, interfaceC3901q2, 6);
                    interfaceC3901q2.R();
                } else {
                    interfaceC3901q2.Y(885112219);
                    interfaceC3901q2.R();
                    strB = this.f75713f;
                }
                long jG = l6.x.g(21);
                long jG2 = l6.x.g(24);
                b6.m mVarA = ce0.c.a();
                FontWeight.Companion companion3 = FontWeight.INSTANCE;
                i13 = 16;
                i12 = helpersHashCode;
                C3423nc.o(strB, mVarE, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, companion3.k(), null, null, mVarA, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
                boolean zB = interfaceC3901q.b(this.f75714g) | interfaceC3901q.X(c2491fA) | interfaceC3901q.X(c2491fC);
                Object objE2 = interfaceC3901q.E();
                if (zB || objE2 == companion2.a()) {
                    objE2 = new b(this.f75714g, c2491fA, c2491fC);
                    interfaceC3901q.w(objE2);
                }
                o4.m mVarR = e3.r(c2498l.e(companion, c2491fB, (z30.l) objE2), 0.0f, l6.i.j(4), 0.0f, 0.0f, 13, null);
                if (this.f75715h == null) {
                    interfaceC3901q.Y(885151568);
                    c11 = 6;
                    strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.kruidvat_club_advantages_hint, interfaceC3901q, 6);
                    interfaceC3901q.R();
                } else {
                    c11 = 6;
                    interfaceC3901q.Y(885151227);
                    interfaceC3901q.R();
                    strB2 = this.f75715h;
                }
                String str = strB2;
                C3423nc.o(str, mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, 2, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), companion3.h(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 24960, 110588);
                interfaceC3901q2 = interfaceC3901q;
                boolean zB2 = interfaceC3901q2.b(this.f75714g) | interfaceC3901q2.X(c2491fB);
                Object objE3 = interfaceC3901q2.E();
                if (zB2 || objE3 == companion2.a()) {
                    objE3 = new c(this.f75714g, c2491fB);
                    interfaceC3901q2.w(objE3);
                }
                C2498l c2498l2 = c2498l;
                c2491f = c2491fC;
                i16 = 52;
                i14 = 2131165474;
                i15 = 6;
                n2.k1.c(s5.d.c(2131165474, interfaceC3901q2, 6), "right_navigation", x3.i(c2498l2.e(companion, c2491f, (z30.l) objE3), l6.i.j(52)), null, null, 0.0f, null, interfaceC3901q2, z4.c.f91912g | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
                r11 = c2498l2;
            } else {
                i12 = helpersHashCode;
                r11 = c2498l;
                i13 = 16;
                i14 = 2131165474;
                i15 = 6;
                c2491f = c2491fC;
                i16 = 52;
                interfaceC3901q2.Y(1649375469);
            }
            interfaceC3901q2.R();
            C2498l.b bVarG2 = r11.g();
            C2491f c2491fA2 = bVarG2.a();
            C2491f c2491fB2 = bVarG2.b();
            C2491f c2491fC2 = bVarG2.c();
            C2491f c2491fD = bVarG2.d();
            C2491f c2491fE = bVarG2.e();
            C2491f c2491fF = bVarG2.f();
            C2491f c2491fG = bVarG2.g();
            C2491f c2491fH = bVarG2.h();
            C2491f c2491fI = bVarG2.i();
            interfaceC3901q2.Y(885206418);
            int i21 = 0;
            int i22 = 0;
            for (Object obj2 : this.f75716i) {
                int i23 = i22 + 1;
                if (i22 < 0) {
                    kotlin.collections.u.x();
                }
                uc0.b bVar = (uc0.b) obj2;
                if (this.f75712e || i22 != 0) {
                    kotlin.jvm.internal.k0 k0Var = new kotlin.jvm.internal.k0();
                    k0Var.f45119a = l6.i.j(-16);
                    if (i22 == 0) {
                        interfaceC3901q2.Y(1269905279);
                        bottom = c2491f.getBottom();
                        k0Var.f45119a = l6.i.j(8);
                        z4.c cVarC = s5.d.c(2131165473, interfaceC3901q2, i15);
                        interfaceC3901q2.R();
                        l30.j0 j0Var = l30.j0.f45804a;
                        obj = cVarC;
                        c2491f2 = c2491fA2;
                        objC = c2491fB2;
                    } else if (i22 != 1) {
                        objC = null;
                        if (i22 == 2) {
                            interfaceC3901q2.Y(1270588674);
                            bottom = c2491fD.getBottom();
                            if (i23 == this.f75716i.size()) {
                                interfaceC3901q2.Y(1270852204);
                            } else {
                                interfaceC3901q2.Y(733732266);
                                objC = s5.d.c(2131165473, interfaceC3901q2, i15);
                            }
                            interfaceC3901q2.R();
                            interfaceC3901q2.R();
                            l30.j0 j0Var2 = l30.j0.f45804a;
                            obj = objC;
                            c2491f2 = c2491fE;
                            objC = c2491fF;
                        } else if (i22 != 3) {
                            interfaceC3901q2.Y(1271370246);
                            interfaceC3901q2.R();
                            bottom = c2491fH.getBottom();
                            l30.j0 j0Var3 = l30.j0.f45804a;
                            obj = null;
                            c2491f2 = c2491fI;
                        } else {
                            interfaceC3901q2.Y(1270979553);
                            bottom = c2491fF.getBottom();
                            if (i23 == this.f75716i.size()) {
                                interfaceC3901q2.Y(1271244044);
                            } else {
                                interfaceC3901q2.Y(733744907);
                                objC = s5.d.c(i14, interfaceC3901q2, i15);
                            }
                            interfaceC3901q2.R();
                            interfaceC3901q2.R();
                            l30.j0 j0Var4 = l30.j0.f45804a;
                            obj = objC;
                            c2491f2 = c2491fG;
                            objC = c2491fH;
                        }
                    } else {
                        interfaceC3901q2.Y(1270266057);
                        bottom = c2491fB2.getBottom();
                        z4.c cVarC2 = s5.d.c(i14, interfaceC3901q2, i15);
                        interfaceC3901q2.R();
                        l30.j0 j0Var5 = l30.j0.f45804a;
                        obj = cVarC2;
                        c2491f2 = c2491fC2;
                        objC = c2491fD;
                    }
                    m.Companion companion4 = o4.m.INSTANCE;
                    o4.m mVarE2 = r11.e(companion4, c2491f2, new d(bottom, k0Var));
                    Integer title = bVar.getTitle();
                    String strB3 = s5.f.b(title != null ? title.intValue() : nl.kruidvat.voordeelkaart.R.string.kruidvat_first_advantage_title, interfaceC3901q2, i21);
                    Integer subtitle = bVar.getSubtitle();
                    String strB4 = s5.f.b(subtitle != null ? subtitle.intValue() : nl.kruidvat.voordeelkaart.R.string.kruidvat_first_advantage_hint, interfaceC3901q2, i21);
                    Integer endIcon = bVar.getEndIcon();
                    z4.c cVarC3 = s5.d.c(endIcon != null ? endIcon.intValue() : 2131165465, interfaceC3901q2, i21);
                    int i24 = z4.c.f91912g;
                    C2491f c2491f3 = c2491f2;
                    ?? r92 = objC;
                    InterfaceC3901q interfaceC3901q3 = interfaceC3901q2;
                    e1.B(mVarE2, strB3, strB4, cVarC3, interfaceC3901q3, i24 << 9, 0);
                    if (r92 == 0 || obj == null) {
                        i17 = i13;
                        interfaceC3901q2 = interfaceC3901q3;
                        i18 = i23;
                        i19 = 0;
                        interfaceC3901q2.Y(1247321841);
                    } else {
                        interfaceC3901q3.Y(1272518703);
                        boolean zX = interfaceC3901q3.X(c2491f3);
                        Object objE4 = interfaceC3901q3.E();
                        if (zX || objE4 == InterfaceC3901q.INSTANCE.a()) {
                            objE4 = new e(c2491f3);
                            interfaceC3901q3.w(objE4);
                        }
                        int i25 = i13;
                        o4.m mVarI = x3.i(e3.r(o4.t.a(r11.e(companion4, r92, (z30.l) objE4), 2.0f), l6.i.j(24), l6.i.j(i25), 0.0f, 0.0f, 12, null), l6.i.j(i16));
                        int i26 = i24 | 48;
                        i17 = i25;
                        ?? r12 = obj;
                        i19 = 0;
                        i18 = i23;
                        interfaceC3901q2 = interfaceC3901q;
                        n2.k1.c(r12, "right_navigation", mVarI, null, null, 0.0f, null, interfaceC3901q2, i26, R.styleable.AppCompatTheme_windowFixedHeightMajor);
                    }
                    interfaceC3901q2.R();
                } else {
                    i17 = i13;
                    i19 = i21;
                    i18 = i23;
                }
                i22 = i18;
                i13 = i17;
                i21 = i19;
                i14 = 2131165474;
            }
            interfaceC3901q2.R();
            interfaceC3901q2.R();
            if (this.f75710c.getHelpersHashCode() != i12) {
                C3833g1.h(this.f75711d, interfaceC3901q2, i15);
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

    /* JADX INFO: compiled from: MyKruidvatScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatScreenKt$MyKruidvatScreen$1$1", f = "MyKruidvatScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f75717a;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new j(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f75717a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            d80.a.f23479a.e(new b.MyKruidvatPage(null, null, null, 7, null));
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void B(o4.m r73, java.lang.String r74, java.lang.String r75, final z4.c r76, kotlin.InterfaceC3901q r77, final int r78, final int r79) {
        /*
            Method dump skipped, instruction units count: 1017
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uc0.e1.B(o4.m, java.lang.String, java.lang.String, z4.c, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(o4.m mVar, String str, String str2, z4.c cVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        B(mVar, str, str2, cVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void D(o4.m r15, boolean r16, final z30.a<l30.j0> r17, kotlin.InterfaceC3901q r18, final int r19, final int r20) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uc0.e1.D(o4.m, boolean, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(o4.m mVar, boolean z11, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        D(mVar, z11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void F(o4.m r95, z30.a<l30.j0> r96, kotlin.InterfaceC3901q r97, final int r98, final int r99) {
        /*
            Method dump skipped, instruction units count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uc0.e1.F(o4.m, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 G() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(o4.m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        F(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void I(o4.m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1797913340);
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
        if (interfaceC3901qJ.q((i13 & 3) != 2, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(1797913340, i13, -1, "nl.kruidvat.customer.app.ui.mykruidvat.CardScanComposable (MyKruidvatScreen.kt:345)");
            }
            t2.j jVar = t2.j.f70622a;
            float fJ = l6.i.j(-32);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.s(fJ, companion.j()), companion.i(), interfaceC3901qJ, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar3);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            u3 u3Var = u3.f70811a;
            m.Companion companion3 = o4.m.INSTANCE;
            float f11 = 0;
            o4.m mVarA = o4.t.a(x3.w(x3.i(s2.e(companion3, l6.i.j(f11), l6.i.j(f11)), l6.i.j(144)), l6.i.j(128)), 2.0f);
            z4.c cVarC = s5.d.c(2131165563, interfaceC3901qJ, 6);
            InterfaceC2414l interfaceC2414lA = InterfaceC2414l.INSTANCE.a();
            int i15 = z4.c.f91912g;
            o4.m mVar4 = mVar3;
            n2.k1.c(cVarC, "koko mascotte 2", mVarA, null, interfaceC2414lA, 0.0f, null, interfaceC3901qJ, i15 | 25008, 104);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.o(), false);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, companion3);
            z30.a<n5.g> aVarB2 = companion2.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            t2.y yVar = t2.y.f70889a;
            float f12 = 16;
            o4.m mVarA2 = o4.t.a(e3.r(x3.A(companion3, null, false, 3, null), l6.i.j(f12), 0.0f, l6.i.j(f12), 0.0f, 10, null), 1.0f);
            RoundedCornerShape roundedCornerShapeC = b3.g.c(l6.i.j(24));
            C3571y0 c3571y0 = C3571y0.f79730a;
            float fJ2 = l6.i.j(2);
            int i16 = C3571y0.f79731b;
            C3232b1.b(mVarA2, roundedCornerShapeC, c3571y0.b(ce0.a.c0(), 0L, 0L, 0L, interfaceC3901qJ, (i16 << 12) | 6, 14), c3571y0.c(fJ2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, interfaceC3901qJ, (i16 << 18) | 6, 62), null, uc0.d.f75684a.b(), interfaceC3901qJ, 196614, 16);
            interfaceC3901qJ = interfaceC3901qJ;
            n2.k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_speech, interfaceC3901qJ, 6), "speech", o4.t.a(e3.r(companion3, 0.0f, l6.i.j(4), 0.0f, 0.0f, 13, null), 2.0f), null, null, 0.0f, null, interfaceC3901qJ, i15 | 432, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: uc0.s0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e1.J(mVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        I(mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void K(o4.m r76, final java.util.List<? extends uc0.b> r77, java.lang.String r78, java.lang.String r79, boolean r80, boolean r81, int r82, final z30.a<l30.j0> r83, kotlin.InterfaceC3901q r84, final int r85, final int r86) {
        /*
            Method dump skipped, instruction units count: 1094
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uc0.e1.K(o4.m, java.util.List, java.lang.String, java.lang.String, boolean, boolean, int, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(z30.a aVar) {
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(o4.m mVar, List list, String str, String str2, boolean z11, boolean z12, int i11, z30.a aVar, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        K(mVar, list, str, str2, z11, z12, i11, aVar, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void N(o4.m r78, final com.ovolab.asw.consumer2.network.model.user.User r79, ab0.BabyClubJoinState r80, boolean r81, final uc0.MyKvAccountState r82, kc0.a1 r83, final z30.a<l30.j0> r84, final z30.a<l30.j0> r85, final z30.a<l30.j0> r86, z30.l<? super java.lang.String, l30.j0> r87, final z30.a<l30.j0> r88, z30.a<l30.j0> r89, final z30.a<l30.j0> r90, z30.a<l30.j0> r91, kotlin.InterfaceC3901q r92, final int r93, final int r94, final int r95) {
        /*
            Method dump skipped, instruction units count: 1736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uc0.e1.N(o4.m, com.ovolab.asw.consumer2.network.model.user.User, ab0.i, boolean, uc0.h1, kc0.a1, z30.a, z30.a, z30.a, z30.l, z30.a, z30.a, z30.a, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 O(String str) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 P() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        U(interfaceC3848i2, false);
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R(o4.m mVar, User user, BabyClubJoinState babyClubJoinState, boolean z11, MyKvAccountState myKvAccountState, kc0.a1 a1Var, z30.a aVar, z30.a aVar2, z30.a aVar3, z30.l lVar, z30.a aVar4, z30.a aVar5, z30.a aVar6, z30.a aVar7, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        N(mVar, user, babyClubJoinState, z11, myKvAccountState, a1Var, aVar, aVar2, aVar3, lVar, aVar4, aVar5, aVar6, aVar7, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S() {
        return l30.j0.f45804a;
    }

    private static final boolean T(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void U(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V(InterfaceC3848i2 interfaceC3848i2) {
        interfaceC3848i2.setValue(Boolean.FALSE);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 W(InterfaceC3848i2 interfaceC3848i2) {
        U(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X(InterfaceC3848i2 interfaceC3848i2) {
        U(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y(InterfaceC3848i2 interfaceC3848i2) {
        U(interfaceC3848i2, true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Z(User user, InterfaceC3848i2 interfaceC3848i2, z30.a aVar) {
        if (user == null) {
            interfaceC3848i2.setValue(Boolean.TRUE);
        } else if (kotlin.jvm.internal.s.e(user.getLoyalty(), Boolean.FALSE)) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a0(User user, InterfaceC3848i2 interfaceC3848i2, z30.a aVar) {
        if (user == null) {
            interfaceC3848i2.setValue(Boolean.TRUE);
        } else {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b0(User user, InterfaceC3848i2 interfaceC3848i2, z30.a aVar) {
        if (user == null) {
            interfaceC3848i2.setValue(Boolean.TRUE);
        } else if (kotlin.jvm.internal.s.e(user.getLoyalty(), Boolean.FALSE)) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c0(z30.a aVar, InterfaceC3848i2 interfaceC3848i2) {
        U(interfaceC3848i2, false);
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d0(o4.m r35, final lc0.b3 r36, final ie0.l0 r37, com.ovolab.asw.consumer2.network.model.user.User r38, final uc0.MyKvAccountState r39, final uc0.AccountOffersState r40, final z30.a<l30.j0> r41, final z30.l<? super java.lang.String, l30.j0> r42, z30.l<? super java.lang.String, l30.j0> r43, final z30.p<? super java.lang.String, ? super java.lang.Boolean, l30.j0> r44, final z30.l<? super java.lang.String, l30.j0> r45, final z30.a<l30.j0> r46, final z30.a<l30.j0> r47, final z30.a<l30.j0> r48, final z30.a<l30.j0> r49, final z30.l<? super java.lang.String, l30.j0> r50, final z30.l<? super java.lang.String, l30.j0> r51, final z30.a<l30.j0> r52, final z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r53, final z30.l<? super nl.kruidvat.customer.app.model.Shop4NopType, l30.j0> r54, final z30.l<? super java.lang.String, l30.j0> r55, final z30.a<l30.j0> r56, final z30.a<l30.j0> r57, final z30.t<? super java.lang.String, ? super java.lang.String, ? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, ? super d80.b, l30.j0> r58, final z30.a<l30.j0> r59, kotlin.InterfaceC3901q r60, final int r61, final int r62, final int r63, final int r64) {
        /*
            Method dump skipped, instruction units count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uc0.e1.d0(o4.m, lc0.b3, ie0.l0, com.ovolab.asw.consumer2.network.model.user.User, uc0.h1, uc0.a, z30.a, z30.l, z30.l, z30.p, z30.l, z30.a, z30.a, z30.a, z30.a, z30.l, z30.l, z30.a, z30.l, z30.l, z30.l, z30.a, z30.a, z30.t, z30.a, z3.q, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e0(z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1111027871, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatScreen.<anonymous> (MyKruidvatScreen.kt:128)");
            }
            jg.b(false, false, false, aVar, null, null, interfaceC3901q, 0, 55);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f0(o4.m mVar, User user, MyKvAccountState myKvAccountState, z30.a aVar, z30.a aVar2, z30.a aVar3, t2.x KVScaffold, z30.l it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(it, "it");
        if (interfaceC3901q.q((i11 & 129) != 128, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-998332954, i11, -1, "nl.kruidvat.customer.app.ui.mykruidvat.MyKruidvatScreen.<anonymous> (MyKruidvatScreen.kt:133)");
            }
            o4.m mVarI = v2.i(mVar, v2.d(0, interfaceC3901q, 0, 1), false, null, false, 14, null);
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new z30.a() { // from class: uc0.k0
                    @Override // z30.a
                    public final Object invoke() {
                        return e1.g0();
                    }
                };
                interfaceC3901q.w(objE);
            }
            z30.a aVar4 = (z30.a) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: uc0.l0
                    @Override // z30.a
                    public final Object invoke() {
                        return e1.h0();
                    }
                };
                interfaceC3901q.w(objE2);
            }
            z30.a aVar5 = (z30.a) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = new z30.a() { // from class: uc0.m0
                    @Override // z30.a
                    public final Object invoke() {
                        return e1.i0();
                    }
                };
                interfaceC3901q.w(objE3);
            }
            z30.a aVar6 = (z30.a) objE3;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion.a()) {
                objE4 = new z30.a() { // from class: uc0.n0
                    @Override // z30.a
                    public final Object invoke() {
                        return e1.j0();
                    }
                };
                interfaceC3901q.w(objE4);
            }
            N(mVarI, user, null, false, myKvAccountState, null, aVar4, aVar5, aVar6, null, (z30.a) objE4, aVar, aVar2, aVar3, interfaceC3901q, 114819072, 6, 556);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j0() {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k0(o4.m mVar, b3 b3Var, ie0.l0 l0Var, User user, MyKvAccountState myKvAccountState, AccountOffersState accountOffersState, z30.a aVar, z30.l lVar, z30.l lVar2, z30.p pVar, z30.l lVar3, z30.a aVar2, z30.a aVar3, z30.a aVar4, z30.a aVar5, z30.l lVar4, z30.l lVar5, z30.a aVar6, z30.l lVar6, z30.l lVar7, z30.l lVar8, z30.a aVar7, z30.a aVar8, z30.t tVar, z30.a aVar9, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        d0(mVar, b3Var, l0Var, user, myKvAccountState, accountOffersState, aVar, lVar, lVar2, pVar, lVar3, aVar2, aVar3, aVar4, aVar5, lVar4, lVar5, aVar6, lVar6, lVar7, lVar8, aVar7, aVar8, tVar, aVar9, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), i14);
        return l30.j0.f45804a;
    }
}
