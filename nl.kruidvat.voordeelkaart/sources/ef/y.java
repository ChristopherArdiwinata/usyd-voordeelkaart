package ef;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SavedStateHandleContainer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ.\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00042\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\b\u0010\u000e\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0014¨\u0006\u0016"}, d2 = {"Lef/y;", "", "T", "Lc40/d;", "Lef/x;", "", "key", "<init>", "(Ljava/lang/String;)V", "thisRef", "Lg40/l;", "property", "b", "(Lef/x;Lg40/l;)Ljava/lang/Object;", "value", "Ll30/j0;", "c", "(Lef/x;Lg40/l;Ljava/lang/Object;)V", "a", "Ljava/lang/String;", "Ljava/lang/Object;", "backingProperty", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y<T> implements c40.d<x, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private T backingProperty;

    public y(String key) {
        kotlin.jvm.internal.s.i(key, "key");
        this.key = key;
    }

    @Override // c40.d, c40.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T getValue(x thisRef, g40.l<?> property) {
        kotlin.jvm.internal.s.i(thisRef, "thisRef");
        kotlin.jvm.internal.s.i(property, "property");
        if (this.backingProperty == null) {
            this.backingProperty = (T) thisRef.x().a(this.key);
        }
        return this.backingProperty;
    }

    @Override // c40.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(x thisRef, g40.l<?> property, T value) {
        kotlin.jvm.internal.s.i(thisRef, "thisRef");
        kotlin.jvm.internal.s.i(property, "property");
        thisRef.x().c(this.key, value);
        this.backingProperty = value;
    }
}
