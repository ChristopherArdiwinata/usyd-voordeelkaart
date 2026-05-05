package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import l6.s;
import n5.z0;
import z30.l;

/* JADX INFO: renamed from: l5.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OnRemeasuredModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ll5/m1;", "Ln5/z0;", "Ll5/n1;", "Lkotlin/Function1;", "Ll6/s;", "Ll30/j0;", "onSizeChanged", "<init>", "(Lz30/l;)V", "c", "()Ll5/n1;", "node", "g", "(Ll5/n1;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Lz30/l;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2420m1 extends z0<C2424n1> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l<s, j0> onSizeChanged;

    /* JADX WARN: Multi-variable type inference failed */
    public C2420m1(l<? super s, j0> lVar) {
        this.onSizeChanged = lVar;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2424n1 a() {
        return new C2424n1(this.onSizeChanged);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof C2420m1) && this.onSizeChanged == ((C2420m1) other).onSizeChanged;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(C2424n1 node) {
        node.Z2(this.onSizeChanged);
    }

    public int hashCode() {
        return this.onSizeChanged.hashCode();
    }
}
