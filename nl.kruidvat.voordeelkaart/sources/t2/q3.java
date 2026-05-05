package t2;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import o4.e;
import t2.j;

/* JADX INFO: compiled from: Row.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\" \u0010\u0016\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lt2/j$e;", "horizontalArrangement", "Lo4/e$c;", "verticalAlignment", "Ll5/v0;", "b", "(Lt2/j$e;Lo4/e$c;Lz3/q;I)Ll5/v0;", "", "isPrioritizing", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "Ll6/c;", "a", "(ZIIII)J", "Ll5/v0;", "getDefaultRowMeasurePolicy", "()Ll5/v0;", "getDefaultRowMeasurePolicy$annotations", "()V", "DefaultRowMeasurePolicy", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final InterfaceC2455v0 f70738a = new RowMeasurePolicy(j.f70622a.j(), o4.e.INSTANCE.l());

    public static final long a(boolean z11, int i11, int i12, int i13, int i14) {
        return !z11 ? l6.d.a(i11, i13, i12, i14) : l6.c.INSTANCE.b(i11, i13, i12, i14);
    }

    public static final InterfaceC2455v0 b(j.e eVar, e.c cVar, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC2455v0 interfaceC2455v0;
        if (C3804c0.m()) {
            C3804c0.q(-837807694, i11, -1, "androidx.compose.foundation.layout.rowMeasurePolicy (Row.kt:118)");
        }
        if (kotlin.jvm.internal.s.e(eVar, j.f70622a.j()) && kotlin.jvm.internal.s.e(cVar, o4.e.INSTANCE.l())) {
            interfaceC3901q.Y(-1073830487);
            interfaceC3901q.R();
            interfaceC2455v0 = f70738a;
        } else {
            interfaceC3901q.Y(-1073779616);
            boolean z11 = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(eVar)) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.X(cVar)) || (i11 & 48) == 32);
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new RowMeasurePolicy(eVar, cVar);
                interfaceC3901q.w(objE);
            }
            interfaceC2455v0 = (RowMeasurePolicy) objE;
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC2455v0;
    }
}
