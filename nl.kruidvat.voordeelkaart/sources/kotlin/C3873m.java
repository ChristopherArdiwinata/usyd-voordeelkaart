package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: z3.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composables.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u0011\u0010\t\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\u000f\u001a\u00020\n8GX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f\"\u0015\u0010\u0014\u001a\u00060\u0010j\u0002`\u00118G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Ll30/j0;", "d", "()V", "Lz3/e0;", "e", "(Lz3/q;I)Lz3/e0;", "Lz3/n3;", "c", "(Lz3/q;I)Lz3/n3;", "currentRecomposeScope", "", "a", "(Lz3/q;I)I", "getCurrentCompositeKeyHash$annotations", "(Lz3/q;I)V", "currentCompositeKeyHash", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "b", "(Lz3/q;I)J", "currentCompositeKeyHashCode", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3873m {
    public static final int a(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(524444915, i11, -1, "androidx.compose.runtime.<get-currentCompositeKeyHash> (Composables.kt:241)");
        }
        int iT = interfaceC3901q.T();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return iT;
    }

    public static final long b(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-168259424, i11, -1, "androidx.compose.runtime.<get-currentCompositeKeyHashCode> (Composables.kt:257)");
        }
        long jP = interfaceC3901q.p();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return jP;
    }

    public static final InterfaceC3884n3 c(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(394957799, i11, -1, "androidx.compose.runtime.<get-currentRecomposeScope> (Composables.kt:205)");
        }
        InterfaceC3884n3 interfaceC3884n3B = interfaceC3901q.B();
        if (interfaceC3884n3B == null) {
            throw new IllegalStateException("no recompose scope found");
        }
        interfaceC3901q.v(interfaceC3884n3B);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3884n3B;
    }

    public static final void d() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final AbstractC3818e0 e(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1165786124, i11, -1, "androidx.compose.runtime.rememberCompositionContext (Composables.kt:505)");
        }
        AbstractC3818e0 abstractC3818e0U = interfaceC3901q.U();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return abstractC3818e0U;
    }
}
