package v2;

import com.adyen.threeds2.R;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyItemScopeImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lv2/e1;", "Ln5/z0;", "Lv2/g1;", "", "fraction", "Lz3/t5;", "", "widthState", "heightState", "", "inspectorName", "<init>", "(FLz3/t5;Lz3/t5;Ljava/lang/String;)V", "c", "()Lv2/g1;", "node", "Ll30/j0;", "g", "(Lv2/g1;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "d", "F", "getFraction", "()F", "e", "Lz3/t5;", "getWidthState", "()Lz3/t5;", "f", "getHeightState", "Ljava/lang/String;", "getInspectorName", "()Ljava/lang/String;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class e1 extends n5.z0<g1> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float fraction;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5<Integer> widthState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5<Integer> heightState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String inspectorName;

    public e1(float f11, InterfaceC3928t5<Integer> interfaceC3928t5, InterfaceC3928t5<Integer> interfaceC3928t52, String str) {
        this.fraction = f11;
        this.widthState = interfaceC3928t5;
        this.heightState = interfaceC3928t52;
        this.inspectorName = str;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g1 a() {
        return new g1(this.fraction, this.widthState, this.heightState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) other;
        return this.fraction == e1Var.fraction && kotlin.jvm.internal.s.e(this.widthState, e1Var.widthState) && kotlin.jvm.internal.s.e(this.heightState, e1Var.heightState);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(g1 node) {
        node.b3(this.fraction);
        node.d3(this.widthState);
        node.c3(this.heightState);
    }

    public int hashCode() {
        InterfaceC3928t5<Integer> interfaceC3928t5 = this.widthState;
        int iHashCode = (interfaceC3928t5 != null ? interfaceC3928t5.hashCode() : 0) * 31;
        InterfaceC3928t5<Integer> interfaceC3928t52 = this.heightState;
        return ((iHashCode + (interfaceC3928t52 != null ? interfaceC3928t52.hashCode() : 0)) * 31) + Float.hashCode(this.fraction);
    }

    public /* synthetic */ e1(float f11, InterfaceC3928t5 interfaceC3928t5, InterfaceC3928t5 interfaceC3928t52, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f11, (i11 & 2) != 0 ? null : interfaceC3928t5, (i11 & 4) != 0 ? null : interfaceC3928t52, str);
    }
}
