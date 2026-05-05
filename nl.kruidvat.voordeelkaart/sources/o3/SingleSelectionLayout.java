package o3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: o3.w1, reason: from toString */
/* JADX INFO: compiled from: SelectionLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000 (2\u00020\u0001:\u0001\u0018B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u0014\u0010&\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001eR\u0014\u0010*\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010,R\u0014\u00100\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010,R\u0014\u00101\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010,¨\u00062"}, d2 = {"Lo3/w1;", "Lo3/g1;", "", "isStartHandle", "", "startSlot", "endSlot", "Lo3/l0;", "previousSelection", "Lo3/j0;", "info", "<init>", "(ZIILo3/l0;Lo3/j0;)V", "Lkotlin/Function1;", "Ll30/j0;", "block", "i", "(Lz30/l;)V", "other", "g", "(Lo3/g1;)Z", "", "toString", "()Ljava/lang/String;", "a", "Z", "b", "()Z", "I", "l", "()I", "c", "e", "d", "Lo3/l0;", "h", "()Lo3/l0;", "Lo3/j0;", "size", "Lo3/p;", "f", "()Lo3/p;", "crossStatus", "k", "()Lo3/j0;", "startInfo", "j", "endInfo", "currentInfo", "firstInfo", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class SingleSelectionLayout implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isStartHandle;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int startSlot;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int endSlot;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Selection previousSelection;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final j0 info;

    public SingleSelectionLayout(boolean z11, int i11, int i12, Selection selection, j0 j0Var) {
        this.isStartHandle = z11;
        this.startSlot = i11;
        this.endSlot = i12;
        this.previousSelection = selection;
        this.info = j0Var;
    }

    @Override // o3.g1
    public int a() {
        return 1;
    }

    @Override // o3.g1
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getIsStartHandle() {
        return this.isStartHandle;
    }

    @Override // o3.g1
    /* JADX INFO: renamed from: c, reason: from getter */
    public j0 getInfo() {
        return this.info;
    }

    @Override // o3.g1
    public j0 d() {
        return this.info;
    }

    @Override // o3.g1
    /* JADX INFO: renamed from: e, reason: from getter */
    public int getEndSlot() {
        return this.endSlot;
    }

    @Override // o3.g1
    public p f() {
        return getStartSlot() < getEndSlot() ? p.NOT_CROSSED : getStartSlot() > getEndSlot() ? p.CROSSED : this.info.d();
    }

    @Override // o3.g1
    public boolean g(g1 other) {
        if (getPreviousSelection() == null || other == null || !(other instanceof SingleSelectionLayout)) {
            return true;
        }
        SingleSelectionLayout singleSelectionLayout = (SingleSelectionLayout) other;
        return (getStartSlot() == singleSelectionLayout.getStartSlot() && getEndSlot() == singleSelectionLayout.getEndSlot() && getIsStartHandle() == singleSelectionLayout.getIsStartHandle() && !this.info.m(singleSelectionLayout.info)) ? false : true;
    }

    @Override // o3.g1
    /* JADX INFO: renamed from: h, reason: from getter */
    public Selection getPreviousSelection() {
        return this.previousSelection;
    }

    @Override // o3.g1
    public j0 j() {
        return this.info;
    }

    @Override // o3.g1
    public j0 k() {
        return this.info;
    }

    @Override // o3.g1
    /* JADX INFO: renamed from: l, reason: from getter */
    public int getStartSlot() {
        return this.startSlot;
    }

    public String toString() {
        return "SingleSelectionLayout(isStartHandle=" + getIsStartHandle() + ", crossed=" + f() + ", info=\n\t" + this.info + ')';
    }

    @Override // o3.g1
    public void i(z30.l<? super j0, l30.j0> block) {
    }
}
