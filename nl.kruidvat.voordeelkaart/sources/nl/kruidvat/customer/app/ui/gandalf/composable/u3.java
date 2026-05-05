package nl.kruidvat.customer.app.ui.gandalf.composable;

import b6.FontWeight;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.UserOffer;
import com.ovolab.aswgandalf.model.GandalfComponent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C1430k;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3022f7;
import kotlin.C3126q1;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2490e0;
import kotlin.InterfaceC2506t;
import kotlin.InterfaceC2509w;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l00.a;
import n5.g;
import o4.e;
import o4.m;
import t2.j;
import uc0.MyKvUserPersonalOffer;
import x5.TextStyle;

/* JADX INFO: compiled from: PersonalOffersCarouselComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u008d\u0001\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\b20\u0010\u000f\u001a,\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\t0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aS\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c²\u0006\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "component", "Luc0/k1;", "offers", "", "showBabyClubBackground", "Lkotlin/Function1;", "Ll30/j0;", "onShowAll", "", "onCarouselItemClick", "Lkotlin/Function5;", "", "onTrackPromo", "l", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfComponent;Luc0/k1;ZLz30/l;Lz30/l;Lz30/s;Lz3/q;II)V", "Lcom/ovolab/asw/consumer2/network/model/user/UserOffer$Category;", "offer", "showBabyClubHeartBackground", "showBabyClubCloudBackground", "isDetail", "i", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/user/UserOffer$Category;ZZZLz30/l;Lz3/q;II)V", "u", "(Lcom/ovolab/asw/consumer2/network/model/user/UserOffer$Category;Lz3/q;I)I", "imageHeight", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u3 {

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class a implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f53825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f53826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f53827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f53828d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f53829e;

        /* JADX INFO: renamed from: nl.kruidvat.customer.app.ui.gandalf.composable.u3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0832a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f53830b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f53831c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f53832d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0832a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f53830b = c2512z;
                this.f53831c = list;
                this.f53832d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f53830b.h(aVar, this.f53831c, this.f53832d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        public a(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f53825a = interfaceC3848i2;
            this.f53826b = c2512z;
            this.f53827c = c2502p;
            this.f53828d = i11;
            this.f53829e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f53825a.getValue();
            long jI = this.f53826b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f53827c, list, linkedHashMap, this.f53828d);
            this.f53829e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new C0832a(this.f53826b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f53833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f53834c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f53833b = interfaceC3848i2;
            this.f53834c = c2502p;
        }

        public final void a() {
            this.f53833b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f53834c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f53835b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2512z c2512z) {
            super(1);
            this.f53835b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f53835b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class d extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f53836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f53837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f53838d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f53839e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f53840f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ UserOffer.Category f53841g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f53842h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f53843i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, boolean z11, boolean z12, UserOffer.Category category, int i11, boolean z13) {
            super(2);
            this.f53836b = interfaceC3848i2;
            this.f53837c = c2498l;
            this.f53838d = aVar;
            this.f53839e = z11;
            this.f53840f = z12;
            this.f53841g = category;
            this.f53842h = i11;
            this.f53843i = z13;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            int i12;
            String strA;
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            if ((i11 & 3) == 2 && interfaceC3901q2.k()) {
                interfaceC3901q2.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f53836b.setValue(l30.j0.f45804a);
            int helpersHashCode = this.f53837c.getHelpersHashCode();
            this.f53837c.d();
            C2498l c2498l = this.f53837c;
            interfaceC3901q2.Y(1808738928);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            if (this.f53839e) {
                interfaceC3901q2.Y(1808746367);
                m.Companion companion = o4.m.INSTANCE;
                boolean zX = interfaceC3901q2.X(c2491fA);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new e(c2491fA);
                    interfaceC3901q2.w(objE);
                }
                xc0.v1.l(c2498l.e(companion, c2491fB, (z30.l) objE), s5.d.c(2131165460, interfaceC3901q2, 6), interfaceC3901q2, z4.c.f91912g << 3, 0);
            } else {
                interfaceC3901q2.Y(1799248029);
            }
            interfaceC3901q2.R();
            if (this.f53840f) {
                interfaceC3901q2.Y(1809231455);
                m.Companion companion2 = o4.m.INSTANCE;
                boolean zX2 = interfaceC3901q2.X(c2491fA);
                Object objE2 = interfaceC3901q2.E();
                if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new f(c2491fA);
                    interfaceC3901q2.w(objE2);
                }
                xc0.v1.l(c2498l.e(companion2, c2491fB, (z30.l) objE2), s5.d.c(2131165361, interfaceC3901q2, 6), interfaceC3901q2, z4.c.f91912g << 3, 0);
            } else {
                interfaceC3901q2.Y(1799248029);
            }
            interfaceC3901q2.R();
            j.f fVarR = t2.j.f70622a.r(l6.i.j(8));
            m.Companion companion3 = o4.m.INSTANCE;
            Object objE3 = interfaceC3901q2.E();
            if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = g.f53846a;
                interfaceC3901q2.w(objE3);
            }
            o4.m mVarN = t2.e3.n(c2498l.e(companion3, c2491fA, (z30.l) objE3), l6.i.j(16));
            e.Companion companion4 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(fVarR, companion4.k(), interfaceC3901q2, 6);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarN);
            g.Companion companion5 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion5.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion5.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion5.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion5.c());
            C3970z5.g(interfaceC3901qC, companion5.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion5.e());
            C3126q1.b(this.f53841g.getImage(), t2.j0.f70646a.c(companion3, companion4.g()), null, null, InterfaceC2414l.INSTANCE.e(), null, null, interfaceC3901q2, 221184, 76);
            if (this.f53842h > 0) {
                interfaceC3901q2.Y(-1426430228);
                if (this.f53842h < 24) {
                    interfaceC3901q2.Y(-1426383945);
                    int i13 = this.f53842h;
                    strA = s5.f.a(nl.kruidvat.voordeelkaart.R.plurals.personal_offers_remaining_hours, i13, new Object[]{Integer.valueOf(i13)}, interfaceC3901q2, 6);
                    interfaceC3901q2.R();
                } else {
                    interfaceC3901q2.Y(-1426203153);
                    int i14 = (this.f53842h / 24) + 1;
                    strA = s5.f.a(nl.kruidvat.voordeelkaart.R.plurals.personal_offers_remaining_days, i14, new Object[]{Integer.valueOf(i14)}, interfaceC3901q2, 6);
                    interfaceC3901q2.R();
                }
                i12 = 3;
                C3022f7.d(null, strA, ce0.a.r0(), ce0.a.c(), v4.r1.j(ce0.a.r0()), 1, interfaceC3901q, 224640, 1);
                interfaceC3901q2 = interfaceC3901q;
            } else {
                i12 = 3;
                interfaceC3901q2.Y(-1437430361);
            }
            interfaceC3901q2.R();
            String titleText = this.f53841g.getTitleText();
            if (titleText == null) {
                titleText = "";
            }
            int i15 = i12;
            int iC = c80.d.c(i15, Integer.valueOf(i12), interfaceC3901q2, 54, 0);
            int iC2 = c80.d.c(i15, null, interfaceC3901q2, 6, 2);
            C3423nc.o(titleText, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, iC2, iC, null, new TextStyle(ce0.a.u0(), this.f53843i ? l6.x.g(21) : l6.x.g(16), this.f53843i ? FontWeight.INSTANCE.l() : FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(this.f53843i ? 26 : 20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 384, 77822);
            interfaceC3901q.y();
            interfaceC3901q.R();
            if (this.f53837c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f53838d, interfaceC3901q, 6);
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

    /* JADX INFO: compiled from: PersonalOffersCarouselComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f53844a;

        e(C2491f c2491f) {
            this.f53844a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f53844a.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), this.f53844a.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), this.f53844a.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), this.f53844a.getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.o(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PersonalOffersCarouselComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f53845a;

        f(C2491f c2491f) {
            this.f53845a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f53845a.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), this.f53845a.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), this.f53845a.getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), this.f53845a.getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.o(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PersonalOffersCarouselComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class g implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f53846a = new g();

        g() {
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

    /* JADX WARN: Removed duplicated region for block: B:124:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void i(o4.m r24, final com.ovolab.asw.consumer2.network.model.user.UserOffer.Category r25, boolean r26, boolean r27, boolean r28, final z30.l<? super java.lang.String, l30.j0> r29, kotlin.InterfaceC3901q r30, final int r31, final int r32) {
        /*
            Method dump skipped, instruction units count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.u3.i(o4.m, com.ovolab.asw.consumer2.network.model.user.UserOffer$Category, boolean, boolean, boolean, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 j(z30.l lVar, UserOffer.Category category) {
        String cta;
        String number = category.getNumber();
        if (number == null || number.length() == 0) {
            cta = category.getCta();
            if (cta == null) {
                cta = "";
            }
        } else {
            cta = "/a/" + category.getNumber();
        }
        lVar.invoke(cta);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(o4.m mVar, UserOffer.Category category, boolean z11, boolean z12, boolean z13, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(mVar, category, z11, z12, z13, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00dd  */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(o4.m r74, final com.ovolab.aswgandalf.model.GandalfComponent r75, final uc0.MyKvUserPersonalOffer r76, boolean r77, final z30.l<? super java.lang.Boolean, l30.j0> r78, final z30.l<? super java.lang.String, l30.j0> r79, final z30.s<? super java.lang.String, ? super java.lang.String, ? super java.lang.Integer, ? super java.lang.String, ? super java.lang.String, l30.j0> r80, kotlin.InterfaceC3901q r81, final int r82, final int r83) {
        /*
            Method dump skipped, instruction units count: 1384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.u3.l(o4.m, com.ovolab.aswgandalf.model.GandalfComponent, uc0.k1, boolean, z30.l, z30.l, z30.s, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(final MyKvUserPersonalOffer myKvUserPersonalOffer, final z30.s sVar, final GandalfComponent gandalfComponent, final boolean z11, final z30.l lVar, v2.r0 LazyRow) {
        kotlin.jvm.internal.s.i(LazyRow, "$this$LazyRow");
        List<UserOffer.Category> listF = myKvUserPersonalOffer.f();
        v2.r0.i(LazyRow, listF != null ? listF.size() : 0, null, null, h4.m.c(-3348387, true, new z30.r() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.t3
            @Override // z30.r
            public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                return u3.n(myKvUserPersonalOffer, sVar, gandalfComponent, z11, lVar, (v2.f) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(MyKvUserPersonalOffer myKvUserPersonalOffer, final z30.s sVar, final GandalfComponent gandalfComponent, boolean z11, z30.l lVar, v2.f items, final int i11, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        kotlin.jvm.internal.s.i(items, "$this$items");
        if ((i12 & 48) == 0) {
            i13 = i12 | (interfaceC3901q.d(i11) ? 32 : 16);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 145) != 144, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-3348387, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.PersonalOffersCarouselComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalOffersCarouselComponent.kt:126)");
            }
            List<UserOffer.Category> listF = myKvUserPersonalOffer.f();
            final UserOffer.Category category = listF != null ? listF.get(i11) : null;
            if (category == null) {
                interfaceC3901q.Y(-967436778);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-967436777);
                m.Companion companion = o4.m.INSTANCE;
                boolean zX = ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | interfaceC3901q.X(sVar) | interfaceC3901q.G(category) | interfaceC3901q.G(gandalfComponent);
                Object objE = interfaceC3901q.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.m3
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return u3.o(sVar, category, gandalfComponent, i11, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3901q.w(objE);
                }
                float f11 = 8;
                i(n2.p.g(s4.f.a(t2.e2.a(t2.x3.y(n2.j.c(t2.e3.r(ee0.l0.v(companion, 99, null, (z30.l) objE, 2, null), 0.0f, 0.0f, l6.i.j(f11), 0.0f, 11, null), ce0.a.c(), b3.g.c(l6.i.j(f11))), 0.0f, k00.a.d(170, 0.0f, new a.ScreenWidth(0.4f), interfaceC3901q, 6, 1), 1, null), t2.g2.Max), b3.g.c(l6.i.j(f11))), n2.y.a(l6.i.j(1), ce0.a.a()), b3.g.c(l6.i.j(f11))), category, z11 && i11 % 2 == 0, z11 && i11 % 2 != 0, false, lVar, interfaceC3901q, 0, 16);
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
    public static final l30.j0 o(z30.s sVar, UserOffer.Category category, GandalfComponent gandalfComponent, int i11, boolean z11) {
        if (z11) {
            String titleText = category.getTitleText();
            String str = (titleText == null && (titleText = gandalfComponent.getName()) == null) ? "" : titleText;
            Integer numValueOf = Integer.valueOf(i11);
            String strB = C1430k.b(gandalfComponent);
            sVar.y(null, str, numValueOf, strB == null ? "" : strB, d80.a.f23479a.b(category.getImage()));
        }
        return l30.j0.f45804a;
    }

    private static final Integer p(InterfaceC3848i2<Integer> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void q(InterfaceC3848i2<Integer> interfaceC3848i2, Integer num) {
        interfaceC3848i2.setValue(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 r(InterfaceC3848i2 interfaceC3848i2, InterfaceC2371a0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        q(interfaceC3848i2, Integer.valueOf((int) (it.b() & 4294967295L)));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(z30.l lVar, boolean z11) {
        lVar.invoke(Boolean.valueOf(z11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(o4.m mVar, GandalfComponent gandalfComponent, MyKvUserPersonalOffer myKvUserPersonalOffer, boolean z11, z30.l lVar, z30.l lVar2, z30.s sVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        l(mVar, gandalfComponent, myKvUserPersonalOffer, z11, lVar, lVar2, sVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int u(com.ovolab.asw.consumer2.network.model.user.UserOffer.Category r4, kotlin.InterfaceC3901q r5, int r6) {
        /*
            java.lang.String r0 = "offer"
            kotlin.jvm.internal.s.i(r4, r0)
            boolean r0 = kotlin.C3804c0.m()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r1 = "nl.kruidvat.customer.app.ui.gandalf.composable.rememberOffersHours (PersonalOffersCarouselComponent.kt:304)"
            r2 = -680886593(0xffffffffd76a7ebf, float:-2.5783009E14)
            kotlin.C3804c0.q(r2, r6, r0, r1)
        L14:
            boolean r6 = r5.X(r4)
            java.lang.Object r0 = r5.E()
            if (r6 != 0) goto L26
            z3.q$a r6 = kotlin.InterfaceC3901q.INSTANCE
            java.lang.Object r6 = r6.a()
            if (r0 != r6) goto L5f
        L26:
            j$.time.LocalDateTime r6 = j$.time.LocalDateTime.now()
            java.lang.String r4 = r4.getValidTo()
            if (r4 == 0) goto L47
            j$.time.format.DateTimeFormatterBuilder r0 = new j$.time.format.DateTimeFormatterBuilder     // Catch: java.lang.Exception -> L44
            r0.<init>()     // Catch: java.lang.Exception -> L44
            java.lang.String r1 = "yyyy-MM-d'T'HH:mm:ss+SSSS"
            j$.time.format.DateTimeFormatterBuilder r0 = r0.appendPattern(r1)     // Catch: java.lang.Exception -> L44
            j$.time.format.DateTimeFormatter r0 = r0.toFormatter()     // Catch: java.lang.Exception -> L44
            j$.time.LocalDateTime r4 = j$.time.LocalDateTime.parse(r4, r0)     // Catch: java.lang.Exception -> L44
            goto L45
        L44:
            r4 = 0
        L45:
            if (r4 != 0) goto L48
        L47:
            r4 = r6
        L48:
            j$.time.temporal.ChronoUnit r0 = j$.time.temporal.ChronoUnit.HOURS
            long r0 = r0.between(r6, r4)
            r2 = 1
            long r0 = r0 + r2
            r2 = 0
            long r0 = f40.k.g(r0, r2)
            int r4 = (int) r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r5.w(r0)
        L5f:
            java.lang.Number r0 = (java.lang.Number) r0
            int r4 = r0.intValue()
            boolean r5 = kotlin.C3804c0.m()
            if (r5 == 0) goto L6e
            kotlin.C3804c0.p()
        L6e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.u3.u(com.ovolab.asw.consumer2.network.model.user.UserOffer$Category, z3.q, int):int");
    }
}
