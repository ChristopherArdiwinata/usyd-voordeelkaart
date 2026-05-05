package androidx.compose.ui.window;

import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import androidx.compose.ui.platform.l3;
import androidx.compose.ui.window.p;
import androidx.view.C1400h1;
import androidx.view.C1402i1;
import com.adjust.sdk.network.ErrorCodes;
import com.adyen.threeds2.R;
import java.util.UUID;
import kotlin.AbstractC3818e0;
import kotlin.C2375b0;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.C3905q3;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m0;
import l30.j0;

/* JADX INFO: compiled from: AndroidPopup.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\t\b\u0001\u0018\u0000 ¢\u00012\u00020\u00012\u00020\u0002:\u0002£\u0001BY\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\u0019J#\u0010+\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0017¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0014¢\u0006\u0004\b/\u0010\u0019J\u000f\u00100\u001a\u00020\u0004H\u0014¢\u0006\u0004\b0\u0010\u0019J\u001f\u00104\u001a\u00020\u00042\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u000201H\u0010¢\u0006\u0004\b4\u00105J7\u0010;\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00122\u0006\u00107\u001a\u0002012\u0006\u00108\u001a\u0002012\u0006\u00109\u001a\u0002012\u0006\u0010:\u001a\u000201H\u0010¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u00122\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J5\u0010A\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\bA\u0010BJ\u0015\u0010E\u001a\u00020\u00042\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u0004¢\u0006\u0004\bG\u0010\u0019J\u000f\u0010H\u001a\u00020\u0004H\u0001¢\u0006\u0004\bH\u0010\u0019J\r\u0010I\u001a\u00020\u0004¢\u0006\u0004\bI\u0010\u0019J\r\u0010J\u001a\u00020\u0004¢\u0006\u0004\bJ\u0010\u0019J\u0019\u0010L\u001a\u00020\u00122\b\u0010>\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u000201H\u0016¢\u0006\u0004\bN\u0010OR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010ZR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010[R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\\R\u0014\u0010_\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010^R \u0010c\u001a\u00020!8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bG\u0010`\u0012\u0004\bb\u0010\u0019\u001a\u0004\ba\u0010#R\"\u0010i\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010n\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010 R/\u0010w\u001a\u0004\u0018\u00010o2\b\u0010p\u001a\u0004\u0018\u00010o8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR/\u0010D\u001a\u0004\u0018\u00010C2\b\u0010p\u001a\u0004\u0018\u00010C8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bx\u0010r\u001a\u0004\by\u0010z\"\u0004\b{\u0010FR\u0018\u0010~\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001f\u0010\u0083\u0001\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0091\u0001R;\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0005\b\u0093\u0001\u0010r\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0005\b+\u0010\u0096\u0001R)\u0010\u009a\u0001\u001a\u00020\u00122\u0007\u0010\u0097\u0001\u001a\u00020\u00128\u0014@RX\u0094\u000e¢\u0006\u000f\n\u0005\b\u0098\u0001\u0010[\u001a\u0006\b\u0099\u0001\u0010\u0082\u0001R\u0018\u0010\u009e\u0001\u001a\u00030\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010¡\u0001\u001a\u00020\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001¨\u0006¤\u0001"}, d2 = {"Landroidx/compose/ui/window/p;", "Landroidx/compose/ui/platform/a;", "Landroidx/compose/ui/platform/l3;", "Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "Landroidx/compose/ui/window/v;", "properties", "", "testTag", "Landroid/view/View;", "composeView", "Ll6/e;", "density", "Landroidx/compose/ui/window/u;", "initialPositionProvider", "Ljava/util/UUID;", "popupId", "", "isNested", "Landroidx/compose/ui/window/r;", "popupLayoutHelper", "<init>", "(Lz30/a;Landroidx/compose/ui/window/v;Ljava/lang/String;Landroid/view/View;Ll6/e;Landroidx/compose/ui/window/u;Ljava/util/UUID;ZLandroidx/compose/ui/window/r;)V", "n", "()V", "o", "v", "(Landroidx/compose/ui/window/v;)V", "Ll6/u;", "layoutDirection", "r", "(Ll6/u;)V", "Landroid/view/WindowManager$LayoutParams;", "l", "()Landroid/view/WindowManager$LayoutParams;", "Ll6/q;", "getVisibleDisplayBounds", "()Ll6/q;", "q", "Lz3/e0;", "parent", "content", "setContent", "(Lz3/e0;Lz30/p;)V", "a", "(Lz3/q;I)V", "onAttachedToWindow", "onDetachedFromWindow", "", "widthMeasureSpec", "heightMeasureSpec", "h", "(II)V", "changed", "left", "top", "right", "bottom", "g", "(ZIIII)V", "Landroid/view/KeyEvent;", "event", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "s", "(Lz30/a;Landroidx/compose/ui/window/v;Ljava/lang/String;Ll6/u;)V", "Ll5/a0;", "parentLayoutCoordinates", "u", "(Ll5/a0;)V", "p", "t", "w", "m", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "setLayoutDirection", "(I)V", "i", "Lz30/a;", "j", "Landroidx/compose/ui/window/v;", "k", "Ljava/lang/String;", "getTestTag", "()Ljava/lang/String;", "setTestTag", "(Ljava/lang/String;)V", "Landroid/view/View;", "Z", "Landroidx/compose/ui/window/r;", "Landroid/view/WindowManager;", "Landroid/view/WindowManager;", "windowManager", "Landroid/view/WindowManager$LayoutParams;", "getParams$ui", "getParams$ui$annotations", "params", "Landroidx/compose/ui/window/u;", "getPositionProvider", "()Landroidx/compose/ui/window/u;", "setPositionProvider", "(Landroidx/compose/ui/window/u;)V", "positionProvider", "Ll6/u;", "getParentLayoutDirection", "()Ll6/u;", "setParentLayoutDirection", "parentLayoutDirection", "Ll6/s;", "<set-?>", "x", "Lz3/i2;", "getPopupContentSize-bOM6tXw", "()Ll6/s;", "setPopupContentSize-fhxjrPA", "(Ll6/s;)V", "popupContentSize", "y", "getParentLayoutCoordinates", "()Ll5/a0;", "setParentLayoutCoordinates", "A", "Ll6/q;", "parentBounds", "B", "Lz3/t5;", "getCanCalculatePosition", "()Z", "canCalculatePosition", "Ll6/i;", "C", "F", "maxSupportedElevation", "Landroid/graphics/Rect;", m20.a.f49006c, "Landroid/graphics/Rect;", "previousWindowVisibleFrame", "Landroidx/compose/runtime/snapshots/k;", "E", "Landroidx/compose/runtime/snapshots/k;", "snapshotStateObserver", "", "Ljava/lang/Object;", "backCallback", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "getContent", "()Lz30/p;", "(Lz30/p;)V", "value", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "getShouldCreateCompositionOnAttachedToWindow", "shouldCreateCompositionOnAttachedToWindow", "", "M", "[I", "locationOnScreen", "getSubCompositionView", "()Landroidx/compose/ui/platform/a;", "subCompositionView", "N", "c", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p extends androidx.compose.ui.platform.a implements l3 {
    private static final c N = new c(null);
    public static final int Q = 8;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final z30.l<p, j0> f5237d1 = b.f5250b;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private l6.q parentBounds;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final InterfaceC3928t5 canCalculatePosition;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final float maxSupportedElevation;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final Rect previousWindowVisibleFrame;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final androidx.compose.runtime.snapshots.k snapshotStateObserver;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private Object backCallback;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final InterfaceC3848i2 content;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private boolean shouldCreateCompositionOnAttachedToWindow;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final int[] locationOnScreen;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> onDismissRequest;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private v properties;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String testTag;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final View composeView;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final boolean isNested;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final r popupLayoutHelper;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final WindowManager windowManager;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final WindowManager.LayoutParams params;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private u positionProvider;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private l6.u parentLayoutDirection;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 popupContentSize;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 parentLayoutCoordinates;

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/window/p$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "Ll30/j0;", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline result) {
            result.setRect(0, 0, view.getWidth(), view.getHeight());
            result.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/window/p;", "popupLayout", "Ll30/j0;", "a", "(Landroidx/compose/ui/window/p;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<p, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f5250b = new b();

        b() {
            super(1);
        }

        public final void a(p pVar) {
            if (pVar.isAttachedToWindow()) {
                pVar.w();
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(p pVar) {
            a(pVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/window/p$c;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/window/p;", "Ll30/j0;", "onCommitAffectingPopupPosition", "Lz30/l;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.jvm.internal.u implements z30.p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f5252c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i11) {
            super(2);
            this.f5252c = i11;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            p.this.a(interfaceC3901q, C3905q3.a(this.f5252c | 1));
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5253a;

        static {
            int[] iArr = new int[l6.u.values().length];
            try {
                iArr[l6.u.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l6.u.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5253a = iArr;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class f extends kotlin.jvm.internal.u implements z30.a<Boolean> {
        f() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            InterfaceC2371a0 parentLayoutCoordinates = p.this.getParentLayoutCoordinates();
            if (parentLayoutCoordinates == null || !parentLayoutCoordinates.d()) {
                parentLayoutCoordinates = null;
            }
            return Boolean.valueOf((parentLayoutCoordinates == null || p.this.m7getPopupContentSizebOM6tXw() == null) ? false : true);
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", "command", "b", "(Lz30/a;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.l<z30.a<? extends j0>, j0> {
        g() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(z30.a aVar) {
            aVar.invoke();
        }

        public final void b(final z30.a<j0> aVar) {
            Handler handler = p.this.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                aVar.invoke();
                return;
            }
            Handler handler2 = p.this.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: androidx.compose.ui.window.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        p.g.c(aVar);
                    }
                });
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(z30.a<? extends j0> aVar) {
            b(aVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class h extends kotlin.jvm.internal.u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m0 f5256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p f5257c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l6.q f5258d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f5259e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f5260f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(m0 m0Var, p pVar, l6.q qVar, long j11, long j12) {
            super(0);
            this.f5256b = m0Var;
            this.f5257c = pVar;
            this.f5258d = qVar;
            this.f5259e = j11;
            this.f5260f = j12;
        }

        public final void a() {
            this.f5256b.f45122a = this.f5257c.getPositionProvider().a(this.f5258d, this.f5259e, this.f5257c.getParentLayoutDirection(), this.f5260f);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ p(z30.a aVar, v vVar, String str, View view, l6.e eVar, u uVar, UUID uuid, boolean z11, r rVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        r sVar;
        if ((i11 & 256) != 0) {
            sVar = Build.VERSION.SDK_INT >= 29 ? new s() : new t();
        } else {
            sVar = rVar;
        }
        this(aVar, vVar, str, view, eVar, uVar, uuid, z11, sVar);
    }

    private final z30.p<InterfaceC3901q, Integer, j0> getContent() {
        return (z30.p) this.content.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC2371a0 getParentLayoutCoordinates() {
        return (InterfaceC2371a0) this.parentLayoutCoordinates.getValue();
    }

    private final l6.q getVisibleDisplayBounds() {
        Rect rect = this.previousWindowVisibleFrame;
        this.popupLayoutHelper.a(this.composeView, rect);
        return androidx.compose.ui.window.c.l(rect);
    }

    private final WindowManager.LayoutParams l() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = androidx.compose.ui.window.c.i(this.properties, androidx.compose.ui.window.c.k(this.composeView));
        layoutParams.type = ErrorCodes.UNSUPPORTED_ENCODING_EXCEPTION;
        layoutParams.token = this.composeView.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(this.composeView.getContext().getResources().getString(o4.p.f56118e));
        return layoutParams;
    }

    private final void n() {
        if (!this.properties.getDismissOnBackPress() || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.backCallback == null) {
            this.backCallback = i.b(this.onDismissRequest);
        }
        i.d(this, this.backCallback);
    }

    private final void o() {
        if (Build.VERSION.SDK_INT >= 33) {
            i.e(this, this.backCallback);
        }
        this.backCallback = null;
    }

    private final void r(l6.u layoutDirection) {
        int i11 = e.f5253a[layoutDirection.ordinal()];
        int i12 = 1;
        if (i11 == 1) {
            i12 = 0;
        } else if (i11 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        super.setLayoutDirection(i12);
    }

    private final void setContent(z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar) {
        this.content.setValue(pVar);
    }

    private final void setParentLayoutCoordinates(InterfaceC2371a0 interfaceC2371a0) {
        this.parentLayoutCoordinates.setValue(interfaceC2371a0);
    }

    private final void v(v properties) {
        if (kotlin.jvm.internal.s.e(this.properties, properties)) {
            return;
        }
        if (properties.getUsePlatformDefaultWidth() && !this.properties.getUsePlatformDefaultWidth()) {
            WindowManager.LayoutParams layoutParams = this.params;
            layoutParams.width = -2;
            layoutParams.height = -2;
        }
        this.properties = properties;
        this.params.flags = androidx.compose.ui.window.c.i(properties, androidx.compose.ui.window.c.k(this.composeView));
        this.popupLayoutHelper.b(this.windowManager, this, this.params);
    }

    @Override // androidx.compose.ui.platform.a
    public void a(InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-857613600);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(this) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-857613600, i12, -1, "androidx.compose.ui.window.PopupLayout.Content (AndroidPopup.android.kt:591)");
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
            interfaceC3878m4M.a(new d(i11));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (!this.properties.getDismissOnBackPress()) {
            return super.dispatchKeyEvent(event);
        }
        if (event.getKeyCode() == 4 || event.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(event);
            }
            if (event.getAction() == 0 && event.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(event, this);
                return true;
            }
            if (event.getAction() == 1 && keyDispatcherState.isTracking(event) && !event.isCanceled()) {
                z30.a<j0> aVar = this.onDismissRequest;
                if (aVar != null) {
                    aVar.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(event);
    }

    @Override // androidx.compose.ui.platform.a
    public void g(boolean changed, int left, int top, int right, int bottom) {
        View childAt;
        super.g(changed, left, top, right, bottom);
        if (this.properties.getUsePlatformDefaultWidth() || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.params.width = childAt.getMeasuredWidth();
        this.params.height = childAt.getMeasuredHeight();
        this.popupLayoutHelper.b(this.windowManager, this, this.params);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.canCalculatePosition.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: getParams$ui, reason: from getter */
    public final WindowManager.LayoutParams getParams() {
        return this.params;
    }

    public final l6.u getParentLayoutDirection() {
        return this.parentLayoutDirection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final l6.s m7getPopupContentSizebOM6tXw() {
        return (l6.s) this.popupContentSize.getValue();
    }

    public final u getPositionProvider() {
        return this.positionProvider;
    }

    @Override // androidx.compose.ui.platform.a
    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    public final String getTestTag() {
        return this.testTag;
    }

    @Override // androidx.compose.ui.platform.l3
    public /* bridge */ /* synthetic */ View getViewRoot() {
        return super.getViewRoot();
    }

    @Override // androidx.compose.ui.platform.a
    public void h(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.properties.getUsePlatformDefaultWidth()) {
            super.h(widthMeasureSpec, heightMeasureSpec);
        } else {
            l6.q visibleDisplayBounds = getVisibleDisplayBounds();
            super.h(View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.l(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.f(), Integer.MIN_VALUE));
        }
    }

    public final void m() {
        C1400h1.b(this, null);
        this.windowManager.removeViewImmediate(this);
    }

    @Override // androidx.compose.ui.platform.a, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.snapshotStateObserver.q();
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.snapshotStateObserver.r();
        this.snapshotStateObserver.f();
        o();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.properties.getDismissOnClickOutside()) {
            return super.onTouchEvent(event);
        }
        if (event != null && event.getAction() == 0 && (event.getX() < 0.0f || event.getX() >= getWidth() || event.getY() < 0.0f || event.getY() >= getHeight())) {
            z30.a<j0> aVar = this.onDismissRequest;
            if (aVar != null) {
                aVar.invoke();
            }
            return true;
        }
        if (event == null || event.getAction() != 4) {
            return super.onTouchEvent(event);
        }
        z30.a<j0> aVar2 = this.onDismissRequest;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        return true;
    }

    public final void p() {
        if (isAttachedToWindow()) {
            int[] iArr = this.locationOnScreen;
            int i11 = iArr[0];
            int i12 = iArr[1];
            this.composeView.getLocationOnScreen(iArr);
            int[] iArr2 = this.locationOnScreen;
            if (i11 == iArr2[0] && i12 == iArr2[1]) {
                return;
            }
            t();
        }
    }

    public final void q() {
        this.windowManager.addView(this, this.params);
    }

    public final void s(z30.a<j0> onDismissRequest, v properties, String testTag, l6.u layoutDirection) {
        this.onDismissRequest = onDismissRequest;
        this.testTag = testTag;
        v(properties);
        r(layoutDirection);
    }

    public final void setParentLayoutDirection(l6.u uVar) {
        this.parentLayoutDirection = uVar;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m8setPopupContentSizefhxjrPA(l6.s sVar) {
        this.popupContentSize.setValue(sVar);
    }

    public final void setPositionProvider(u uVar) {
        this.positionProvider = uVar;
    }

    public final void setTestTag(String str) {
        this.testTag = str;
    }

    public final void t() {
        InterfaceC2371a0 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.d()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jB = parentLayoutCoordinates.b();
            long j11 = this.isNested ? C2375b0.j(parentLayoutCoordinates) : C2375b0.i(parentLayoutCoordinates);
            l6.q qVarA = l6.r.a(l6.o.d((((long) Math.round(Float.intBitsToFloat((int) (j11 >> 32)))) << 32) | (4294967295L & ((long) Math.round(Float.intBitsToFloat((int) (j11 & 4294967295L)))))), jB);
            if (kotlin.jvm.internal.s.e(qVarA, this.parentBounds)) {
                return;
            }
            this.parentBounds = qVarA;
            w();
        }
    }

    public final void u(InterfaceC2371a0 parentLayoutCoordinates) {
        setParentLayoutCoordinates(parentLayoutCoordinates);
        t();
    }

    public final void w() {
        l6.s sVarM7getPopupContentSizebOM6tXw;
        l6.q qVar = this.parentBounds;
        if (qVar == null || (sVarM7getPopupContentSizebOM6tXw = m7getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long packedValue = sVarM7getPopupContentSizebOM6tXw.getPackedValue();
        l6.q visibleDisplayBounds = getVisibleDisplayBounds();
        long jC = l6.s.c((((long) visibleDisplayBounds.l()) << 32) | (((long) visibleDisplayBounds.f()) & 4294967295L));
        m0 m0Var = new m0();
        m0Var.f45122a = l6.o.INSTANCE.b();
        this.snapshotStateObserver.k(this, f5237d1, new h(m0Var, this, qVar, jC, packedValue));
        this.params.x = l6.o.i(m0Var.f45122a);
        this.params.y = l6.o.j(m0Var.f45122a);
        if (this.properties.getExcludeFromSystemGesture()) {
            this.popupLayoutHelper.c(this, (int) (jC >> 32), (int) (jC & 4294967295L));
        }
        this.popupLayoutHelper.b(this.windowManager, this, this.params);
    }

    public final void setContent(AbstractC3818e0 parent, z30.p<? super InterfaceC3901q, ? super Integer, j0> content) {
        setParentCompositionContext(parent);
        setContent(content);
        this.shouldCreateCompositionOnAttachedToWindow = true;
    }

    public p(z30.a<j0> aVar, v vVar, String str, View view, l6.e eVar, u uVar, UUID uuid, boolean z11, r rVar) {
        super(view.getContext(), null, 0, 6, null);
        this.onDismissRequest = aVar;
        this.properties = vVar;
        this.testTag = str;
        this.composeView = view;
        this.isNested = z11;
        this.popupLayoutHelper = rVar;
        Object systemService = view.getContext().getSystemService("window");
        kotlin.jvm.internal.s.g(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        this.params = l();
        this.positionProvider = uVar;
        this.parentLayoutDirection = l6.u.Ltr;
        this.popupContentSize = C3886n5.e(null, null, 2, null);
        this.parentLayoutCoordinates = C3886n5.e(null, null, 2, null);
        this.canCalculatePosition = C3837g5.e(new f());
        float fJ = l6.i.j(8);
        this.maxSupportedElevation = fJ;
        this.previousWindowVisibleFrame = new Rect();
        this.snapshotStateObserver = new androidx.compose.runtime.snapshots.k(new g());
        setId(android.R.id.content);
        C1400h1.b(this, C1400h1.a(view));
        C1402i1.b(this, C1402i1.a(view));
        ba.l.b(this, ba.l.a(view));
        setTag(o4.o.I, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(eVar.O1(fJ));
        setOutlineProvider(new a());
        this.content = C3886n5.e(k.f5211a.a(), null, 2, null);
        this.locationOnScreen = new int[2];
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    @Override // androidx.compose.ui.platform.l3
    public androidx.compose.ui.platform.a getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int layoutDirection) {
    }
}
