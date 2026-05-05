package n70;

import com.adyen.threeds2.R;
import f70.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u0;
import l30.j0;
import z30.q;

/* JADX INFO: compiled from: OnTimeout.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000e8F¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Ln70/b;", "", "", "timeMillis", "<init>", "(J)V", "Ln70/k;", "select", "ignoredParam", "Ll30/j0;", "d", "(Ln70/k;Ljava/lang/Object;)V", "a", "J", "Ln70/e;", "c", "()Ln70/e;", "getSelectClause$annotations", "()V", "selectClause", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long timeMillis;

    /* JADX INFO: compiled from: OnTimeout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends p implements q<b, k<?>, Object, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f51506b = new a();

        a() {
            super(3, b.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(b bVar, k<?> kVar, Object obj) {
            m(bVar, kVar, obj);
            return j0.f45804a;
        }

        public final void m(b bVar, k<?> kVar, Object obj) {
            bVar.d(kVar, obj);
        }
    }

    public b(long j11) {
        this.timeMillis = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(final k<?> select, Object ignoredParam) {
        if (this.timeMillis <= 0) {
            select.e(j0.f45804a);
            return;
        }
        Runnable runnable = new Runnable() { // from class: n70.a
            @Override // java.lang.Runnable
            public final void run() {
                b.e(select, this);
            }
        };
        s.g(select, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        j jVar = (j) select;
        p30.h context = jVar.getContext();
        jVar.n(y0.d(context).b1(this.timeMillis, runnable, context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(k kVar, b bVar) {
        kVar.f(bVar, j0.f45804a);
    }

    public final e c() {
        a aVar = a.f51506b;
        s.g(aVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new f(this, (q) u0.f(aVar, 3), null, 4, null);
    }
}
