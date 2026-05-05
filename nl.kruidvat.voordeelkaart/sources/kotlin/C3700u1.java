package kotlin;

import com.adyen.threeds2.R;
import kotlin.EnumC2622y1;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import n5.z0;
import z30.a;

/* JADX INFO: renamed from: x2.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*¨\u0006-"}, d2 = {"Lx2/u1;", "Ln5/z0;", "Lx2/a2;", "Lkotlin/Function0;", "Lx2/n0;", "itemProviderLambda", "Lx2/s1;", "state", "Lp2/y1;", "orientation", "", "userScrollEnabled", "reverseScrolling", "<init>", "(Lz30/a;Lx2/s1;Lp2/y1;ZZ)V", "c", "()Lx2/a2;", "node", "Ll30/j0;", "g", "(Lx2/a2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Lz30/a;", "getItemProviderLambda", "()Lz30/a;", "e", "Lx2/s1;", "getState", "()Lx2/s1;", "f", "Lp2/y1;", "getOrientation", "()Lp2/y1;", "Z", "getUserScrollEnabled", "()Z", "h", "getReverseScrolling", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3700u1 extends z0<C3615a2> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final a<InterfaceC3671n0> itemProviderLambda;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3692s1 state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final EnumC2622y1 orientation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean userScrollEnabled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseScrolling;

    /* JADX WARN: Multi-variable type inference failed */
    public C3700u1(a<? extends InterfaceC3671n0> aVar, InterfaceC3692s1 interfaceC3692s1, EnumC2622y1 enumC2622y1, boolean z11, boolean z12) {
        this.itemProviderLambda = aVar;
        this.state = interfaceC3692s1;
        this.orientation = enumC2622y1;
        this.userScrollEnabled = z11;
        this.reverseScrolling = z12;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C3615a2 a() {
        return new C3615a2(this.itemProviderLambda, this.state, this.orientation, this.userScrollEnabled, this.reverseScrolling);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C3700u1)) {
            return false;
        }
        C3700u1 c3700u1 = (C3700u1) other;
        return this.itemProviderLambda == c3700u1.itemProviderLambda && s.e(this.state, c3700u1.state) && this.orientation == c3700u1.orientation && this.userScrollEnabled == c3700u1.userScrollEnabled && this.reverseScrolling == c3700u1.reverseScrolling;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(C3615a2 node) {
        node.j3(this.itemProviderLambda, this.state, this.orientation, this.userScrollEnabled, this.reverseScrolling);
    }

    public int hashCode() {
        return (((((((this.itemProviderLambda.hashCode() * 31) + this.state.hashCode()) * 31) + this.orientation.hashCode()) * 31) + Boolean.hashCode(this.userScrollEnabled)) * 31) + Boolean.hashCode(this.reverseScrolling);
    }
}
