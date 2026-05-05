package kotlin;

import android.content.Context;
import android.view.Window;
import androidx.compose.ui.platform.a;
import androidx.compose.ui.window.n;
import com.adyen.threeds2.R;
import kotlin.AbstractC3818e0;
import kotlin.C3804c0;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import z30.p;

/* JADX INFO: renamed from: v3.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ModalBottomSheet.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R7\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u000e\u0010\u001bR$\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c8\u0014@RX\u0094\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lv3/t3;", "Landroidx/compose/ui/platform/a;", "Landroidx/compose/ui/window/n;", "Landroid/content/Context;", "context", "Landroid/view/Window;", "window", "<init>", "(Landroid/content/Context;Landroid/view/Window;)V", "Lz3/e0;", "parent", "Lkotlin/Function0;", "Ll30/j0;", "content", "setContent", "(Lz3/e0;Lz30/p;)V", "a", "(Lz3/q;I)V", "i", "Landroid/view/Window;", "getWindow", "()Landroid/view/Window;", "<set-?>", "j", "Lz3/i2;", "getContent", "()Lz30/p;", "(Lz30/p;)V", "", "value", "k", "Z", "getShouldCreateCompositionOnAttachedToWindow", "()Z", "shouldCreateCompositionOnAttachedToWindow", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3504t3 extends a implements n {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Window window;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 content;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean shouldCreateCompositionOnAttachedToWindow;

    public C3504t3(Context context, Window window) {
        super(context, null, 0, 6, null);
        this.window = window;
        this.content = C3886n5.e(C3337i1.f78243a.a(), null, 2, null);
    }

    private final p<InterfaceC3901q, Integer, j0> getContent() {
        return (p) this.content.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(C3504t3 c3504t3, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        c3504t3.a(interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    private final void setContent(p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
        this.content.setValue(pVar);
    }

    @Override // androidx.compose.ui.platform.a
    public void a(InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(576708319);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(this) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(576708319, i12, -1, "androidx.compose.material3.ModalBottomSheetDialogLayout.Content (ModalBottomSheet.android.kt:437)");
            }
            getContent().invoke(interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.s3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3504t3.l(this.f79299a, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // androidx.compose.ui.platform.a
    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    @Override // androidx.compose.ui.window.n
    public Window getWindow() {
        return this.window;
    }

    public final void setContent(AbstractC3818e0 parent, p<? super InterfaceC3901q, ? super Integer, j0> content) {
        setParentCompositionContext(parent);
        setContent(content);
        this.shouldCreateCompositionOnAttachedToWindow = true;
        d();
    }
}
