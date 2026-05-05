package androidx.compose.ui.window;

import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.ui.platform.l3;
import androidx.core.view.z0;
import androidx.view.C1400h1;
import androidx.view.C1402i1;
import androidx.view.b0;
import androidx.view.d0;
import com.adyen.threeds2.R;
import java.util.UUID;
import kotlin.AbstractC3818e0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import l30.j0;

/* JADX INFO: compiled from: AndroidDialog.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\"\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\"\u0010#J+\u0010$\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010'R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00107R\u0016\u0010:\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00109¨\u0006;"}, d2 = {"Landroidx/compose/ui/window/o;", "Landroidx/activity/p;", "Landroidx/compose/ui/platform/l3;", "Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "Landroidx/compose/ui/window/m;", "properties", "Landroid/view/View;", "composeView", "Ll6/u;", "layoutDirection", "Ll6/e;", "density", "Ljava/util/UUID;", "dialogId", "<init>", "(Lz30/a;Landroidx/compose/ui/window/m;Landroid/view/View;Ll6/u;Ll6/e;Ljava/util/UUID;)V", "j", "(Ll6/u;)V", "Landroidx/compose/ui/window/w;", "securePolicy", "k", "(Landroidx/compose/ui/window/w;)V", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "Lz3/e0;", "parentComposition", "children", "i", "(Lz3/e0;Lz30/p;)V", "l", "(Lz30/a;Landroidx/compose/ui/window/m;Ll6/u;)V", "h", "()V", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "cancel", "d", "Lz30/a;", "e", "Landroidx/compose/ui/window/m;", "f", "Landroid/view/View;", "Landroidx/compose/ui/window/l;", "g", "Landroidx/compose/ui/window/l;", "dialogLayout", "Ll6/i;", "F", "maxSupportedElevation", "Z", "isPressOutside", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class o extends androidx.view.p implements l3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> onDismissRequest;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private m properties;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final View composeView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final l dialogLayout;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final float maxSupportedElevation;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isPressOutside;

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/window/o$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "Ll30/j0;", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline result) {
            result.setRect(0, 0, view.getWidth(), view.getHeight());
            result.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/activity/b0;", "Ll30/j0;", "a", "(Landroidx/activity/b0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<b0, j0> {
        b() {
            super(1);
        }

        public final void a(b0 b0Var) {
            if (o.this.properties.getDismissOnBackPress()) {
                o.this.onDismissRequest.invoke();
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(b0 b0Var) {
            a(b0Var);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5236a;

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
            f5236a = iArr;
        }
    }

    public o(z30.a<j0> aVar, m mVar, View view, l6.u uVar, l6.e eVar, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), mVar.getDecorFitsSystemWindows() ? o4.q.f56133a : o4.q.f56134b), 0, 2, null);
        this.onDismissRequest = aVar;
        this.properties = mVar;
        this.composeView = view;
        float fJ = l6.i.j(8);
        this.maxSupportedElevation = fJ;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        z0.b(window, this.properties.getDecorFitsSystemWindows());
        window.setGravity(17);
        if (!this.properties.getDecorFitsSystemWindows()) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 28) {
                f.f5204a.a(attributes);
            }
            if (i11 >= 30) {
                g gVar = g.f5205a;
                gVar.b(attributes, 0);
                gVar.c(attributes, 0);
            }
            window.setAttributes(attributes);
        }
        l lVar = new l(getContext(), window);
        setTitle(this.properties.getWindowTitle());
        lVar.setTag(o4.o.I, "Dialog:" + uuid);
        lVar.setClipChildren(false);
        lVar.setElevation(eVar.O1(fJ));
        lVar.setOutlineProvider(new a());
        this.dialogLayout = lVar;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            e(viewGroup);
        }
        setContentView(lVar);
        C1400h1.b(lVar, C1400h1.a(view));
        C1402i1.b(lVar, C1402i1.a(view));
        ba.l.b(lVar, ba.l.a(view));
        l(this.onDismissRequest, this.properties, uVar);
        d0.b(getOnBackPressedDispatcher(), this, false, new b(), 2, null);
    }

    private static final void e(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof l) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                e(viewGroup2);
            }
        }
    }

    private final void j(l6.u layoutDirection) {
        l lVar = this.dialogLayout;
        int i11 = c.f5236a[layoutDirection.ordinal()];
        int i12 = 1;
        if (i11 == 1) {
            i12 = 0;
        } else if (i11 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        lVar.setLayoutDirection(i12);
    }

    private final void k(w securePolicy) {
        boolean zA = x.a(securePolicy, androidx.compose.ui.window.c.k(this.composeView));
        Window window = getWindow();
        kotlin.jvm.internal.s.f(window);
        window.setFlags(zA ? 8192 : -8193, 8192);
    }

    public final void h() {
        this.dialogLayout.e();
    }

    public final void i(AbstractC3818e0 parentComposition, z30.p<? super InterfaceC3901q, ? super Integer, j0> children) {
        this.dialogLayout.setContent(parentComposition, children);
    }

    public final void l(z30.a<j0> onDismissRequest, m properties, l6.u layoutDirection) {
        this.onDismissRequest = onDismissRequest;
        this.properties = properties;
        k(properties.getSecurePolicy());
        j(layoutDirection);
        boolean decorFitsSystemWindows = properties.getDecorFitsSystemWindows();
        this.dialogLayout.n(properties.getUsePlatformDefaultWidth(), decorFitsSystemWindows);
        setCanceledOnTouchOutside(properties.getDismissOnClickOutside());
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(decorFitsSystemWindows ? 0 : Build.VERSION.SDK_INT < 31 ? 16 : 48);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        if (!this.properties.getDismissOnBackPress() || !event.isTracking() || event.isCanceled() || keyCode != 111) {
            return super.onKeyUp(keyCode, event);
        }
        this.onDismissRequest.invoke();
        return true;
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent = super.onTouchEvent(event);
        if (!this.properties.getDismissOnClickOutside() || this.dialogLayout.m(event)) {
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0 || actionMasked == 1 || actionMasked == 3) {
                this.isPressOutside = false;
                return zOnTouchEvent;
            }
        } else {
            int actionMasked2 = event.getActionMasked();
            if (actionMasked2 == 0) {
                this.isPressOutside = true;
                return true;
            }
            if (actionMasked2 != 1) {
                if (actionMasked2 == 3) {
                    this.isPressOutside = false;
                    return zOnTouchEvent;
                }
            } else if (this.isPressOutside) {
                this.onDismissRequest.invoke();
                this.isPressOutside = false;
                return true;
            }
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }
}
