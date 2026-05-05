package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import h4.m;
import k4.g;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import z30.p;

/* JADX INFO: renamed from: x2.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutItemContentFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lx2/n0;", "itemProvider", "Lx2/c3;", "Lk4/g;", "saveableStateHolder", "", "index", "", "key", "Ll30/j0;", "c", "(Lx2/n0;Ljava/lang/Object;ILjava/lang/Object;Lz3/q;I)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3667m0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(final InterfaceC3671n0 interfaceC3671n0, final Object obj, final int i11, final Object obj2, InterfaceC3901q interfaceC3901q, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1439843069);
        if ((i12 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(interfaceC3671n0) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(obj) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i13 |= interfaceC3901qJ.d(i11) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(obj2) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1439843069, i13, -1, "androidx.compose.foundation.lazy.layout.SkippableItem (LazyLayoutItemContentFactory.kt:124)");
            }
            ((g) obj).d(obj2, m.e(980966366, true, new p() { // from class: x2.k0
                @Override // z30.p
                public final Object invoke(Object obj3, Object obj4) {
                    return C3667m0.d(interfaceC3671n0, i11, obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: x2.l0
                @Override // z30.p
                public final Object invoke(Object obj3, Object obj4) {
                    return C3667m0.e(interfaceC3671n0, obj, i11, obj2, i12, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(InterfaceC3671n0 interfaceC3671n0, int i11, Object obj, InterfaceC3901q interfaceC3901q, int i12) {
        if (interfaceC3901q.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(980966366, i12, -1, "androidx.compose.foundation.lazy.layout.SkippableItem.<anonymous> (LazyLayoutItemContentFactory.kt:126)");
            }
            interfaceC3671n0.h(i11, obj, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(InterfaceC3671n0 interfaceC3671n0, Object obj, int i11, Object obj2, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(interfaceC3671n0, obj, i11, obj2, interfaceC3901q, C3905q3.a(i12 | 1));
        return j0.f45804a;
    }
}
