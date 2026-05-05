package u5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import n5.z0;

/* JADX INFO: compiled from: SemanticsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lu5/b;", "Ln5/z0;", "Lu5/f;", "Lu5/v;", "", "mergeDescendants", "Lkotlin/Function1;", "Lu5/i0;", "Ll30/j0;", "properties", "<init>", "(ZLz30/l;)V", "c", "()Lu5/f;", "node", "g", "(Lu5/f;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Z", "getMergeDescendants", "()Z", "e", "Lz30/l;", "getProperties", "()Lz30/l;", "Lu5/q;", "i", "()Lu5/q;", "semanticsConfiguration", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends z0<f> implements v {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean mergeDescendants;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.l<i0, l30.j0> properties;

    /* JADX WARN: Multi-variable type inference failed */
    public b(boolean z11, z30.l<? super i0, l30.j0> lVar) {
        this.mergeDescendants = z11;
        this.properties = lVar;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f a() {
        return new f(this.mergeDescendants, false, this.properties);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return this.mergeDescendants == bVar.mergeDescendants && this.properties == bVar.properties;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(f node) {
        node.Z2(this.mergeDescendants);
        node.a3(this.properties);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.mergeDescendants) * 31) + this.properties.hashCode();
    }

    @Override // u5.v
    public q i() {
        q qVar = new q();
        qVar.t(this.mergeDescendants);
        this.properties.invoke(qVar);
        return qVar;
    }
}
