package m5;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModifierLocalModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\t\u001a\u00028\u0000H\u0090\u0002¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0090\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0010\u001a\u00020\u000f2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0090\u0002¢\u0006\u0004\b\u0010\u0010\u0011R&\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0005¨\u0006\u0016"}, d2 = {"Lm5/a;", "Lm5/g;", "Lm5/j;", "element", "<init>", "(Lm5/j;)V", "T", "Lm5/c;", "key", "value", "Ll30/j0;", "c", "(Lm5/c;Ljava/lang/Object;)V", "b", "(Lm5/c;)Ljava/lang/Object;", "", "a", "(Lm5/c;)Z", "Lm5/j;", "getElement", "()Lm5/j;", "d", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private j<?> element;

    public a(j<?> jVar) {
        super(null);
        this.element = jVar;
    }

    @Override // m5.g
    public boolean a(c<?> key) {
        return key == this.element.getKey();
    }

    @Override // m5.g
    public <T> T b(c<T> key) {
        if (!(key == this.element.getKey())) {
            k5.a.c("Check failed.");
        }
        return (T) this.element.getValue();
    }

    @Override // m5.g
    public <T> void c(c<T> key, T value) {
        throw new IllegalStateException("Set is not allowed on a backwards compat provider");
    }

    public final void d(j<?> jVar) {
        this.element = jVar;
    }
}
