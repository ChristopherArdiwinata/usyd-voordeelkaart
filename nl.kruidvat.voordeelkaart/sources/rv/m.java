package rv;

import com.adyen.threeds2.R;
import com.google.firebase.firestore.f0;
import cx.x;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import pv.w;

/* JADX INFO: compiled from: expressions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\t\u001aB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, d2 = {"Lrv/m;", "", "Lrv/e;", "expr", "Lrv/m$b;", "dir", "<init>", "(Lrv/e;Lrv/m$b;)V", "", "a", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lcom/google/firebase/firestore/f0;", "userDataReader", "Lcx/x;", "d", "(Lcom/google/firebase/firestore/f0;)Lcx/x;", "Lrv/e;", "c", "()Lrv/e;", "b", "Lrv/m$b;", "()Lrv/m$b;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e expr;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b dir;

    /* JADX INFO: renamed from: rv.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: expressions.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lrv/m$a;", "", "<init>", "()V", "Lrv/e;", "expr", "Lrv/m;", "a", "(Lrv/e;)Lrv/m;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final m a(e expr) {
            kotlin.jvm.internal.s.i(expr, "expr");
            return new m(expr, b.ASCENDING);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: expressions.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lrv/m$b;", "", "Lcx/x;", "proto", "<init>", "(Ljava/lang/String;ILcx/x;)V", "Lcx/x;", "b", "()Lcx/x;", "ASCENDING", "DESCENDING", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ASCENDING = new b("ASCENDING", 0, w.G("ascending"));
        public static final b DESCENDING = new b("DESCENDING", 1, w.G("descending"));
        private final x proto;

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11, x xVar) {
            this.proto = xVar;
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{ASCENDING, DESCENDING};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final x getProto() {
            return this.proto;
        }
    }

    public m(e expr, b dir) {
        kotlin.jvm.internal.s.i(expr, "expr");
        kotlin.jvm.internal.s.i(dir, "dir");
        this.expr = expr;
        this.dir = dir;
    }

    public final String a() {
        return this.expr.b() + (this.dir == b.ASCENDING ? "asc" : "desc");
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getDir() {
        return this.dir;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final e getExpr() {
        return this.expr;
    }

    public final x d(f0 userDataReader) {
        kotlin.jvm.internal.s.i(userDataReader, "userDataReader");
        x xVarBuild = x.I0().L(cx.q.j0().D("direction", this.dir.getProto()).D("expression", this.expr.d(userDataReader))).build();
        kotlin.jvm.internal.s.h(xVarBuild, "build(...)");
        return xVarBuild;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof m)) {
            return false;
        }
        m mVar = (m) other;
        return kotlin.jvm.internal.s.e(this.expr, mVar.expr) && this.dir == mVar.dir;
    }

    public int hashCode() {
        return (this.expr.hashCode() * 31) + this.dir.hashCode();
    }
}
