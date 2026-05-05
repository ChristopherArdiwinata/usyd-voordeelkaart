package p30;

import com.adyen.threeds2.R;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import p30.h;
import z30.p;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00028\u00002\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\u00012\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\u000bJ\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010)¨\u0006*"}, d2 = {"Lp30/d;", "Lp30/h;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "left", "Lp30/h$b;", "element", "<init>", "(Lp30/h;Lp30/h$b;)V", "", "d", "()I", "", "b", "(Lp30/h$b;)Z", "context", "c", "(Lp30/d;)Z", "E", "Lp30/h$c;", "key", "get", "(Lp30/h$c;)Lp30/h$b;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lz30/p;)Ljava/lang/Object;", "minusKey", "(Lp30/h$c;)Lp30/h;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "a", "Lp30/h;", "Lp30/h$b;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements h, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h left;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h.b element;

    public d(h left, h.b element) {
        s.i(left, "left");
        s.i(element, "element");
        this.left = left;
        this.element = element;
    }

    private final boolean b(h.b element) {
        return s.e(get(element.getKey()), element);
    }

    private final boolean c(d context) {
        while (b(context.element)) {
            h hVar = context.left;
            if (!(hVar instanceof d)) {
                s.g(hVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return b((h.b) hVar);
            }
            context = (d) hVar;
        }
        return false;
    }

    private final int d() {
        int i11 = 2;
        d dVar = this;
        while (true) {
            h hVar = dVar.left;
            dVar = hVar instanceof d ? (d) hVar : null;
            if (dVar == null) {
                return i11;
            }
            i11++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(String acc, h.b element) {
        s.i(acc, "acc");
        s.i(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof d)) {
            return false;
        }
        d dVar = (d) other;
        return dVar.d() == d() && dVar.c(this);
    }

    @Override // p30.h
    public <R> R fold(R initial, p<? super R, ? super h.b, ? extends R> operation) {
        s.i(operation, "operation");
        return operation.invoke((Object) this.left.fold(initial, operation), this.element);
    }

    @Override // p30.h
    public <E extends h.b> E get(h.c<E> key) {
        s.i(key, "key");
        d dVar = this;
        while (true) {
            E e11 = (E) dVar.element.get(key);
            if (e11 != null) {
                return e11;
            }
            h hVar = dVar.left;
            if (!(hVar instanceof d)) {
                return (E) hVar.get(key);
            }
            dVar = (d) hVar;
        }
    }

    public int hashCode() {
        return this.left.hashCode() + this.element.hashCode();
    }

    @Override // p30.h
    public h minusKey(h.c<?> key) {
        s.i(key, "key");
        if (this.element.get(key) != null) {
            return this.left;
        }
        h hVarMinusKey = this.left.minusKey(key);
        return hVarMinusKey == this.left ? this : hVarMinusKey == i.f60821a ? this.element : new d(hVarMinusKey, this.element);
    }

    @Override // p30.h
    public /* bridge */ h plus(h hVar) {
        return h.a.b(this, hVar);
    }

    public String toString() {
        return '[' + ((String) fold("", new p() { // from class: p30.c
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return d.h((String) obj, (h.b) obj2);
            }
        })) + ']';
    }
}
