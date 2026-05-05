package j6;

import com.adyen.threeds2.R;
import h4.m;
import kotlin.C2725n5;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import z30.p;

/* JADX INFO: compiled from: PreviewActivity.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f41408a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p<InterfaceC3901q, Integer, j0> f41409b = m.c(-426398407, false, new p() { // from class: j6.b
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return c.c((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-426398407, i11, -1, "androidx.compose.ui.tooling.ComposableSingletons$PreviewActivity_androidKt.lambda$-426398407.<anonymous> (PreviewActivity.android.kt:118)");
            }
            C2725n5.j("Next", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, interfaceC3901q, 6, 0, 65534);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final p<InterfaceC3901q, Integer, j0> b() {
        return f41409b;
    }
}
