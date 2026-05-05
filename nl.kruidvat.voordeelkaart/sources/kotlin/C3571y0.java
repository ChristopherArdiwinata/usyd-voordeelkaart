package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import v4.e4;
import v4.r1;
import v4.t1;
import y3.p;

/* JADX INFO: renamed from: v3.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Card.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u00020\u000e*\u00020\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lv3/y0;", "", "<init>", "()V", "Ll6/i;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Lv3/z0;", "c", "(FFFFFFLz3/q;II)Lv3/z0;", "Lv3/x0;", "a", "(Lz3/q;I)Lv3/x0;", "Lv4/r1;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "b", "(JJJJLz3/q;II)Lv3/x0;", "Lv4/e4;", "e", "(Lz3/q;I)Lv4/e4;", "shape", "Lv3/c1;", "d", "(Lv3/c1;)Lv3/x0;", "defaultCardColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3571y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3571y0 f79730a = new C3571y0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f79731b = 0;

    private C3571y0() {
    }

    public final C3557x0 a(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1876034303, i11, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:472)");
        }
        C3557x0 c3557x0D = d(C3294f3.f77854a.a(interfaceC3901q, 6));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3557x0D;
    }

    public final C3557x0 b(long j11, long j12, long j13, long j14, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        long j15;
        long jN;
        long jH = (i12 & 1) != 0 ? r1.INSTANCE.h() : j11;
        long jG = (i12 & 2) != 0 ? C3292f1.g(jH, interfaceC3901q, i11 & 14) : j12;
        long jH2 = (i12 & 4) != 0 ? r1.INSTANCE.h() : j13;
        if ((i12 & 8) != 0) {
            long j16 = jG;
            jN = r1.n(j16, 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            j15 = j16;
        } else {
            j15 = jG;
            jN = j14;
        }
        if (C3804c0.m()) {
            C3804c0.q(-1589582123, i11, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:490)");
        }
        C3557x0 c3557x0C = d(C3294f3.f77854a.a(interfaceC3901q, 6)).c(jH, j15, jH2, jN);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3557x0C;
    }

    public final C3585z0 c(float f11, float f12, float f13, float f14, float f15, float f16, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            f11 = p.f89326a.b();
        }
        if ((i12 & 2) != 0) {
            f12 = p.f89326a.j();
        }
        if ((i12 & 4) != 0) {
            f13 = p.f89326a.h();
        }
        if ((i12 & 8) != 0) {
            f14 = p.f89326a.i();
        }
        if ((i12 & 16) != 0) {
            f15 = p.f89326a.g();
        }
        float f17 = f15;
        if ((i12 & 32) != 0) {
            f16 = p.f89326a.e();
        }
        if (C3804c0.m()) {
            C3804c0.q(-574898487, i11, -1, "androidx.compose.material3.CardDefaults.cardElevation (Card.kt:400)");
        }
        float f18 = f16;
        float f19 = f13;
        float f21 = f11;
        C3585z0 c3585z0 = new C3585z0(f21, f12, f19, f14, f17, f18, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3585z0;
    }

    public final C3557x0 d(ColorScheme colorScheme) {
        C3557x0 defaultCardColorsCached = colorScheme.getDefaultCardColorsCached();
        if (defaultCardColorsCached != null) {
            return defaultCardColorsCached;
        }
        p pVar = p.f89326a;
        C3557x0 c3557x0 = new C3557x0(C3292f1.h(colorScheme, pVar.a()), C3292f1.f(colorScheme, C3292f1.h(colorScheme, pVar.a())), t1.g(r1.n(C3292f1.h(colorScheme, pVar.d()), pVar.f(), 0.0f, 0.0f, 0.0f, 14, null), C3292f1.h(colorScheme, pVar.a())), r1.n(C3292f1.f(colorScheme, C3292f1.h(colorScheme, pVar.a())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.i0(c3557x0);
        return c3557x0;
    }

    public final e4 e(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1266660211, i11, -1, "androidx.compose.material3.CardDefaults.<get-shape> (Card.kt:370)");
        }
        e4 e4VarG = C3328h7.g(p.f89326a.c(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return e4VarG;
    }
}
