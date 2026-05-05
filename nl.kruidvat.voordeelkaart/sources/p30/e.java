package p30;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import p30.h;

/* JADX INFO: compiled from: ContinuationInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \n2\u00020\u0001:\u0001\u000bJ)\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lp30/e;", "Lp30/h$b;", "T", "Lkotlin/coroutines/Continuation;", "continuation", "I", "(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;", "Ll30/j0;", "A", "(Lkotlin/coroutines/Continuation;)V", "w0", "b", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface e extends h.b {

    /* JADX INFO: renamed from: w0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f60820a;

    /* JADX INFO: compiled from: ContinuationInterceptor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static <E extends h.b> E a(e eVar, h.c<E> key) {
            E e11;
            s.i(key, "key");
            if (!(key instanceof b)) {
                if (e.INSTANCE != key) {
                    return null;
                }
                s.g(eVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return eVar;
            }
            b bVar = (b) key;
            if (!bVar.a(eVar.getKey()) || (e11 = (E) bVar.b(eVar)) == null) {
                return null;
            }
            return e11;
        }

        public static h b(e eVar, h.c<?> key) {
            s.i(key, "key");
            if (!(key instanceof b)) {
                return e.INSTANCE == key ? i.f60821a : eVar;
            }
            b bVar = (b) key;
            return (!bVar.a(eVar.getKey()) || bVar.b(eVar) == null) ? eVar : i.f60821a;
        }
    }

    /* JADX INFO: renamed from: p30.e$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ContinuationInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lp30/e$b;", "Lp30/h$c;", "Lp30/e;", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion implements h.c<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f60820a = new Companion();

        private Companion() {
        }
    }

    void A(Continuation<?> continuation);

    <T> Continuation<T> I(Continuation<? super T> continuation);
}
