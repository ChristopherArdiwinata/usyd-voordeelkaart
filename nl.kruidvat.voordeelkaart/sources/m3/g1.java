package m3;

import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.p2;
import androidx.compose.ui.platform.q2;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.platform.x2;
import com.adyen.threeds2.R;
import f70.b2;
import kotlin.C3886n5;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC3848i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.n3;
import m3.k1;
import o3.g2;
import o4.m;

/* JADX INFO: compiled from: LegacyAdaptingPlatformTextInputModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\"\u0010\u001d\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0018H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R/\u00105\u001a\u0004\u0018\u00010\u00142\b\u0010/\u001a\u0004\u0018\u00010\u00148V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u0010\u0017R\u0016\u00109\u001a\u0004\u0018\u0001068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lm3/g1;", "Lo4/m$c;", "Landroidx/compose/ui/platform/p2;", "Ln5/h;", "Ln5/v;", "Lm3/k1$a;", "Lm3/k1;", "serviceAdapter", "Lc3/n3;", "legacyTextFieldState", "Lo3/g2;", "textFieldSelectionManager", "<init>", "(Lm3/k1;Lc3/n3;Lo3/g2;)V", "Ll30/j0;", "b3", "(Lm3/k1;)V", "I2", "()V", "J2", "Ll5/a0;", "coordinates", "s", "(Ll5/a0;)V", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/r2;", "Lkotlin/coroutines/Continuation;", "", "", "block", "Lf70/b2;", "V0", "(Lz30/p;)Lf70/b2;", "p", "Lm3/k1;", "q", "Lc3/n3;", "m2", "()Lc3/n3;", "a3", "(Lc3/n3;)V", "r", "Lo3/g2;", "C1", "()Lo3/g2;", "c3", "(Lo3/g2;)V", "<set-?>", "x", "Lz3/i2;", "K0", "()Ll5/a0;", "Z2", "layoutCoordinates", "Landroidx/compose/ui/platform/x2;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/x2;", "softwareKeyboardController", "Landroidx/compose/ui/platform/h3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/h3;", "viewConfiguration", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g1 extends m.c implements p2, n5.h, n5.v, k1.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private k1 serviceAdapter;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private n3 legacyTextFieldState;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private g2 textFieldSelectionManager;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 layoutCoordinates = C3886n5.e(null, null, 2, null);

    /* JADX INFO: compiled from: LegacyAdaptingPlatformTextInputModifierNode.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1", f = "LegacyAdaptingPlatformTextInputModifierNode.kt", l = {137}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f49048a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.p<r2, Continuation<?>, Object> f49050c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.p<? super r2, ? super Continuation<?>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f49050c = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return g1.this.new a(this.f49050c, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f49048a;
            if (i11 == 0) {
                l30.v.b(obj);
                g1 g1Var = g1.this;
                z30.p<r2, Continuation<?>, Object> pVar = this.f49050c;
                this.f49048a = 1;
                if (q2.b(g1Var, pVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public g1(k1 k1Var, n3 n3Var, g2 g2Var) {
        this.serviceAdapter = k1Var;
        this.legacyTextFieldState = n3Var;
        this.textFieldSelectionManager = g2Var;
    }

    private void Z2(InterfaceC2371a0 interfaceC2371a0) {
        this.layoutCoordinates.setValue(interfaceC2371a0);
    }

    @Override // m3.k1.a
    /* JADX INFO: renamed from: C1, reason: from getter */
    public g2 getTextFieldSelectionManager() {
        return this.textFieldSelectionManager;
    }

    @Override // o4.m.c
    public void I2() {
        this.serviceAdapter.j(this);
    }

    @Override // o4.m.c
    public void J2() {
        this.serviceAdapter.l(this);
    }

    @Override // m3.k1.a
    public InterfaceC2371a0 K0() {
        return (InterfaceC2371a0) this.layoutCoordinates.getValue();
    }

    @Override // m3.k1.a
    public b2 V0(z30.p<? super r2, ? super Continuation<?>, ? extends Object> block) {
        if (getIsAttached()) {
            return f70.k.d(y2(), null, f70.q0.UNDISPATCHED, new a(block, null), 1, null);
        }
        return null;
    }

    public void a3(n3 n3Var) {
        this.legacyTextFieldState = n3Var;
    }

    public final void b3(k1 serviceAdapter) {
        if (getIsAttached()) {
            this.serviceAdapter.d();
            this.serviceAdapter.l(this);
        }
        this.serviceAdapter = serviceAdapter;
        if (getIsAttached()) {
            this.serviceAdapter.j(this);
        }
    }

    public void c3(g2 g2Var) {
        this.textFieldSelectionManager = g2Var;
    }

    @Override // m3.k1.a
    public x2 getSoftwareKeyboardController() {
        return (x2) n5.i.a(this, androidx.compose.ui.platform.c1.r());
    }

    @Override // m3.k1.a
    public h3 getViewConfiguration() {
        return (h3) n5.i.a(this, androidx.compose.ui.platform.c1.u());
    }

    @Override // m3.k1.a
    /* JADX INFO: renamed from: m2, reason: from getter */
    public n3 getLegacyTextFieldState() {
        return this.legacyTextFieldState;
    }

    @Override // n5.v
    public void s(InterfaceC2371a0 coordinates) {
        Z2(coordinates);
    }
}
