package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import p30.h;

/* JADX INFO: compiled from: ThreadContextElement.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lf70/x2;", m20.a.f49005b, "Lp30/h$b;", "Lp30/h;", "context", "C0", "(Lp30/h;)Ljava/lang/Object;", "oldState", "Ll30/j0;", "r0", "(Lp30/h;Ljava/lang/Object;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface x2<S> extends h.b {

    /* JADX INFO: compiled from: ThreadContextElement.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static <S, R> R a(x2<S> x2Var, R r11, z30.p<? super R, ? super h.b, ? extends R> pVar) {
            return (R) h.b.a.a(x2Var, r11, pVar);
        }

        public static <S> p30.h b(x2<S> x2Var, p30.h hVar) {
            return h.b.a.d(x2Var, hVar);
        }
    }

    S C0(p30.h context);

    void r0(p30.h context, S oldState);
}
