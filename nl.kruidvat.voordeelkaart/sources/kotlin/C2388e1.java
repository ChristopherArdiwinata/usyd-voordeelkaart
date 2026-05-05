package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import n5.z0;
import z30.l;

/* JADX INFO: renamed from: l5.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: OnGloballyPositionedModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Ll5/e1;", "Ln5/z0;", "Ll5/h1;", "Lkotlin/Function1;", "Ll5/a0;", "Ll30/j0;", "onGloballyPositioned", "<init>", "(Lz30/l;)V", "c", "()Ll5/h1;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "node", "g", "(Ll5/h1;)V", "d", "Lz30/l;", "getOnGloballyPositioned", "()Lz30/l;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2388e1 extends z0<C2400h1> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l<InterfaceC2371a0, j0> onGloballyPositioned;

    /* JADX WARN: Multi-variable type inference failed */
    public C2388e1(l<? super InterfaceC2371a0, j0> lVar) {
        this.onGloballyPositioned = lVar;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2400h1 a() {
        return new C2400h1(this.onGloballyPositioned);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof C2388e1) && this.onGloballyPositioned == ((C2388e1) other).onGloballyPositioned;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(C2400h1 node) {
        node.Z2(this.onGloballyPositioned);
    }

    public int hashCode() {
        return this.onGloballyPositioned.hashCode();
    }
}
