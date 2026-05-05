package androidx.compose.ui.viewinterop;

import com.adyen.threeds2.R;
import kotlin.C2440r1;
import kotlin.InterfaceC2436q1;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.u;
import l30.j0;
import n5.k1;
import n5.l1;
import t4.k0;
import t4.o0;

/* JADX INFO: compiled from: FocusGroupNode.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0005R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/viewinterop/l;", "Ln5/m;", "Ln5/k1;", "Ln5/h;", "<init>", "()V", "Lt4/k0;", "previousState", "currentState", "Ll30/j0;", "g3", "(Lt4/k0;Lt4/k0;)V", "Ll5/q1;", "h3", "()Ll5/q1;", "M0", "Lt4/o0;", "r", "Lt4/o0;", "focusTargetNode", "Ll5/q1$a;", "x", "Ll5/q1$a;", "pinnedHandle", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class l extends n5.m implements k1, n5.h {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final o0 focusTargetNode = (o0) Z2(new o0(0, true, new a(this), null, 9, null));

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2436q1.a pinnedHandle;

    /* JADX INFO: compiled from: FocusGroupNode.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a extends p implements z30.p<k0, k0, j0> {
        a(Object obj) {
            super(2, obj, l.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0);
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(k0 k0Var, k0 k0Var2) {
            m(k0Var, k0Var2);
            return j0.f45804a;
        }

        public final void m(k0 k0Var, k0 k0Var2) {
            ((l) this.receiver).g3(k0Var, k0Var2);
        }
    }

    /* JADX INFO: compiled from: FocusGroupNode.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0<InterfaceC2436q1> f5121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l f5122c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(n0<InterfaceC2436q1> n0Var, l lVar) {
            super(0);
            this.f5121b = n0Var;
            this.f5122c = lVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
        public final void a() {
            this.f5121b.f45123a = n5.i.a(this.f5122c, C2440r1.a());
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g3(k0 previousState, k0 currentState) {
        boolean zA;
        if (o4.i.isPinningFocusedAndroidViewsEnabled && getIsAttached() && (zA = currentState.a()) != previousState.a()) {
            if (zA) {
                InterfaceC2436q1 interfaceC2436q1H3 = h3();
                this.pinnedHandle = interfaceC2436q1H3 != null ? interfaceC2436q1H3.b() : null;
            } else {
                InterfaceC2436q1.a aVar = this.pinnedHandle;
                if (aVar != null) {
                    aVar.a();
                }
                this.pinnedHandle = null;
            }
        }
    }

    private final InterfaceC2436q1 h3() {
        n0 n0Var = new n0();
        l1.a(this, new b(n0Var, this));
        return (InterfaceC2436q1) n0Var.f45123a;
    }

    @Override // n5.k1
    public void M0() {
        InterfaceC2436q1 interfaceC2436q1H3 = h3();
        if (this.focusTargetNode.d0().a()) {
            InterfaceC2436q1.a aVar = this.pinnedHandle;
            if (aVar != null) {
                aVar.a();
            }
            this.pinnedHandle = interfaceC2436q1H3 != null ? interfaceC2436q1H3.b() : null;
        }
    }
}
