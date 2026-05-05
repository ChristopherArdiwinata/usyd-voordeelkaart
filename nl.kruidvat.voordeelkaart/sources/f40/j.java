package f40;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PrimitiveRanges.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00182\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u0019B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001a"}, d2 = {"Lf40/j;", "Lf40/h;", "Lf40/d;", "", "", "start", "endInclusive", "<init>", "(JJ)V", "", "isEmpty", "()Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "l", "()Ljava/lang/Long;", "j", "e", "a", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j extends h implements d<Long> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final j f27224f = new j(1, 0);

    public j(long j11, long j12) {
        super(j11, j12, 1L);
    }

    public boolean equals(Object other) {
        if (!(other instanceof j)) {
            return false;
        }
        if (isEmpty() && ((j) other).isEmpty()) {
            return true;
        }
        j jVar = (j) other;
        return getFirst() == jVar.getFirst() && getLast() == jVar.getLast();
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((((long) 31) * (getFirst() ^ (getFirst() >>> 32))) + (getLast() ^ (getLast() >>> 32)));
    }

    @Override // f40.d
    public boolean isEmpty() {
        return getFirst() > getLast();
    }

    @Override // f40.d
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Long d() {
        return Long.valueOf(getLast());
    }

    @Override // f40.d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Long getStart() {
        return Long.valueOf(getFirst());
    }

    public String toString() {
        return getFirst() + ".." + getLast();
    }
}
