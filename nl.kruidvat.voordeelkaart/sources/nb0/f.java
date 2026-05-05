package nb0;

import androidx.compose.ui.platform.c1;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import i6.j;
import i6.v;
import j00.r;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2444s1;
import kotlin.C2403i0;
import kotlin.C2488d0;
import kotlin.C2489e;
import kotlin.C2491f;
import kotlin.C2498l;
import kotlin.C2502p;
import kotlin.C2512z;
import kotlin.C3007e2;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC2024g5;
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
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import kotlin.oa;
import l30.j0;
import l6.i;
import l6.x;
import n5.g;
import o4.k;
import o4.m;
import t2.a4;
import t2.f0;
import t2.q3;
import t2.u3;
import t2.x3;
import u5.i0;
import u5.w;
import x5.TextStyle;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: CartSummaryComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a_\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo4/m;", "modifier", "Lfb0/g5;", "cartType", "", "total", "subTotal", "checkoutBlockedText", "", "isCheckoutButtonEnabled", "isMiniCart", "Lkotlin/Function0;", "Ll30/j0;", "onGoToCheckout", "f", "(Lo4/m;Lfb0/g5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: compiled from: CartSummaryComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f52151a = new a();

        a() {
        }

        public final void a(C2489e constrainAs) {
            s.i(constrainAs, "$this$constrainAs");
            InterfaceC2490e0.a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            InterfaceC2509w.b(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CartSummaryComposable.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements l<C2489e, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2491f f52152a;

        b(C2491f c2491f) {
            this.f52152a = c2491f;
        }

        public final void a(C2489e constrainAs) {
            s.i(constrainAs, "$this$constrainAs");
            InterfaceC2509w.b(constrainAs.getTop(), this.f52152a.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getStart(), this.f52152a.getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC2490e0.a(constrainAs.getEnd(), this.f52152a.getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.r(InterfaceC2506t.INSTANCE.a());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(C2489e c2489e) {
            a(c2489e);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 2, 0})
    public static final class c implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f52153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f52154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f52155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f52156d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f52157e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends u implements l<AbstractC2444s1.a, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2512z f52158b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List f52159c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f52160d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2512z c2512z, List list, Map map) {
                super(1);
                this.f52158b = c2512z;
                this.f52159c = list;
                this.f52160d = map;
            }

            public final void a(AbstractC2444s1.a aVar) {
                this.f52158b.h(aVar, this.f52159c, this.f52160d);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
                a(aVar);
                return j0.f45804a;
            }
        }

        public c(InterfaceC3848i2 interfaceC3848i2, C2512z c2512z, C2502p c2502p, int i11, InterfaceC3848i2 interfaceC3848i22) {
            this.f52153a = interfaceC3848i2;
            this.f52154b = c2512z;
            this.f52155c = c2502p;
            this.f52156d = i11;
            this.f52157e = interfaceC3848i22;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f52153a.getValue();
            long jI = this.f52154b.i(j11, interfaceC2461x0.getLayoutDirection(), this.f52155c, list, linkedHashMap, this.f52156d);
            this.f52157e.getValue();
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.s.g(jI), l6.s.f(jI), null, new a(this.f52154b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 2, 0})
    static final class d extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f52161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2502p f52162c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC3848i2 interfaceC3848i2, C2502p c2502p) {
            super(0);
            this.f52161b = interfaceC3848i2;
            this.f52162c = c2502p;
        }

        public final void a() {
            this.f52161b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f52162c.j(true);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lu5/i0;", "Ll30/j0;", "a", "(Lu5/i0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends u implements l<i0, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2512z f52163b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C2512z c2512z) {
            super(1);
            this.f52163b = c2512z;
        }

        public final void a(i0 i0Var) {
            C2488d0.a(i0Var, this.f52163b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(i0 i0Var) {
            a(i0Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: nb0.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {2, 2, 0})
    public static final class C0799f extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2 f52164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2498l f52165c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.a f52166d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f52167e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ EnumC2024g5 f52168f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f52169g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.a f52170h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f52171i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0799f(InterfaceC3848i2 interfaceC3848i2, C2498l c2498l, z30.a aVar, boolean z11, EnumC2024g5 enumC2024g5, boolean z12, z30.a aVar2, String str) {
            super(2);
            this.f52164b = interfaceC3848i2;
            this.f52165c = c2498l;
            this.f52166d = aVar;
            this.f52167e = z11;
            this.f52168f = enumC2024g5;
            this.f52169g = z12;
            this.f52170h = aVar2;
            this.f52171i = str;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            String strB;
            char c11;
            String strB2;
            if ((i11 & 3) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f52164b.setValue(j0.f45804a);
            int helpersHashCode = this.f52165c.getHelpersHashCode();
            this.f52165c.d();
            C2498l c2498l = this.f52165c;
            interfaceC3901q.Y(-1018745132);
            C2498l.b bVarG = c2498l.g();
            C2491f c2491fA = bVarG.a();
            C2491f c2491fB = bVarG.b();
            m.Companion companion = m.INSTANCE;
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion2 = InterfaceC3901q.INSTANCE;
            if (objE == companion2.a()) {
                objE = a.f52151a;
                interfaceC3901q.w(objE);
            }
            m mVarE = c2498l.e(companion, c2491fA, (l) objE);
            if (this.f52167e) {
                interfaceC3901q.Y(1352627978);
                strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.checkout_proceed_button, interfaceC3901q, 6);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1352623637);
                strB = s5.f.b(this.f52168f == EnumC2024g5.ONLINE ? nl.kruidvat.voordeelkaart.R.string.cart_order_label : nl.kruidvat.voordeelkaart.R.string.cart_type_online, interfaceC3901q, 0);
                interfaceC3901q.R();
            }
            String str = strB;
            C3007e2.h(str, new TextStyle(ce0.a.r(), x.g(16), new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646104, null), mVarE, 0L, 0L, 0L, 0.0f, null, this.f52169g, null, null, null, false, i.j(36), 0.0f, 0.0f, null, 0, null, false, false, null, null, this.f52170h, interfaceC3901q, 0, 3072, 0, 8380152);
            InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
            if (this.f52169g) {
                interfaceC3901q2.Y(-1023689509);
            } else {
                interfaceC3901q2.Y(-1017604023);
                boolean zX = interfaceC3901q2.X(c2491fA);
                Object objE2 = interfaceC3901q2.E();
                if (zX || objE2 == companion2.a()) {
                    objE2 = new b(c2491fA);
                    interfaceC3901q2.w(objE2);
                }
                m mVarE2 = c2498l.e(companion, c2491fB, (l) objE2);
                int iA = j.INSTANCE.a();
                int iB = v.INSTANCE.b();
                if (this.f52171i == null) {
                    interfaceC3901q2.Y(1352665692);
                    c11 = 6;
                    strB2 = s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_order_requirements, interfaceC3901q2, 6);
                    interfaceC3901q2.R();
                } else {
                    c11 = 6;
                    interfaceC3901q2.Y(1352664111);
                    interfaceC3901q2.R();
                    strB2 = this.f52171i;
                }
                String str2 = strB2;
                C3423nc.o(str2, mVarE2, 0L, null, 0L, null, null, null, 0L, null, j.h(iA), 0L, iB, false, 2, 0, null, new TextStyle(ce0.a.v0(), x.g(13), new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, x.g(16), null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 24960, 109564);
                interfaceC3901q2 = interfaceC3901q;
            }
            interfaceC3901q2.R();
            interfaceC3901q2.R();
            if (this.f52165c.getHelpersHashCode() != helpersHashCode) {
                C3833g1.h(this.f52166d, interfaceC3901q2, 6);
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(o4.m r23, final kotlin.EnumC2024g5 r24, final java.lang.String r25, final java.lang.String r26, java.lang.String r27, boolean r28, boolean r29, final z30.a<l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nb0.f.f(o4.m, fb0.g5, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(final String str, final String str2, boolean z11, EnumC2024g5 enumC2024g5, boolean z12, z30.a aVar, String str3, r RowColumnAccessibility, boolean z13, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        InterfaceC3848i2 interfaceC3848i2;
        s.i(RowColumnAccessibility, "$this$RowColumnAccessibility");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(RowColumnAccessibility) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.b(z13) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1076043518, i12, -1, "nl.kruidvat.customer.app.ui.cart.summary.CartSummaryComposable.<anonymous>.<anonymous> (CartSummaryComposable.kt:65)");
            }
            j(z13, h4.m.e(-1934268529, true, new p() { // from class: nb0.a
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f.h(str, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 6);
            j(z13, h4.m.e(1887338161, true, new p() { // from class: nb0.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f.i(str2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 6);
            if (z13) {
                interfaceC3901q.Y(-1009232156);
                a4.a(r.a.a(RowColumnAccessibility, m.INSTANCE, 1.0f, false, 2, null), interfaceC3901q, 0);
            } else {
                interfaceC3901q.Y(-1226129020);
            }
            interfaceC3901q.R();
            m mVarH = x3.h(m.INSTANCE, 0.0f, 1, null);
            interfaceC3901q.Y(-1003410150);
            interfaceC3901q.Y(212064437);
            interfaceC3901q.R();
            l6.e eVar = (l6.e) interfaceC3901q.Q(c1.h());
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new C2512z(eVar);
                interfaceC3901q.w(objE);
            }
            C2512z c2512z = (C2512z) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = new C2498l();
                interfaceC3901q.w(objE2);
            }
            C2498l c2498l = (C2498l) objE2;
            Object objE3 = interfaceC3901q.E();
            if (objE3 == companion.a()) {
                objE3 = C3886n5.e(Boolean.FALSE, null, 2, null);
                interfaceC3901q.w(objE3);
            }
            InterfaceC3848i2 interfaceC3848i22 = (InterfaceC3848i2) objE3;
            Object objE4 = interfaceC3901q.E();
            if (objE4 == companion.a()) {
                objE4 = new C2502p(c2498l);
                interfaceC3901q.w(objE4);
            }
            C2502p c2502p = (C2502p) objE4;
            Object objE5 = interfaceC3901q.E();
            if (objE5 == companion.a()) {
                objE5 = C3837g5.i(j0.f45804a, C3837g5.k());
                interfaceC3901q.w(objE5);
            }
            InterfaceC3848i2 interfaceC3848i23 = (InterfaceC3848i2) objE5;
            boolean zG = interfaceC3901q.G(c2512z) | interfaceC3901q.d(257);
            Object objE6 = interfaceC3901q.E();
            if (zG || objE6 == companion.a()) {
                Object cVar = new c(interfaceC3848i23, c2512z, c2502p, 257, interfaceC3848i22);
                interfaceC3848i2 = interfaceC3848i22;
                interfaceC3901q.w(cVar);
                objE6 = cVar;
            } else {
                interfaceC3848i2 = interfaceC3848i22;
            }
            InterfaceC2455v0 interfaceC2455v0 = (InterfaceC2455v0) objE6;
            Object objE7 = interfaceC3901q.E();
            if (objE7 == companion.a()) {
                objE7 = new d(interfaceC3848i2, c2502p);
                interfaceC3901q.w(objE7);
            }
            z30.a aVar2 = (z30.a) objE7;
            boolean zG2 = interfaceC3901q.G(c2512z);
            Object objE8 = interfaceC3901q.E();
            if (zG2 || objE8 == companion.a()) {
                objE8 = new e(c2512z);
                interfaceC3901q.w(objE8);
            }
            C2403i0.a(w.d(mVarH, false, (l) objE8, 1, null), h4.m.e(1200550679, true, new C0799f(interfaceC3848i23, c2498l, aVar2, z11, enumC2024g5, z12, aVar, str3), interfaceC3901q, 54), interfaceC2455v0, interfaceC3901q, 48, 0);
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1934268529, i11, -1, "nl.kruidvat.customer.app.ui.cart.summary.CartSummaryComposable.<anonymous>.<anonymous>.<anonymous> (CartSummaryComposable.kt:66)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_total_label, interfaceC3901q, 6);
            long jG = x.g(13);
            long jG2 = x.g(16);
            C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.Q(), jG, new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            oa.A(null, str, null, null, null, 0L, null, 0L, false, true, false, false, null, false, null, interfaceC3901q, 805306368, 3456, 19965);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(String str, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1887338161, i11, -1, "nl.kruidvat.customer.app.ui.cart.summary.CartSummaryComposable.<anonymous>.<anonymous>.<anonymous> (CartSummaryComposable.kt:102)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.cart_subtotal_label, interfaceC3901q, 6);
            long jG = x.g(13);
            long jG2 = x.g(16);
            C3423nc.o(strB, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.u0(), jG, new FontWeight(700), null, null, ce0.c.a(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            oa.A(null, str, null, null, null, 0L, null, 0L, false, false, false, false, null, false, null, interfaceC3901q, 0, 3456, 20477);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private static final void j(boolean z11, p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1056289905, i11, -1, "nl.kruidvat.customer.app.ui.cart.summary.CartSummaryComposable.<anonymous>.<anonymous>.showContent (CartSummaryComposable.kt:85)");
        }
        if (z11) {
            interfaceC3901q.Y(-1292735444);
            m.Companion companion = m.INSTANCE;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: nb0.c
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return f.k((i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            m mVarC = w.c(companion, true, (l) objE);
            InterfaceC2455v0 interfaceC2455v0A = f0.a(t2.j.f70622a.k(), o4.e.INSTANCE.k(), interfaceC3901q, 0);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarC);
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
            pVar.invoke(interfaceC3901q, Integer.valueOf(i11 & 14));
            interfaceC3901q.y();
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(-1292541849);
            m mVarH = x3.h(m.INSTANCE, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.h(), o4.e.INSTANCE.i(), interfaceC3901q, 54);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q.t();
            m mVarE2 = k.e(interfaceC3901q, mVarH);
            g.Companion companion3 = g.INSTANCE;
            z30.a<g> aVarB2 = companion3.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion3.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion3.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion3.c());
            C3970z5.g(interfaceC3901qC2, companion3.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion3.e());
            u3 u3Var = u3.f70811a;
            pVar.invoke(interfaceC3901q, Integer.valueOf(i11 & 14));
            interfaceC3901q.y();
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(i0 semantics) {
        s.i(semantics, "$this$semantics");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(m mVar, EnumC2024g5 enumC2024g5, String str, String str2, String str3, boolean z11, boolean z12, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, enumC2024g5, str, str2, str3, z11, z12, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
