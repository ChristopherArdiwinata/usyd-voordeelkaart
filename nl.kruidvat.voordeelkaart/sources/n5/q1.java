package n5;

import android.view.View;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.o3;
import androidx.compose.ui.platform.s2;
import androidx.compose.ui.platform.x2;
import androidx.compose.ui.platform.z2;
import b6.l;
import b6.m;
import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.C2448t1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import v4.a3;

/* JADX INFO: compiled from: Owner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ô\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u0000 Ð\u00012\u00020\u0001:\u0004Ñ\u0001Ò\u0001J5\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H&¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u000eJ\u0019\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b!\u0010\"JE\u0010+\u001a\u00020*2\u001a\u0010&\u001a\u0016\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0004\u0012\u00020\b0#2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\bH&¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b/\u0010\u000eJ\u0017\u00100\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b0\u0010\u000eJ\u001f\u00103\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b5\u00104J\u001b\u00109\u001a\u00020\b2\n\u00108\u001a\u000606j\u0002`7H'¢\u0006\u0004\b9\u0010:J\u001d\u0010<\u001a\u00020\b2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\b0'H&¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\bH&¢\u0006\u0004\b>\u0010.J\u0017\u0010@\u001a\u00020\b2\u0006\u0010;\u001a\u00020?H&¢\u0006\u0004\b@\u0010AJ4\u0010G\u001a\u00020D2\"\u0010F\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020B\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0C\u0012\u0006\u0012\u0004\u0018\u00010E0#H¦@¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\b2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\b2\u0006\u0010M\u001a\u00020\u0013H\u0016¢\u0006\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8&X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0014\u0010b\u001a\u00020_8&X¦\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8&X¦\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8&X¦\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010n\u001a\u00020k8&X¦\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0014\u0010r\u001a\u00020o8&X¦\u0004¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0014\u0010v\u001a\u00020s8&X¦\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0016\u0010z\u001a\u0004\u0018\u00010w8&X¦\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR\u0016\u0010~\u001a\u0004\u0018\u00010{8&X¦\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0017\u0010\u0082\u0001\u001a\u00020\u007f8&X¦\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0083\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u008a\u0001\u001a\u00030\u0087\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u008b\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u008f\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009e\u0001\u001a\u00030\u009b\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010¢\u0001\u001a\u00030\u009f\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R\u001f\u0010§\u0001\u001a\u00030£\u00018&X§\u0004¢\u0006\u000f\u0012\u0005\b¦\u0001\u0010.\u001a\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010«\u0001\u001a\u00030¨\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010ª\u0001R\u0018\u0010¯\u0001\u001a\u00030¬\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010®\u0001R \u0010³\u0001\u001a\u00020\u00048&@'X¦\u000e¢\u0006\u000f\u001a\u0006\b°\u0001\u0010±\u0001\"\u0005\b²\u0001\u0010\u001cR\u0018\u0010·\u0001\u001a\u00030´\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bµ\u0001\u0010¶\u0001R\u0018\u0010»\u0001\u001a\u00030¸\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b¹\u0001\u0010º\u0001R\u0018\u0010¿\u0001\u001a\u00030¼\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b½\u0001\u0010¾\u0001R\u0018\u0010Ã\u0001\u001a\u00030À\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u0018\u0010Ç\u0001\u001a\u00030Ä\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u0018\u0010Ë\u0001\u001a\u00030È\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÉ\u0001\u0010Ê\u0001R\u001a\u0010Ï\u0001\u001a\u0005\u0018\u00010Ì\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÍ\u0001\u0010Î\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006Ó\u0001À\u0006\u0001"}, d2 = {"Ln5/q1;", "Lh5/n0;", "Ln5/j0;", "layoutNode", "", "affectsLookahead", "forceRequest", "scheduleMeasureAndLayout", "Ll30/j0;", "E", "(Ln5/j0;ZZZ)V", "s", "(Ln5/j0;ZZ)V", "I", "(Ln5/j0;)V", "node", "v", "N", "M", "Lu4/e;", "localPosition", "i", "(J)J", "positionInWindow", "u", "r", "sendPointerUpdate", "d", "(Z)V", "Ll6/c;", "constraints", "C", "(Ln5/j0;J)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Ln5/j0;Z)V", "Lkotlin/Function2;", "Lv4/l1;", "Ly4/c;", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "explicitLayer", "Ln5/p1;", "O", "(Lz30/p;Lz30/a;Ly4/c;)Ln5/p1;", "G", "()V", "K", "z", "", "oldSemanticsId", "k", "(Ln5/j0;I)V", "A", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/InteropView;", "view", "j", "(Landroid/view/View;)V", "listener", "t", "(Lz30/a;)V", "F", "Ln5/q1$b;", "B", "(Ln5/q1$b;)V", "Landroidx/compose/ui/platform/s2;", "Lkotlin/coroutines/Continuation;", "", "", "session", "q", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "frameRate", "x", "(F)V", "delta", "l", "(J)V", "getRoot", "()Ln5/j0;", "root", "Ln5/l0;", "getSharedDrawScope", "()Ln5/l0;", "sharedDrawScope", "Lc5/a;", "getHapticFeedBack", "()Lc5/a;", "hapticFeedBack", "Ld5/b;", "getInputModeManager", "()Ld5/b;", "inputModeManager", "Landroidx/compose/ui/platform/a1;", "getClipboardManager", "()Landroidx/compose/ui/platform/a1;", "clipboardManager", "Landroidx/compose/ui/platform/z0;", "getClipboard", "()Landroidx/compose/ui/platform/z0;", "clipboard", "Landroidx/compose/ui/platform/i;", "getAccessibilityManager", "()Landroidx/compose/ui/platform/i;", "accessibilityManager", "Lv4/a3;", "getGraphicsContext", "()Lv4/a3;", "graphicsContext", "Landroidx/compose/ui/platform/z2;", "getTextToolbar", "()Landroidx/compose/ui/platform/z2;", "textToolbar", "Lp4/t;", "getAutofillTree", "()Lp4/t;", "autofillTree", "Lp4/l;", "getAutofill", "()Lp4/l;", "autofill", "Lp4/q;", "getAutofillManager", "()Lp4/q;", "autofillManager", "Ll6/e;", "getDensity", "()Ll6/e;", "density", "Lc6/v0;", "getTextInputService", "()Lc6/v0;", "textInputService", "Landroidx/compose/ui/platform/x2;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/x2;", "softwareKeyboardController", "Lh5/w;", "getPointerIconService", "()Lh5/w;", "pointerIconService", "Lu5/b0;", "getSemanticsOwner", "()Lu5/b0;", "semanticsOwner", "Lt4/s;", "getFocusOwner", "()Lt4/s;", "focusOwner", "Landroidx/compose/ui/platform/o3;", "getWindowInfo", "()Landroidx/compose/ui/platform/o3;", "windowInfo", "Li4/f;", "getRetainedValuesStore", "()Li4/f;", "retainedValuesStore", "Lv5/c;", "getRectManager", "()Lv5/c;", "rectManager", "Lb6/l$b;", "getFontLoader", "()Lb6/l$b;", "getFontLoader$annotations", "fontLoader", "Lb6/m$b;", "getFontFamilyResolver", "()Lb6/m$b;", "fontFamilyResolver", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "getShowLayoutBounds", "()Z", "setShowLayoutBounds", "showLayoutBounds", "Landroidx/compose/ui/platform/h3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/h3;", "viewConfiguration", "Ln5/s1;", "getSnapshotObserver", "()Ln5/s1;", "snapshotObserver", "Lm5/f;", "getModifierLocalManager", "()Lm5/f;", "modifierLocalManager", "Lp30/h;", "getCoroutineContext", "()Lp30/h;", "coroutineContext", "Ll5/s1$a;", "getPlacementScope", "()Ll5/s1$a;", "placementScope", "Lr4/d;", "getDragAndDropManager", "()Lr4/d;", "dragAndDropManager", "Ln5/o1;", "getOutOfFrameExecutor", "()Ln5/o1;", "outOfFrameExecutor", "W", "a", "b", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface q1 extends h5.n0 {

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f51323a;

    /* JADX INFO: renamed from: n5.q1$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Owner.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Ln5/q1$a;", "", "<init>", "()V", "", "b", "Z", "a", "()Z", "setEnableExtraAssertions", "(Z)V", "enableExtraAssertions", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f51323a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static boolean enableExtraAssertions;

        private Companion() {
        }

        public final boolean a() {
            return enableExtraAssertions;
        }
    }

    /* JADX INFO: compiled from: Owner.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Ln5/q1$b;", "", "Ll30/j0;", "m", "()V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface b {
        void m();
    }

    static /* synthetic */ void D(q1 q1Var, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureAndLayout");
        }
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        q1Var.d(z11);
    }

    static /* synthetic */ void L(q1 q1Var, j0 j0Var, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestRelayout");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        q1Var.s(j0Var, z11, z12);
    }

    static /* synthetic */ void p(q1 q1Var, j0 j0Var, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestMeasure");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        if ((i11 & 8) != 0) {
            z13 = true;
        }
        q1Var.E(j0Var, z11, z12, z13);
    }

    static /* synthetic */ void w(q1 q1Var, j0 j0Var, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        q1Var.H(j0Var, z11);
    }

    static /* synthetic */ p1 y(q1 q1Var, z30.p pVar, z30.a aVar, y4.c cVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLayer");
        }
        if ((i11 & 4) != 0) {
            cVar = null;
        }
        return q1Var.O(pVar, aVar, cVar);
    }

    void B(b listener);

    void C(j0 layoutNode, long constraints);

    void E(j0 layoutNode, boolean affectsLookahead, boolean forceRequest, boolean scheduleMeasureAndLayout);

    void F();

    void G();

    void H(j0 layoutNode, boolean affectsLookahead);

    void I(j0 layoutNode);

    void K(j0 layoutNode);

    void M(j0 node);

    void N(j0 node);

    p1 O(z30.p<? super v4.l1, ? super y4.c, l30.j0> drawBlock, z30.a<l30.j0> invalidateParentLayer, y4.c explicitLayer);

    void d(boolean sendPointerUpdate);

    androidx.compose.ui.platform.i getAccessibilityManager();

    p4.l getAutofill();

    p4.q getAutofillManager();

    p4.t getAutofillTree();

    androidx.compose.ui.platform.z0 getClipboard();

    androidx.compose.ui.platform.a1 getClipboardManager();

    p30.h getCoroutineContext();

    l6.e getDensity();

    r4.d getDragAndDropManager();

    t4.s getFocusOwner();

    m.b getFontFamilyResolver();

    l.b getFontLoader();

    a3 getGraphicsContext();

    c5.a getHapticFeedBack();

    d5.b getInputModeManager();

    l6.u getLayoutDirection();

    m5.f getModifierLocalManager();

    default o1 getOutOfFrameExecutor() {
        return null;
    }

    default AbstractC2444s1.a getPlacementScope() {
        return C2448t1.b(this);
    }

    h5.w getPointerIconService();

    v5.c getRectManager();

    i4.f getRetainedValuesStore();

    j0 getRoot();

    u5.b0 getSemanticsOwner();

    l0 getSharedDrawScope();

    boolean getShowLayoutBounds();

    s1 getSnapshotObserver();

    x2 getSoftwareKeyboardController();

    c6.v0 getTextInputService();

    z2 getTextToolbar();

    h3 getViewConfiguration();

    o3 getWindowInfo();

    long i(long localPosition);

    void j(View view);

    Object q(z30.p<? super s2, ? super Continuation<?>, ? extends Object> pVar, Continuation<?> continuation);

    void r(j0 node);

    void s(j0 layoutNode, boolean affectsLookahead, boolean forceRequest);

    void setShowLayoutBounds(boolean z11);

    void t(z30.a<l30.j0> listener);

    long u(long positionInWindow);

    void v(j0 node);

    void z(j0 layoutNode);

    default void l(long delta) {
    }

    default void x(float frameRate) {
    }

    default void A(j0 layoutNode, int oldSemanticsId) {
    }

    default void k(j0 layoutNode, int oldSemanticsId) {
    }
}
