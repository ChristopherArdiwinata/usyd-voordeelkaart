package m5;

import com.adyen.threeds2.R;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModifierLocalModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00028\u0000H\u0090\u0002¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0090\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u000e\u001a\u00020\r2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0090\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R/\u0010\u0007\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lm5/m;", "Lm5/g;", "Lm5/c;", "key", "<init>", "(Lm5/c;)V", "T", "value", "Ll30/j0;", "c", "(Lm5/c;Ljava/lang/Object;)V", "b", "(Lm5/c;)Ljava/lang/Object;", "", "a", "(Lm5/c;)Z", "Lm5/c;", "", "<set-?>", "Lz3/i2;", "d", "()Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c<?> key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 value;

    public m(c<?> cVar) {
        super(null);
        this.key = cVar;
        this.value = C3886n5.e(null, null, 2, null);
    }

    private final Object d() {
        return this.value.getValue();
    }

    private final void e(Object obj) {
        this.value.setValue(obj);
    }

    @Override // m5.g
    public boolean a(c<?> key) {
        return key == this.key;
    }

    @Override // m5.g
    public <T> T b(c<T> key) {
        if (!(key == this.key)) {
            k5.a.c("Check failed.");
        }
        T t11 = (T) d();
        if (t11 == null) {
            return null;
        }
        return t11;
    }

    @Override // m5.g
    public <T> void c(c<T> key, T value) {
        if (!(key == this.key)) {
            k5.a.c("Check failed.");
        }
        e(value);
    }
}
