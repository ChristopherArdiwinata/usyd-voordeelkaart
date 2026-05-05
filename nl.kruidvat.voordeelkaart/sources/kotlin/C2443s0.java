package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import n5.f1;
import n5.t0;
import z30.a;

/* JADX INFO: renamed from: l5.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LookaheadScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0003*\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\t\u0010\u0006¨\u0006\r"}, d2 = {"Ll5/s0;", "Ll5/r0;", "Lkotlin/Function0;", "Ll5/a0;", "scopeCoordinates", "<init>", "(Lz30/a;)V", "d", "(Ll5/a0;)Ll5/a0;", "a", "Lz30/a;", "getScopeCoordinates", "()Lz30/a;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2443s0 implements InterfaceC2439r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private a<? extends InterfaceC2371a0> scopeCoordinates;

    /* JADX WARN: Multi-variable type inference failed */
    public C2443s0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final void a(a<? extends InterfaceC2371a0> aVar) {
        this.scopeCoordinates = aVar;
    }

    @Override // kotlin.InterfaceC2439r0
    public InterfaceC2371a0 d(InterfaceC2371a0 interfaceC2371a0) {
        C2431p0 c2431p0P2;
        C2431p0 c2431p0 = interfaceC2371a0 instanceof C2431p0 ? (C2431p0) interfaceC2371a0 : null;
        if (c2431p0 != null) {
            return c2431p0;
        }
        s.g(interfaceC2371a0, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        f1 f1Var = (f1) interfaceC2371a0;
        t0 t0VarT2 = f1Var.getLookaheadDelegate();
        return (t0VarT2 == null || (c2431p0P2 = t0VarT2.getLookaheadLayoutCoordinates()) == null) ? f1Var : c2431p0P2;
    }

    public C2443s0(a<? extends InterfaceC2371a0> aVar) {
        this.scopeCoordinates = aVar;
    }

    public /* synthetic */ C2443s0(a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : aVar);
    }
}
