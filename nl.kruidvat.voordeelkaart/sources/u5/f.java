package u5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import n5.a2;
import o4.m;

/* JADX INFO: compiled from: SemanticsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\b*\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0005\u0010\u0011\"\u0004\b\u0015\u0010\u0013R.\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0011R\u0014\u0010\u001f\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0011¨\u0006 "}, d2 = {"Lu5/f;", "Lo4/m$c;", "Ln5/a2;", "", "mergeDescendants", "isClearingSemantics", "Lkotlin/Function1;", "Lu5/i0;", "Ll30/j0;", "properties", "<init>", "(ZZLz30/l;)V", "s2", "(Lu5/i0;)V", "p", "Z", "getMergeDescendants", "()Z", "Z2", "(Z)V", "q", "setClearingSemantics", "r", "Lz30/l;", "getProperties", "()Lz30/l;", "a3", "(Lz30/l;)V", "n0", "shouldClearDescendantSemantics", "o2", "shouldMergeDescendantSemantics", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f extends m.c implements a2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean mergeDescendants;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isClearingSemantics;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super i0, l30.j0> properties;

    public f(boolean z11, boolean z12, z30.l<? super i0, l30.j0> lVar) {
        this.mergeDescendants = z11;
        this.isClearingSemantics = z12;
        this.properties = lVar;
    }

    public final void Z2(boolean z11) {
        this.mergeDescendants = z11;
    }

    public final void a3(z30.l<? super i0, l30.j0> lVar) {
        this.properties = lVar;
    }

    @Override // n5.a2
    /* JADX INFO: renamed from: n0, reason: from getter */
    public boolean getIsClearingSemantics() {
        return this.isClearingSemantics;
    }

    @Override // n5.a2
    /* JADX INFO: renamed from: o2, reason: from getter */
    public boolean getMergeDescendants() {
        return this.mergeDescendants;
    }

    @Override // n5.a2
    public void s2(i0 i0Var) {
        this.properties.invoke(i0Var);
    }
}
