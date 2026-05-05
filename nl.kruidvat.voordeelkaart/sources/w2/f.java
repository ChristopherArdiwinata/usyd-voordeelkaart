package w2;

import com.adyen.threeds2.R;
import kotlin.InterfaceC3702v;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridBeyondBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\bR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\bR\u0014\u0010\u0015\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0016"}, d2 = {"Lw2/f;", "Lx2/v;", "Lw2/i1;", "state", "<init>", "(Lw2/i1;)V", "", "c", "()I", "a", "Lw2/i1;", "getState", "()Lw2/i1;", "itemCount", "", "b", "()Z", "hasVisibleItems", "d", "firstPlacedIndex", "e", "lastPlacedIndex", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f implements InterfaceC3702v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i1 state;

    public f(i1 i1Var) {
        this.state = i1Var;
    }

    @Override // kotlin.InterfaceC3702v
    public int a() {
        return this.state.A().getTotalItemsCount();
    }

    @Override // kotlin.InterfaceC3702v
    public boolean b() {
        return !this.state.A().k().isEmpty();
    }

    @Override // kotlin.InterfaceC3702v
    public int c() {
        if (this.state.A().k().isEmpty()) {
            return 0;
        }
        int iA = q2.e.a(this.state.A());
        int iA2 = i0.a(this.state.A());
        if (iA2 == 0) {
            return 1;
        }
        return f40.k.f(iA / iA2, 1);
    }

    @Override // kotlin.InterfaceC3702v
    public int d() {
        return this.state.v();
    }

    @Override // kotlin.InterfaceC3702v
    public int e() {
        return ((q) kotlin.collections.u.E0(this.state.A().k())).getIndex();
    }
}
