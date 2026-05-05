package n2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u007f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010(R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010*R\u001c\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u001c\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010.R\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010(¨\u00063"}, d2 = {"Ln2/k0;", "Ln5/z0;", "Ln2/m0;", "Lr2/m;", "interactionSource", "Ln2/t1;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "", "onClickLabel", "Lu5/l;", "role", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "onLongClickLabel", "onLongClick", "onDoubleClick", "hapticFeedbackEnabled", "<init>", "(Lr2/m;Ln2/t1;ZZLjava/lang/String;Lu5/l;Lz30/a;Ljava/lang/String;Lz30/a;Lz30/a;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "()Ln2/m0;", "node", "g", "(Ln2/m0;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Lr2/m;", "e", "Ln2/t1;", "f", "Z", "h", "Ljava/lang/String;", "i", "Lu5/l;", "j", "Lz30/a;", "k", "l", "m", "n", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class k0 extends n5.z0<m0> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final r2.m interactionSource;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final t1 indicationNodeFactory;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean useLocalIndication;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean enabled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final String onClickLabel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final u5.l role;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final z30.a<l30.j0> onClick;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String onLongClickLabel;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final z30.a<l30.j0> onLongClick;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final z30.a<l30.j0> onDoubleClick;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final boolean hapticFeedbackEnabled;

    public /* synthetic */ k0(r2.m mVar, t1 t1Var, boolean z11, boolean z12, String str, u5.l lVar, z30.a aVar, String str2, z30.a aVar2, z30.a aVar3, boolean z13, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, t1Var, z11, z12, str, lVar, aVar, str2, aVar2, aVar3, z13);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m0 a() {
        return new m0(this.onClick, this.onLongClickLabel, this.onLongClick, this.onDoubleClick, this.hapticFeedbackEnabled, this.interactionSource, this.indicationNodeFactory, this.useLocalIndication, this.enabled, this.onClickLabel, this.role, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || k0.class != other.getClass()) {
            return false;
        }
        k0 k0Var = (k0) other;
        return kotlin.jvm.internal.s.e(this.interactionSource, k0Var.interactionSource) && kotlin.jvm.internal.s.e(this.indicationNodeFactory, k0Var.indicationNodeFactory) && this.useLocalIndication == k0Var.useLocalIndication && this.enabled == k0Var.enabled && kotlin.jvm.internal.s.e(this.onClickLabel, k0Var.onClickLabel) && kotlin.jvm.internal.s.e(this.role, k0Var.role) && this.onClick == k0Var.onClick && kotlin.jvm.internal.s.e(this.onLongClickLabel, k0Var.onLongClickLabel) && this.onLongClick == k0Var.onLongClick && this.onDoubleClick == k0Var.onDoubleClick && this.hapticFeedbackEnabled == k0Var.hapticFeedbackEnabled;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(m0 node) {
        node.V3(this.hapticFeedbackEnabled);
        node.W3(this.onClick, this.onLongClickLabel, this.onLongClick, this.onDoubleClick, this.interactionSource, this.indicationNodeFactory, this.useLocalIndication, this.enabled, this.onClickLabel, this.role);
    }

    public int hashCode() {
        r2.m mVar = this.interactionSource;
        int iHashCode = (mVar != null ? mVar.hashCode() : 0) * 31;
        t1 t1Var = this.indicationNodeFactory;
        int iHashCode2 = (((((iHashCode + (t1Var != null ? t1Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.useLocalIndication)) * 31) + Boolean.hashCode(this.enabled)) * 31;
        String str = this.onClickLabel;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        u5.l lVar = this.role;
        int iN = (((iHashCode3 + (lVar != null ? u5.l.n(lVar.getValue()) : 0)) * 31) + this.onClick.hashCode()) * 31;
        String str2 = this.onLongClickLabel;
        int iHashCode4 = (iN + (str2 != null ? str2.hashCode() : 0)) * 31;
        z30.a<l30.j0> aVar = this.onLongClick;
        int iHashCode5 = (iHashCode4 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        z30.a<l30.j0> aVar2 = this.onDoubleClick;
        return ((iHashCode5 + (aVar2 != null ? aVar2.hashCode() : 0)) * 31) + Boolean.hashCode(this.hapticFeedbackEnabled);
    }

    private k0(r2.m mVar, t1 t1Var, boolean z11, boolean z12, String str, u5.l lVar, z30.a<l30.j0> aVar, String str2, z30.a<l30.j0> aVar2, z30.a<l30.j0> aVar3, boolean z13) {
        this.interactionSource = mVar;
        this.indicationNodeFactory = t1Var;
        this.useLocalIndication = z11;
        this.enabled = z12;
        this.onClickLabel = str;
        this.role = lVar;
        this.onClick = aVar;
        this.onLongClickLabel = str2;
        this.onLongClick = aVar2;
        this.onDoubleClick = aVar3;
        this.hapticFeedbackEnabled = z13;
    }
}
