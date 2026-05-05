package u00;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import u00.b;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lu00/a;", "", "", "filterCode", "Lu00/b;", "filterOperation", "<init>", "(Ljava/lang/String;Lu00/b;)V", "Lu00/e;", "standardFilter", "(Lu00/e;Lu00/b;)V", "a", "()Ljava/lang/String;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFilterCode", "b", "Lu00/b;", "getFilterOperation", "()Lu00/b;", "criteo_release"}, k = 1, mv = {1, 9, 0})
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String filterCode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final b filterOperation;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(e standardFilter, b filterOperation) {
        this(standardFilter.getCode(), filterOperation);
        s.i(standardFilter, "standardFilter");
        s.i(filterOperation, "filterOperation");
    }

    public final String a() {
        String value;
        List<String> listB;
        b bVar = this.filterOperation;
        if (!(bVar instanceof b.a)) {
            if (bVar instanceof b.C1120b) {
                value = ((b.C1120b) bVar).b();
            } else if (bVar instanceof b.c) {
                value = ((b.c) bVar).getValue();
            } else if (bVar instanceof b.d) {
                listB = ((b.d) bVar).b();
            } else if (bVar instanceof b.e) {
                value = ((b.e) bVar).getValue();
            } else {
                if (!(bVar instanceof b.f)) {
                    throw new NoWhenBranchMatchedException();
                }
                value = ((b.f) bVar).getValue();
            }
            return "(" + this.filterCode + ',' + this.filterOperation.getCode() + ',' + value + ')';
        }
        listB = ((b.a) bVar).b();
        value = u.C0(listB, ",", null, null, 0, null, null, 62, null);
        return "(" + this.filterCode + ',' + this.filterOperation.getCode() + ',' + value + ')';
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return s.e(this.filterCode, aVar.filterCode) && s.e(this.filterOperation, aVar.filterOperation);
    }

    public int hashCode() {
        return this.filterOperation.hashCode() + (this.filterCode.hashCode() * 31);
    }

    public String toString() {
        return "CriteoFilter(filterCode=" + this.filterCode + ", filterOperation=" + this.filterOperation + ')';
    }

    public a(String filterCode, b filterOperation) {
        s.i(filterCode, "filterCode");
        s.i(filterOperation, "filterOperation");
        this.filterCode = filterCode;
        this.filterOperation = filterOperation;
    }
}
