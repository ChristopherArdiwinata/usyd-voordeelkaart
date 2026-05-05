package kotlin;

import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import v4.r1;
import v4.t1;

/* JADX INFO: renamed from: p3.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentAlpha.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {"Lp3/h0;", "", "<init>", "()V", "", "highContrastAlpha", "lowContrastAlpha", "a", "(FFLz3/q;I)F", "c", "(Lz3/q;I)F", Constants.HIGH, "b", "disabled", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2678h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2678h0 f60377a = new C2678h0();

    private C2678h0() {
    }

    private final float a(float f11, float f12, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1528360391, i11, -1, "androidx.compose.material.ContentAlpha.contentAlpha (ContentAlpha.kt:77)");
        }
        long value = ((r1) interfaceC3901q.Q(C2699k0.a())).getValue();
        if (!C2762t2.f60738a.a(interfaceC3901q, 6).m() ? t1.i(value) >= 0.5d : t1.i(value) <= 0.5d) {
            f11 = f12;
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return f11;
    }

    public final float b(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(621183615, i11, -1, "androidx.compose.material.ContentAlpha.<get-disabled> (ContentAlpha.kt:60)");
        }
        float fA = a(0.38f, 0.38f, interfaceC3901q, ((i11 << 6) & 896) | 54);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return fA;
    }

    public final float c(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(629162431, i11, -1, "androidx.compose.material.ContentAlpha.<get-high> (ContentAlpha.kt:36)");
        }
        float fA = a(1.0f, 0.87f, interfaceC3901q, ((i11 << 6) & 896) | 54);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return fA;
    }
}
