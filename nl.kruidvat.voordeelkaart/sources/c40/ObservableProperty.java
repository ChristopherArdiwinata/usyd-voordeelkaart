package c40;

import com.adyen.threeds2.R;
import g40.l;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: c40.b, reason: from toString */
/* JADX INFO: compiled from: ObservableProperty.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\f\u001a\u00020\u000b2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000f\u001a\u00020\u000e2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0012\u001a\u00028\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J.\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0014\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0014\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001a¨\u0006\u001b"}, d2 = {"Lc40/b;", "V", "Lc40/d;", "", "initialValue", "<init>", "(Ljava/lang/Object;)V", "Lg40/l;", "property", "oldValue", "newValue", "", "c", "(Lg40/l;Ljava/lang/Object;Ljava/lang/Object;)Z", "Ll30/j0;", "b", "(Lg40/l;Ljava/lang/Object;Ljava/lang/Object;)V", "thisRef", "getValue", "(Ljava/lang/Object;Lg40/l;)Ljava/lang/Object;", "value", "a", "(Ljava/lang/Object;Lg40/l;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class ObservableProperty<V> implements d<Object, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private V value;

    public ObservableProperty(V v11) {
        this.value = v11;
    }

    @Override // c40.d
    public void a(Object thisRef, l<?> property, V value) {
        s.i(property, "property");
        V v11 = this.value;
        if (c(property, v11, value)) {
            this.value = value;
            b(property, v11, value);
        }
    }

    protected void b(l<?> property, V oldValue, V newValue) {
        s.i(property, "property");
    }

    protected boolean c(l<?> property, V oldValue, V newValue) {
        s.i(property, "property");
        return true;
    }

    @Override // c40.d, c40.c
    public V getValue(Object thisRef, l<?> property) {
        s.i(property, "property");
        return this.value;
    }

    public String toString() {
        return "ObservableProperty(value=" + this.value + ')';
    }
}
