package pa0;

import android.app.Application;
import androidx.view.C1387b;
import androidx.view.k0;
import com.adyen.threeds2.R;
import da0.OrderWarning;
import f70.b2;
import i70.b0;
import i70.i;
import i70.p0;
import i70.r0;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.C3837g5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.m;
import l30.n;
import l4.SnapshotStateList;

/* JADX INFO: compiled from: BaseAndroidViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001:\u0002)*B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001d0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lpa0/c;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "id", "Ll30/j0;", "B", "(Ljava/lang/String;)V", "s", "()V", "Lf70/b2;", "c", "Lf70/b2;", "w", "()Lf70/b2;", "C", "(Lf70/b2;)V", "job", "Landroidx/lifecycle/k0;", "", "d", "Ll30/m;", "y", "()Landroidx/lifecycle/k0;", "loading", "Li70/b0;", "Lpa0/c$b;", "e", "Li70/b0;", "z", "()Li70/b0;", "_eventUiState", "Li70/p0;", "f", "Li70/p0;", "v", "()Li70/p0;", "eventUiState", "b", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class c extends C1387b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b2 job;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m loading;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final b0<EventUiState> _eventUiState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p0<EventUiState> eventUiState;

    /* JADX INFO: compiled from: BaseAndroidViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0005\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lpa0/c$a;", "", "<init>", "()V", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "identifier", "c", "b", "Lpa0/c$a$a;", "Lpa0/c$a$b;", "Lpa0/c$a$c;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String identifier;

        /* JADX INFO: renamed from: pa0.c$a$a, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: BaseAndroidViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lpa0/c$a$a;", "Lpa0/c$a;", "Lda0/k;", "orderWarning", "<init>", "(Lda0/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Lda0/k;", "()Lda0/k;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class CartWarnings extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
            private final OrderWarning orderWarning;

            public CartWarnings(OrderWarning orderWarning) {
                super(null);
                this.orderWarning = orderWarning;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final OrderWarning getOrderWarning() {
                return this.orderWarning;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CartWarnings) && s.e(this.orderWarning, ((CartWarnings) other).orderWarning);
            }

            public int hashCode() {
                OrderWarning orderWarning = this.orderWarning;
                if (orderWarning == null) {
                    return 0;
                }
                return orderWarning.hashCode();
            }

            public String toString() {
                return "CartWarnings(orderWarning=" + this.orderWarning + ")";
            }
        }

        /* JADX INFO: compiled from: BaseAndroidViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lpa0/c$a$b;", "Lpa0/c$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class b extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final b f61160b = new b();

            private b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 1712251372;
            }

            public String toString() {
                return "OnNotifySuccessful";
            }
        }

        /* JADX INFO: renamed from: pa0.c$a$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseAndroidViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lpa0/c$a$c;", "Lpa0/c$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* data */ class C0942c extends a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0942c f61161b = new C0942c();

            private C0942c() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof C0942c);
            }

            public int hashCode() {
                return 389037775;
            }

            public String toString() {
                return "OnReviewReportSuccessful";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getIdentifier() {
            return this.identifier;
        }

        private a() {
            String string = UUID.randomUUID().toString();
            s.h(string, "toString(...)");
            this.identifier = string;
        }
    }

    /* JADX INFO: renamed from: pa0.c$b, reason: from toString */
    /* JADX INFO: compiled from: BaseAndroidViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lpa0/c$b;", "", "Ll4/u;", "Lpa0/c$a;", "events", "<init>", "(Ll4/u;)V", "a", "(Ll4/u;)Lpa0/c$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ll4/u;", "b", "()Ll4/u;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class EventUiState {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final SnapshotStateList<a> events;

        /* JADX WARN: Multi-variable type inference failed */
        public EventUiState() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final EventUiState a(SnapshotStateList<a> events) {
            s.i(events, "events");
            return new EventUiState(events);
        }

        public final SnapshotStateList<a> b() {
            return this.events;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EventUiState) && s.e(this.events, ((EventUiState) other).events);
        }

        public int hashCode() {
            return this.events.hashCode();
        }

        public String toString() {
            return "EventUiState(events=" + this.events + ")";
        }

        public EventUiState(SnapshotStateList<a> events) {
            s.i(events, "events");
            this.events = events;
        }

        public /* synthetic */ EventUiState(SnapshotStateList snapshotStateList, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? C3837g5.f() : snapshotStateList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(Application application) {
        super(application);
        s.i(application, "application");
        this.loading = n.b(new z30.a() { // from class: pa0.b
            @Override // z30.a
            public final Object invoke() {
                return c.A();
            }
        });
        b0<EventUiState> b0VarA = r0.a(new EventUiState(null, 1, 0 == true ? 1 : 0));
        this._eventUiState = b0VarA;
        this.eventUiState = i.b(b0VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k0 A() {
        return new k0(Boolean.FALSE);
    }

    public final void B(String id2) {
        EventUiState value;
        EventUiState eventUiState;
        ArrayList arrayList;
        s.i(id2, "id");
        b0<EventUiState> b0Var = this._eventUiState;
        do {
            value = b0Var.getValue();
            eventUiState = value;
            SnapshotStateList<a> snapshotStateListB = eventUiState.b();
            arrayList = new ArrayList();
            for (a aVar : snapshotStateListB) {
                if (!s.e(aVar.getIdentifier(), id2)) {
                    arrayList.add(aVar);
                }
            }
        } while (!b0Var.d(value, eventUiState.a(C3837g5.s(arrayList))));
    }

    protected final void C(b2 b2Var) {
        this.job = b2Var;
    }

    @Override // androidx.view.d1
    protected void s() {
        super.s();
        b2 b2Var = this.job;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
    }

    public final p0<EventUiState> v() {
        return this.eventUiState;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    protected final b2 getJob() {
        return this.job;
    }

    public final k0<Boolean> y() {
        return (k0) this.loading.getValue();
    }

    protected final b0<EventUiState> z() {
        return this._eventUiState;
    }
}
