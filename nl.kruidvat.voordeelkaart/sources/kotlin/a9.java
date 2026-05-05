package kotlin;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.window.n;
import b6.FontWeight;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ee0.l0;
import f70.g1;
import f70.k;
import f70.o0;
import kotlin.C3381l0;
import kotlin.C3423nc;
import kotlin.C3493s7;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.EnumC3523u7;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.i;
import l6.x;
import n2.f0;
import n2.j;
import n5.g;
import nl.kruidvat.customer.utils.g0;
import o4.e;
import o4.m;
import q30.b;
import t2.a4;
import t2.e3;
import t2.i0;
import t2.o4;
import t2.q3;
import t2.r4;
import t2.s2;
import t2.t3;
import t2.u3;
import t2.x3;
import t2.y;
import t2.z4;
import u5.w;
import v4.e4;
import v4.r1;
import x5.TextStyle;
import z30.l;
import z30.p;
import z30.q;
import z30.r;
import z4.c;

/* JADX INFO: compiled from: KVModalBottomSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u00ad\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\n2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001e2 \u0010\"\u001a\u001c\u0012\u0004\u0012\u00020\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0!H\u0007¢\u0006\u0004\b#\u0010$¨\u0006&²\u0006\u000e\u0010%\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "Lv3/s7;", "sheetState", "Lz4/c;", "closeIcon", "backIcon", "Lv4/r1;", "containerColor", "topRowBackground", "Lkotlin/Function0;", "Ll30/j0;", "dragHandle", "", "errorText", "iconTint", "Ll6/i;", "iconBottomPadding", "", "isCancellable", "iconTopPadding", "isFullScreen", OTUXParamsKeys.OT_UX_TITLE, "onBack", "onDismiss", "Lv4/e4;", "shape", "decoration", "Lf70/g1;", "customDismissAction", "Lkotlin/Function1;", "Lt2/x;", "overlayToasts", "Lkotlin/Function2;", "content", "p", "(Lo4/m;Lv3/s7;Lz4/c;Lz4/c;JJLz30/p;Ljava/lang/String;JFZFZLjava/lang/String;Lz30/a;Lz30/a;Lv4/e4;Lz4/c;Lz30/a;Lz30/q;Lz30/r;Lz3/q;IIII)V", "showErrorToast", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a9 {

    /* JADX INFO: compiled from: KVModalBottomSheet.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVModalBottomSheetKt$KVModalBottomSheet$dismissAction$1$1$1", f = "KVModalBottomSheet.kt", l = {R.styleable.AppCompatTheme_windowFixedHeightMajor}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f71492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3493s7 f71493b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C3493s7 c3493s7, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f71493b = c3493s7;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f71493b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f71492a;
            if (i11 == 0) {
                v.b(obj);
                C3493s7 c3493s7 = this.f71493b;
                this.f71492a = 1;
                if (c3493s7.o(this) == objF) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(o4.m mVar, C3493s7 c3493s7, c cVar, c cVar2, long j11, long j12, p pVar, String str, long j13, float f11, boolean z11, float f12, boolean z12, String str2, z30.a aVar, z30.a aVar2, e4 e4Var, c cVar3, z30.a aVar3, q qVar, r rVar, int i11, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        p(mVar, c3493s7, cVar, cVar2, j11, j12, pVar, str, j13, f11, z11, f12, z12, str2, aVar, aVar2, e4Var, cVar3, aVar3, qVar, rVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), C3905q3.a(i13), i14);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B() {
        return j0.f45804a;
    }

    private static final boolean C(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void D(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(String str, InterfaceC3848i2 interfaceC3848i2) {
        if (str != null) {
            D(interfaceC3848i2, true);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g1 F(o0 o0Var, final C3493s7 c3493s7, final z30.a aVar) {
        return k.d(o0Var, null, null, new a(c3493s7, null), 3, null).W0(new l() { // from class: tb0.m8
            @Override // z30.l
            public final Object invoke(Object obj) {
                return a9.G(c3493s7, aVar, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(C3493s7 c3493s7, z30.a aVar, Throwable th2) {
        if (!c3493s7.p()) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0251 A[PHI: r26
      0x0251: PHI (r26v21 int) = (r26v6 int), (r26v12 int), (r26v13 int) binds: [B:188:0x024f, B:198:0x026c, B:197:0x0269] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:392:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(o4.m r41, kotlin.C3493s7 r42, z4.c r43, z4.c r44, long r45, long r47, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r49, java.lang.String r50, long r51, float r53, boolean r54, float r55, boolean r56, java.lang.String r57, z30.a<l30.j0> r58, z30.a<l30.j0> r59, v4.e4 r60, z4.c r61, z30.a<? extends f70.g1> r62, z30.q<? super t2.x, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r63, final z30.r<? super o4.m, ? super z30.a<? extends f70.g1>, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r64, kotlin.InterfaceC3901q r65, final int r66, final int r67, final int r68, final int r69) {
        /*
            Method dump skipped, instruction units count: 1696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.a9.p(o4.m, v3.s7, z4.c, z4.c, long, long, z30.p, java.lang.String, long, float, boolean, float, boolean, java.lang.String, z30.a, z30.a, v4.e4, z4.c, z30.a, z30.q, z30.r, z3.q, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(EnumC3523u7 it) {
        s.i(it, "it");
        return it != EnumC3523u7.PartiallyExpanded;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(long j11, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(457415896, i11, -1, "nl.kruidvat.customer.app.ui.common.KVModalBottomSheet.<anonymous> (KVModalBottomSheet.kt:88)");
            }
            C3175v4.b(j11, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4 s(InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(202629368);
        if (C3804c0.m()) {
            C3804c0.q(202629368, i11, -1, "nl.kruidvat.customer.app.ui.common.KVModalBottomSheet.<anonymous> (KVModalBottomSheet.kt:133)");
        }
        o4 o4VarM = C3381l0.f78528a.m(interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return o4VarM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    public static final j0 t(r rVar, final z30.a aVar, long j11, boolean z11, float f11, float f12, String str, z30.a aVar2, String str2, c cVar, long j12, c cVar2, boolean z12, c cVar3, r2.m mVar, final InterfaceC3848i2 interfaceC3848i2, i0 ModalBottomSheet, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        y yVar;
        float f13;
        u3 u3Var;
        m.Companion companion;
        ?? r02;
        j0 j0Var;
        m.Companion companion2;
        float f14;
        Object obj;
        int i13;
        float fJ;
        InterfaceC3901q interfaceC3901q2 = interfaceC3901q;
        s.i(ModalBottomSheet, "$this$ModalBottomSheet");
        if ((i11 & 6) == 0) {
            i12 = i11 | (interfaceC3901q2.X(ModalBottomSheet) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q2.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1647995436, i12, -1, "nl.kruidvat.customer.app.ui.common.KVModalBottomSheet.<anonymous> (KVModalBottomSheet.kt:146)");
            }
            m.Companion companion3 = o4.m.INSTANCE;
            o4.m mVarH = x3.h(companion3, 0.0f, 1, null);
            e.Companion companion4 = e.INSTANCE;
            o4.m mVarC = ModalBottomSheet.c(mVarH, companion4.g());
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(companion4.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q2.t();
            o4.m mVarE = o4.k.e(interfaceC3901q2, mVarC);
            g.Companion companion5 = g.INSTANCE;
            z30.a<g> aVarB = companion5.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion5.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion5.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion5.c());
            C3970z5.g(interfaceC3901qC, companion5.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion5.e());
            y yVar2 = y.f70889a;
            float f15 = 16;
            o4.m mVarR = e3.r(e3.p(j.d(companion3, j11, null, 2, null), i.j(f15), 0.0f, 2, null), 0.0f, z11 ? i.j(36) : f11, 0.0f, f12, 5, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(t2.j.f70622a.j(), companion4.l(), interfaceC3901q2, 0);
            int iHashCode2 = Long.hashCode(C3873m.b(interfaceC3901q2, 0));
            InterfaceC3888o0 interfaceC3888o0T2 = interfaceC3901q2.t();
            o4.m mVarE2 = o4.k.e(interfaceC3901q2, mVarR);
            z30.a<g> aVarB2 = companion5.b();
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
            C3970z5.i(interfaceC3901qC2, interfaceC2455v0B, companion5.d());
            C3970z5.i(interfaceC3901qC2, interfaceC3888o0T2, companion5.f());
            C3970z5.d(interfaceC3901qC2, Integer.valueOf(iHashCode2), companion5.c());
            C3970z5.g(interfaceC3901qC2, companion5.a());
            C3970z5.i(interfaceC3901qC2, mVarE2, companion5.e());
            u3 u3Var2 = u3.f70811a;
            if (aVar2 == null) {
                interfaceC3901q2.Y(-1576396724);
                interfaceC3901q2.R();
                yVar = yVar2;
            } else {
                interfaceC3901q2.Y(-1576396723);
                yVar = yVar2;
                C3559x2.e(cVar, s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_button_navigate_back, interfaceC3901q2, 6), l0.l(x3.r(companion3, k00.a.g(24, interfaceC3901q2, 6)), aVar2), j12, interfaceC3901q2, c.f91912g, 0);
                j0 j0Var2 = j0.f45804a;
                interfaceC3901q2.R();
            }
            if (str2 == null) {
                interfaceC3901q2.Y(-1575965948);
                interfaceC3901q2.R();
                r02 = 0;
                u3Var = u3Var2;
                companion = companion3;
                f13 = f15;
                j0Var = null;
            } else {
                interfaceC3901q2.Y(-1575965947);
                long jG = x.g(16);
                long jG2 = x.g(24);
                TextStyle textStyle = new TextStyle(ce0.a.u0(), jG, new FontWeight(700), null, null, ce0.c.b(), null, x.e(0.32d), null, null, null, 0L, null, null, null, i6.j.INSTANCE.a(), 0, jG2, null, null, null, 0, 0, null, 16613208, null);
                f13 = f15;
                u3Var = u3Var2;
                companion = companion3;
                r02 = 0;
                C3423nc.o(str2, t3.e(u3Var2, companion3, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, interfaceC3901q, 0, 0, 131068);
                interfaceC3901q2 = interfaceC3901q;
                j0 j0Var3 = j0.f45804a;
                interfaceC3901q2.R();
                j0Var = j0.f45804a;
            }
            if (j0Var == null) {
                interfaceC3901q2.Y(226275912);
                m.Companion companion6 = companion;
                companion2 = companion6;
                a4.a(t3.e(u3Var, companion6, 1.0f, false, 2, null), interfaceC3901q2, r02);
                interfaceC3901q2.R();
            } else {
                companion2 = companion;
                interfaceC3901q2.Y(226256878);
                interfaceC3901q2.R();
            }
            InterfaceC2455v0 interfaceC2455v0I2 = t2.s.i(companion4.o(), r02);
            int iHashCode3 = Long.hashCode(C3873m.b(interfaceC3901q2, r02));
            InterfaceC3888o0 interfaceC3888o0T3 = interfaceC3901q2.t();
            o4.m mVarE3 = o4.k.e(interfaceC3901q2, companion2);
            z30.a<g> aVarB3 = companion5.b();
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
            C3970z5.i(interfaceC3901qC3, interfaceC2455v0I2, companion5.d());
            C3970z5.i(interfaceC3901qC3, interfaceC3888o0T3, companion5.f());
            C3970z5.d(interfaceC3901qC3, Integer.valueOf(iHashCode3), companion5.c());
            C3970z5.g(interfaceC3901qC3, companion5.a());
            C3970z5.i(interfaceC3901qC3, mVarE3, companion5.e());
            if (cVar2 == null) {
                interfaceC3901q2.Y(-1103283111);
                interfaceC3901q2.R();
                f14 = 0.0f;
                obj = null;
            } else {
                interfaceC3901q2.Y(-1103283110);
                f14 = 0.0f;
                obj = null;
                C3559x2.e(cVar2, "top decoration", s2.f(x3.h(companion2, 0.0f, 1, null), 0.0f, i.j(-i.j(f13)), 1, null), r1.INSTANCE.h(), interfaceC3901q2, c.f91912g | 3504, 0);
                j0 j0Var4 = j0.f45804a;
                interfaceC3901q2.R();
            }
            if (!z12 || cVar3 == null) {
                i13 = 6;
                interfaceC3901q2.Y(-1110819706);
            } else {
                interfaceC3901q2.Y(-1102789001);
                i13 = 6;
                String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_close, interfaceC3901q2, 6);
                o4.m mVarJ = yVar.j(x3.r(companion2, k00.a.g(24, interfaceC3901q2, 6)), companion4.n());
                boolean zX = interfaceC3901q2.X(aVar);
                Object objE = interfaceC3901q2.E();
                if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.a() { // from class: tb0.n8
                        @Override // z30.a
                        public final Object invoke() {
                            return a9.u(aVar);
                        }
                    };
                    interfaceC3901q2.w(objE);
                }
                o4.m mVarL = f0.l(mVarJ, mVar, null, false, null, null, (z30.a) objE, 28, null);
                Object objE2 = interfaceC3901q2.E();
                if (objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new l() { // from class: tb0.o8
                        @Override // z30.l
                        public final Object invoke(Object obj2) {
                            return a9.v((u5.i0) obj2);
                        }
                    };
                    interfaceC3901q2.w(objE2);
                }
                C3559x2.e(cVar3, strB, w.d(mVarL, r02, (l) objE2, 1, obj), j12, interfaceC3901q2, c.f91912g, 0);
            }
            interfaceC3901q2.R();
            interfaceC3901q2.y();
            interfaceC3901q2.y();
            boolean zC = C(interfaceC3848i2);
            o4.m mVarH2 = x3.h(companion2, f14, 1, obj);
            Object objE3 = interfaceC3901q2.E();
            if (objE3 == InterfaceC3901q.INSTANCE.a()) {
                objE3 = new z30.a() { // from class: tb0.p8
                    @Override // z30.a
                    public final Object invoke() {
                        return a9.w(interfaceC3848i2);
                    }
                };
                interfaceC3901q2.w(objE3);
            }
            int i14 = i13;
            eg.u(mVarH2, str, zC, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (z30.a) objE3, interfaceC3901q, 805306374, 504);
            interfaceC3901q.y();
            float fJ2 = i.j(((Configuration) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.c())).screenHeightDp);
            if (g0.a()) {
                interfaceC3901q.Y(-1119204082);
                interfaceC3901q.R();
                fJ = i.j(64);
            } else {
                interfaceC3901q.Y(-1119205023);
                fJ = r4.g(z4.e(o4.INSTANCE, interfaceC3901q, i14), interfaceC3901q, 0).getTop();
                interfaceC3901q.R();
            }
            rVar.f(x3.k(companion2, 0.0f, i.j(fJ2 - fJ), 1, null), z12 ? aVar : null, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(u5.i0 semantics) {
        s.i(semantics, "$this$semantics");
        u5.g0.p0(semantics, u5.l.INSTANCE.a());
        u5.g0.F0(semantics, -10.0f);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(InterfaceC3848i2 interfaceC3848i2) {
        D(interfaceC3848i2, false);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(q qVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1902768896, i11, -1, "nl.kruidvat.customer.app.ui.common.KVModalBottomSheet.<anonymous> (KVModalBottomSheet.kt:251)");
            }
            ViewParent parent = ((View) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.h())).getParent();
            final n nVar = parent instanceof n ? (n) parent : null;
            boolean zG = interfaceC3901q.G(nVar);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: tb0.q8
                    @Override // z30.a
                    public final Object invoke() {
                        return a9.z(nVar);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3833g1.h((z30.a) objE, interfaceC3901q, 0);
            o4.m mVarF = x3.f(o4.m.INSTANCE, 0.0f, 1, null);
            InterfaceC2455v0 interfaceC2455v0I = t2.s.i(e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarF);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            qVar.invoke(y.f70889a, interfaceC3901q, 6);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(n nVar) {
        Window window;
        Window window2;
        Window window3;
        if (nVar != null && (window3 = nVar.getWindow()) != null) {
            window3.setDimAmount(0.0f);
        }
        if (nVar != null && (window2 = nVar.getWindow()) != null) {
            window2.clearFlags(2);
        }
        if (nVar != null && (window = nVar.getWindow()) != null) {
            window.addFlags(16);
        }
        return j0.f45804a;
    }
}
