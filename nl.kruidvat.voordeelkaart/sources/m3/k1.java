package m3;

import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.platform.x2;
import com.adyen.threeds2.R;
import f70.b2;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.n3;
import o3.g2;

/* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b!\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\u0003R(\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00048\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lm3/k1;", "Lc6/m0;", "<init>", "()V", "Lm3/k1$a;", "node", "Ll30/j0;", "j", "(Lm3/k1$a;)V", "l", "g", "e", "k", "value", "a", "Lm3/k1$a;", "i", "()Lm3/k1$a;", "textInputModifierNode", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class k1 implements c6.m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private a textInputModifierNode;

    /* JADX INFO: compiled from: LegacyPlatformTextInputServiceAdapter.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J5\u0010\b\u001a\u0004\u0018\u00010\u00072\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002H&¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u0004\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Lm3/k1$a;", "", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/r2;", "Lkotlin/coroutines/Continuation;", "", "block", "Lf70/b2;", "V0", "(Lz30/p;)Lf70/b2;", "Landroidx/compose/ui/platform/x2;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/x2;", "softwareKeyboardController", "Ll5/a0;", "K0", "()Ll5/a0;", "layoutCoordinates", "Lc3/n3;", "m2", "()Lc3/n3;", "legacyTextFieldState", "Lo3/g2;", "C1", "()Lo3/g2;", "textFieldSelectionManager", "Landroidx/compose/ui/platform/h3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/h3;", "viewConfiguration", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface a {
        g2 C1();

        InterfaceC2371a0 K0();

        b2 V0(z30.p<? super r2, ? super Continuation<?>, ? extends Object> block);

        x2 getSoftwareKeyboardController();

        h3 getViewConfiguration();

        n3 m2();
    }

    @Override // c6.m0
    public final void e() {
        x2 softwareKeyboardController;
        a aVar = this.textInputModifierNode;
        if (aVar == null || (softwareKeyboardController = aVar.getSoftwareKeyboardController()) == null) {
            return;
        }
        softwareKeyboardController.hide();
    }

    @Override // c6.m0
    public final void g() {
        x2 softwareKeyboardController;
        a aVar = this.textInputModifierNode;
        if (aVar == null || (softwareKeyboardController = aVar.getSoftwareKeyboardController()) == null) {
            return;
        }
        softwareKeyboardController.show();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    protected final a getTextInputModifierNode() {
        return this.textInputModifierNode;
    }

    public final void j(a node) {
        if (!(this.textInputModifierNode == null)) {
            s2.e.c("Expected textInputModifierNode to be null");
        }
        this.textInputModifierNode = node;
    }

    public abstract void k();

    public final void l(a node) {
        if (!(this.textInputModifierNode == node)) {
            s2.e.c("Expected textInputModifierNode to be " + node + " but was " + this.textInputModifierNode);
        }
        this.textInputModifierNode = null;
    }
}
