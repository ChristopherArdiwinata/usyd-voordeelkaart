package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import p30.h;

/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \t2\u00020\u0001:\u0001\nJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lf70/l0;", "Lp30/h$b;", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "R", "b", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface l0 extends h.b {

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f27530a;

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static <R> R a(l0 l0Var, R r11, z30.p<? super R, ? super h.b, ? extends R> pVar) {
            return (R) h.b.a.a(l0Var, r11, pVar);
        }

        public static <E extends h.b> E b(l0 l0Var, h.c<E> cVar) {
            return (E) h.b.a.b(l0Var, cVar);
        }

        public static p30.h c(l0 l0Var, h.c<?> cVar) {
            return h.b.a.c(l0Var, cVar);
        }

        public static p30.h d(l0 l0Var, p30.h hVar) {
            return h.b.a.d(l0Var, hVar);
        }
    }

    /* JADX INFO: renamed from: f70.l0$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lf70/l0$b;", "Lp30/h$c;", "Lf70/l0;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion implements h.c<l0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f27530a = new Companion();

        private Companion() {
        }
    }

    void handleException(p30.h context, Throwable exception);
}
