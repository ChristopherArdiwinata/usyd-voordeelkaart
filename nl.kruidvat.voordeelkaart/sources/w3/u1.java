package w3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: ChildParentSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u0006*\u00020\u0005¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\tR\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lw3/u1;", "Lo4/m$c;", "Ln5/i2;", "Ln5/a2;", "Lkotlin/Function1;", "Lu5/i0;", "Ll30/j0;", "properties", "<init>", "(Lz30/l;)V", "s2", "(Lu5/i0;)V", "Z2", "a3", "()V", "p", "Lz30/l;", "getProperties", "()Lz30/l;", "b3", "", "q", "Z", "semanticsConsumed", "", "r", "Ljava/lang/Object;", "U", "()Ljava/lang/Object;", "traverseKey", "o2", "()Z", "shouldMergeDescendantSemantics", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u1 extends m.c implements n5.i2, n5.a2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super u5.i0, l30.j0> properties;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean semanticsConsumed;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Object traverseKey = w1.f82806a;

    public u1(z30.l<? super u5.i0, l30.j0> lVar) {
        this.properties = lVar;
    }

    @Override // n5.i2
    /* JADX INFO: renamed from: U, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    public final void Z2(u5.i0 i0Var) {
        this.semanticsConsumed = true;
        this.properties.invoke(i0Var);
        n5.b2.b(this);
    }

    public final void a3() {
        this.semanticsConsumed = false;
        n5.b2.b(this);
    }

    public final void b3(z30.l<? super u5.i0, l30.j0> lVar) {
        this.properties = lVar;
    }

    @Override // n5.a2
    /* JADX INFO: renamed from: o2 */
    public boolean getMergeDescendants() {
        return true;
    }

    @Override // n5.a2
    public void s2(u5.i0 i0Var) {
        if (this.semanticsConsumed) {
            return;
        }
        this.properties.invoke(i0Var);
    }
}
