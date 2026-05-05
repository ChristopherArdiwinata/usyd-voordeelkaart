package d8;

import com.adyen.threeds2.R;
import d8.t;
import kotlin.Metadata;

/* JADX INFO: compiled from: GlanceModifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001e¨\u0006 "}, d2 = {"Ld8/i;", "Ld8/t;", "outer", "inner", "<init>", "(Ld8/t;Ld8/t;)V", "R", "initial", "Lkotlin/Function2;", "Ld8/t$b;", "operation", "f", "(Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "predicate", "g", "(Lz30/l;)Z", "e", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "Ld8/t;", "c", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i implements t {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final t outer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final t inner;

    /* JADX INFO: compiled from: GlanceModifier.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "acc", "Ld8/t$b;", "element", "a", "(Ljava/lang/String;Ld8/t$b;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.p<String, t.b, String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f23412b = new a();

        a() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, t.b bVar) {
            if (str.length() == 0) {
                return bVar.toString();
            }
            return str + ", " + bVar;
        }
    }

    public i(t tVar, t tVar2) {
        this.outer = tVar;
        this.inner = tVar2;
    }

    @Override // d8.t
    public boolean e(z30.l<? super t.b, Boolean> predicate) {
        return this.outer.e(predicate) && this.inner.e(predicate);
    }

    public boolean equals(Object other) {
        if (!(other instanceof i)) {
            return false;
        }
        i iVar = (i) other;
        return kotlin.jvm.internal.s.e(this.outer, iVar.outer) && kotlin.jvm.internal.s.e(this.inner, iVar.inner);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d8.t
    public <R> R f(R initial, z30.p<? super R, ? super t.b, ? extends R> operation) {
        return (R) this.inner.f(this.outer.f(initial, operation), operation);
    }

    @Override // d8.t
    public boolean g(z30.l<? super t.b, Boolean> predicate) {
        return this.outer.g(predicate) || this.inner.g(predicate);
    }

    public int hashCode() {
        return this.outer.hashCode() + (this.inner.hashCode() * 31);
    }

    public String toString() {
        return '[' + ((String) f("", a.f23412b)) + ']';
    }
}
