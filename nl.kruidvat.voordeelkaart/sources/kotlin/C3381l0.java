package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import l6.i;
import o4.m;
import t2.o4;
import t2.r4;
import t2.s;
import t2.x3;
import t2.y4;
import t2.z4;
import u5.i0;
import v4.e4;
import v4.r1;
import y3.c0;
import y3.g0;
import z30.p;

/* JADX INFO: renamed from: v3.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SheetDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u001a\u0010\u001c\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u001f\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\"\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010#R\u0011\u0010&\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b%\u0010#R\u0011\u0010*\u001a\u00020'8G¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lv3/l0;", "", "<init>", "()V", "Lo4/m;", "modifier", "Ll6/i;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Lv4/e4;", "shape", "Lv4/r1;", "color", "Ll30/j0;", "c", "(Lo4/m;FFLv4/e4;JLz3/q;II)V", "b", "F", "g", "()F", "Elevation", "getSheetPeekHeight-D9Ej5fM", "SheetPeekHeight", "d", "k", "SheetMaxWidth", "e", "i", "PositionalThreshold", "f", "l", "VelocityThreshold", "h", "(Lz3/q;I)Lv4/e4;", "ExpandedShape", "(Lz3/q;I)J", "ContainerColor", "j", "ScrimColor", "Lt2/o4;", "m", "(Lz3/q;I)Lt2/o4;", "windowInsets", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3381l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float SheetPeekHeight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float PositionalThreshold;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3381l0 f78528a = new C3381l0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float Elevation = g0.f89006a.f();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float SheetMaxWidth = i.j(640);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float VelocityThreshold = i.j(R.styleable.AppCompatTheme_windowMinWidthMinor);

    /* JADX INFO: renamed from: v3.l0$a */
    /* JADX INFO: compiled from: SheetDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f78534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f78535b;

        a(float f11, float f12) {
            this.f78534a = f11;
            this.f78535b = f12;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1039573072, i11, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:425)");
            }
            s.b(x3.t(m.INSTANCE, this.f78534a, this.f78535b), interfaceC3901q, 0);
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

    static {
        float f11 = 56;
        SheetPeekHeight = i.j(f11);
        PositionalThreshold = i.j(f11);
    }

    private C3381l0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(String str, i0 i0Var) {
        u5.g0.b0(i0Var, str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(C3381l0 c3381l0, m mVar, float f11, float f12, e4 e4Var, long j11, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c3381l0.c(mVar, f11, f12, e4Var, j11, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(o4.m r23, float r24, float r25, v4.e4 r26, long r27, kotlin.InterfaceC3901q r29, final int r30, final int r31) {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3381l0.c(o4.m, float, float, v4.e4, long, z3.q, int, int):void");
    }

    public final long f(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(433375448, i11, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ContainerColor> (SheetDefaults.kt:383)");
        }
        long j11 = C3292f1.j(g0.f89006a.a(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j11;
    }

    public final float g() {
        return Elevation;
    }

    public final e4 h(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1683783414, i11, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ExpandedShape> (SheetDefaults.kt:379)");
        }
        e4 e4VarG = C3328h7.g(g0.f89006a.b(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return e4VarG;
    }

    public final float i() {
        return PositionalThreshold;
    }

    public final long j(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-2040719176, i11, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ScrimColor> (SheetDefaults.kt:390)");
        }
        long jN = r1.n(C3292f1.j(c0.f88912a.a(), interfaceC3901q, 6), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jN;
    }

    public final float k() {
        return SheetMaxWidth;
    }

    public final float l() {
        return VelocityThreshold;
    }

    public final o4 m(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-511309409, i11, -1, "androidx.compose.material3.BottomSheetDefaults.<get-windowInsets> (SheetDefaults.kt:401)");
        }
        o4 o4VarD = z4.d(o4.INSTANCE, interfaceC3901q, 6);
        y4.Companion companion = y4.INSTANCE;
        o4 o4VarI = r4.i(o4VarD, y4.l(companion.e(), companion.g()));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return o4VarI;
    }
}
