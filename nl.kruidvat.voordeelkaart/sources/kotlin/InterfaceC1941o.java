package kotlin;

import com.adyen.threeds2.R;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import p30.h;
import z30.p;

/* JADX INFO: renamed from: f8.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppWidgetUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bà\u0080\u0001\u0018\u0000 \f2\u00020\u0001:\u0001\rJ\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lf8/o;", "Lp30/h$b;", "Lkotlin/Function0;", "Ll30/j0;", "content", "", "o0", "(Lz30/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp30/h$c;", "getKey", "()Lp30/h$c;", "key", "T", "b", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC1941o extends h.b {

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f27859a;

    /* JADX INFO: renamed from: f8.o$a */
    /* JADX INFO: compiled from: AppWidgetUtils.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static <R> R a(InterfaceC1941o interfaceC1941o, R r11, p<? super R, ? super h.b, ? extends R> pVar) {
            return (R) h.b.a.a(interfaceC1941o, r11, pVar);
        }

        public static <E extends h.b> E b(InterfaceC1941o interfaceC1941o, h.c<E> cVar) {
            return (E) h.b.a.b(interfaceC1941o, cVar);
        }

        public static h c(InterfaceC1941o interfaceC1941o, h.c<?> cVar) {
            return h.b.a.c(interfaceC1941o, cVar);
        }

        public static h d(InterfaceC1941o interfaceC1941o, h hVar) {
            return h.b.a.d(interfaceC1941o, hVar);
        }
    }

    /* JADX INFO: renamed from: f8.o$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AppWidgetUtils.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lf8/o$b;", "Lp30/h$c;", "Lf8/o;", "<init>", "()V", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion implements h.c<InterfaceC1941o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f27859a = new Companion();

        private Companion() {
        }
    }

    @Override // p30.h.b
    default h.c<?> getKey() {
        return INSTANCE;
    }

    Object o0(p<? super InterfaceC3901q, ? super Integer, j0> pVar, Continuation<?> continuation);
}
