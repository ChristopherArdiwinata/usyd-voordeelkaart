package k00;

import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l00.a;
import l6.e;
import l6.i;
import l6.w;
import l6.x;

/* JADX INFO: compiled from: FontScaleExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u0005*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\u000b\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000f\u001a\u00020\u000e*\u00020\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0011\u001a\u00020\u000e*\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u001a\u001a\u00020\u0005*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0015\u0010\u001a\u001a\u00020\u0005*\u00020\u00018G¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0015\u0010\u001f\u001a\u00020\u000e*\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\"²\u0006\u000e\u0010 \u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u00020\u00018\nX\u008a\u0084\u0002"}, d2 = {"", "", "scaleFactor", "Ll00/a;", "limit", "Ll6/i;", "d", "(IFLl00/a;Lz3/q;II)F", "c", "(FFLl00/a;Lz3/q;II)F", "fontScale", "a", "(FFF)F", "maxScale", "Ll6/w;", "e", "(FLjava/lang/Float;Lz3/q;II)J", "b", "(FFLjava/lang/Float;)J", "", "j", "(Lz3/q;I)Z", "i", "(JF)J", "g", "(ILz3/q;I)F", "adp", "f", "(FLz3/q;I)F", "h", "(JLz3/q;I)J", "ignoreFontScale", "isPressed", "scale", "accessibility_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final float a(float f11, float f12, float f13) {
        if (f12 > 1.0f) {
            f12 = ((f12 - 1.0f) * f13) + 1.0f;
        }
        return i.j(i.j(f11) * f12);
    }

    public static final long b(float f11, float f12, Float f13) {
        return x.f((f11 / f12) * (f13 != null ? Math.min(f12, f13.floatValue()) : f12));
    }

    public static final float c(float f11, float f12, l00.a aVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        interfaceC3901q.Y(-327383352);
        if ((i12 & 1) != 0) {
            f12 = 1.0f;
        }
        if ((i12 & 2) != 0) {
            aVar = a.b.f45672a;
        }
        if (C3804c0.m()) {
            C3804c0.q(-327383352, i11, -1, "com.ovolab.common.accessibility.ext.adp (FontScaleExt.kt:52)");
        }
        float fA = aVar.a(a(f11, ((e) interfaceC3901q.Q(c1.h())).getFontScale(), f12), interfaceC3901q, (i11 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return fA;
    }

    public static final float d(int i11, float f11, l00.a aVar, InterfaceC3901q interfaceC3901q, int i12, int i13) {
        interfaceC3901q.Y(1583729045);
        if ((i13 & 1) != 0) {
            f11 = 1.0f;
        }
        float f12 = f11;
        if ((i13 & 2) != 0) {
            aVar = a.b.f45672a;
        }
        l00.a aVar2 = aVar;
        if (C3804c0.m()) {
            C3804c0.q(1583729045, i12, -1, "com.ovolab.common.accessibility.ext.adp (FontScaleExt.kt:46)");
        }
        float fC = c(i11, f12, aVar2, interfaceC3901q, i12 & 1008, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return fC;
    }

    public static final long e(float f11, Float f12, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        interfaceC3901q.Y(1817278909);
        if ((i12 & 1) != 0) {
            f12 = null;
        }
        if (C3804c0.m()) {
            C3804c0.q(1817278909, i11, -1, "com.ovolab.common.accessibility.ext.asp (FontScaleExt.kt:86)");
        }
        long jB = b(f11, ((e) interfaceC3901q.Q(c1.h())).getFontScale(), f12);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return jB;
    }

    public static final float f(float f11, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(1768584589);
        if (C3804c0.m()) {
            C3804c0.q(1768584589, i11, -1, "com.ovolab.common.accessibility.ext.<get-adp> (FontScaleExt.kt:32)");
        }
        float fC = c(f11, 0.0f, null, interfaceC3901q, i11 & 14, 3);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return fC;
    }

    public static final float g(int i11, InterfaceC3901q interfaceC3901q, int i12) {
        interfaceC3901q.Y(1224545818);
        if (C3804c0.m()) {
            C3804c0.q(1224545818, i12, -1, "com.ovolab.common.accessibility.ext.<get-adp> (FontScaleExt.kt:28)");
        }
        float fC = c(i11, 0.0f, null, interfaceC3901q, 0, 3);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return fC;
    }

    public static final long h(long j11, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(1834196919);
        if (C3804c0.m()) {
            C3804c0.q(1834196919, i11, -1, "com.ovolab.common.accessibility.ext.<get-ignoreFontScale> (FontScaleExt.kt:111)");
        }
        long jI = i(j11, ((e) interfaceC3901q.Q(c1.h())).getFontScale());
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return jI;
    }

    public static final long i(long j11, float f11) {
        x.b(j11);
        return x.i(w.f(j11), w.h(j11) / f11);
    }

    public static final boolean j(InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-304970849);
        if (C3804c0.m()) {
            C3804c0.q(-304970849, i11, -1, "com.ovolab.common.accessibility.ext.isFontScaled (FontScaleExt.kt:104)");
        }
        boolean z11 = ((e) interfaceC3901q.Q(c1.h())).getFontScale() > 1.0f;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return z11;
    }
}
