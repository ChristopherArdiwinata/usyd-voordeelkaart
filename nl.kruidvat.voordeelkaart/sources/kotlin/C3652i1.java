package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C2440r1;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.InterfaceC2436q1;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: x2.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutPinnableItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "key", "", "index", "Lx2/j1;", "pinnedItemList", "Lkotlin/Function0;", "Ll30/j0;", "content", "c", "(Ljava/lang/Object;ILx2/j1;Lz30/p;Lz3/q;I)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3652i1 {

    /* JADX INFO: renamed from: x2.i1$a */
    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"x2/i1$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3639f1 f85436a;

        public a(C3639f1 c3639f1) {
            this.f85436a = c3639f1;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f85436a.e();
        }
    }

    public static final void c(final Object obj, final int i11, final C3656j1 c3656j1, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(872548579);
        if ((i12 & 6) == 0) {
            i13 = (interfaceC3901qJ.G(obj) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901qJ.d(i11) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(c3656j1) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(pVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(872548579, i13, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem (LazyLayoutPinnableItem.kt:50)");
            }
            boolean zX = interfaceC3901qJ.X(obj) | interfaceC3901qJ.X(c3656j1);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new C3639f1(obj, c3656j1);
                interfaceC3901qJ.w(objE);
            }
            final C3639f1 c3639f1 = (C3639f1) objE;
            c3639f1.f(i11);
            c3639f1.g((InterfaceC2436q1) interfaceC3901qJ.Q(C2440r1.a()));
            boolean zX2 = interfaceC3901qJ.X(c3639f1);
            Object objE2 = interfaceC3901qJ.E();
            if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new l() { // from class: x2.g1
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return C3652i1.d(c3639f1, (C3812d1) obj2);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            C3833g1.c(c3639f1, (l) objE2, interfaceC3901qJ, 0);
            C3881n0.c(C2440r1.a().d(c3639f1), pVar, interfaceC3901qJ, ((i13 >> 6) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | C3877m3.f91614i);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: x2.h1
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return C3652i1.e(obj, i11, c3656j1, pVar, i12, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 d(C3639f1 c3639f1, C3812d1 c3812d1) {
        return new a(c3639f1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(Object obj, int i11, C3656j1 c3656j1, p pVar, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(obj, i11, c3656j1, pVar, interfaceC3901q, C3905q3.a(i12 | 1));
        return j0.f45804a;
    }
}
