package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p30.h;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: z3.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MonotonicFrameClock.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \f2\u00020\u0001:\u0001\rJ*\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003H¦@¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lz3/y1;", "Lp30/h$b;", "R", "Lkotlin/Function1;", "", "onFrame", "c1", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp30/h$c;", "getKey", "()Lp30/h$c;", "key", "V1", "b", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC3959y1 extends h.b {

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f91839a;

    /* JADX INFO: renamed from: z3.y1$a */
    /* JADX INFO: compiled from: MonotonicFrameClock.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static <R> R a(InterfaceC3959y1 interfaceC3959y1, R r11, p<? super R, ? super h.b, ? extends R> pVar) {
            return (R) h.b.a.a(interfaceC3959y1, r11, pVar);
        }

        public static <E extends h.b> E b(InterfaceC3959y1 interfaceC3959y1, h.c<E> cVar) {
            return (E) h.b.a.b(interfaceC3959y1, cVar);
        }

        public static h c(InterfaceC3959y1 interfaceC3959y1, h.c<?> cVar) {
            return h.b.a.c(interfaceC3959y1, cVar);
        }

        public static h d(InterfaceC3959y1 interfaceC3959y1, h hVar) {
            return h.b.a.d(interfaceC3959y1, hVar);
        }
    }

    /* JADX INFO: renamed from: z3.y1$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MonotonicFrameClock.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lz3/y1$b;", "Lp30/h$c;", "Lz3/y1;", "<init>", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion implements h.c<InterfaceC3959y1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f91839a = new Companion();

        private Companion() {
        }
    }

    <R> Object c1(l<? super Long, ? extends R> lVar, Continuation<? super R> continuation);

    @Override // p30.h.b
    default h.c<?> getKey() {
        return INSTANCE;
    }
}
