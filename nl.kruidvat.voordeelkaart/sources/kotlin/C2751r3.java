package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.AbstractC3870l3;
import kotlin.C2401h2;
import kotlin.C3804c0;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC2413k2;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import l6.c;
import l6.i;
import l6.u;
import o4.m;
import t2.e3;
import t2.h3;
import t2.o4;
import t2.r4;
import t2.s4;
import v4.e4;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: p3.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0081\u0002\u0010&\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020\u001e2\b\b\u0002\u0010\"\u001a\u00020\u001e2\b\b\u0002\u0010#\u001a\u00020\u001e2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\r0\u0010H\u0007¢\u0006\u0004\b&\u0010'\u001aù\u0001\u0010(\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020\u001e2\b\b\u0002\u0010\"\u001a\u00020\u001e2\b\b\u0002\u0010#\u001a\u00020\u001e2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\r0\u0010H\u0007¢\u0006\u0004\b(\u0010)\u001as\u0010.\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\r0\u00102\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b.\u0010/\"\"\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u000101008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0014\u00109\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lp3/s1;", "drawerState", "Lp3/k4;", "snackbarHostState", "Lp3/t3;", m20.a.f49006c, "(Lp3/s1;Lp3/k4;Lz3/q;II)Lp3/t3;", "Lt2/o4;", "contentWindowInsets", "Lo4/m;", "modifier", "scaffoldState", "Lkotlin/Function0;", "Ll30/j0;", "topBar", "bottomBar", "Lkotlin/Function1;", "snackbarHost", "floatingActionButton", "Lp3/b2;", "floatingActionButtonPosition", "", "isFloatingActionButtonDocked", "Lt2/i0;", "drawerContent", "drawerGesturesEnabled", "Lv4/e4;", "drawerShape", "Ll6/i;", "drawerElevation", "Lv4/r1;", "drawerBackgroundColor", "drawerContentColor", "drawerScrimColor", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "contentColor", "Lt2/h3;", "content", "p", "(Lt2/o4;Lo4/m;Lp3/t3;Lz30/p;Lz30/p;Lz30/q;Lz30/p;IZLz30/q;ZLv4/e4;FJJJJJLz30/q;Lz3/q;III)V", "o", "(Lo4/m;Lp3/t3;Lz30/p;Lz30/p;Lz30/q;Lz30/p;IZLz30/q;ZLv4/e4;FJJJJJLz30/q;Lz3/q;III)V", "isFabDocked", "fabPosition", "snackbar", "fab", "q", "(ZILz30/p;Lz30/q;Lz30/p;Lz30/p;Lt2/o4;Lz30/p;Lz3/q;I)V", "Lz3/l3;", "Lp3/a2;", "a", "Lz3/l3;", "getLocalFabPlacement", "()Lz3/l3;", "LocalFabPlacement", "b", "F", "FabSpacing", "material"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2751r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<C2631a2> f60708a = C3881n0.j(new z30.a() { // from class: p3.e3
        @Override // z30.a
        public final Object invoke() {
            return C2751r3.n();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f60709b = i.j(16);

    /* JADX INFO: renamed from: p3.r3$a */
    /* JADX INFO: compiled from: Scaffold.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bR+\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"p3/r3$a", "Lt2/h3;", "Ll6/u;", "layoutDirection", "Ll6/i;", "b", "(Ll6/u;)F", "d", "()F", "c", "a", "<set-?>", "Lz3/i2;", "e", "()Lt2/h3;", "f", "(Lt2/h3;)V", "paddingHolder", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements h3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3848i2 paddingHolder = C3886n5.e(e3.e(i.j(0)), null, 2, null);

        a() {
        }

        @Override // t2.h3
        /* JADX INFO: renamed from: a */
        public float getBottom() {
            return e().getBottom();
        }

        @Override // t2.h3
        public float b(u layoutDirection) {
            return e().b(layoutDirection);
        }

        @Override // t2.h3
        public float c(u layoutDirection) {
            return e().c(layoutDirection);
        }

        @Override // t2.h3
        /* JADX INFO: renamed from: d */
        public float getTop() {
            return e().getTop();
        }

        public final h3 e() {
            return (h3) this.paddingHolder.getValue();
        }

        public final void f(h3 h3Var) {
            this.paddingHolder.setValue(h3Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(q qVar, C2763t3 c2763t3, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(545329543, i11, -1, "androidx.compose.material.Scaffold.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:216)");
            }
            qVar.invoke(c2763t3.getSnackbarHostState(), interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(q qVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1888468172, i11, -1, "androidx.compose.material.Scaffold.<anonymous> (Scaffold.kt:234)");
            }
            qVar.invoke(m.INSTANCE, interfaceC3901q, 54);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(o4 o4Var, m mVar, C2763t3 c2763t3, p pVar, p pVar2, q qVar, p pVar3, int i11, boolean z11, q qVar2, boolean z12, e4 e4Var, float f11, long j11, long j12, long j13, long j14, long j15, q qVar3, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        p(o4Var, mVar, c2763t3, pVar, pVar2, qVar, pVar3, i11, z11, qVar2, z12, e4Var, f11, j11, j12, j13, j14, j15, qVar3, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), i14);
        return j0.f45804a;
    }

    public static final C2763t3 D(C2755s1 c2755s1, C2703k4 c2703k4, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            c2755s1 = C2714m1.K(EnumC2761t1.Closed, null, interfaceC3901q, 6, 2);
        }
        if ((i12 & 2) != 0) {
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new C2703k4();
                interfaceC3901q.w(objE);
            }
            c2703k4 = (C2703k4) objE;
        }
        if (C3804c0.m()) {
            C3804c0.q(1569641925, i11, -1, "androidx.compose.material.rememberScaffoldState (Scaffold.kt:73)");
        }
        Object objE2 = interfaceC3901q.E();
        if (objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new C2763t3(c2755s1, c2703k4);
            interfaceC3901q.w(objE2);
        }
        C2763t3 c2763t3 = (C2763t3) objE2;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c2763t3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2631a2 n() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:289:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void o(o4.m r38, kotlin.C2763t3 r39, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r40, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r41, z30.q<? super kotlin.C2703k4, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r42, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r43, int r44, boolean r45, z30.q<? super t2.i0, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r46, boolean r47, v4.e4 r48, float r49, long r50, long r52, long r54, long r56, long r58, final z30.q<? super t2.h3, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r60, kotlin.InterfaceC3901q r61, final int r62, final int r63, final int r64) {
        /*
            Method dump skipped, instruction units count: 1137
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2751r3.o(o4.m, p3.t3, z30.p, z30.p, z30.q, z30.p, int, boolean, z30.q, boolean, v4.e4, float, long, long, long, long, long, z30.q, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:313:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(final t2.o4 r43, o4.m r44, kotlin.C2763t3 r45, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r46, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r47, z30.q<? super kotlin.C2703k4, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r48, z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r49, int r50, boolean r51, z30.q<? super t2.i0, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r52, boolean r53, v4.e4 r54, float r55, long r56, long r58, long r60, long r62, long r64, final z30.q<? super t2.h3, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r66, kotlin.InterfaceC3901q r67, final int r68, final int r69, final int r70) {
        /*
            Method dump skipped, instruction units count: 1318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2751r3.p(t2.o4, o4.m, p3.t3, z30.p, z30.p, z30.q, z30.p, int, boolean, z30.q, boolean, v4.e4, float, long, long, long, long, long, z30.q, z3.q, int, int, int):void");
    }

    private static final void q(final boolean z11, final int i11, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, final q<? super h3, ? super InterfaceC3901q, ? super Integer, j0> qVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar2, final p<? super InterfaceC3901q, ? super Integer, j0> pVar3, final o4 o4Var, final p<? super InterfaceC3901q, ? super Integer, j0> pVar4, InterfaceC3901q interfaceC3901q, final int i12) {
        int i13;
        q<? super h3, ? super InterfaceC3901q, ? super Integer, j0> qVar2;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar5;
        int i14;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(675142332);
        if ((i12 & 6) == 0) {
            i13 = (interfaceC3901qJ.b(z11) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901qJ.d(i11) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            qVar2 = qVar;
            i13 |= interfaceC3901qJ.G(qVar2) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        } else {
            qVar2 = qVar;
        }
        if ((i12 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(pVar2) ? 16384 : 8192;
        }
        if ((196608 & i12) == 0) {
            pVar5 = pVar3;
            i13 |= interfaceC3901qJ.G(pVar5) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        } else {
            pVar5 = pVar3;
        }
        if ((i12 & 1572864) == 0) {
            i13 |= interfaceC3901qJ.X(o4Var) ? 1048576 : 524288;
        }
        if ((i12 & 12582912) == 0) {
            i13 |= interfaceC3901qJ.G(pVar4) ? 8388608 : 4194304;
        }
        if (interfaceC3901qJ.q((i13 & 4793491) != 4793490, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(675142332, i13, -1, "androidx.compose.material.ScaffoldLayout (Scaffold.kt:377)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new a();
                interfaceC3901qJ.w(objE);
            }
            final a aVar = (a) objE;
            boolean z12 = ((i13 & 7168) == 2048) | ((57344 & i13) == 16384) | ((i13 & 896) == 256) | ((3670016 & i13) == 1048576) | ((458752 & i13) == 131072) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | ((i13 & 14) == 4) | ((29360128 & i13) == 8388608);
            Object objE2 = interfaceC3901qJ.E();
            if (z12 || objE2 == companion.a()) {
                final q<? super h3, ? super InterfaceC3901q, ? super Integer, j0> qVar3 = qVar2;
                final p<? super InterfaceC3901q, ? super Integer, j0> pVar6 = pVar5;
                i14 = 0;
                p pVar7 = new p() { // from class: p3.p3
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return C2751r3.r(pVar, pVar2, pVar6, i11, z11, o4Var, aVar, pVar4, qVar3, (InterfaceC2413k2) obj, (c) obj2);
                    }
                };
                interfaceC3901qJ.w(pVar7);
                objE2 = pVar7;
            } else {
                i14 = 0;
            }
            C2401h2.b(null, (p) objE2, interfaceC3901qJ, i14, 1);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: p3.q3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2751r3.v(z11, i11, pVar, qVar, pVar2, pVar3, o4Var, pVar4, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x028f A[LOOP:3: B:99:0x028d->B:100:0x028f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03a5 A[LOOP:4: B:145:0x03a3->B:146:0x03a5, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.InterfaceC2458w0 r(z30.p r25, z30.p r26, z30.p r27, int r28, boolean r29, t2.o4 r30, final kotlin.C2751r3.a r31, final z30.p r32, final z30.q r33, kotlin.InterfaceC2413k2 r34, l6.c r35) {
        /*
            Method dump skipped, instruction units count: 1014
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2751r3.r(z30.p, z30.p, z30.p, int, boolean, t2.o4, p3.r3$a, z30.p, z30.q, l5.k2, l6.c):l5.w0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(q qVar, a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-574531306, i11, -1, "androidx.compose.material.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:533)");
            }
            qVar.invoke(aVar, interfaceC3901q, 6);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(List list, List list2, List list3, List list4, List list5, int i11, int i12, int i13, Integer num, C2631a2 c2631a2, Integer num2, AbstractC2444s1.a aVar) {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC2444s1.a.C(aVar, (AbstractC2444s1) list.get(i14), 0, i11, 0.0f, 4, null);
        }
        int size2 = list2.size();
        for (int i15 = 0; i15 < size2; i15++) {
            AbstractC2444s1.a.C(aVar, (AbstractC2444s1) list2.get(i15), 0, 0, 0.0f, 4, null);
        }
        int size3 = list3.size();
        for (int i16 = 0; i16 < size3; i16++) {
            AbstractC2444s1.a.C(aVar, (AbstractC2444s1) list3.get(i16), 0, i12 - i13, 0.0f, 4, null);
        }
        int size4 = list4.size();
        for (int i17 = 0; i17 < size4; i17++) {
            AbstractC2444s1.a.C(aVar, (AbstractC2444s1) list4.get(i17), 0, i12 - (num != null ? num.intValue() : 0), 0.0f, 4, null);
        }
        int size5 = list5.size();
        for (int i18 = 0; i18 < size5; i18++) {
            AbstractC2444s1.a.C(aVar, (AbstractC2444s1) list5.get(i18), c2631a2 != null ? c2631a2.getLeft() : 0, i12 - (num2 != null ? num2.intValue() : 0), 0.0f, 4, null);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(C2631a2 c2631a2, p pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-502652347, i11, -1, "androidx.compose.material.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:474)");
            }
            C3881n0.c(f60708a.d(c2631a2), pVar, interfaceC3901q, C3877m3.f91614i);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(boolean z11, int i11, p pVar, q qVar, p pVar2, p pVar3, o4 o4Var, p pVar4, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(z11, i11, pVar, qVar, pVar2, pVar3, o4Var, pVar4, interfaceC3901q, C3905q3.a(i12 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(m mVar, C2763t3 c2763t3, p pVar, p pVar2, q qVar, p pVar3, int i11, boolean z11, q qVar2, boolean z12, e4 e4Var, float f11, long j11, long j12, long j13, long j14, long j15, q qVar3, int i12, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        o(mVar, c2763t3, pVar, pVar2, qVar, pVar3, i11, z11, qVar2, z12, e4Var, f11, j11, j12, j13, j14, j15, qVar3, interfaceC3901q, C3905q3.a(i12 | 1), C3905q3.a(i13), i14);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(final C2786x2 c2786x2, final o4 o4Var, long j11, long j12, final boolean z11, final int i11, final p pVar, final q qVar, final p pVar2, final p pVar3, final q qVar2, final C2763t3 c2763t3, m mVar, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        if ((i12 & 6) == 0) {
            i13 = i12 | (interfaceC3901q.X(mVar) ? 4 : 2);
        } else {
            i13 = i12;
        }
        if (interfaceC3901q.q((i13 & 19) != 18, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1236753028, i13, -1, "androidx.compose.material.Scaffold.<anonymous> (Scaffold.kt:200)");
            }
            boolean zX = interfaceC3901q.X(c2786x2) | interfaceC3901q.X(o4Var);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: p3.m3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C2751r3.y(c2786x2, o4Var, (o4) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C2683h5.f(s4.b(mVar, (l) objE), null, j11, j12, null, 0.0f, h4.m.e(-1761194824, true, new p() { // from class: p3.n3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2751r3.z(z11, i11, pVar, qVar, pVar2, c2786x2, pVar3, qVar2, c2763t3, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 1572864, 50);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(C2786x2 c2786x2, o4 o4Var, o4 o4Var2) {
        c2786x2.f(r4.h(o4Var, o4Var2));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(boolean z11, int i11, p pVar, q qVar, p pVar2, C2786x2 c2786x2, p pVar3, final q qVar2, final C2763t3 c2763t3, InterfaceC3901q interfaceC3901q, int i12) {
        if (interfaceC3901q.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1761194824, i12, -1, "androidx.compose.material.Scaffold.<anonymous>.<anonymous> (Scaffold.kt:210)");
            }
            q(z11, i11, pVar, qVar, h4.m.e(545329543, true, new p() { // from class: p3.o3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2751r3.A(qVar2, c2763t3, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), pVar2, c2786x2, pVar3, interfaceC3901q, 24576);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }
}
