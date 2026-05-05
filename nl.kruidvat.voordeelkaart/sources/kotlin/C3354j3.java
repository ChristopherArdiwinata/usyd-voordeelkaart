package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.i;
import t2.e3;
import t2.h3;
import v4.e4;
import v4.r1;
import y3.n;
import y3.s;
import y3.t;

/* JADX INFO: renamed from: v3.j3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Menu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u0013\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\r\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u00020\u0004*\u00020\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u001d¨\u0006\u001f"}, d2 = {"Lv3/j3;", "", "<init>", "()V", "Lv3/k3;", "g", "(Lz3/q;I)Lv3/k3;", "Ll6/i;", "b", "F", "f", "()F", "TonalElevation", "c", "d", "ShadowElevation", "Lt2/h3;", "Lt2/h3;", "()Lt2/h3;", "DropdownMenuItemContentPadding", "Lv4/e4;", "e", "(Lz3/q;I)Lv4/e4;", "shape", "Lv4/r1;", "a", "(Lz3/q;I)J", "containerColor", "Lv3/c1;", "(Lv3/c1;)Lv3/k3;", "defaultMenuItemColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3354j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3354j3 f78319a = new C3354j3();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float TonalElevation = n.f89200a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ShadowElevation = t.f89457a.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final h3 DropdownMenuItemContentPadding = e3.f(C3429o3.f78787c, i.j(0));

    private C3354j3() {
    }

    public final long a(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1787427929, i11, -1, "androidx.compose.material3.MenuDefaults.<get-containerColor> (Menu.kt:193)");
        }
        long j11 = C3292f1.j(t.f89457a.a(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j11;
    }

    public final C3369k3 b(ColorScheme colorScheme) {
        C3369k3 defaultMenuItemColorsCached = colorScheme.getDefaultMenuItemColorsCached();
        if (defaultMenuItemColorsCached != null) {
            return defaultMenuItemColorsCached;
        }
        s sVar = s.f89424a;
        C3369k3 c3369k3 = new C3369k3(C3292f1.h(colorScheme, sVar.g()), C3292f1.h(colorScheme, sVar.h()), C3292f1.h(colorScheme, sVar.j()), r1.n(C3292f1.h(colorScheme, sVar.a()), sVar.b(), 0.0f, 0.0f, 0.0f, 14, null), r1.n(C3292f1.h(colorScheme, sVar.c()), sVar.d(), 0.0f, 0.0f, 0.0f, 14, null), r1.n(C3292f1.h(colorScheme, sVar.e()), sVar.f(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.k0(c3369k3);
        return c3369k3;
    }

    public final h3 c() {
        return DropdownMenuItemContentPadding;
    }

    public final float d() {
        return ShadowElevation;
    }

    public final e4 e(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(218702739, i11, -1, "androidx.compose.material3.MenuDefaults.<get-shape> (Menu.kt:189)");
        }
        e4 e4VarG = C3328h7.g(t.f89457a.c(), interfaceC3901q, 6);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return e4VarG;
    }

    public final float f() {
        return TonalElevation;
    }

    public final C3369k3 g(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1326531516, i11, -1, "androidx.compose.material3.MenuDefaults.itemColors (Menu.kt:199)");
        }
        C3369k3 c3369k3B = b(C3294f3.f77854a.a(interfaceC3901q, 6));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3369k3B;
    }
}
