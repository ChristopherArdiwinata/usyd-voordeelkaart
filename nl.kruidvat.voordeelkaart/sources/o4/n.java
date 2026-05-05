package o4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import p30.h;

/* JADX INFO: compiled from: MotionDurationScale.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 \n2\u00020\u0001:\u0001\u000bR\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0018\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lo4/n;", "Lp30/h$b;", "", "b0", "()F", "scaleFactor", "Lp30/h$c;", "getKey", "()Lp30/h$c;", "key", "u0", "b", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface n extends h.b {

    /* JADX INFO: renamed from: u0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f56087a;

    /* JADX INFO: compiled from: MotionDurationScale.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static <R> R a(n nVar, R r11, z30.p<? super R, ? super h.b, ? extends R> pVar) {
            return (R) h.b.a.a(nVar, r11, pVar);
        }

        public static <E extends h.b> E b(n nVar, h.c<E> cVar) {
            return (E) h.b.a.b(nVar, cVar);
        }

        public static p30.h c(n nVar, h.c<?> cVar) {
            return h.b.a.c(nVar, cVar);
        }

        public static p30.h d(n nVar, p30.h hVar) {
            return h.b.a.d(nVar, hVar);
        }
    }

    /* JADX INFO: renamed from: o4.n$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MotionDurationScale.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lo4/n$b;", "Lp30/h$c;", "Lo4/n;", "<init>", "()V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion implements h.c<n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f56087a = new Companion();

        private Companion() {
        }
    }

    float b0();

    @Override // p30.h.b
    default h.c<?> getKey() {
        return INSTANCE;
    }
}
