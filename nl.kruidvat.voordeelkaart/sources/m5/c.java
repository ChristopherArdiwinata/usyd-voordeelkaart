package m5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ModifierLocal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\u0082\u0001\u0001\n¨\u0006\u000b"}, d2 = {"Lm5/c;", "T", "", "Lkotlin/Function0;", "defaultFactory", "<init>", "(Lz30/a;)V", "a", "Lz30/a;", "()Lz30/a;", "Lm5/l;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.a<T> defaultFactory;

    public /* synthetic */ c(z30.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    public final z30.a<T> a() {
        return this.defaultFactory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private c(z30.a<? extends T> aVar) {
        this.defaultFactory = aVar;
    }
}
