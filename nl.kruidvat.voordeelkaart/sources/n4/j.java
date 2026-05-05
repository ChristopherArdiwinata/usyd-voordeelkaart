package n4;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C3950x;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p30.h;

/* JADX INFO: compiled from: CompositionErrorContext.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00122\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\fB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0018\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ln4/j;", "Ln4/h;", "La4/f;", "Lp30/h$b;", "Lz3/x;", "composer", "<init>", "(Lz3/x;)V", "", "", "composeNode", "", "a", "(Ljava/lang/Throwable;Ljava/lang/Object;)Z", "", "currentOffset", "", "Ln4/d;", "b", "(Ljava/lang/Integer;)Ljava/util/List;", "Lz3/x;", "Lp30/h$c;", "getKey", "()Lp30/h$c;", "key", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j implements h, a4.f, h.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f51041c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3950x composer;

    /* JADX INFO: renamed from: n4.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CompositionErrorContext.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ln4/j$a;", "Lp30/h$c;", "Ln4/j;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion implements h.c<j> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public String toString() {
            return "CompositionErrorContext";
        }

        private Companion() {
        }
    }

    public j(C3950x c3950x) {
        this.composer = c3950x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a d(j jVar, Object obj) {
        return jVar.composer.B1(obj);
    }

    @Override // n4.h
    public boolean a(Throwable th2, final Object obj) {
        return e.f(th2, new z30.a() { // from class: n4.i
            @Override // z30.a
            public final Object invoke() {
                return j.d(this.f51038a, obj);
            }
        });
    }

    @Override // a4.f
    public List<ComposeStackTraceFrame> b(Integer currentOffset) {
        return this.composer.e1();
    }

    @Override // p30.h
    public /* bridge */ <R> R fold(R r11, z30.p<? super R, ? super h.b, ? extends R> pVar) {
        return (R) h.b.a.a(this, r11, pVar);
    }

    @Override // p30.h.b, p30.h
    public /* bridge */ <E extends h.b> E get(h.c<E> cVar) {
        return (E) h.b.a.b(this, cVar);
    }

    @Override // p30.h.b
    public h.c<?> getKey() {
        return INSTANCE;
    }

    @Override // p30.h
    public /* bridge */ p30.h minusKey(h.c<?> cVar) {
        return h.b.a.c(this, cVar);
    }

    @Override // p30.h
    public /* bridge */ p30.h plus(p30.h hVar) {
        return h.b.a.d(this, hVar);
    }
}
