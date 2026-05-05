package t2;

import android.graphics.Path;
import android.view.View;
import android.view.WindowInsets;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.adyen.threeds2.R;
import java.util.WeakHashMap;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import t2.q4;

/* JADX INFO: compiled from: WindowInsets.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 d2\u00020\u0001:\u0001\u0015B\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010 \u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\"\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b!\u0010\u0018R\u0017\u0010$\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b#\u0010\u0018R\u0017\u0010'\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b%\u0010\u0016\u001a\u0004\b&\u0010\u0018R\u0017\u0010)\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b(\u0010\u0018R\u0017\u0010+\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b*\u0010\u0018R\u0017\u00100\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010/R/\u00108\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u0001018F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b3\u00107R\u0017\u0010<\u001a\u0002098\u0006¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\b%\u0010;R\u0017\u0010?\u001a\u0002098\u0006¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b>\u0010;R\u0017\u0010A\u001a\u0002098\u0006¢\u0006\f\n\u0004\b\u0011\u0010:\u001a\u0004\b@\u0010;R\u0017\u0010C\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\bB\u0010/R\u0017\u0010F\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bD\u0010-\u001a\u0004\bE\u0010/R\u0017\u0010I\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bG\u0010-\u001a\u0004\bH\u0010/R\u0017\u0010L\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bJ\u0010-\u001a\u0004\bK\u0010/R\u0017\u0010O\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bM\u0010-\u001a\u0004\bN\u0010/R\u0017\u0010R\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bP\u0010-\u001a\u0004\bQ\u0010/R\u0017\u0010U\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bS\u0010-\u001a\u0004\bT\u0010/R\u001d\u0010\\\u001a\u00020V8\u0006¢\u0006\u0012\n\u0004\bW\u0010X\u0012\u0004\bZ\u0010[\u001a\u0004\b\u001c\u0010YR\u0016\u0010_\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006e"}, d2 = {"Lt2/q4;", "", "Landroidx/core/view/WindowInsetsCompat;", "insets", "Landroid/view/View;", "view", "<init>", "(Landroidx/core/view/WindowInsetsCompat;Landroid/view/View;)V", "Ll30/j0;", "j", "(Landroid/view/View;)V", "b", "windowInsets", "", "types", "l", "(Landroidx/core/view/WindowInsetsCompat;I)V", "n", "(Landroidx/core/view/WindowInsetsCompat;)V", "o", "Lt2/f;", "a", "Lt2/f;", "getCaptionBar", "()Lt2/f;", "captionBar", "d", "displayCutout", "c", "e", "ime", "getMandatorySystemGestures", "mandatorySystemGestures", "f", "navigationBars", "h", "statusBars", "g", "i", "systemBars", "getSystemGestures", "systemGestures", "getTappableElement", "tappableElement", "Lt2/l4;", "Lt2/l4;", "getWaterfall", "()Lt2/l4;", "waterfall", "Lv4/q3;", "<set-?>", "k", "Lz3/i2;", "getCutoutPath", "()Lv4/q3;", "(Lv4/q3;)V", "cutoutPath", "Lt2/o4;", "Lt2/o4;", "()Lt2/o4;", "safeDrawing", "m", "getSafeGestures", "safeGestures", "getSafeContent", "safeContent", "getCaptionBarIgnoringVisibility", "captionBarIgnoringVisibility", "p", "getNavigationBarsIgnoringVisibility", "navigationBarsIgnoringVisibility", "q", "getStatusBarsIgnoringVisibility", "statusBarsIgnoringVisibility", "r", "getSystemBarsIgnoringVisibility", "systemBarsIgnoringVisibility", "s", "getTappableElementIgnoringVisibility", "tappableElementIgnoringVisibility", "t", "getImeAnimationTarget", "imeAnimationTarget", "u", "getImeAnimationSource", "imeAnimationSource", "", "v", "Z", "()Z", "getConsumes$annotations", "()V", "consumes", "w", "I", "accessCount", "Lt2/w1;", "x", "Lt2/w1;", "insetsListener", "y", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q4 {
    private static boolean B;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f captionBar;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f displayCutout;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f ime;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f mandatorySystemGestures;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f navigationBars;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final f statusBars;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final f systemBars;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final f systemGestures;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f tappableElement;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final l4 waterfall;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 cutoutPath;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final o4 safeDrawing;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final o4 safeGestures;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final o4 safeContent;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final l4 captionBarIgnoringVisibility;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final l4 navigationBarsIgnoringVisibility;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final l4 statusBarsIgnoringVisibility;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final l4 systemBarsIgnoringVisibility;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final l4 tappableElementIgnoringVisibility;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final l4 imeAnimationTarget;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final l4 imeAnimationSource;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final boolean consumes;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int accessCount;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final w1 insetsListener;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f70740z = 8;
    private static final WeakHashMap<View, q4> A = new WeakHashMap<>();

    /* JADX INFO: renamed from: t2.q4$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WindowInsets.android.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lt2/q4$a;", "", "<init>", "()V", "Landroidx/core/view/WindowInsetsCompat;", "windowInsets", "", "type", "", "name", "Lt2/f;", "g", "(Landroidx/core/view/WindowInsetsCompat;ILjava/lang/String;)Lt2/f;", "Lt2/l4;", "h", "(Landroidx/core/view/WindowInsetsCompat;ILjava/lang/String;)Lt2/l4;", "Lt2/q4;", "d", "(Lz3/q;I)Lt2/q4;", "Landroid/view/View;", "view", "f", "(Landroid/view/View;)Lt2/q4;", "Ljava/util/WeakHashMap;", "viewMap", "Ljava/util/WeakHashMap;", "", "testInsets", "Z", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: t2.q4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"t2/q4$a$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1080a implements InterfaceC3805c1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q4 f70765a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f70766b;

            public C1080a(q4 q4Var, View view) {
                this.f70765a = q4Var;
                this.f70766b = view;
            }

            @Override // kotlin.InterfaceC3805c1
            public void d() {
                this.f70765a.b(this.f70766b);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC3805c1 e(q4 q4Var, View view, C3812d1 c3812d1) {
            q4Var.j(view);
            return new C1080a(q4Var, view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final f g(WindowInsetsCompat windowInsets, int type, String name) {
            f fVar = new f(type, name);
            if (windowInsets != null) {
                fVar.h(windowInsets, type);
            }
            return fVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final l4 h(WindowInsetsCompat windowInsets, int type, String name) {
            e7.d dVarG;
            if (windowInsets == null || (dVarG = windowInsets.g(type)) == null) {
                dVarG = e7.d.f25005e;
            }
            return z4.a(dVarG, name);
        }

        public final q4 d(InterfaceC3901q interfaceC3901q, int i11) {
            if (C3804c0.m()) {
                C3804c0.q(-1366542614, i11, -1, "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:574)");
            }
            final View view = (View) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.h());
            final q4 q4VarF = f(view);
            boolean zG = interfaceC3901q.G(q4VarF) | interfaceC3901q.G(view);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: t2.p4
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return q4.Companion.e(q4VarF, view, (C3812d1) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C3833g1.c(q4VarF, (z30.l) objE, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            return q4VarF;
        }

        public final q4 f(View view) {
            q4 q4Var;
            synchronized (q4.A) {
                try {
                    WeakHashMap weakHashMap = q4.A;
                    Object obj = weakHashMap.get(view);
                    Object obj2 = obj;
                    if (obj == null) {
                        q4 q4Var2 = new q4(null, view, false ? 1 : 0);
                        weakHashMap.put(view, q4Var2);
                        obj2 = q4Var2;
                    }
                    q4Var = (q4) obj2;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return q4Var;
        }

        private Companion() {
        }
    }

    public /* synthetic */ q4(WindowInsetsCompat windowInsetsCompat, View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(windowInsetsCompat, view);
    }

    private final void k(v4.q3 q3Var) {
        this.cutoutPath.setValue(q3Var);
    }

    public static /* synthetic */ void m(q4 q4Var, WindowInsetsCompat windowInsetsCompat, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        q4Var.l(windowInsetsCompat, i11);
    }

    public final void b(View view) {
        int i11 = this.accessCount - 1;
        this.accessCount = i11;
        if (i11 == 0) {
            ViewCompat.u0(view, null);
            ViewCompat.A0(view, null);
            view.removeOnAttachStateChangeListener(this.insetsListener);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getConsumes() {
        return this.consumes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final f getDisplayCutout() {
        return this.displayCutout;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final f getIme() {
        return this.ime;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final f getNavigationBars() {
        return this.navigationBars;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final o4 getSafeDrawing() {
        return this.safeDrawing;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final f getStatusBars() {
        return this.statusBars;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final f getSystemBars() {
        return this.systemBars;
    }

    public final void j(View view) {
        if (this.accessCount == 0) {
            ViewCompat.u0(view, this.insetsListener);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(this.insetsListener);
            ViewCompat.A0(view, this.insetsListener);
        }
        this.accessCount++;
    }

    public final void l(WindowInsetsCompat windowInsets, int types) {
        e7.d dVarG;
        Path pathB;
        if (B) {
            WindowInsets windowInsetsX = windowInsets.x();
            kotlin.jvm.internal.s.f(windowInsetsX);
            windowInsets = WindowInsetsCompat.y(windowInsetsX);
        }
        this.captionBar.h(windowInsets, types);
        this.ime.h(windowInsets, types);
        this.displayCutout.h(windowInsets, types);
        this.navigationBars.h(windowInsets, types);
        this.statusBars.h(windowInsets, types);
        this.systemBars.h(windowInsets, types);
        this.systemGestures.h(windowInsets, types);
        this.tappableElement.h(windowInsets, types);
        this.mandatorySystemGestures.h(windowInsets, types);
        if (types == 0) {
            this.captionBarIgnoringVisibility.f(z4.f(windowInsets.g(WindowInsetsCompat.p.b())));
            this.navigationBarsIgnoringVisibility.f(z4.f(windowInsets.g(WindowInsetsCompat.p.g())));
            this.statusBarsIgnoringVisibility.f(z4.f(windowInsets.g(WindowInsetsCompat.p.h())));
            this.systemBarsIgnoringVisibility.f(z4.f(windowInsets.g(WindowInsetsCompat.p.i())));
            this.tappableElementIgnoringVisibility.f(z4.f(windowInsets.g(WindowInsetsCompat.p.k())));
            androidx.core.view.j jVarE = windowInsets.e();
            l4 l4Var = this.waterfall;
            if (jVarE == null || (dVarG = jVarE.g()) == null) {
                dVarG = e7.d.f25005e;
            }
            l4Var.f(z4.f(dVarG));
            k((jVarE == null || (pathB = jVarE.b()) == null) ? null : v4.x0.c(pathB));
        }
        androidx.compose.runtime.snapshots.g.INSTANCE.m();
    }

    public final void n(WindowInsetsCompat windowInsets) {
        this.imeAnimationSource.f(z4.f(windowInsets.f(WindowInsetsCompat.p.d())));
    }

    public final void o(WindowInsetsCompat windowInsets) {
        this.imeAnimationTarget.f(z4.f(windowInsets.f(WindowInsetsCompat.p.d())));
    }

    private q4(WindowInsetsCompat windowInsetsCompat, View view) {
        androidx.core.view.j jVarE;
        Path pathB;
        androidx.core.view.j jVarE2;
        e7.d dVarG;
        Companion companion = INSTANCE;
        f fVarG = companion.g(windowInsetsCompat, WindowInsetsCompat.p.b(), "captionBar");
        this.captionBar = fVarG;
        f fVarG2 = companion.g(windowInsetsCompat, WindowInsetsCompat.p.c(), "displayCutout");
        this.displayCutout = fVarG2;
        f fVarG3 = companion.g(windowInsetsCompat, WindowInsetsCompat.p.d(), "ime");
        this.ime = fVarG3;
        f fVarG4 = companion.g(windowInsetsCompat, WindowInsetsCompat.p.f(), "mandatorySystemGestures");
        this.mandatorySystemGestures = fVarG4;
        f fVarG5 = companion.g(windowInsetsCompat, WindowInsetsCompat.p.g(), "navigationBars");
        this.navigationBars = fVarG5;
        f fVarG6 = companion.g(windowInsetsCompat, WindowInsetsCompat.p.h(), "statusBars");
        this.statusBars = fVarG6;
        f fVarG7 = companion.g(windowInsetsCompat, WindowInsetsCompat.p.i(), "systemBars");
        this.systemBars = fVarG7;
        f fVarG8 = companion.g(windowInsetsCompat, WindowInsetsCompat.p.j(), "systemGestures");
        this.systemGestures = fVarG8;
        f fVarG9 = companion.g(windowInsetsCompat, WindowInsetsCompat.p.k(), "tappableElement");
        this.tappableElement = fVarG9;
        l4 l4VarA = z4.a((windowInsetsCompat == null || (jVarE2 = windowInsetsCompat.e()) == null || (dVarG = jVarE2.g()) == null) ? e7.d.f25005e : dVarG, "waterfall");
        this.waterfall = l4VarA;
        this.cutoutPath = C3886n5.e((windowInsetsCompat == null || (jVarE = windowInsetsCompat.e()) == null || (pathB = jVarE.b()) == null) ? null : v4.x0.c(pathB), null, 2, null);
        o4 o4VarJ = r4.j(r4.j(fVarG7, fVarG3), fVarG2);
        this.safeDrawing = o4VarJ;
        o4 o4VarJ2 = r4.j(r4.j(r4.j(fVarG9, fVarG4), fVarG8), l4VarA);
        this.safeGestures = o4VarJ2;
        this.safeContent = r4.j(o4VarJ, o4VarJ2);
        this.captionBarIgnoringVisibility = companion.h(windowInsetsCompat, WindowInsetsCompat.p.b(), "captionBarIgnoringVisibility");
        this.navigationBarsIgnoringVisibility = companion.h(windowInsetsCompat, WindowInsetsCompat.p.g(), "navigationBarsIgnoringVisibility");
        this.statusBarsIgnoringVisibility = companion.h(windowInsetsCompat, WindowInsetsCompat.p.h(), "statusBarsIgnoringVisibility");
        this.systemBarsIgnoringVisibility = companion.h(windowInsetsCompat, WindowInsetsCompat.p.i(), "systemBarsIgnoringVisibility");
        this.tappableElementIgnoringVisibility = companion.h(windowInsetsCompat, WindowInsetsCompat.p.k(), "tappableElementIgnoringVisibility");
        e7.d dVar = e7.d.f25005e;
        this.imeAnimationTarget = z4.a(dVar, "imeAnimationTarget");
        this.imeAnimationSource = z4.a(dVar, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(o4.o.J) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.consumes = bool != null ? bool.booleanValue() : false;
        this.insetsListener = new w1(this);
        WindowInsetsCompat windowInsetsCompatE = ViewCompat.E(view);
        if (windowInsetsCompatE != null) {
            fVarG.g(windowInsetsCompatE.q(WindowInsetsCompat.p.b()));
            fVarG2.g(windowInsetsCompatE.q(WindowInsetsCompat.p.c()));
            fVarG3.g(windowInsetsCompatE.q(WindowInsetsCompat.p.d()));
            fVarG4.g(windowInsetsCompatE.q(WindowInsetsCompat.p.f()));
            fVarG5.g(windowInsetsCompatE.q(WindowInsetsCompat.p.g()));
            fVarG6.g(windowInsetsCompatE.q(WindowInsetsCompat.p.h()));
            fVarG7.g(windowInsetsCompatE.q(WindowInsetsCompat.p.i()));
            fVarG8.g(windowInsetsCompatE.q(WindowInsetsCompat.p.j()));
            fVarG9.g(windowInsetsCompatE.q(WindowInsetsCompat.p.k()));
        }
    }
}
