package u9;

import android.content.Context;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import u9.t;

/* JADX INFO: compiled from: Room.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lu9/n;", "", "<init>", "()V", "Lu9/t;", "T", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "klass", "Lu9/t$a;", "b", "(Landroid/content/Context;Ljava/lang/Class;)Lu9/t$a;", "", "name", "a", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Lu9/t$a;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f75524a = new n();

    private n() {
    }

    public static final <T extends t> t.a<T> a(Context context, Class<T> klass, String name) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(klass, "klass");
        if (name == null || x60.r.q0(name)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (kotlin.jvm.internal.s.e(name, ":memory:")) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new t.a<>(context, klass, name);
    }

    public static final <T extends t> t.a<T> b(Context context, Class<T> klass) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(klass, "klass");
        return new t.a<>(context, klass, null);
    }
}
