package w70;

import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import u70.l;
import u70.m;

/* JADX INFO: compiled from: Enums.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R!\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lw70/f0;", "Lw70/f2;", "", "name", "", "elementsCount", "<init>", "(Ljava/lang/String;I)V", "index", "Lu70/f;", "g", "(I)Lu70/f;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "Lu70/l;", "m", "Lu70/l;", "getKind", "()Lu70/l;", "kind", "", "n", "Ll30/m;", "y", "()[Lu70/f;", "elementDescriptors", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 extends f2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final u70.l kind;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final l30.m elementDescriptors;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(final String name, final int i11) {
        super(name, null, i11, 2, null);
        kotlin.jvm.internal.s.i(name, "name");
        this.kind = l.b.f75371a;
        this.elementDescriptors = l30.n.b(new z30.a() { // from class: w70.e0
            @Override // z30.a
            public final Object invoke() {
                return f0.x(i11, name, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u70.f[] x(int i11, String str, f0 f0Var) {
        u70.f[] fVarArr = new u70.f[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            fVarArr[i12] = u70.k.e(str + com.modiface.mfecommon.utils.h.f20778d + f0Var.e(i12), m.d.f75375a, new u70.f[0], null, 8, null);
        }
        return fVarArr;
    }

    private final u70.f[] y() {
        return (u70.f[]) this.elementDescriptors.getValue();
    }

    @Override // w70.f2
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof u70.f)) {
            return false;
        }
        u70.f fVar = (u70.f) other;
        return fVar.getKind() == l.b.f75371a && kotlin.jvm.internal.s.e(getSerialName(), fVar.getSerialName()) && kotlin.jvm.internal.s.e(a2.a(this), a2.a(fVar));
    }

    @Override // w70.f2, u70.f
    public u70.f g(int index) {
        return y()[index];
    }

    @Override // w70.f2, u70.f
    public u70.l getKind() {
        return this.kind;
    }

    @Override // w70.f2
    public int hashCode() {
        int iHashCode = getSerialName().hashCode();
        Iterator<String> it = u70.i.b(this).iterator();
        int iHashCode2 = 1;
        while (it.hasNext()) {
            int i11 = iHashCode2 * 31;
            String next = it.next();
            iHashCode2 = i11 + (next != null ? next.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // w70.f2
    public String toString() {
        return kotlin.collections.u.C0(u70.i.b(this), ", ", getSerialName() + '(', ")", 0, null, null, 56, null);
    }
}
