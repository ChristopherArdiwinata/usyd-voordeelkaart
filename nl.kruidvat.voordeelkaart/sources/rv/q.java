package rv;

import com.adyen.threeds2.R;
import com.google.firebase.firestore.f0;
import cx.x;
import java.util.Arrays;
import java.util.Comparator;
import kotlin.C2955r;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: stage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B#\b\u0000\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0000H\u0000¢\u0006\u0004\b!\u0010\"R\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lrv/q;", "Lrv/r;", "", "Lrv/m;", "orders", "Lrv/k;", "options", "<init>", "([Lrv/m;Lrv/k;)V", "", "b", "()Ljava/lang/String;", "Lcom/google/firebase/firestore/f0;", "userDataReader", "Lw60/h;", "Lcx/x;", "a", "(Lcom/google/firebase/firestore/f0;)Lw60/h;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lsv/r;", "context", "Ljava/util/Comparator;", "Lpv/h;", "Lkotlin/Comparator;", "k", "(Lsv/r;)Ljava/util/Comparator;", "l", "()Lrv/q;", "c", "[Lrv/m;", "getOrders", "()[Lrv/m;", "d", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q extends r<q> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final q f66339e = new q(new m[]{h.f66316h.a()}, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final m[] orders;

    /* JADX INFO: renamed from: rv.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: stage.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lrv/q$a;", "", "<init>", "()V", "Lrv/q;", "BY_DOCUMENT_ID", "Lrv/q;", "a", "()Lrv/q;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q a() {
            return q.f66339e;
        }

        private Companion() {
        }
    }

    public /* synthetic */ q(m[] mVarArr, k kVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVarArr, (i11 & 2) != 0 ? k.f66330c : kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x i(f0 f0Var, m it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.d(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence j(m it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it.a();
    }

    @Override // rv.r
    public w60.h<x> a(final f0 userDataReader) {
        kotlin.jvm.internal.s.i(userDataReader, "userDataReader");
        return w60.k.R(kotlin.collections.n.Y(this.orders), new z30.l() { // from class: rv.o
            @Override // z30.l
            public final Object invoke(Object obj) {
                return q.i(userDataReader, (m) obj);
            }
        });
    }

    @Override // rv.r
    public String b() {
        return getName() + '(' + kotlin.collections.n.J0(this.orders, ",", null, null, 0, null, new z30.l() { // from class: rv.p
            @Override // z30.l
            public final Object invoke(Object obj) {
                return q.j((m) obj);
            }
        }, 30, null) + ')';
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof q)) {
            return false;
        }
        q qVar = (q) other;
        return Arrays.equals(this.orders, qVar.orders) && kotlin.jvm.internal.s.e(getOptions(), qVar.getOptions());
    }

    public int hashCode() {
        return (Arrays.hashCode(this.orders) * 31) + getOptions().hashCode();
    }

    public final Comparator<pv.h> k(C2955r context) {
        kotlin.jvm.internal.s.i(context, "context");
        return t.c(context, this.orders);
    }

    public final q l() {
        m[] mVarArr = this.orders;
        int length = mVarArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                i11 = -1;
                break;
            }
            e expr = mVarArr[i11].getExpr();
            h hVar = expr instanceof h ? (h) expr : null;
            if (kotlin.jvm.internal.s.e(hVar != null ? hVar.getAlias() : null, "__name__")) {
                break;
            }
            i11++;
        }
        return i11 < 0 ? new q((m[]) kotlin.collections.u.Q0(kotlin.collections.n.f(this.orders), h.f66316h.a()).toArray(new m[0]), getOptions()) : this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(m[] orders, k options) {
        super("sort", options, null);
        kotlin.jvm.internal.s.i(orders, "orders");
        kotlin.jvm.internal.s.i(options, "options");
        this.orders = orders;
    }
}
