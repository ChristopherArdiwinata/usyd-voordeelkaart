package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.network.model.user.User;
import ee0.l0;
import f70.o0;
import java.util.Iterator;
import java.util.List;
import kotlin.C3423nc;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.ToolbarItem;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.i;
import l6.x;
import n2.k1;
import n2.w0;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import s5.d;
import t2.e3;
import t2.j;
import t2.q3;
import t2.t3;
import t2.u3;
import t4.d0;
import t4.g0;
import u5.i0;
import u5.w;
import v4.r1;
import z30.l;
import z30.p;
import z4.c;

/* JADX INFO: compiled from: KVToolbar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a«\u0001\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00042\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001c\u001a\u00020\u00102\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 ²\u0006\u000e\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "Lv4/r1;", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "", "showLogo", "Lz4/c;", "logo", "Lkotlin/Function0;", "Ll30/j0;", OTUXParamsKeys.OT_UX_TITLE, "navigationIcon", "", "navText", "iconTint", "", "Ltb0/jh;", "items", "isModal", "endContent", "onNavigationItemClick", "h", "(Lo4/m;JZLz4/c;Lz30/p;Lz4/c;Ljava/lang/String;JLjava/util/List;ZLz30/p;Lz30/a;Lz3/q;III)V", "isClub", "onClick", "q", "(ZLz30/a;Lz3/q;I)Ltb0/jh;", "onMyCardClick", "o", "(Lz30/a;Lz3/q;I)Ltb0/jh;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class rg {

    /* JADX INFO: compiled from: KVToolbar.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVToolbarKt$KVToolbar$1$1", f = "KVToolbar.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f72812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0 f72813b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d0 d0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f72813b = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f72813b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f72812a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            d0.g(this.f72813b, 0, 1, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVToolbar.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class b extends kotlin.jvm.internal.p implements z30.a<j0> {
        b(Object obj) {
            super(0, obj, z30.a.class, "invoke", "invoke()Ljava/lang/Object;", 0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            m();
            return j0.f45804a;
        }

        public final void m() {
            ((z30.a) this.receiver).invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(o4.m r33, long r34, boolean r36, z4.c r37, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r38, z4.c r39, java.lang.String r40, long r41, java.util.List<kotlin.ToolbarItem> r43, boolean r44, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r45, z30.a<l30.j0> r46, kotlin.InterfaceC3901q r47, final int r48, final int r49, final int r50) {
        /*
            Method dump skipped, instruction units count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.rg.h(o4.m, long, boolean, z4.c, z30.p, z4.c, java.lang.String, long, java.util.List, boolean, z30.p, z30.a, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(boolean z11, c cVar, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1382793317, i11, -1, "nl.kruidvat.customer.app.ui.common.KVToolbar.<anonymous> (KVToolbar.kt:100)");
            }
            if (z11) {
                interfaceC3901q.Y(1764404200);
                interfaceC3901q2 = interfaceC3901q;
                k1.c(cVar, s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_kv_logo, interfaceC3901q, 6), null, null, null, 0.0f, null, interfaceC3901q2, c.f91912g, R.styleable.AppCompatTheme_windowMinWidthMajor);
            } else {
                interfaceC3901q2 = interfaceC3901q;
                interfaceC3901q2.Y(1760632957);
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(c cVar, final z30.a aVar, d0 d0Var, long j11, String str, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        if (interfaceC3901q2.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(61305621, i11, -1, "nl.kruidvat.customer.app.ui.common.KVToolbar.<anonymous> (KVToolbar.kt:108)");
            }
            if (cVar == null || aVar == null) {
                interfaceC3901q2.Y(990672525);
            } else {
                interfaceC3901q2.Y(994758294);
                m.Companion companion = o4.m.INSTANCE;
                InterfaceC2455v0 interfaceC2455v0B = q3.b(j.f70622a.j(), e.INSTANCE.l(), interfaceC3901q2, 0);
                int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
                InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
                o4.m mVarE = k.e(interfaceC3901q2, companion);
                g.Companion companion2 = g.INSTANCE;
                z30.a<g> aVarB = companion2.b();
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
                C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
                C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
                C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
                C3970z5.g(interfaceC3901qC, companion2.a());
                C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
                u3 u3Var = u3.f70811a;
                o4.m mVarA = s4.f.a(w0.b(g0.a(e3.r(companion, i.j(16), 0.0f, 0.0f, 0.0f, 14, null), d0Var), false, null, 3, null), b3.g.c(i.j(25)));
                boolean zX = interfaceC3901q2.X(aVar);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: tb0.og
                        @Override // z30.a
                        public final Object invoke() {
                            return rg.k(aVar);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                C3559x2.e(cVar, s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_back, interfaceC3901q2, 6), l0.l(mVarA, (z30.a) objE), j11, interfaceC3901q2, c.f91912g, 0);
                if (str == null) {
                    interfaceC3901q2.Y(1971244744);
                } else {
                    interfaceC3901q2.Y(1971244745);
                    C3423nc.o(str, null, 0L, null, x.g(14), null, null, ce0.c.a(), 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 12607488, 0, 261998);
                    interfaceC3901q2 = interfaceC3901q;
                }
                interfaceC3901q2.R();
                interfaceC3901q2.y();
            }
            interfaceC3901q2.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(List list, p pVar, t3 CenterAlignedTopAppBar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        boolean z11;
        int i13;
        int i14;
        m.Companion companion;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        s.i(CenterAlignedTopAppBar, "$this$CenterAlignedTopAppBar");
        boolean z12 = true;
        int i15 = 0;
        if (interfaceC3901q2.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(31755724, i11, -1, "nl.kruidvat.customer.app.ui.common.KVToolbar.<anonymous> (KVToolbar.kt:134)");
            }
            float f11 = 16;
            j.f fVarR = j.f70622a.r(i.j(f11));
            e.c cVarI = e.INSTANCE.i();
            o4.m mVarR = e3.r(o4.m.INSTANCE, 0.0f, 0.0f, i.j(f11), 0.0f, 11, null);
            int i16 = 54;
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, cVarI, interfaceC3901q2, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = k.e(interfaceC3901q2, mVarR);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            u3 u3Var = u3.f70811a;
            if (list == null) {
                interfaceC3901q2.Y(344718654);
                interfaceC3901q2.R();
                i12 = 0;
            } else {
                interfaceC3901q2.Y(344718655);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ToolbarItem toolbarItem = (ToolbarItem) it.next();
                    e.c cVarI2 = e.INSTANCE.i();
                    j.f fVarR2 = j.f70622a.r(i.j(4));
                    m.Companion companion3 = o4.m.INSTANCE;
                    z30.a<j0> aVarA = toolbarItem.a();
                    boolean zX = interfaceC3901q2.X(aVarA);
                    Object objE = interfaceC3901q2.E();
                    if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new b(aVarA);
                        interfaceC3901q2.w(objE);
                    }
                    o4.m mVarL = l0.l(companion3, (z30.a) ((g40.g) objE));
                    Object objE2 = interfaceC3901q2.E();
                    if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                        objE2 = new l() { // from class: tb0.qg
                            @Override // z30.l
                            public final Object invoke(Object obj) {
                                return rg.m((i0) obj);
                            }
                        };
                        interfaceC3901q2.w(objE2);
                    }
                    o4.m mVarC = w.c(mVarL, z12, (l) objE2);
                    InterfaceC2455v0 interfaceC2455v0B2 = q3.b(fVarR2, cVarI2, interfaceC3901q2, i16);
                    int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, i15));
                    InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
                    o4.m mVarE2 = k.e(interfaceC3901q2, mVarC);
                    g.Companion companion4 = g.INSTANCE;
                    z30.a<g> aVarB2 = companion4.b();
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
                    C3970z5.i(interfaceC3901qC2, interfaceC2455v0B2, companion4.d());
                    C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion4.f());
                    C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion4.c());
                    C3970z5.g(interfaceC3901qC2, companion4.a());
                    C3970z5.i(interfaceC3901qC2, mVarE2, companion4.e());
                    u3 u3Var2 = u3.f70811a;
                    ToolbarItem.Label leadingLabel = toolbarItem.getLeadingLabel();
                    if (leadingLabel == null) {
                        interfaceC3901q2.Y(-493893659);
                        interfaceC3901q2.R();
                        z11 = z12;
                        i13 = i15;
                        companion = companion3;
                        i14 = i16;
                    } else {
                        interfaceC3901q2.Y(-493893658);
                        z11 = z12;
                        i13 = i15;
                        i14 = i16;
                        companion = companion3;
                        C3423nc.o(leadingLabel.getText(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, leadingLabel.getStyle(), interfaceC3901q, 0, 0, 131070);
                        j0 j0Var = j0.f45804a;
                        interfaceC3901q.R();
                    }
                    interfaceC3901q2 = interfaceC3901q;
                    C3559x2.e(toolbarItem.getIcon(), toolbarItem.getContentDescription(), companion.x(toolbarItem.getIsRounded() ? s4.f.a(companion, b3.g.c(i.j(25))) : companion), toolbarItem.getColor(), interfaceC3901q2, c.f91912g, 0);
                    interfaceC3901q2.y();
                    z12 = z11;
                    i15 = i13;
                    i16 = i14;
                }
                i12 = i15;
                interfaceC3901q2.R();
                j0 j0Var2 = j0.f45804a;
            }
            if (pVar == null) {
                interfaceC3901q2.Y(345935497);
                interfaceC3901q2.R();
            } else {
                interfaceC3901q2.Y(-1651408776);
                pVar.invoke(interfaceC3901q2, Integer.valueOf(i12));
                interfaceC3901q2.R();
                j0 j0Var3 = j0.f45804a;
            }
            interfaceC3901q2.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(i0 semantics) {
        s.i(semantics, "$this$semantics");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(o4.m mVar, long j11, boolean z11, c cVar, p pVar, c cVar2, String str, long j12, List list, boolean z12, p pVar2, z30.a aVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        h(mVar, j11, z11, cVar, pVar, cVar2, str, j12, list, z12, pVar2, aVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    public static final ToolbarItem o(final z30.a<j0> aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1464094783, i11, -1, "nl.kruidvat.customer.app.ui.common.getKVCardToolbarItem (KVToolbar.kt:213)");
        }
        c cVarC = d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_loyalty_card, interfaceC3901q, 6);
        String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_loyalty_card, interfaceC3901q, 6);
        long jH = r1.INSTANCE.h();
        boolean z11 = (((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(aVar)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: tb0.pg
                @Override // z30.a
                public final Object invoke() {
                    return rg.p(aVar);
                }
            };
            interfaceC3901q.w(objE);
        }
        ToolbarItem toolbarItem = new ToolbarItem(cVarC, jH, strB, (z30.a) objE, false, null, 32, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return toolbarItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(z30.a aVar) {
        if (aVar != null) {
            e90.a.f25306a.a(new o80.a("loyalty_card", null, 2, null));
            aVar.invoke();
        }
        return j0.f45804a;
    }

    public static final ToolbarItem q(boolean z11, z30.a<j0> onClick, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(onClick, "onClick");
        if (C3804c0.m()) {
            C3804c0.q(-719454666, i11, -1, "nl.kruidvat.customer.app.ui.common.getKVProfileToolbarItem (KVToolbar.kt:179)");
        }
        interfaceC3901q.Y(93804652);
        InterfaceC3928t5 interfaceC3928t5B = v8.a.b(UserRepository.INSTANCE.getUserFlow(), null, null, null, null, interfaceC3901q, 48, 14);
        c cVarC = d.c(r(interfaceC3928t5B) == null ? z11 ? nl.kruidvat.voordeelkaart.R.drawable.icon_profile_logged_out_club : nl.kruidvat.voordeelkaart.R.drawable.icon_profile_logged_out : z11 ? nl.kruidvat.voordeelkaart.R.drawable.icon_profile_logged_in_club : nl.kruidvat.voordeelkaart.R.drawable.icon_profile_logged_in, interfaceC3901q, 0);
        ToolbarItem.Label label = null;
        if (r(interfaceC3928t5B) == null) {
            interfaceC3901q.Y(1360440804);
            ToolbarItem.Label label2 = new ToolbarItem.Label(s5.f.b(nl.kruidvat.voordeelkaart.R.string.navbar_profile_icon_login, interfaceC3901q, 6), null, 2, null);
            interfaceC3901q.R();
            label = label2;
        } else {
            interfaceC3901q.Y(-775925575);
            interfaceC3901q.R();
        }
        ToolbarItem toolbarItem = new ToolbarItem(cVarC, r1.INSTANCE.h(), s5.f.b(r(interfaceC3928t5B) == null ? nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_profile_logged_out : nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_profile_logged_in, interfaceC3901q, 0), onClick, false, label, null);
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return toolbarItem;
    }

    private static final User r(InterfaceC3928t5<User> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }
}
