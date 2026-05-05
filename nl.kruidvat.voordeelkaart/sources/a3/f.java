package a3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import n2.t1;
import n5.z0;
import r2.m;
import u5.l;

/* JADX INFO: compiled from: Toggleable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BQ\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"La3/f;", "Ln5/z0;", "La3/k;", "", "value", "Lr2/m;", "interactionSource", "Ln2/t1;", "indicationNodeFactory", "useLocalIndication", "enabled", "Lu5/l;", "role", "Lkotlin/Function1;", "Ll30/j0;", "onValueChange", "<init>", "(ZLr2/m;Ln2/t1;ZZLu5/l;Lz30/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "()La3/k;", "node", "g", "(La3/k;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Z", "e", "Lr2/m;", "f", "Ln2/t1;", "h", "i", "Lu5/l;", "j", "Lz30/l;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class f extends z0<k> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean value;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final m interactionSource;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final t1 indicationNodeFactory;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean useLocalIndication;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final l role;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Boolean, j0> onValueChange;

    public /* synthetic */ f(boolean z11, m mVar, t1 t1Var, boolean z12, boolean z13, l lVar, z30.l lVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, mVar, t1Var, z12, z13, lVar, lVar2);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public k a() {
        return new k(this.value, this.interactionSource, this.indicationNodeFactory, this.useLocalIndication, this.enabled, this.role, this.onValueChange, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || f.class != other.getClass()) {
            return false;
        }
        f fVar = (f) other;
        return this.value == fVar.value && s.e(this.interactionSource, fVar.interactionSource) && s.e(this.indicationNodeFactory, fVar.indicationNodeFactory) && this.useLocalIndication == fVar.useLocalIndication && this.enabled == fVar.enabled && s.e(this.role, fVar.role) && this.onValueChange == fVar.onValueChange;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(k node) {
        node.W3(this.value, this.interactionSource, this.indicationNodeFactory, this.useLocalIndication, this.enabled, this.role, this.onValueChange);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.value) * 31;
        m mVar = this.interactionSource;
        int iHashCode2 = (iHashCode + (mVar != null ? mVar.hashCode() : 0)) * 31;
        t1 t1Var = this.indicationNodeFactory;
        int iHashCode3 = (((((iHashCode2 + (t1Var != null ? t1Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.useLocalIndication)) * 31) + Boolean.hashCode(this.enabled)) * 31;
        l lVar = this.role;
        return ((iHashCode3 + (lVar != null ? l.n(lVar.getValue()) : 0)) * 31) + this.onValueChange.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private f(boolean z11, m mVar, t1 t1Var, boolean z12, boolean z13, l lVar, z30.l<? super Boolean, j0> lVar2) {
        this.value = z11;
        this.interactionSource = mVar;
        this.indicationNodeFactory = t1Var;
        this.useLocalIndication = z12;
        this.enabled = z13;
        this.role = lVar;
        this.onValueChange = lVar2;
    }
}
