package d8;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: GlanceModifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\bg\u0018\u0000 \u00102\u00020\u0001:\u0002\u0010\u0012J7\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\u000e\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0096\u0004¢\u0006\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0003"}, d2 = {"Ld8/t;", "", "R", "initial", "Lkotlin/Function2;", "Ld8/t$b;", "operation", "f", "(Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "predicate", "g", "(Lz30/l;)Z", "e", "other", "a", "(Ld8/t;)Ld8/t;", "b", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f23437b;

    /* JADX INFO: compiled from: GlanceModifier.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J7\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\r\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\r\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Ld8/t$b;", "Ld8/t;", "R", "initial", "Lkotlin/Function2;", "operation", "f", "(Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "predicate", "g", "(Lz30/l;)Z", "e", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface b extends t {
        @Override // d8.t
        default boolean e(z30.l<? super b, Boolean> predicate) {
            return predicate.invoke(this).booleanValue();
        }

        @Override // d8.t
        default <R> R f(R initial, z30.p<? super R, ? super b, ? extends R> operation) {
            return operation.invoke(initial, this);
        }

        @Override // d8.t
        default boolean g(z30.l<? super b, Boolean> predicate) {
            return predicate.invoke(this).booleanValue();
        }
    }

    default t a(t other) {
        return other == INSTANCE ? this : new i(this, other);
    }

    boolean e(z30.l<? super b, Boolean> predicate);

    <R> R f(R initial, z30.p<? super R, ? super b, ? extends R> operation);

    boolean g(z30.l<? super b, Boolean> predicate);

    /* JADX INFO: renamed from: d8.t$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GlanceModifier.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0096\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Ld8/t$a;", "Ld8/t;", "<init>", "()V", "R", "initial", "Lkotlin/Function2;", "Ld8/t$b;", "operation", "f", "(Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "predicate", "g", "(Lz30/l;)Z", "e", "other", "a", "(Ld8/t;)Ld8/t;", "", "toString", "()Ljava/lang/String;", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion implements t {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ Companion f23437b = new Companion();

        private Companion() {
        }

        @Override // d8.t
        public boolean e(z30.l<? super b, Boolean> predicate) {
            return true;
        }

        @Override // d8.t
        public boolean g(z30.l<? super b, Boolean> predicate) {
            return false;
        }

        public String toString() {
            return "Modifier";
        }

        @Override // d8.t
        public t a(t other) {
            return other;
        }

        @Override // d8.t
        public <R> R f(R initial, z30.p<? super R, ? super b, ? extends R> operation) {
            return initial;
        }
    }
}
