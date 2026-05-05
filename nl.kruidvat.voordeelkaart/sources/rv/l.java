package rv;

import com.adyen.threeds2.R;
import com.google.firebase.firestore.f0;
import cx.x;
import kotlin.Metadata;
import pv.w;

/* JADX INFO: compiled from: stage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0010¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Lrv/l;", "Lrv/r;", "", "limit", "Lrv/k;", "options", "<init>", "(ILrv/k;)V", "", "b", "()Ljava/lang/String;", "Lcom/google/firebase/firestore/f0;", "userDataReader", "Lw60/h;", "Lcx/x;", "a", "(Lcom/google/firebase/firestore/f0;)Lw60/h;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "c", "I", "getLimit", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l extends r<l> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int limit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(int i11, k options) {
        super("limit", options, null);
        kotlin.jvm.internal.s.i(options, "options");
        this.limit = i11;
    }

    @Override // rv.r
    public w60.h<x> a(f0 userDataReader) {
        kotlin.jvm.internal.s.i(userDataReader, "userDataReader");
        return w60.k.t(w.w(this.limit));
    }

    @Override // rv.r
    public String b() {
        return getName() + '(' + this.limit + ')';
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof l)) {
            return false;
        }
        l lVar = (l) other;
        return this.limit == lVar.limit && kotlin.jvm.internal.s.e(getOptions(), lVar.getOptions());
    }

    public int hashCode() {
        return (this.limit * 31) + getOptions().hashCode();
    }
}
