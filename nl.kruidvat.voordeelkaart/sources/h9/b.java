package h9;

import com.adyen.threeds2.R;
import d0.l;
import i70.g;
import java.util.UUID;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import z30.p;

/* JADX INFO: compiled from: NavComposeUtils.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aG\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002,\u0010\t\u001a(\b\u0001\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e*\f\b\u0000\u0010\u000f\"\u00020\u00042\u00020\u0004¨\u0006\u0010"}, d2 = {"", "enabled", "Lkotlin/Function2;", "Li70/g;", "Landroidx/activity/b;", "Landroidx/navigation/compose/internal/BackEventCompat;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "onBack", "b", "(ZLz30/p;Lz3/q;II)V", "", "d", "()Ljava/lang/String;", "BackEventCompat", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final void b(final boolean z11, final p<? super g<androidx.view.b>, ? super Continuation<? super j0>, ? extends Object> pVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1818896922);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.b(z11) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? 32 : 16;
        }
        if ((i13 & 19) == 18 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (i14 != 0) {
                z11 = true;
            }
            if (C3804c0.m()) {
                C3804c0.q(1818896922, i13, -1, "androidx.navigation.compose.internal.PredictiveBackHandler (NavComposeUtils.android.kt:30)");
            }
            l.a(z11, pVar, interfaceC3901qJ, i13 & R.styleable.AppCompatTheme_windowNoTitle, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: h9.a
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return b.c(z11, pVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(boolean z11, p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        b(z11, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final String d() {
        return UUID.randomUUID().toString();
    }
}
