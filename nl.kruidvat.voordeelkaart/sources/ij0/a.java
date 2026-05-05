package ij0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ComposeContextWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\tR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000e¨\u0006\u0010"}, d2 = {"Lij0/a;", "T", "", "initValue", "Lkotlin/Function0;", "setValue", "<init>", "(Ljava/lang/Object;Lz30/a;)V", "b", "()Ljava/lang/Object;", "a", "Lz30/a;", "getSetValue", "()Lz30/a;", "Ljava/lang/Object;", "_value", "koin-compose_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.a<T> setValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private T _value;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final T a() {
        if (this._value == null) {
            z30.a<T> aVar = this.setValue;
            this._value = aVar != null ? aVar.invoke() : null;
        }
        T t11 = this._value;
        if (t11 != null) {
            return t11;
        }
        throw new IllegalStateException("Can't retrieve value for ");
    }

    public final T b() {
        z30.a<T> aVar = this.setValue;
        T tInvoke = aVar != null ? aVar.invoke() : null;
        this._value = tInvoke;
        return tInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(T t11, z30.a<? extends T> aVar) {
        this.setValue = aVar;
        this._value = t11;
    }

    public /* synthetic */ a(Object obj, z30.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : obj, (i11 & 2) != 0 ? null : aVar);
    }
}
