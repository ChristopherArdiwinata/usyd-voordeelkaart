package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import h5.m0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import n5.z0;
import r2.m;
import u4.e;
import z30.l;
import z30.q;

/* JADX INFO: renamed from: p2.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Draggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0012\b\u0001\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00011B\u008d\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012(\u0010\u0012\u001a$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f\u0012(\u0010\u0014\u001a$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f\u0012\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010(R6\u0010\u0012\u001a$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R6\u0010\u0014\u001a$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010(¨\u00062"}, d2 = {"Lp2/c1;", "Ln5/z0;", "Lp2/g1;", "Lp2/h1;", "state", "Lp2/y1;", "orientation", "", "enabled", "Lr2/m;", "interactionSource", "startDragImmediately", "Lkotlin/Function3;", "Lf70/o0;", "Lu4/e;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "onDragStarted", "", "onDragStopped", "reverseDirection", "<init>", "(Lp2/h1;Lp2/y1;ZLr2/m;ZLz30/q;Lz30/q;Z)V", "m", "()Lp2/g1;", "node", "n", "(Lp2/g1;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Lp2/h1;", "e", "Lp2/y1;", "f", "Z", "g", "Lr2/m;", "h", "i", "Lz30/q;", "j", "k", "l", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2525c1 extends z0<C2545g1> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final l<m0, Boolean> f59512m = new l() { // from class: p2.b1
        @Override // z30.l
        public final Object invoke(Object obj) {
            return Boolean.valueOf(C2525c1.g((m0) obj));
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2550h1 state;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final EnumC2622y1 orientation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final m interactionSource;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean startDragImmediately;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final q<o0, e, Continuation<? super j0>, Object> onDragStarted;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final q<o0, Float, Continuation<? super j0>, Object> onDragStopped;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseDirection;

    /* JADX WARN: Multi-variable type inference failed */
    public C2525c1(InterfaceC2550h1 interfaceC2550h1, EnumC2622y1 enumC2622y1, boolean z11, m mVar, boolean z12, q<? super o0, ? super e, ? super Continuation<? super j0>, ? extends Object> qVar, q<? super o0, ? super Float, ? super Continuation<? super j0>, ? extends Object> qVar2, boolean z13) {
        this.state = interfaceC2550h1;
        this.orientation = enumC2622y1;
        this.enabled = z11;
        this.interactionSource = mVar;
        this.startDragImmediately = z12;
        this.onDragStarted = qVar;
        this.onDragStopped = qVar2;
        this.reverseDirection = z13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(m0 m0Var) {
        return true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || C2525c1.class != other.getClass()) {
            return false;
        }
        C2525c1 c2525c1 = (C2525c1) other;
        return s.e(this.state, c2525c1.state) && this.orientation == c2525c1.orientation && this.enabled == c2525c1.enabled && s.e(this.interactionSource, c2525c1.interactionSource) && this.startDragImmediately == c2525c1.startDragImmediately && s.e(this.onDragStarted, c2525c1.onDragStarted) && s.e(this.onDragStopped, c2525c1.onDragStopped) && this.reverseDirection == c2525c1.reverseDirection;
    }

    public int hashCode() {
        int iHashCode = ((((this.state.hashCode() * 31) + this.orientation.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
        m mVar = this.interactionSource;
        return ((((((((iHashCode + (mVar != null ? mVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.startDragImmediately)) * 31) + this.onDragStarted.hashCode()) * 31) + this.onDragStopped.hashCode()) * 31) + Boolean.hashCode(this.reverseDirection);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C2545g1 a() {
        return new C2545g1(this.state, f59512m, this.orientation, this.enabled, this.interactionSource, this.startDragImmediately, this.onDragStarted, this.onDragStopped, this.reverseDirection);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void b(C2545g1 node) {
        node.i4(this.state, f59512m, this.orientation, this.enabled, this.interactionSource, this.startDragImmediately, this.onDragStarted, this.onDragStopped, this.reverseDirection);
    }
}
