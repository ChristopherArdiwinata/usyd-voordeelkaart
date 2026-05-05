package u9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p30.h;

/* JADX INFO: compiled from: RoomDatabase.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0003R\u001a\u0010\u0006\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lu9/z;", "Lp30/h$b;", "Lp30/e;", "a", "Lp30/e;", "()Lp30/e;", "transactionDispatcher", "Lp30/h$c;", "getKey", "()Lp30/h$c;", "key", "b", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z implements h.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p30.e transactionDispatcher;

    /* JADX INFO: renamed from: u9.z$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RoomDatabase.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lu9/z$a;", "Lp30/h$c;", "Lu9/z;", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion implements h.c<z> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final p30.e getTransactionDispatcher() {
        return this.transactionDispatcher;
    }

    @Override // p30.h
    public <R> R fold(R r11, z30.p<? super R, ? super h.b, ? extends R> pVar) {
        return (R) h.b.a.a(this, r11, pVar);
    }

    @Override // p30.h.b, p30.h
    public <E extends h.b> E get(h.c<E> cVar) {
        return (E) h.b.a.b(this, cVar);
    }

    @Override // p30.h.b
    public h.c<z> getKey() {
        return INSTANCE;
    }

    @Override // p30.h
    public p30.h minusKey(h.c<?> cVar) {
        return h.b.a.c(this, cVar);
    }

    @Override // p30.h
    public p30.h plus(p30.h hVar) {
        return h.b.a.d(this, hVar);
    }
}
