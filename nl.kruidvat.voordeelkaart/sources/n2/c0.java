package n2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Ln2/c0;", "Ln5/z0;", "Ln2/h0;", "Lr2/m;", "interactionSource", "Ln2/t1;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "", "onClickLabel", "Lu5/l;", "role", "Lkotlin/Function0;", "Ll30/j0;", "onClick", "<init>", "(Lr2/m;Ln2/t1;ZZLjava/lang/String;Lu5/l;Lz30/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "()Ln2/h0;", "node", "g", "(Ln2/h0;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Lr2/m;", "e", "Ln2/t1;", "f", "Z", "h", "Ljava/lang/String;", "i", "Lu5/l;", "j", "Lz30/a;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class c0 extends n5.z0<h0> {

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

    public /* synthetic */ c0(r2.m mVar, t1 t1Var, boolean z11, boolean z12, String str, u5.l lVar, z30.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, t1Var, z11, z12, str, lVar, aVar);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public h0 a() {
        return new h0(this.interactionSource, this.indicationNodeFactory, this.useLocalIndication, this.enabled, this.onClickLabel, this.role, this.onClick, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || c0.class != other.getClass()) {
            return false;
        }
        c0 c0Var = (c0) other;
        return kotlin.jvm.internal.s.e(this.interactionSource, c0Var.interactionSource) && kotlin.jvm.internal.s.e(this.indicationNodeFactory, c0Var.indicationNodeFactory) && this.useLocalIndication == c0Var.useLocalIndication && this.enabled == c0Var.enabled && kotlin.jvm.internal.s.e(this.onClickLabel, c0Var.onClickLabel) && kotlin.jvm.internal.s.e(this.role, c0Var.role) && this.onClick == c0Var.onClick;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(h0 node) {
        node.P3(this.interactionSource, this.indicationNodeFactory, this.useLocalIndication, this.enabled, this.onClickLabel, this.role, this.onClick);
    }

    public int hashCode() {
        r2.m mVar = this.interactionSource;
        int iHashCode = (mVar != null ? mVar.hashCode() : 0) * 31;
        t1 t1Var = this.indicationNodeFactory;
        int iHashCode2 = (((((iHashCode + (t1Var != null ? t1Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.useLocalIndication)) * 31) + Boolean.hashCode(this.enabled)) * 31;
        String str = this.onClickLabel;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        u5.l lVar = this.role;
        return ((iHashCode3 + (lVar != null ? u5.l.n(lVar.getValue()) : 0)) * 31) + this.onClick.hashCode();
    }

    private c0(r2.m mVar, t1 t1Var, boolean z11, boolean z12, String str, u5.l lVar, z30.a<l30.j0> aVar) {
        this.interactionSource = mVar;
        this.indicationNodeFactory = t1Var;
        this.useLocalIndication = z11;
        this.enabled = z12;
        this.onClickLabel = str;
        this.role = lVar;
        this.onClick = aVar;
    }
}
