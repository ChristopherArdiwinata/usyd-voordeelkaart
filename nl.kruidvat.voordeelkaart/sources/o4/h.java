package o4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: Modifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lo4/h;", "Lo4/m;", "outer", "inner", "<init>", "(Lo4/m;Lo4/m;)V", "R", "initial", "Lkotlin/Function2;", "Lo4/m$b;", "operation", "f", "(Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "predicate", "e", "(Lz30/l;)Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "d", "Lo4/m;", "b", "()Lo4/m;", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m outer;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final m inner;

    /* JADX INFO: compiled from: Modifier.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "acc", "Lo4/m$b;", "element", "a", "(Ljava/lang/String;Lo4/m$b;)Ljava/lang/String;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.p<String, m.b, String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f56042b = new a();

        a() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, m.b bVar) {
            if (str.length() == 0) {
                return bVar.toString();
            }
            return str + ", " + bVar;
        }
    }

    public h(m mVar, m mVar2) {
        this.outer = mVar;
        this.inner = mVar2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final m getInner() {
        return this.inner;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final m getOuter() {
        return this.outer;
    }

    @Override // o4.m
    public boolean e(z30.l<? super m.b, Boolean> predicate) {
        return this.outer.e(predicate) && this.inner.e(predicate);
    }

    public boolean equals(Object other) {
        if (!(other instanceof h)) {
            return false;
        }
        h hVar = (h) other;
        return kotlin.jvm.internal.s.e(this.outer, hVar.outer) && kotlin.jvm.internal.s.e(this.inner, hVar.inner);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o4.m
    public <R> R f(R initial, z30.p<? super R, ? super m.b, ? extends R> operation) {
        return (R) this.inner.f(this.outer.f(initial, operation), operation);
    }

    public int hashCode() {
        return this.outer.hashCode() + (this.inner.hashCode() * 31);
    }

    public String toString() {
        return '[' + ((String) f("", a.f56042b)) + ']';
    }
}
