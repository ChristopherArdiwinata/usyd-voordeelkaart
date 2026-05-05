package l4;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotStateList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\b\u0000\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010 \u001a\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Ll4/d0;", "T", "Ll4/k0;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Lc4/e;", "list", "<init>", "(JLc4/e;)V", "value", "Ll30/j0;", "c", "(Ll4/k0;)V", "d", "()Ll4/k0;", "e", "(J)Ll4/k0;", "Lc4/e;", "j", "()Lc4/e;", "m", "(Lc4/e;)V", "", "I", "k", "()I", "n", "(I)V", "modification", "l", "o", "structuralChange", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0<T> extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private c4.e<? extends T> list;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int modification;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int structuralChange;

    public d0(long j11, c4.e<? extends T> eVar) {
        super(j11);
        this.list = eVar;
    }

    @Override // l4.k0
    public void c(k0 value) {
        synchronized (v.f45880a) {
            kotlin.jvm.internal.s.g(value, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>");
            this.list = ((d0) value).list;
            this.modification = ((d0) value).modification;
            this.structuralChange = ((d0) value).structuralChange;
            l30.j0 j0Var = l30.j0.f45804a;
        }
    }

    @Override // l4.k0
    public k0 d() {
        return e(androidx.compose.runtime.snapshots.j.K().getSnapshotId());
    }

    @Override // l4.k0
    public k0 e(long snapshotId) {
        return new d0(snapshotId, this.list);
    }

    public final c4.e<T> j() {
        return this.list;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getModification() {
        return this.modification;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getStructuralChange() {
        return this.structuralChange;
    }

    public final void m(c4.e<? extends T> eVar) {
        this.list = eVar;
    }

    public final void n(int i11) {
        this.modification = i11;
    }

    public final void o(int i11) {
        this.structuralChange = i11;
    }
}
