package p30;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import p30.e;
import p30.h;
import z30.p;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001:\u0002\u0013\u0014J*\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H¦\u0002¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00028\u00002\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\nH&¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u00002\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lp30/h;", "", "Lp30/h$b;", "E", "Lp30/h$c;", "key", "get", "(Lp30/h$c;)Lp30/h$b;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "context", "plus", "(Lp30/h;)Lp30/h;", "minusKey", "(Lp30/h$c;)Lp30/h;", "c", "b", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface h {

    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static h b(h hVar, h context) {
            s.i(context, "context");
            return context == i.f60821a ? hVar : (h) context.fold(hVar, new p() { // from class: p30.g
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return h.a.c((h) obj, (h.b) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static h c(h acc, b element) {
            s.i(acc, "acc");
            s.i(element, "element");
            h hVarMinusKey = acc.minusKey(element.getKey());
            i iVar = i.f60821a;
            if (hVarMinusKey == iVar) {
                return element;
            }
            e.Companion bVar = e.INSTANCE;
            e eVar = (e) hVarMinusKey.get(bVar);
            if (eVar == null) {
                return new d(hVarMinusKey, element);
            }
            h hVarMinusKey2 = hVarMinusKey.minusKey(bVar);
            return hVarMinusKey2 == iVar ? new d(element, eVar) : new d(new d(hVarMinusKey2, element), eVar);
        }
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J*\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lp30/h$b;", "Lp30/h;", "E", "Lp30/h$c;", "key", "get", "(Lp30/h$c;)Lp30/h$b;", "getKey", "()Lp30/h$c;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface b extends h {

        /* JADX INFO: compiled from: CoroutineContext.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a {
            public static <R> R a(b bVar, R r11, p<? super R, ? super b, ? extends R> operation) {
                s.i(operation, "operation");
                return operation.invoke(r11, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends b> E b(b bVar, c<E> key) {
                s.i(key, "key");
                if (!s.e(bVar.getKey(), key)) {
                    return null;
                }
                s.g(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static h c(b bVar, c<?> key) {
                s.i(key, "key");
                return s.e(bVar.getKey(), key) ? i.f60821a : bVar;
            }

            public static h d(b bVar, h context) {
                s.i(context, "context");
                return a.b(bVar, context);
            }
        }

        @Override // p30.h
        <E extends b> E get(c<E> key);

        c<?> getKey();
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lp30/h$c;", "Lp30/h$b;", "E", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface c<E extends b> {
    }

    <R> R fold(R initial, p<? super R, ? super b, ? extends R> operation);

    <E extends b> E get(c<E> key);

    h minusKey(c<?> key);

    h plus(h context);
}
