package kotlin;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.runtime.snapshots.g;
import androidx.compose.ui.platform.r;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.b0;
import androidx.core.view.j;
import com.adyen.threeds2.R;
import e7.d;
import f2.f1;
import f2.q;
import f2.q0;
import f2.t0;
import java.util.List;
import kotlin.C3837g5;
import kotlin.C3886n5;
import kotlin.C3941v4;
import kotlin.InterfaceC2441r2;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l4.SnapshotStateList;

/* JADX INFO: renamed from: l5.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WindowInsetsRulers.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u0017J\u001f\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b)\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010.R\u0016\u00102\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R#\u0010<\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\t068\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010A\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b>\u0010@R#\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0C0B8\u0006¢\u0006\f\n\u0004\b:\u0010E\u001a\u0004\b8\u0010FR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020I0H8\u0006¢\u0006\f\n\u0004\b\u0010\u0010J\u001a\u0004\b3\u0010K¨\u0006M"}, d2 = {"Ll5/u;", "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;", "Ljava/lang/Runnable;", "Landroidx/core/view/b0;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/compose/ui/platform/r;", "composeView", "<init>", "(Landroidx/compose/ui/platform/r;)V", "Ll5/u2;", "insetsValue", "Landroidx/core/view/WindowInsetsAnimationCompat;", "animation", "Ll30/j0;", "k", "(Ll5/u2;Landroidx/core/view/WindowInsetsAnimationCompat;)V", "j", "(Ll5/u2;)V", "Landroidx/core/view/WindowInsetsCompat;", "insets", "l", "(Landroidx/core/view/WindowInsetsCompat;)V", "c", "(Landroidx/core/view/WindowInsetsAnimationCompat;)V", "Landroidx/core/view/WindowInsetsAnimationCompat$a;", "bounds", "e", "(Landroidx/core/view/WindowInsetsAnimationCompat;Landroidx/core/view/WindowInsetsAnimationCompat$a;)Landroidx/core/view/WindowInsetsAnimationCompat$a;", "", "runningAnimations", "d", "(Landroidx/core/view/WindowInsetsCompat;Ljava/util/List;)Landroidx/core/view/WindowInsetsCompat;", "b", "Landroid/view/View;", "view", "onApplyWindowInsets", "(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;", "run", "()V", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "Landroidx/compose/ui/platform/r;", "getComposeView", "()Landroidx/compose/ui/platform/r;", "", "Z", "prepared", "", "I", "runningAnimationMask", "f", "Landroidx/core/view/WindowInsetsCompat;", "savedInsets", "Lf2/f1;", "", "g", "Lf2/f1;", "i", "()Lf2/f1;", "insetsValues", "Lz3/g2;", "h", "Lz3/g2;", "()Lz3/g2;", "generation", "Lf2/q0;", "Lz3/i2;", "Landroid/graphics/Rect;", "Lf2/q0;", "()Lf2/q0;", "displayCutouts", "Ll4/u;", "Ll5/u1;", "Ll4/u;", "()Ll4/u;", "displayCutoutRulers", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class RunnableC2450u extends WindowInsetsAnimationCompat.Callback implements Runnable, b0, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final r composeView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean prepared;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int runningAnimationMask;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private WindowInsetsCompat savedInsets;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final f1<Object, C2453u2> insetsValues;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 generation;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final q0<InterfaceC3848i2<Rect>> displayCutouts;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final SnapshotStateList<InterfaceC2452u1> displayCutoutRulers;

    public RunnableC2450u(r rVar) {
        super(1);
        this.composeView = rVar;
        t0 t0Var = new t0(9);
        InterfaceC2441r2.Companion companion = InterfaceC2441r2.INSTANCE;
        t0Var.x(companion.a(), new C2453u2("caption bar"));
        t0Var.x(companion.b(), new C2453u2("display cutout"));
        t0Var.x(companion.c(), new C2453u2("ime"));
        t0Var.x(companion.d(), new C2453u2("mandatory system gestures"));
        t0Var.x(companion.e(), new C2453u2("navigation bars"));
        t0Var.x(companion.f(), new C2453u2("status bars"));
        t0Var.x(companion.g(), new C2453u2("system gestures"));
        t0Var.x(companion.h(), new C2453u2("tappable element"));
        t0Var.x(companion.i(), new C2453u2("waterfall"));
        this.insetsValues = t0Var;
        this.generation = C3941v4.a(0);
        this.displayCutouts = new q0<>(4);
        this.displayCutoutRulers = C3837g5.f();
    }

    private final void j(C2453u2 insetsValue) {
        insetsValue.i(false);
        insetsValue.n(C2425n2.a());
        insetsValue.o(C2425n2.a());
    }

    private final void k(C2453u2 insetsValue, WindowInsetsAnimationCompat animation) {
        insetsValue.l(animation.c());
        insetsValue.h(animation.a());
        insetsValue.k(animation.b());
    }

    private final void l(WindowInsetsCompat insets) {
        char c11;
        char c12;
        boolean z11;
        char c13;
        boolean z12;
        boolean z13;
        long jA;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        long[] jArr2;
        int[] iArr2;
        long j11;
        int i11;
        char c14;
        Object[] objArr2;
        q qVar = C2449t2.f46132a;
        int[] iArr3 = qVar.keys;
        Object[] objArr3 = qVar.values;
        long[] jArr3 = qVar.metadata;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i12 = 0;
            z12 = false;
            z13 = false;
            char c15 = 16;
            c11 = ' ';
            while (true) {
                long j12 = jArr3[i12];
                c12 = '0';
                z11 = true;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j12 & 255) < 128) {
                            int i16 = (i12 << 3) + i15;
                            c14 = c15;
                            int i17 = iArr3[i16];
                            InterfaceC2441r2 interfaceC2441r2 = (InterfaceC2441r2) objArr3[i16];
                            i11 = i13;
                            d dVarF = insets.f(i17);
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            long jA2 = C2421m2.a((((long) dVarF.f25006a) << 48) | (((long) dVarF.f25007b) << 32) | (((long) dVarF.f25008c) << c14) | ((long) dVarF.f25009d));
                            C2453u2 c2453u2E = this.insetsValues.e(interfaceC2441r2);
                            s.f(c2453u2E);
                            C2453u2 c2453u2 = c2453u2E;
                            j11 = j12;
                            if (!C2421m2.b(jA2, c2453u2.getCurrent())) {
                                c2453u2.j(jA2);
                                z12 = true;
                                if (!C2421m2.b(jA2, C2425n2.b())) {
                                    z13 = true;
                                }
                            }
                            if (i17 != WindowInsetsCompat.p.d()) {
                                d dVarG = insets.g(i17);
                                objArr2 = objArr3;
                                long jA3 = C2421m2.a((((long) dVarG.f25007b) << 32) | (((long) dVarG.f25006a) << 48) | (((long) dVarG.f25008c) << c14) | ((long) dVarG.f25009d));
                                if (!C2421m2.b(c2453u2.getMaximum(), jA3)) {
                                    c2453u2.m(jA3);
                                    z12 = true;
                                    if (!C2421m2.b(jA3, C2425n2.b())) {
                                        z13 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            c2453u2.p(insets.q(i17));
                        } else {
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            j11 = j12;
                            i11 = i13;
                            c14 = c15;
                            objArr2 = objArr3;
                        }
                        j12 = j11 >> i11;
                        i15++;
                        objArr3 = objArr2;
                        i13 = i11;
                        c15 = c14;
                        jArr3 = jArr2;
                        iArr3 = iArr2;
                    }
                    jArr = jArr3;
                    iArr = iArr3;
                    int i18 = i13;
                    c13 = c15;
                    objArr = objArr3;
                    if (i14 != i18) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    iArr = iArr3;
                    objArr = objArr3;
                    c13 = c15;
                }
                if (i12 == length) {
                    break;
                }
                i12++;
                objArr3 = objArr;
                c15 = c13;
                jArr3 = jArr;
                iArr3 = iArr;
            }
        } else {
            c11 = ' ';
            c12 = '0';
            z11 = true;
            c13 = 16;
            z12 = false;
            z13 = false;
        }
        j jVarE = insets.e();
        if (jVarE == null) {
            jA = C2425n2.b();
        } else {
            d dVarG2 = jVarE.g();
            jA = C2421m2.a((((long) dVarG2.f25006a) << c12) | (((long) dVarG2.f25007b) << c11) | (((long) dVarG2.f25008c) << c13) | ((long) dVarG2.f25009d));
        }
        C2453u2 c2453u2E2 = this.insetsValues.e(InterfaceC2441r2.INSTANCE.i());
        s.f(c2453u2E2);
        C2453u2 c2453u22 = c2453u2E2;
        c2453u22.p(!C2421m2.b(jA, C2425n2.b()));
        if (!C2421m2.b(c2453u22.getCurrent(), jA)) {
            c2453u22.j(jA);
            c2453u22.m(jA);
            z12 = z11;
            if (!C2421m2.b(jA, C2425n2.b())) {
                z13 = z12;
            }
        }
        if (jVarE != null) {
            List<Rect> listA = jVarE.a();
            if (listA.size() < this.displayCutouts.get_size()) {
                this.displayCutouts.C(listA.size(), this.displayCutouts.get_size());
                this.displayCutoutRulers.I(listA.size(), this.displayCutoutRulers.size());
                z12 = z11;
            } else {
                int size = listA.size() - this.displayCutouts.get_size();
                int i19 = 0;
                while (i19 < size) {
                    q0<InterfaceC3848i2<Rect>> q0Var = this.displayCutouts;
                    q0Var.n(C3886n5.e(listA.get(q0Var.get_size()), null, 2, null));
                    this.displayCutoutRulers.add(C2459w1.a("display cutout rect " + this.displayCutouts.get_size()));
                    i19++;
                    z12 = z11;
                }
            }
            int size2 = listA.size();
            for (int i21 = 0; i21 < size2; i21++) {
                Rect rect = listA.get(i21);
                InterfaceC3848i2<Rect> interfaceC3848i2D = this.displayCutouts.d(i21);
                if (!s.e(interfaceC3848i2D.getValue(), rect)) {
                    interfaceC3848i2D.setValue(rect);
                    z12 = z11;
                }
            }
            if (!listA.isEmpty()) {
                z13 = z11;
            }
        } else if (this.displayCutouts.get_size() > 0) {
            this.displayCutouts.u();
            this.displayCutoutRulers.clear();
            z12 = z11;
        }
        if ((z13 || this.generation.g() != 0) && z12) {
            InterfaceC3834g2 interfaceC3834g2 = this.generation;
            interfaceC3834g2.k(interfaceC3834g2.g() + 1);
            g.INSTANCE.m();
        }
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void b(WindowInsetsAnimationCompat animation) {
        this.prepared = false;
        int iD = animation.d();
        this.runningAnimationMask &= ~iD;
        this.savedInsets = null;
        InterfaceC2441r2 interfaceC2441r2 = (InterfaceC2441r2) C2449t2.f46132a.b(iD);
        if (interfaceC2441r2 != null) {
            C2453u2 c2453u2E = this.insetsValues.e(interfaceC2441r2);
            s.f(c2453u2E);
            C2453u2 c2453u2 = c2453u2E;
            c2453u2.l(0.0f);
            c2453u2.h(1.0f);
            c2453u2.k(0L);
            c2453u2.l(0.0f);
            j(c2453u2);
            InterfaceC3834g2 interfaceC3834g2 = this.generation;
            interfaceC3834g2.k(interfaceC3834g2.g() + 1);
            g.INSTANCE.m();
        }
        super.b(animation);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void c(WindowInsetsAnimationCompat animation) {
        this.prepared = true;
        super.c(animation);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsCompat d(WindowInsetsCompat insets, List<WindowInsetsAnimationCompat> runningAnimations) {
        int size = runningAnimations.size();
        for (int i11 = 0; i11 < size; i11++) {
            WindowInsetsAnimationCompat windowInsetsAnimationCompat = runningAnimations.get(i11);
            InterfaceC2441r2 interfaceC2441r2 = (InterfaceC2441r2) C2449t2.f46132a.b(windowInsetsAnimationCompat.d());
            if (interfaceC2441r2 != null) {
                C2453u2 c2453u2E = this.insetsValues.e(interfaceC2441r2);
                s.f(c2453u2E);
                C2453u2 c2453u2 = c2453u2E;
                if (c2453u2.g()) {
                    k(c2453u2, windowInsetsAnimationCompat);
                }
            }
        }
        l(insets);
        return insets;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsAnimationCompat.a e(WindowInsetsAnimationCompat animation, WindowInsetsAnimationCompat.a bounds) {
        WindowInsetsCompat windowInsetsCompat = this.savedInsets;
        this.prepared = false;
        this.savedInsets = null;
        if (animation.b() > 0 && windowInsetsCompat != null) {
            int iD = animation.d();
            this.runningAnimationMask |= iD;
            InterfaceC2441r2 interfaceC2441r2 = (InterfaceC2441r2) C2449t2.f46132a.b(iD);
            if (interfaceC2441r2 != null) {
                C2453u2 c2453u2E = this.insetsValues.e(interfaceC2441r2);
                s.f(c2453u2E);
                C2453u2 c2453u2 = c2453u2E;
                d dVarF = windowInsetsCompat.f(iD);
                long jA = C2421m2.a(((long) dVarF.f25009d) | (((long) dVarF.f25006a) << 48) | (((long) dVarF.f25007b) << 32) | (((long) dVarF.f25008c) << 16));
                long current = c2453u2.getCurrent();
                if (!C2421m2.b(jA, current)) {
                    c2453u2.n(current);
                    c2453u2.o(jA);
                    c2453u2.i(true);
                    k(c2453u2, animation);
                    InterfaceC3834g2 interfaceC3834g2 = this.generation;
                    interfaceC3834g2.k(interfaceC3834g2.g() + 1);
                    g.INSTANCE.m();
                }
            }
        }
        return super.e(animation, bounds);
    }

    public final SnapshotStateList<InterfaceC2452u1> f() {
        return this.displayCutoutRulers;
    }

    public final q0<InterfaceC3848i2<Rect>> g() {
        return this.displayCutouts;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final InterfaceC3834g2 getGeneration() {
        return this.generation;
    }

    public final f1<Object, C2453u2> i() {
        return this.insetsValues;
    }

    @Override // androidx.core.view.b0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat insets) {
        if (this.prepared) {
            this.savedInsets = insets;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return insets;
            }
        } else if (this.runningAnimationMask == 0) {
            l(insets);
        }
        return insets;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        ViewCompat.u0(view, this);
        ViewCompat.A0(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        ViewCompat.u0(view, null);
        ViewCompat.A0(view, null);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.prepared) {
            this.runningAnimationMask = 0;
            this.prepared = false;
            WindowInsetsCompat windowInsetsCompat = this.savedInsets;
            if (windowInsetsCompat != null) {
                l(windowInsetsCompat);
                this.savedInsets = null;
            }
        }
    }
}
