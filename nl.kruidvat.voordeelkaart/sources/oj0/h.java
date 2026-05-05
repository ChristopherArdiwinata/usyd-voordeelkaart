package oj0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: SingleInstanceFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Loj0/h;", "T", "Loj0/b;", "Lmj0/b;", "beanDefinition", "<init>", "(Lmj0/b;)V", "f", "()Ljava/lang/Object;", "Loj0/d;", "context", "", "g", "(Loj0/d;)Z", "a", "(Loj0/d;)Ljava/lang/Object;", "b", "c", "Ljava/lang/Object;", "value", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h<T> extends b<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private T value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(mj0.b<T> beanDefinition) {
        super(beanDefinition);
        s.i(beanDefinition, "beanDefinition");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(h hVar, d dVar) {
        if (!hVar.g(dVar)) {
            hVar.value = (T) hVar.a(dVar);
        }
        return j0.f45804a;
    }

    private final T f() {
        T t11 = this.value;
        if (t11 != null) {
            return t11;
        }
        throw new IllegalStateException("Single instance created couldn't return value");
    }

    @Override // oj0.b
    public T a(d context) {
        s.i(context, "context");
        return this.value == null ? (T) super.a(context) : f();
    }

    @Override // oj0.b
    public T b(final d context) {
        s.i(context, "context");
        ck0.b.f13105a.h(this, new z30.a() { // from class: oj0.g
            @Override // z30.a
            public final Object invoke() {
                return h.e(this.f58148a, context);
            }
        });
        return f();
    }

    public boolean g(d context) {
        return this.value != null;
    }
}
