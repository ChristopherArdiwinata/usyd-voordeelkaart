package kotlin;

import b3.a;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import i2.t2;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.i;
import v4.e4;
import v4.r1;

/* JADX INFO: renamed from: p3.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Drawer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0006\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0018\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\f\u0010\u0012¨\u0006\u0019"}, d2 = {"Lp3/v0;", "", "<init>", "()V", "Li2/t2;", "", "b", "Li2/t2;", "getAnimationSpec", "()Li2/t2;", "AnimationSpec", "Ll6/i;", "c", "F", "()F", "Elevation", "Lv4/r1;", "a", "(Lz3/q;I)J", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "Lv4/e4;", "d", "(Lz3/q;I)Lv4/e4;", "shape", "scrimColor", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2772v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2772v0 f60759a = new C2772v0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final t2<Float> AnimationSpec = new t2<>(256, 0, null, 6, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float Elevation = i.j(16);

    private C2772v0() {
    }

    public final long a(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-788676020, i11, -1, "androidx.compose.material.DrawerDefaults.<get-backgroundColor> (Drawer.kt:704)");
        }
        long jL = C2762t2.f60738a.a(interfaceC3901q, 6).l();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jL;
    }

    public final float b() {
        return Elevation;
    }

    public final long c(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(617225966, i11, -1, "androidx.compose.material.DrawerDefaults.<get-scrimColor> (Drawer.kt:715)");
        }
        long jN = r1.n(C2762t2.f60738a.a(interfaceC3901q, 6).g(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jN;
    }

    public final e4 d(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(2041803618, i11, -1, "androidx.compose.material.DrawerDefaults.<get-shape> (Drawer.kt:711)");
        }
        a large = C2762t2.f60738a.b(interfaceC3901q, 6).getLarge();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return large;
    }
}
