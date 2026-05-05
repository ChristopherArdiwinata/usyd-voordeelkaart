package kotlin;

import androidx.compose.ui.platform.c1;
import androidx.compose.ui.window.u;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.e;
import l6.i;
import l6.j;
import v4.e4;
import y3.y;

/* JADX INFO: renamed from: v3.tc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u001c\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001f\u001a\u00020\u001d8G¢\u0006\u0006\u001a\u0004\b\f\u0010\u001eR\u0011\u0010#\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010$\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\"¨\u0006%"}, d2 = {"Lv3/tc;", "", "<init>", "()V", "Lv3/rc;", "positioning", "Ll6/i;", "spacingBetweenTooltipAndAnchor", "Landroidx/compose/ui/window/u;", "e", "(IFLz3/q;II)Landroidx/compose/ui/window/u;", "Ll6/l;", "b", "J", "getCaretSize-MYxV2XQ", "()J", "caretSize", "c", "F", "d", "()F", "plainTooltipMaxWidth", "getRichTooltipMaxWidth-D9Ej5fM", "richTooltipMaxWidth", "Lv3/y1;", "Lv3/y1;", "getDefaultCaretShape$material3", "()Lv3/y1;", "DefaultCaretShape", "Lv4/e4;", "(Lz3/q;I)Lv4/e4;", "plainTooltipContainerShape", "Lv4/r1;", "a", "(Lz3/q;I)J", "plainTooltipContainerColor", "plainTooltipContentColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3513tc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3513tc f79422a = new C3513tc();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final long caretSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float plainTooltipMaxWidth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float richTooltipMaxWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final C3572y1 DefaultCaretShape;

    static {
        long jA = j.a(i.j(16), i.j(8));
        caretSize = jA;
        plainTooltipMaxWidth = i.j(200);
        richTooltipMaxWidth = i.j(320);
        DefaultCaretShape = new C3572y1(jA, null);
    }

    private C3513tc() {
    }

    public final long a(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(102696215, i11, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerColor> (Tooltip.kt:626)");
        }
        long j11 = C3292f1.j(y.f89562a.a(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j11;
    }

    public final e4 b(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(49570325, i11, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerShape> (Tooltip.kt:622)");
        }
        e4 e4VarG = C3328h7.g(y.f89562a.b(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return e4VarG;
    }

    public final long c(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1982928937, i11, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContentColor> (Tooltip.kt:630)");
        }
        long j11 = C3292f1.j(y.f89562a.c(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j11;
    }

    public final float d() {
        return plainTooltipMaxWidth;
    }

    public final u e(int i11, float f11, InterfaceC3901q interfaceC3901q, int i12, int i13) {
        if ((i13 & 2) != 0) {
            f11 = C3229ad.p();
        }
        if (C3804c0.m()) {
            C3804c0.q(-573803578, i12, -1, "androidx.compose.material3.TooltipDefaults.rememberTooltipPositionProvider (Tooltip.kt:849)");
        }
        int iO0 = ((e) interfaceC3901q.Q(c1.h())).O0(f11);
        boolean zD = ((((i12 & 14) ^ 6) > 4 && interfaceC3901q.d(i11)) || (i12 & 6) == 4) | interfaceC3901q.d(iO0);
        Object objE = interfaceC3901q.E();
        if (zD || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new C3259cd(i11, iO0, null);
            interfaceC3901q.w(objE);
        }
        C3259cd c3259cd = (C3259cd) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3259cd;
    }
}
