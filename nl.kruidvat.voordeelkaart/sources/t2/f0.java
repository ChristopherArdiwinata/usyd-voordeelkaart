package t2;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import o4.e;
import t2.j;

/* JADX INFO: compiled from: Column.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\" \u0010\u0016\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lt2/j$m;", "verticalArrangement", "Lo4/e$b;", "horizontalAlignment", "Ll5/v0;", "a", "(Lt2/j$m;Lo4/e$b;Lz3/q;I)Ll5/v0;", "", "isPrioritizing", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "Ll6/c;", "b", "(ZIIII)J", "Ll5/v0;", "getDefaultColumnMeasurePolicy", "()Ll5/v0;", "getDefaultColumnMeasurePolicy$annotations", "()V", "DefaultColumnMeasurePolicy", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final InterfaceC2455v0 f70557a = new ColumnMeasurePolicy(j.f70622a.k(), o4.e.INSTANCE.k());

    public static final InterfaceC2455v0 a(j.m mVar, e.b bVar, InterfaceC3901q interfaceC3901q, int i11) {
        InterfaceC2455v0 interfaceC2455v0;
        if (C3804c0.m()) {
            C3804c0.q(1089876336, i11, -1, "androidx.compose.foundation.layout.columnMeasurePolicy (Column.kt:108)");
        }
        if (kotlin.jvm.internal.s.e(mVar, j.f70622a.k()) && kotlin.jvm.internal.s.e(bVar, o4.e.INSTANCE.k())) {
            interfaceC3901q.Y(-1446604504);
            interfaceC3901q.R();
            interfaceC2455v0 = f70557a;
        } else {
            interfaceC3901q.Y(-1446550657);
            boolean z11 = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(mVar)) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.X(bVar)) || (i11 & 48) == 32);
            Object objE = interfaceC3901q.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new ColumnMeasurePolicy(mVar, bVar);
                interfaceC3901q.w(objE);
            }
            interfaceC2455v0 = (ColumnMeasurePolicy) objE;
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC2455v0;
    }

    public static final long b(boolean z11, int i11, int i12, int i13, int i14) {
        return !z11 ? l6.d.a(i12, i14, i11, i13) : l6.c.INSTANCE.a(i12, i14, i11, i13);
    }
}
