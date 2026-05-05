package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import v4.r1;
import v4.t1;

/* JADX INFO: renamed from: p3.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Snackbar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lp3/y3;", "", "<init>", "()V", "Lv4/r1;", "a", "(Lz3/q;I)J", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "b", "primaryActionColor", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2793y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2793y3 f60794a = new C2793y3();

    private C2793y3() {
    }

    public final long a(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1630911716, i11, -1, "androidx.compose.material.SnackbarDefaults.<get-backgroundColor> (Snackbar.kt:201)");
        }
        C2762t2 c2762t2 = C2762t2.f60738a;
        long jG = t1.g(r1.n(c2762t2.a(interfaceC3901q, 6).g(), 0.8f, 0.0f, 0.0f, 0.0f, 14, null), c2762t2.a(interfaceC3901q, 6).l());
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jG;
    }

    public final long b(InterfaceC3901q interfaceC3901q, int i11) {
        long jI;
        if (C3804c0.m()) {
            C3804c0.q(-810329402, i11, -1, "androidx.compose.material.SnackbarDefaults.<get-primaryActionColor> (Snackbar.kt:221)");
        }
        Colors colorsA = C2762t2.f60738a.a(interfaceC3901q, 6);
        if (colorsA.m()) {
            jI = t1.g(r1.n(colorsA.l(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), colorsA.h());
        } else {
            jI = colorsA.i();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jI;
    }
}
