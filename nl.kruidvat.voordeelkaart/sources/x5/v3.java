package x5;

import b6.m;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextMeasurerHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"", "cacheSize", "Lx5/u3;", "a", "(ILz3/q;II)Lx5/u3;", "I", "DefaultCacheSize", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f86008a = 8;

    public static final u3 a(int i11, InterfaceC3901q interfaceC3901q, int i12, int i13) {
        boolean z11 = true;
        if ((i13 & 1) != 0) {
            i11 = f86008a;
        }
        if (C3804c0.m()) {
            C3804c0.q(1538166871, i12, -1, "androidx.compose.ui.text.rememberTextMeasurer (TextMeasurerHelper.kt:41)");
        }
        m.b bVar = (m.b) interfaceC3901q.Q(androidx.compose.ui.platform.c1.j());
        l6.e eVar = (l6.e) interfaceC3901q.Q(androidx.compose.ui.platform.c1.h());
        l6.u uVar = (l6.u) interfaceC3901q.Q(androidx.compose.ui.platform.c1.n());
        boolean zX = interfaceC3901q.X(bVar) | interfaceC3901q.X(eVar) | interfaceC3901q.d(uVar.ordinal());
        if ((((i12 & 14) ^ 6) <= 4 || !interfaceC3901q.d(i11)) && (i12 & 6) != 4) {
            z11 = false;
        }
        boolean z12 = zX | z11;
        Object objE = interfaceC3901q.E();
        if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new u3(bVar, eVar, uVar, i11);
            interfaceC3901q.w(objE);
        }
        u3 u3Var = (u3) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return u3Var;
    }
}
