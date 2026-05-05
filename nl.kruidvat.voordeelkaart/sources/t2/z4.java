package t2;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import t2.o4;

/* JADX INFO: compiled from: WindowInsets.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0015\u0010\u000e\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0015\u0010\u0010\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r\"\u0015\u0010\u0012\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r\"\u0015\u0010\u0014\u001a\u00020\u000b*\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\r¨\u0006\u0015"}, d2 = {"Le7/d;", "Lt2/b2;", "f", "(Le7/d;)Lt2/b2;", "insets", "", "name", "Lt2/l4;", "a", "(Le7/d;Ljava/lang/String;)Lt2/l4;", "Lt2/o4$a;", "Lt2/o4;", "b", "(Lt2/o4$a;Lz3/q;I)Lt2/o4;", "displayCutout", "c", "navigationBars", "e", "systemBars", "d", "safeDrawing", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z4 {
    public static final l4 a(e7.d dVar, String str) {
        return new l4(f(dVar), str);
    }

    public static final o4 b(o4.Companion companion, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1324817724, i11, -1, "androidx.compose.foundation.layout.<get-displayCutout> (WindowInsets.android.kt:148)");
        }
        f fVarD = q4.INSTANCE.d(interfaceC3901q, 6).getDisplayCutout();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return fVarD;
    }

    public static final o4 c(o4.Companion companion, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1596175702, i11, -1, "androidx.compose.foundation.layout.<get-navigationBars> (WindowInsets.android.kt:176)");
        }
        f fVarF = q4.INSTANCE.d(interfaceC3901q, 6).getNavigationBars();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return fVarF;
    }

    public static final o4 d(o4.Companion companion, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-49441252, i11, -1, "androidx.compose.foundation.layout.<get-safeDrawing> (WindowInsets.android.kt:211)");
        }
        o4 o4VarG = q4.INSTANCE.d(interfaceC3901q, 6).getSafeDrawing();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return o4VarG;
    }

    public static final o4 e(o4.Companion companion, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-282936756, i11, -1, "androidx.compose.foundation.layout.<get-systemBars> (WindowInsets.android.kt:184)");
        }
        f fVarI = q4.INSTANCE.d(interfaceC3901q, 6).getSystemBars();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return fVarI;
    }

    public static final InsetsValues f(e7.d dVar) {
        return new InsetsValues(dVar.f25006a, dVar.f25007b, dVar.f25008c, dVar.f25009d);
    }
}
