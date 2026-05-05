package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import kotlin.C3238b7;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import nl.kruidvat.customer.app.ui.common.OfflineScreenType;
import o4.e;
import q30.b;
import t2.e3;
import t2.h3;
import t2.o4;
import t2.x;
import x3.i;
import x3.s;
import z30.l;
import z30.p;
import z30.q;
import z30.r;

/* JADX INFO: compiled from: KVScaffold.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a·\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00030\u001a2$\u0010\u001f\u001a \u0012\u0004\u0012\u00020\u001b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00030\u001a\u0012\u0004\u0012\u00020\u00030\u001dH\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "topBar", "bottomBar", "snackbarHost", "floatingActionButton", "Lv3/m2;", "floatingActionButtonPosition", "Lv4/r1;", "containerColor", "contentColor", "Lt2/o4;", "contentWindowInsets", "", "isLoading", "isOfflineSupported", "isRefreshable", "onRefreshContent", "offlineContent", "offlineModalContent", "Lnl/kruidvat/customer/app/ui/common/OfflineScreenType;", "offlineScreenType", "onOfflineModalDismiss", "onOfflineModalRetry", "Lkotlin/Function1;", "Lt2/x;", "toast", "Lkotlin/Function2;", "Ltb0/kh;", "content", "k", "(Lo4/m;Lz30/p;Lz30/p;Lz30/p;Lz30/p;IJJLt2/o4;ZZZLz30/a;Lz30/p;Lz30/p;Lnl/kruidvat/customer/app/ui/common/OfflineScreenType;Lz30/a;Lz30/a;Lz30/q;Lz30/r;Lz3/q;III)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class pd {

    /* JADX INFO: compiled from: KVScaffold.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVScaffoldKt$KVScaffold$4$1", f = "KVScaffold.kt", l = {R.styleable.AppCompatTheme_colorControlActivated}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f72658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s f72659b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(s sVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f72659b = sVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f72659b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f72658a;
            if (i11 == 0) {
                v.b(obj);
                s sVar = this.f72659b;
                this.f72658a = 1;
                if (sVar.b(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:344:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0126  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
    public static final void k(o4.m r37, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r38, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r39, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r40, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r41, int r42, long r43, long r45, t2.o4 r47, boolean r48, boolean r49, boolean r50, z30.a<l30.j0> r51, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r52, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r53, nl.kruidvat.customer.app.ui.common.OfflineScreenType r54, z30.a<l30.j0> r55, z30.a<l30.j0> r56, z30.q<? super t2.x, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r57, final z30.r<? super t2.x, ? super z30.l<? super kotlin.Tooltip, l30.j0>, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r58, kotlin.InterfaceC3901q r59, final int r60, final int r61, final int r62) {
        /*
            Method dump skipped, instruction units count: 1413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.pd.k(o4.m, z30.p, z30.p, z30.p, z30.p, int, long, long, t2.o4, boolean, boolean, boolean, z30.a, z30.p, z30.p, nl.kruidvat.customer.app.ui.common.OfflineScreenType, z30.a, z30.a, z30.q, z30.r, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(boolean z11, z30.a aVar) {
        if (z11) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(boolean z11, s sVar, boolean z12, x PullToRefreshBox, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(PullToRefreshBox, "$this$PullToRefreshBox");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(PullToRefreshBox) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1012288868, i12, -1, "nl.kruidvat.customer.app.ui.common.KVScaffold.<anonymous> (KVScaffold.kt:64)");
            }
            if (z11) {
                interfaceC3901q.Y(-2132221602);
                i.f85708a.g(sVar, z12, PullToRefreshBox.j(o4.m.INSTANCE, e.INSTANCE.m()), ce0.a.Q(), ce0.a.m(), 0.0f, interfaceC3901q, (i.f85715h << 18) | 27648, 32);
            } else {
                interfaceC3901q.Y(-2134790138);
            }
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
    public static final j0 q(o4.m mVar, p pVar, p pVar2, p pVar3, p pVar4, int i11, long j11, long j12, o4 o4Var, q qVar, final boolean z11, final p pVar5, final p pVar6, final z30.a aVar, final z30.a aVar2, final OfflineScreenType offlineScreenType, final r rVar, x PullToRefreshBox, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        kotlin.jvm.internal.s.i(PullToRefreshBox, "$this$PullToRefreshBox");
        if ((i12 & 6) == 0) {
            i13 = i12 | (interfaceC3901q.X(PullToRefreshBox) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 19) != 18, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1279338659, i13, -1, "nl.kruidvat.customer.app.ui.common.KVScaffold.<anonymous> (KVScaffold.kt:77)");
            }
            C3238b7.f(mVar, pVar, pVar2, pVar3, pVar4, i11, j11, j12, o4Var, h4.m.e(2018656814, true, new q() { // from class: tb0.md
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return pd.r(z11, pVar5, pVar6, aVar, aVar2, offlineScreenType, rVar, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 805306368, 0);
            qVar.invoke(PullToRefreshBox, interfaceC3901q, Integer.valueOf(i13 & 14));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(final boolean z11, final p pVar, final p pVar2, final z30.a aVar, final z30.a aVar2, final OfflineScreenType offlineScreenType, final r rVar, h3 it, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(it, "it");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(it) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2018656814, i12, -1, "nl.kruidvat.customer.app.ui.common.KVScaffold.<anonymous>.<anonymous> (KVScaffold.kt:88)");
            }
            gh.h(e3.r(o4.m.INSTANCE, 0.0f, it.getTop(), 0.0f, 0.0f, 13, null), null, h4.m.e(620701631, true, new r() { // from class: tb0.nd
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return pd.s(z11, pVar, pVar2, aVar, aVar2, offlineScreenType, rVar, (x) obj, (l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 384, 2);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(boolean z11, p pVar, p pVar2, z30.a aVar, z30.a aVar2, OfflineScreenType offlineScreenType, final r rVar, final x KVTooltipScreen, final l onTooltip, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(KVTooltipScreen, "$this$KVTooltipScreen");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q.X(KVTooltipScreen) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(onTooltip) ? 32 : 16;
        }
        if (interfaceC3901q.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(620701631, i12, -1, "nl.kruidvat.customer.app.ui.common.KVScaffold.<anonymous>.<anonymous>.<anonymous> (KVScaffold.kt:92)");
            }
            if (z11) {
                interfaceC3901q.Y(1488151205);
                C3169u9.i(h4.m.e(-1918198520, true, new p() { // from class: tb0.od
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return pd.t(rVar, KVTooltipScreen, onTooltip, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }, interfaceC3901q, 54), pVar, pVar2, aVar, aVar2, offlineScreenType, interfaceC3901q, 6, 0);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1488649065);
                rVar.f(KVTooltipScreen, onTooltip, interfaceC3901q, Integer.valueOf(i12 & R.styleable.AppCompatTheme_windowNoTitle));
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
    public static final j0 t(r rVar, x xVar, l lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1918198520, i11, -1, "nl.kruidvat.customer.app.ui.common.KVScaffold.<anonymous>.<anonymous>.<anonymous>.<anonymous> (KVScaffold.kt:95)");
            }
            rVar.f(xVar, lVar, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(o4.m mVar, p pVar, p pVar2, p pVar3, p pVar4, int i11, long j11, long j12, o4 o4Var, boolean z11, boolean z12, boolean z13, z30.a aVar, p pVar5, p pVar6, OfflineScreenType offlineScreenType, z30.a aVar2, z30.a aVar3, q qVar, r rVar, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        k(mVar, pVar, pVar2, pVar3, pVar4, i11, j11, j12, o4Var, z11, z12, z13, aVar, pVar5, pVar6, offlineScreenType, aVar2, aVar3, qVar, rVar, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), i14);
        return j0.f45804a;
    }
}
