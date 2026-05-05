package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import v4.r1;
import y3.b0;

/* JADX INFO: renamed from: v3.m6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0011\u001a\u00020\u0004*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lv3/m6;", "", "<init>", "()V", "Lv3/l6;", "a", "(Lz3/q;I)Lv3/l6;", "Lv4/r1;", "selectedColor", "unselectedColor", "disabledSelectedColor", "disabledUnselectedColor", "b", "(JJJJLz3/q;II)Lv3/l6;", "Lv3/c1;", "c", "(Lv3/c1;)Lv3/l6;", "defaultRadioButtonColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3402m6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3402m6 f78674a = new C3402m6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f78675b = 0;

    private C3402m6() {
    }

    public final C3387l6 a(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1191566130, i11, -1, "androidx.compose.material3.RadioButtonDefaults.colors (RadioButton.kt:135)");
        }
        C3387l6 c3387l6C = c(C3294f3.f77854a.a(interfaceC3901q, 6));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3387l6C;
    }

    public final C3387l6 b(long j11, long j12, long j13, long j14, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            j11 = r1.INSTANCE.h();
        }
        if ((i12 & 2) != 0) {
            j12 = r1.INSTANCE.h();
        }
        if ((i12 & 4) != 0) {
            j13 = r1.INSTANCE.h();
        }
        if ((i12 & 8) != 0) {
            j14 = r1.INSTANCE.h();
        }
        if (C3804c0.m()) {
            C3804c0.q(-351083046, i11, -1, "androidx.compose.material3.RadioButtonDefaults.colors (RadioButton.kt:155)");
        }
        long j15 = j11;
        C3387l6 c3387l6A = c(C3294f3.f77854a.a(interfaceC3901q, 6)).a(j15, j12, j13, j14);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3387l6A;
    }

    public final C3387l6 c(ColorScheme colorScheme) {
        C3387l6 defaultRadioButtonColorsCached = colorScheme.getDefaultRadioButtonColorsCached();
        if (defaultRadioButtonColorsCached != null) {
            return defaultRadioButtonColorsCached;
        }
        b0 b0Var = b0.f88894a;
        C3387l6 c3387l6 = new C3387l6(C3292f1.h(colorScheme, b0Var.d()), C3292f1.h(colorScheme, b0Var.f()), r1.n(C3292f1.h(colorScheme, b0Var.a()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r1.n(C3292f1.h(colorScheme, b0Var.b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.m0(c3387l6);
        return c3387l6;
    }
}
