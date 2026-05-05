package kb0;

import android.content.Context;
import b3.RoundedCornerShape;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.user.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C2220l;
import kotlin.C2403i0;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3013e8;
import kotlin.C3232b1;
import kotlin.C3353j2;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3571y0;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2223m;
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
import lb0.KVOrderDetailUiModel;
import lb0.KVWeekdayOpeningUiModel;
import n2.v2;
import n5.g;
import o4.e;
import o4.m;
import t2.a4;
import t2.e3;
import t2.j;
import t2.q3;
import t2.s2;
import t2.t3;
import t2.u3;
import t2.x3;
import v4.d3;
import v4.r1;
import x5.TextStyle;

/* JADX INFO: compiled from: PickupOrderComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\u001aM\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0010\u001a;\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010 \u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\t2\b\b\u0002\u0010\u001f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b \u0010!\u001a!\u0010\"\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\"\u0010#\u001a+\u0010'\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020\u0006H\u0007¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010)\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010+\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b+\u0010*¨\u0006.²\u0006\u000e\u0010,\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010-\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Llb0/d;", "order", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "", "showConsignmentId", "Lkotlin/Function1;", "", "Ll30/j0;", "onOpenCard", "M", "(Lo4/m;Llb0/d;Lcom/ovolab/asw/consumer2/network/model/user/User;ZLz30/l;Lz3/q;II)V", "orderCode", "x", "(Lo4/m;Ljava/lang/String;Lz3/q;II)V", "userName", "placedDateString", "E", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lz3/q;II)V", "storeAddress", "W", "", "Llb0/k;", "openings", "isFromStoreFinder", "showTimeBold", "Z", "(Lo4/m;Ljava/util/List;ZZLz3/q;II)V", "orderNumber", "isConsignmentNumber", "I", "(Lo4/m;Ljava/lang/String;ZLz3/q;II)V", "z", "(Lo4/m;Llb0/d;Lz3/q;II)V", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "entry", "showEntry", "U", "(Lo4/m;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;ZLz3/q;II)V", "G", "(Lo4/m;Lz3/q;II)V", "v", "isOpeningsListExpanded", "showEntries", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j2 {

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class a implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f43572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f43573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f43574d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43575e;

        /* JADX INFO: renamed from: kb0.j2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0622a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f43576b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f43577c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f43578d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0622a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f43576b = c2512z;
                this.f43577c = list;
                this.f43578d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f43576b.h(aVar, this.f43577c, this.f43578d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        public a(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f43571a = interfaceC3848i2;
            this.f43572b = c2512z;
            this.f43573c = c2502p;
            this.f43574d = i11;
            this.f43575e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f43571a.getValue();
            long jI = this.f43572b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f43573c, list, linkedHashMap, this.f43574d);
            this.f43575e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new C0622a(this.f43572b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f43580c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f43579b = interfaceC3848i2;
            this.f43580c = c2502p;
        }

        public final void a() {
            this.f43579b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f43580c.j(true);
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
        final /* synthetic */ C2512z f43581b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2512z c2512z) {
            super(1);
            this.f43581b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f43581b);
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
        final /* synthetic */ InterfaceC3848i2 f43582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f43583c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f43584d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar) {
            super(2);
            this.f43582b = interfaceC3848i2;
            this.f43583c = c2498l;
            this.f43584d = aVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f43582b.setValue(l30.j0.f45804a);
            int helpersHashCode = this.f43583c.getHelpersHashCode();
            this.f43583c.d();
            C2498l c2498l = this.f43583c;
            interfaceC3901q.Y(1593673010);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = e.f43585a;
                interfaceC3901q.w(objE);
            }
            o4.m mVarE = c2498l.e(companion, c2491fA, (z30.l) objE);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.r(l6.i.j(8)), o4.e.INSTANCE.i(), interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarE);
            g.Companion companion3 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion3.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion3.c());
            C3970z5.g(interfaceC3901qC, companion3.a());
            C3970z5.i(interfaceC3901qC, mVarE2, companion3.e());
            u3 u3Var = u3.f70811a;
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_kruidvat_outlined_logo, interfaceC3901q, 6);
            r1.Companion companion4 = v4.r1.INSTANCE;
            long jH = companion4.h();
            int i12 = z4.c.f91912g;
            C3559x2.e(cVarC, "kruidvat outlined logo", null, jH, interfaceC3901q, i12 | 3120, 4);
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.pickup_order_page_kruidvat_content, interfaceC3901q, 6);
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.t0(), jG, new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            interfaceC3901q.y();
            o4.m mVarR = x3.r(companion, l6.i.j(80));
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion2.a()) {
                objE2 = f.f43586a;
                interfaceC3901q.w(objE2);
            }
            C3559x2.e(s5.d.c(2131165547, interfaceC3901q, 6), "footer", c2498l.e(mVarR, c2491fB, (z30.l) objE2), companion4.h(), interfaceC3901q, i12 | 3120, 0);
            interfaceC3901q.R();
            if (this.f43583c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f43584d, interfaceC3901q, 6);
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

    /* JADX INFO: compiled from: PickupOrderComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f43585a = new e();

        e() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PickupOrderComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f43586a = new f();

        f() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class g implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f43588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f43589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f43590d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43591e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f43592b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f43593c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f43594d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f43592b = c2512z;
                this.f43593c = list;
                this.f43594d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f43592b.h(aVar, this.f43593c, this.f43594d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return l30.j0.f45804a;
            }
        }

        public g(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f43587a = interfaceC3848i2;
            this.f43588b = c2512z;
            this.f43589c = c2502p;
            this.f43590d = i11;
            this.f43591e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f43587a.getValue();
            long jI = this.f43588b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f43589c, list, linkedHashMap, this.f43590d);
            this.f43591e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f43588b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f43596c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f43595b = interfaceC3848i2;
            this.f43596c = c2502p;
        }

        public final void a() {
            this.f43595b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f43596c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.jvm.internal.u implements z30.l<u5.i0, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f43597b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C2512z c2512z) {
            super(1);
            this.f43597b = c2512z;
        }

        public final void a(u5.i0 i0Var) {
            C2488d0.a(i0Var, this.f43597b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(u5.i0 i0Var) {
            a(i0Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class j extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f43598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f43599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f43600d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f43601e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, String str) {
            super(2);
            this.f43598b = interfaceC3848i2;
            this.f43599c = c2498l;
            this.f43600d = aVar;
            this.f43601e = str;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f43598b.setValue(l30.j0.f45804a);
            int helpersHashCode = this.f43599c.getHelpersHashCode();
            this.f43599c.d();
            C2498l c2498l = this.f43599c;
            interfaceC3901q.Y(-728984571);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            C2491f c2491fC = bVarG.c();
            m.Companion companion = o4.m.INSTANCE;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = k.f43602a;
                interfaceC3901q.w(objE);
            }
            C3353j2.h(c2498l.e(companion, c2491fB, (z30.l) objE), l6.i.j(52), v4.r1.INSTANCE.g(), interfaceC3901q, 432, 0);
            boolean zX = interfaceC3901q.X(c2491fB);
            Object objE2 = interfaceC3901q.E();
            if (zX || objE2 == companion2.a()) {
                objE2 = new l(c2491fB);
                interfaceC3901q.w(objE2);
            }
            o4.m mVarE = c2498l.e(companion, c2491fC, (z30.l) objE2);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion3.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q, mVarE);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion4.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE2, companion4.e());
            t2.j0 j0Var = t2.j0.f70646a;
            a4.a(n2.j.d(x3.f(companion, 0.0f, 1, null), ce0.a.N0(), null, 2, null), interfaceC3901q, 6);
            interfaceC3901q.y();
            boolean zX2 = interfaceC3901q.X(c2491fB);
            Object objE3 = interfaceC3901q.E();
            if (zX2 || objE3 == companion2.a()) {
                objE3 = new m(c2491fB);
                interfaceC3901q.w(objE3);
            }
            o4.m mVarE3 = c2498l.e(companion, c2491fA, (z30.l) objE3);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.s(l6.i.j(-8), companion3.j()), companion3.i(), interfaceC3901q, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901q, mVarE3);
            z30.a<n5.g> aVarB2 = companion4.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB2);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC2 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion4.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
            C3970z5.g(interfaceC3901qC2, companion4.a());
            C3970z5.i(interfaceC3901qC2, mVarE4, companion4.e());
            o4.m mVarE5 = t3.e(u3.f70811a, companion, 1.0f, false, 2, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion3.o(), false);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q.t();
            o4.m mVarE6 = o4.k.e(interfaceC3901q, mVarE5);
            z30.a<n5.g> aVarB3 = companion4.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB3);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC3 = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0I, companion4.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion4.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion4.c());
            C3970z5.g(interfaceC3901qC3, companion4.a());
            C3970z5.i(interfaceC3901qC3, mVarE6, companion4.e());
            t2.y yVar = t2.y.f70889a;
            o4.m mVarA = o4.t.a(e3.r(x3.A(companion, null, false, 3, null), l6.i.j(12), 0.0f, l6.i.j(16), 0.0f, 10, null), 1.0f);
            RoundedCornerShape roundedCornerShapeC = b3.g.c(l6.i.j(24));
            C3571y0 c3571y0 = C3571y0.f79730a;
            float fJ = l6.i.j(2);
            int i12 = C3571y0.f79731b;
            C3232b1.b(mVarA, roundedCornerShapeC, c3571y0.b(ce0.a.c0(), 0L, 0L, 0L, interfaceC3901q, (i12 << 12) | 6, 14), c3571y0.c(fJ, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, interfaceC3901q, (i12 << 18) | 6, 62), null, h4.m.e(-539296477, true, new n(this.f43601e), interfaceC3901q, 54), interfaceC3901q, 196614, 16);
            o4.m mVarA2 = o4.t.a(e3.r(yVar.j(s4.t.a(companion, 195.0f), companion3.f()), 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null), 2.0f);
            z4.c cVarC = s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_speech, interfaceC3901q, 6);
            int i13 = z4.c.f91912g;
            n2.k1.c(cVarC, "speech", mVarA2, null, null, 0.0f, null, interfaceC3901q, i13 | 48, R.styleable.AppCompatTheme_windowFixedHeightMajor);
            interfaceC3901q.y();
            float f11 = 0;
            n2.k1.c(s5.d.c(2131165357, interfaceC3901q, 6), "koko mascotte 2", o4.t.a(x3.w(x3.i(s2.e(companion, l6.i.j(f11), l6.i.j(f11)), l6.i.j(144)), l6.i.j(128)), 2.0f), null, InterfaceC2414l.INSTANCE.a(), 0.0f, null, interfaceC3901q, i13 | 25008, 104);
            interfaceC3901q.y();
            interfaceC3901q.R();
            if (this.f43599c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f43600d, interfaceC3901q, 6);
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

    /* JADX INFO: compiled from: PickupOrderComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class k implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f43602a = new k();

        k() {
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PickupOrderComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class l implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f43603a;

        l(C2491f c2491f) {
            this.f43603a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), this.f43603a.getTop(), 0.0f, 0.0f, 6, null);
            constrainAs.o(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PickupOrderComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class m implements z30.l<C2489e, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f43604a;

        m(C2491f c2491f) {
            this.f43604a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            kotlin.jvm.internal.s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getBottom(), this.f43604a.getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.o(InterfaceC2506t.INSTANCE.c());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(C2489e c2489e) {
            a(c2489e);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: PickupOrderComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class n implements z30.q<t2.i0, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f43605a;

        n(String str) {
            this.f43605a = str;
        }

        public final void a(t2.i0 Card, InterfaceC3901q interfaceC3901q, int i11) {
            kotlin.jvm.internal.s.i(Card, "$this$Card");
            if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-539296477, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderCodeComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PickupOrderComposable.kt:290)");
            }
            o4.m mVarN = e3.n(o4.m.INSTANCE, l6.i.j(16));
            C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.pickup_order_page_title, new Object[]{this.f43605a}, interfaceC3901q, 6), mVarN, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i6.v.INSTANCE.b(), false, 3, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), FontWeight.INSTANCE.k(), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 48, 24960, 110588);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ l30.j0 invoke(t2.i0 i0Var, InterfaceC3901q interfaceC3901q, Integer num) {
            a(i0Var, interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    private static final boolean A(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void B(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 C(InterfaceC3848i2 interfaceC3848i2) {
        B(interfaceC3848i2, !A(interfaceC3848i2));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(o4.m mVar, KVOrderDetailUiModel kVOrderDetailUiModel, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        z(mVar, kVOrderDetailUiModel, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void E(o4.m mVar, final String userName, final String placedDateString, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(userName, "userName");
        kotlin.jvm.internal.s.i(placedDateString, "placedDateString");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-258626820);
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
            i13 |= interfaceC3901qJ.X(userName) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(placedDateString) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-258626820, i13, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderInfoComposable (PickupOrderComposable.kt:331)");
            }
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar4);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            int i15 = i13;
            o4.m mVar5 = mVar4;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pickup_order_page_placer_title, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            m.Companion companion2 = o4.m.INSTANCE;
            float f11 = 4;
            C3423nc.o(userName, e3.r(companion2, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, ((i15 >> 3) & 14) | 48, 0, 131068);
            float f12 = 16;
            o4.m mVarR = e3.r(companion2, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null);
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pickup_order_page_placed_on, interfaceC3901qJ, 6), mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 48, 0, 131068);
            C3423nc.o(placedDateString, e3.r(companion2, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, ((i15 >> 6) & 14) | 48, 0, 131068);
            C3353j2.h(e3.r(ee0.l0.o(companion2, l6.i.j(f12)), 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), l6.i.j(1), ce0.a.j(), interfaceC3901qJ, 432, 0);
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar5;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: kb0.r1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j2.F(mVar3, userName, placedDateString, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 F(o4.m mVar, String str, String str2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        E(mVar, str, str2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void G(o4.m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        final o4.m mVar3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-139388558);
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
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-139388558, i13, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderPaidBannerComposable (PickupOrderComposable.kt:780)");
            }
            o4.m mVarH = x3.h(mVar4, 0.0f, 1, null);
            e.Companion companion = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion.e(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVarH);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.y yVar = t2.y.f70889a;
            m.Companion companion3 = o4.m.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.r(l6.i.j(8)), companion.i(), interfaceC3901qJ, 54);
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion2.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion2.c());
            C3970z5.g(interfaceC3901qC2, companion2.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion2.e());
            u3 u3Var = u3.f70811a;
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_spinner_done, interfaceC3901qJ, 6), "done icon", x3.r(companion3, l6.i.j(24)), v4.r1.INSTANCE.h(), interfaceC3901qJ, z4.c.f91912g | 3504, 0);
            mVar3 = mVar4;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pickup_order_page_order_paid, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.J0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            interfaceC3901qJ = interfaceC3901qJ;
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: kb0.s1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j2.H(mVar3, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 H(o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        G(mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void I(o4.m r100, final java.lang.String r101, boolean r102, kotlin.InterfaceC3901q r103, final int r104, final int r105) {
        /*
            Method dump skipped, instruction units count: 1258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb0.j2.I(o4.m, java.lang.String, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(d3 graphicsLayer) {
        kotlin.jvm.internal.s.i(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.r2(new ue0.a(0.0f, 0, 0, 7, null));
        graphicsLayer.q(true);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(o4.m mVar, String str, boolean z11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        I(mVar, str, z11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void M(o4.m r16, final lb0.KVOrderDetailUiModel r17, com.ovolab.asw.consumer2.network.model.user.User r18, boolean r19, final z30.l<? super java.lang.String, l30.j0> r20, kotlin.InterfaceC3901q r21, final int r22, final int r23) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb0.j2.M(o4.m, lb0.d, com.ovolab.asw.consumer2.network.model.user.User, boolean, z30.l, z3.q, int, int):void");
    }

    private static final boolean N(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void O(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    public static final l30.j0 P(o4.m mVar, final KVOrderDetailUiModel kVOrderDetailUiModel, String str, String str2, boolean z11, User user, final InterfaceC3848i2 interfaceC3848i2, final z30.l lVar, InterfaceC3901q interfaceC3901q, int i11) {
        boolean z12;
        m.Companion companion;
        float f11;
        ?? r02;
        m.Companion companion2;
        String pointsBalance;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        if (interfaceC3901q2.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-849588807, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.PickupOrderComposable.<anonymous> (PickupOrderComposable.kt:115)");
            }
            float f12 = 16;
            o4.m mVarI = v2.i(e3.r(n2.j.d(mVar, ce0.a.c(), null, 2, null), l6.i.j(f12), 0.0f, l6.i.j(f12), 0.0f, 10, null), v2.d(0, interfaceC3901q2, 0, 1), false, null, false, 14, null);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
            e.Companion companion3 = o4.e.INSTANCE;
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(mVarK, companion3.k(), interfaceC3901q2, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarI);
            g.Companion companion4 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion4.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion4.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion4.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion4.c());
            C3970z5.g(interfaceC3901qC, companion4.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion4.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion5 = o4.m.INSTANCE;
            x(x3.k(ee0.l0.o(companion5, l6.i.j(f12)), l6.i.j(180), 0.0f, 2, null), kVOrderDetailUiModel.getOrderCode(), interfaceC3901q2, 0, 0);
            E(x3.h(companion5, 0.0f, 1, null), kVOrderDetailUiModel.getUserName(), kVOrderDetailUiModel.d(), interfaceC3901q2, 6, 0);
            W(x3.h(e3.r(companion5, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), 0.0f, 1, null), kVOrderDetailUiModel.getStoreAddress(), interfaceC3901q2, 6, 0);
            if (kVOrderDetailUiModel.p().isEmpty()) {
                z12 = true;
                companion = companion5;
                f11 = f12;
                interfaceC3901q2.Y(-1484516097);
            } else {
                interfaceC3901q2.Y(-1478128144);
                o4.m mVarH = x3.h(companion5, 0.0f, 1, null);
                InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.k(), companion3.k(), interfaceC3901q2, 0);
                int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                o4.m mVarE2 = o4.k.e(interfaceC3901q2, mVarH);
                z30.a<n5.g> aVarB2 = companion4.b();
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
                C3970z5.i(interfaceC3901qC2, interfaceC2455v0A2, companion4.d());
                C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
                C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
                C3970z5.g(interfaceC3901qC2, companion4.a());
                C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
                o4.m mVarH2 = x3.h(e3.r(companion5, 0.0f, l6.i.j(f12), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
                Object objE = interfaceC3901q2.E();
                if (objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: kb0.b2
                        @Override // z30.a
                        public final Object invoke() {
                            return j2.Q(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                o4.m mVarP = n2.f0.p(mVarH2, false, null, null, null, (z30.a) objE, 15, null);
                InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.h(), companion3.i(), interfaceC3901q2, 54);
                int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q2.t();
                o4.m mVarE3 = o4.k.e(interfaceC3901q2, mVarP);
                z30.a<n5.g> aVarB3 = companion4.b();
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
                C3970z5.i(interfaceC3901qC3, interfaceC2455v0B, companion4.d());
                C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion4.f());
                C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion4.c());
                C3970z5.g(interfaceC3901qC3, companion4.a());
                C3970z5.i(interfaceC3901qC3, mVarE3, companion4.e());
                f11 = f12;
                companion = companion5;
                C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.pickup_order_page_store_close_time, new Object[]{kVOrderDetailUiModel.m()}, interfaceC3901q2, 6), u3.f70811a.a(e3.r(companion5, 0.0f, 0.0f, l6.i.j(f12), 0.0f, 11, null), 1.0f, false), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131068);
                C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.icon_chevron_down, interfaceC3901q, 6), "down icon", s4.t.a(x3.r(companion, l6.i.j(f11)), N(interfaceC3848i2) ? 180.0f : 0.0f), ce0.a.B(), interfaceC3901q, z4.c.f91912g | 3120, 0);
                interfaceC3901q.y();
                z12 = true;
                C2220l.d(j0Var, N(interfaceC3848i2), null, null, null, null, h4.m.e(927030138, true, new z30.q() { // from class: kb0.c2
                    @Override // z30.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return j2.R(kVOrderDetailUiModel, (InterfaceC2223m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                    }
                }, interfaceC3901q, 54), interfaceC3901q, 1572870, 30);
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.y();
            }
            interfaceC3901q2.R();
            I(ee0.l0.o(e3.n(companion, l6.i.j(f11)), l6.i.j(f11)), str == null ? str2 : str, (!z11 || str == null) ? false : z12, interfaceC3901q2, 0, 0);
            User user2 = (user == null || !kotlin.jvm.internal.s.e(user.getLoyalty(), Boolean.TRUE)) ? null : user;
            if (user2 == null) {
                interfaceC3901q2.Y(-1475620927);
                interfaceC3901q2.R();
                companion2 = companion;
                r02 = z12;
            } else {
                interfaceC3901q2.Y(-1475620926);
                LoyaltyInformation loyaltyInformation = user2.getLoyaltyInformation();
                Long lValueOf = (loyaltyInformation == null || (pointsBalance = loyaltyInformation.getPointsBalance()) == null) ? null : Long.valueOf(Long.parseLong(pointsBalance));
                LoyaltyInformation loyaltyInformation2 = user2.getLoyaltyInformation();
                String cardNumber = loyaltyInformation2 != null ? loyaltyInformation2.getCardNumber() : null;
                boolean zX = interfaceC3901q2.X(lVar);
                Object objE2 = interfaceC3901q2.E();
                if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.l() { // from class: kb0.d2
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return j2.S(lVar, (String) obj);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                m.Companion companion6 = companion;
                r02 = z12;
                C3013e8.E(lValueOf, cardNumber, companion6, null, false, false, false, false, false, 0.0f, 0.0f, false, null, (z30.l) objE2, null, null, interfaceC3901q, 12607872, 0, 57192);
                companion2 = companion6;
                interfaceC3901q2 = interfaceC3901q;
                l30.j0 j0Var2 = l30.j0.f45804a;
                interfaceC3901q2.R();
            }
            z(x3.h(ee0.l0.o(companion2, l6.i.j(f11)), 0.0f, r02, null), kVOrderDetailUiModel, interfaceC3901q2, 0, 0);
            m.Companion companion7 = companion2;
            G(e3.r(companion7, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), interfaceC3901q2, 6, 0);
            v(ee0.l0.o(e3.r(companion7, 0.0f, l6.i.j(32), 0.0f, 0.0f, 13, null), l6.i.j(f11)), interfaceC3901q2, 0, 0);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Q(InterfaceC3848i2 interfaceC3848i2) {
        O(interfaceC3848i2, !N(interfaceC3848i2));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 R(KVOrderDetailUiModel kVOrderDetailUiModel, InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(927030138, i11, -1, "nl.kruidvat.customer.app.ui.cart.order.PickupOrderComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PickupOrderComposable.kt:184)");
        }
        Z(x3.h(e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(16), 0.0f, 0.0f, 13, null), 0.0f, 1, null), kVOrderDetailUiModel.p(), false, false, interfaceC3901q, 6, 12);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S(z30.l lVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        e90.a.f25306a.a(new n80.a("loyalty_card", null, null, 6, null));
        if (lVar != null) {
            lVar.invoke(it);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T(o4.m mVar, KVOrderDetailUiModel kVOrderDetailUiModel, User user, boolean z11, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        M(mVar, kVOrderDetailUiModel, user, z11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void U(o4.m r99, final com.ovolab.asw.consumer2.network.model.order.OrderEntry r100, boolean r101, kotlin.InterfaceC3901q r102, final int r103, final int r104) {
        /*
            Method dump skipped, instruction units count: 1269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb0.j2.U(o4.m, com.ovolab.asw.consumer2.network.model.order.OrderEntry, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 V(o4.m mVar, OrderEntry orderEntry, boolean z11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        U(mVar, orderEntry, z11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void W(o4.m mVar, String str, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final String storeAddress = str;
        kotlin.jvm.internal.s.i(storeAddress, "storeAddress");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-494594108);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = i11 | (interfaceC3901qJ.X(mVar2) ? 4 : 2);
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(storeAddress) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-494594108, i13, -1, "nl.kruidvat.customer.app.ui.cart.order.StoreAddressComposable (PickupOrderComposable.kt:388)");
            }
            InterfaceC2455v0 interfaceC2455v0A = t2.f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901qJ, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            o4.m mVarE = o4.k.e(interfaceC3901qJ, mVar3);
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion2 = o4.m.INSTANCE;
            Object objE = interfaceC3901qJ.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: kb0.i2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return j2.X((u5.i0) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            o4.m mVarD = u5.w.d(companion2, false, (z30.l) objE, 1, null);
            o4.m mVar4 = mVar3;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pickup_order_page_store_info, interfaceC3901qJ, 6), mVarD, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131068);
            float f11 = 16;
            interfaceC3901q2 = interfaceC3901qJ;
            n2.k1.c(s5.d.c(2131165878, interfaceC3901qJ, 6), "kruidvat logo", x3.i(e3.r(companion2, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), l6.i.j(20)), null, InterfaceC2414l.INSTANCE.c(), 0.0f, null, interfaceC3901q2, z4.c.f91912g | 25008, 104);
            o4.m mVarR = e3.r(companion2, 0.0f, l6.i.j(8), 0.0f, 0.0f, 13, null);
            long jG = l6.x.g(16);
            long jG2 = l6.x.g(20);
            storeAddress = str;
            C3423nc.o(storeAddress, mVarR, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q2, ((i13 >> 3) & 14) | 48, 0, 131068);
            C3353j2.h(ee0.l0.o(e3.r(companion2, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null), l6.i.j(f11)), l6.i.j(1), ce0.a.j(), interfaceC3901q2, 432, 0);
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: kb0.p1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j2.Y(mVar2, storeAddress, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 Y(o4.m mVar, String str, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        W(mVar, str, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r19v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v23, types: [t2.t3, t2.u3] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Z(o4.m r101, final java.util.List<lb0.KVWeekdayOpeningUiModel> r102, boolean r103, boolean r104, kotlin.InterfaceC3901q r105, final int r106, final int r107) {
        /*
            Method dump skipped, instruction units count: 1324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb0.j2.Z(o4.m, java.util.List, boolean, boolean, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 a0(KVWeekdayOpeningUiModel kVWeekdayOpeningUiModel, Context context, u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.b0(semantics, kVWeekdayOpeningUiModel.getOpeningHours().getWeekDay() + ", " + kVWeekdayOpeningUiModel.d(context));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 b0(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.s(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c0(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.s(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d0(o4.m mVar, List list, boolean z11, boolean z12, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        Z(mVar, list, z11, z12, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void v(o4.m mVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3848i2 interfaceC3848i2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-320334171);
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
                C3804c0.q(-320334171, i13, -1, "nl.kruidvat.customer.app.ui.cart.order.BottomKruidvatBannerComposable (PickupOrderComposable.kt:809)");
            }
            o4.m mVarR = e3.r(x3.k(x3.h(n2.j.d(mVar3, ce0.a.g0(), null, 2, null), 0.0f, 1, null), l6.i.j(105), 0.0f, 2, null), 0.0f, l6.i.j(40), 0.0f, 0.0f, 13, null);
            interfaceC3901qJ.Y(-1003410150);
            interfaceC3901qJ.Y(212064437);
            interfaceC3901qJ.R();
            l6.e eVar = (l6.e) interfaceC3901qJ.Q(androidx.compose.ui.platform.c1.h());
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new C2512z(eVar);
                interfaceC3901qJ.w(objE);
            }
            C2512z c2512z = (C2512z) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new C2498l();
                interfaceC3901qJ.w(objE2);
            }
            C2498l c2498l = (C2498l) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = new C2502p(c2498l);
                interfaceC3901qJ.w(objE4);
            }
            C2502p c2502p = (C2502p) objE4;
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = C3837g5.i(l30.j0.f45804a, C3837g5.k());
                interfaceC3901qJ.w(objE5);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE5;
            boolean zG = interfaceC3901qJ.G(c2512z) | interfaceC3901qJ.d(257);
            Object objE6 = interfaceC3901qJ.E();
            if (zG || objE6 == companion.a()) {
                objE6 = new a(interfaceC3848i23, c2512z, c2502p, 257, interfaceC3848i22);
                interfaceC3848i2 = interfaceC3848i22;
                interfaceC3901qJ.w(objE6);
            } else {
                interfaceC3848i2 = interfaceC3848i22;
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE6;
            Object objE7 = interfaceC3901qJ.E();
            if (objE7 == companion.a()) {
                objE7 = new b(interfaceC3848i2, c2502p);
                interfaceC3901qJ.w(objE7);
            }
            z30.a aVar = (z30.a) objE7;
            boolean zG2 = interfaceC3901qJ.G(c2512z);
            Object objE8 = interfaceC3901qJ.E();
            if (zG2 || objE8 == companion.a()) {
                objE8 = new c(c2512z);
                interfaceC3901qJ.w(objE8);
            }
            C2403i0.a(u5.w.d(mVarR, false, (z30.l) objE8, 1, null), h4.m.e(1200550679, true, new d(interfaceC3848i23, c2498l, aVar), interfaceC3901qJ, 54), interfaceC2455v0, interfaceC3901qJ, 48, 0);
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: kb0.q1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j2.w(mVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(o4.m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        v(mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void x(o4.m mVar, final String orderCode, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        C2502p c2502p;
        InterfaceC3848i2 interfaceC3848i2;
        kotlin.jvm.internal.s.i(orderCode, "orderCode");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1432621648);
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
            i13 |= interfaceC3901qJ.X(orderCode) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(-1432621648, i13, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderCodeComposable (PickupOrderComposable.kt:242)");
            }
            interfaceC3901qJ.Y(-1003410150);
            interfaceC3901qJ.Y(212064437);
            interfaceC3901qJ.R();
            l6.e eVar = (l6.e) interfaceC3901qJ.Q(androidx.compose.ui.platform.c1.h());
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new C2512z(eVar);
                interfaceC3901qJ.w(objE);
            }
            C2512z c2512z = (C2512z) objE;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new C2498l();
                interfaceC3901qJ.w(objE2);
            }
            C2498l c2498l = (C2498l) objE2;
            Object objE3 = interfaceC3901qJ.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901qJ.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901qJ.E();
            if (objE4 == companion.a()) {
                objE4 = new C2502p(c2498l);
                interfaceC3901qJ.w(objE4);
            }
            C2502p c2502p2 = (C2502p) objE4;
            Object objE5 = interfaceC3901qJ.E();
            if (objE5 == companion.a()) {
                objE5 = C3837g5.i(l30.j0.f45804a, C3837g5.k());
                interfaceC3901qJ.w(objE5);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE5;
            boolean zG = interfaceC3901qJ.G(c2512z) | interfaceC3901qJ.d(257);
            Object objE6 = interfaceC3901qJ.E();
            if (zG || objE6 == companion.a()) {
                g gVar = new g(interfaceC3848i23, c2512z, c2502p2, 257, interfaceC3848i22);
                c2502p = c2502p2;
                interfaceC3848i2 = interfaceC3848i22;
                interfaceC3901qJ.w(gVar);
                objE6 = gVar;
            } else {
                c2502p = c2502p2;
                interfaceC3848i2 = interfaceC3848i22;
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE6;
            Object objE7 = interfaceC3901qJ.E();
            if (objE7 == companion.a()) {
                objE7 = new h(interfaceC3848i2, c2502p);
                interfaceC3901qJ.w(objE7);
            }
            z30.a aVar = (z30.a) objE7;
            boolean zG2 = interfaceC3901qJ.G(c2512z);
            Object objE8 = interfaceC3901qJ.E();
            if (zG2 || objE8 == companion.a()) {
                objE8 = new i(c2512z);
                interfaceC3901qJ.w(objE8);
            }
            C2403i0.a(u5.w.d(mVar3, false, (z30.l) objE8, 1, null), h4.m.e(1200550679, true, new j(interfaceC3848i23, c2498l, aVar, orderCode), interfaceC3901qJ, 54), interfaceC2455v0, interfaceC3901qJ, 48, 0);
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: kb0.t1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return j2.y(mVar2, orderCode, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 y(o4.m mVar, String str, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        x(mVar, str, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void z(o4.m mVar, final KVOrderDetailUiModel order, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        final o4.m mVar2;
        int i13;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(order, "order");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2083903073);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = i11 | (interfaceC3901qJ.X(mVar2) ? 4 : 2);
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(order) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(2083903073, i13, -1, "nl.kruidvat.customer.app.ui.cart.order.OrderEntriesListComposable (PickupOrderComposable.kt:603)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = C3886n5.e(Boolean.TRUE, null, 2, null);
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
            List<OrderEntry> listJ = order.j();
            float f11 = 16;
            o4.m mVarH = x3.h(s4.f.a(n2.j.c(mVar3, ce0.a.c(), b3.g.e(l6.i.j(f11), l6.i.j(f11), 0.0f, 0.0f, 12, null)), b3.g.e(l6.i.j(f11), l6.i.j(f11), 0.0f, 0.0f, 12, null)), 0.0f, 1, null);
            t2.j jVar = t2.j.f70622a;
            j.m mVarK = jVar.k();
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
            t2.j0 j0Var = t2.j0.f70646a;
            m.Companion companion4 = o4.m.INSTANCE;
            o4.m mVarH2 = x3.h(e3.r(companion4, l6.i.j(f11), l6.i.j(f11), l6.i.j(f11), 0.0f, 8, null), 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(jVar.h(), companion2.i(), interfaceC3901qJ, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901qJ.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901qJ, mVarH2);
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
            o4.m mVarA = u3.f70811a.a(companion4, 1.0f, false);
            InterfaceC2455v0 interfaceC2455v0A2 = t2.f0.a(jVar.k(), companion2.k(), interfaceC3901qJ, 0);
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
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0A2, companion3.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion3.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion3.c());
            C3970z5.g(interfaceC3901qC3, companion3.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion3.e());
            o4.m mVar4 = mVar3;
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.pickup_order_page_show_included_entries, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(21), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(24), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            List<OrderEntry> entries = order.getOrder().getEntries();
            if (entries == null) {
                entries = kotlin.collections.u.n();
            }
            C3423nc.o(s5.f.c(nl.kruidvat.voordeelkaart.R.string.pickup_order_page_entries_number, new Object[]{Integer.valueOf(entries.size())}, interfaceC3901qJ, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), l6.x.g(16), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, l6.x.g(20), null, null, null, 0, 0, null, 16646104, null), interfaceC3901qJ, 0, 0, 131070);
            interfaceC3901qJ.y();
            float f12 = 8;
            o4.m mVarA2 = s4.f.a(companion4, b3.g.c(l6.i.j(f12)));
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = new z30.a() { // from class: kb0.u1
                    @Override // z30.a
                    public final Object invoke() {
                        return j2.C(interfaceC3848i2);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVarH3 = n2.p.h(ee0.l0.l(mVarA2, (z30.a) objE2), l6.i.j(1), ce0.a.j(), b3.g.c(l6.i.j(f12)));
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion2.o(), false);
            int iHashCode4 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T4 = interfaceC3901qJ.t();
            o4.m mVarE4 = o4.k.e(interfaceC3901qJ, mVarH3);
            z30.a<n5.g> aVarB4 = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB4);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC4 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC4, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC4, interfaceC3888o0T4, companion3.f());
            C3970z5.d(interfaceC3901qC4, Integer.valueOf(iHashCode4), companion3.c());
            C3970z5.g(interfaceC3901qC4, companion3.a());
            C3970z5.i(interfaceC3901qC4, mVarE4, companion3.e());
            t2.y yVar = t2.y.f70889a;
            C3559x2.e(s5.d.c(A(interfaceC3848i2) ? nl.kruidvat.voordeelkaart.R.drawable.ic_eye_hide : nl.kruidvat.voordeelkaart.R.drawable.ic_eye_show, interfaceC3901qJ, 0), "show entries icon", e3.n(companion4, l6.i.j(f12)), ce0.a.B(), interfaceC3901qJ, z4.c.f91912g | 3504, 0);
            interfaceC3901qJ.y();
            interfaceC3901qJ.y();
            o4.m mVarR = e3.r(companion4, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null);
            InterfaceC2455v0 interfaceC2455v0A3 = t2.f0.a(jVar.k(), companion2.k(), interfaceC3901qJ, 0);
            int iHashCode5 = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T5 = interfaceC3901qJ.t();
            o4.m mVarE5 = o4.k.e(interfaceC3901qJ, mVarR);
            z30.a<n5.g> aVarB5 = companion3.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB5);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC5 = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC5, interfaceC2455v0A3, companion3.d());
            C3970z5.i(interfaceC3901qC5, interfaceC3888o0T5, companion3.f());
            C3970z5.d(interfaceC3901qC5, Integer.valueOf(iHashCode5), companion3.c());
            C3970z5.g(interfaceC3901qC5, companion3.a());
            C3970z5.i(interfaceC3901qC5, mVarE5, companion3.e());
            interfaceC3901qJ.Y(-1940598123);
            int i15 = 0;
            for (Object obj : listJ) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    kotlin.collections.u.x();
                }
                U(i15 > 0 ? e3.r(o4.m.INSTANCE, 0.0f, l6.i.j(f11), 0.0f, 0.0f, 13, null) : o4.m.INSTANCE, (OrderEntry) obj, A(interfaceC3848i2), interfaceC3901qJ, 0, 0);
                i15 = i16;
            }
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar4;
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: kb0.v1
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return j2.D(mVar2, order, i11, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }
}
